package com.cgsl.neura.configuration;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.MasterMedicalDisciplineTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class ServicePackageRateDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(ServicePackageRateDAO.class);
	Utility	util							=	Utility.getInstance();
	SimpleDateFormat sdf 					=	new SimpleDateFormat(util.getDateFormat());

	public ArrayList<MsServicePackRateTbl> getServiceRateDetails(String matId,String customerCode,Long empId) {
		ArrayList<MsServicePackRateTbl> list 	= 	null;
		Session session					    =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			Query objqry 						= 	session.createQuery("from MsServicePackRateTbl b where b.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and b.msCustomerSpTbl.customerSpCode='"+customerCode+"' and b.empDetailsTbl.employeeId='"+empId+"' order by servicePackRateId");
			list 								=	(ArrayList<MsServicePackRateTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			log.error(e);
		}
		return list;	
	}
	
	public ArrayList<MsServicePackRateTbl> getServiceRateDocDetails(String matId,String customerCode,Integer medicalDiscId) {
		ArrayList<MsServicePackRateTbl> list 	= 	null;
		Session session					    =	HibernateUtil.getSessionFactory().openSession();
		try {
			Query objqry = null;
			session.beginTransaction();	
			if(medicalDiscId >0) {
			 objqry 						= 	session.createQuery("from MsServicePackRateTbl b where b.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and b.msCustomerSpTbl.customerSpCode='"+customerCode+"' and b.medicalDisciplineId.medicalDisciplineId='"+medicalDiscId+"' and b.empDetailsTbl.employeeId is null order by servicePackRateId");
			}else {
			objqry 						= 	session.createQuery("from MsServicePackRateTbl b where b.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and b.msCustomerSpTbl.customerSpCode='"+customerCode+"' and b.empDetailsTbl.employeeId is null order by servicePackRateId");
			}
			
			list 								=	(ArrayList<MsServicePackRateTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return list;	
	}
	public ArrayList<MsServicePackRateTbl> checkAvailableServPackDet(MsServicePackRateTbl bean) {
		ArrayList<MsServicePackRateTbl> list 	= 	new ArrayList<MsServicePackRateTbl>();
		Session session					    =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer queryBuf     			= 	new StringBuffer();
			
			if(bean!=null){
				
				if(bean.getServicePackRateId()!=null && !bean.getServicePackRateId().equals("")){ //for Update
					queryBuf.append("from MsServicePackRateTbl s where s.servicePackRateId = '"+bean.getServicePackRateId()+"'");
					if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
						queryBuf.append(" and s.msMatServiceHeaderSpTbl.materialServiceSpId = '"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"'");
					}
					if(bean.getMsCustomerSpTbl()!=null && bean.getMsCustomerSpTbl().getCustomerSpCode()!=null){
						queryBuf.append(" and s.msCustomerSpTbl.customerSpCode='"+bean.getMsCustomerSpTbl().getCustomerSpCode()+"'");
					}
					if(bean.getMasterRateTypeTbl()!=null && bean.getMasterRateTypeTbl().getRateTypeId()!=null){
						queryBuf.append(" and s.masterRateTypeTbl.rateTypeId='"+bean.getMasterRateTypeTbl().getRateTypeId()+"'");
					}
					if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getEmployeeId()!=null){
						queryBuf.append(" and s.empDetailsTbl.employeeId='"+bean.getEmpDetailsTbl().getEmployeeId()+"'");
					}
				}else{ //for Save
					if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
						queryBuf.append("from MsServicePackRateTbl s where s.msMatServiceHeaderSpTbl.materialServiceSpId = '"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"'");
					}
					if(bean.getMsCustomerSpTbl()!=null && bean.getMsCustomerSpTbl().getCustomerSpCode()!=null){
						queryBuf.append(" and s.msCustomerSpTbl.customerSpCode='"+bean.getMsCustomerSpTbl().getCustomerSpCode()+"'");
					}
					if(bean.getMasterRateTypeTbl()!=null && bean.getMasterRateTypeTbl().getRateTypeId()!=null){
						queryBuf.append(" and s.masterRateTypeTbl.rateTypeId='"+bean.getMasterRateTypeTbl().getRateTypeId()+"'");
					} 
					if(bean.getEmpDetailsTbl()!=null && bean.getEmpDetailsTbl().getEmployeeId()!=null){
						queryBuf.append(" and s.empDetailsTbl.employeeId='"+bean.getEmpDetailsTbl().getEmployeeId()+"'");
					}
					if(bean.getMedicalDisciplineId()!=null && bean.getMedicalDisciplineId().getMedicalDisciplineId()!=null  && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("DROP000021")){
						queryBuf.append(" and s.medicalDisciplineId.medicalDisciplineId='"+bean.getMedicalDisciplineId().getMedicalDisciplineId()+"'");
					}
					
				}
				list	=	(ArrayList)session.createQuery(queryBuf.toString()).list();
			}
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return list;	
	}
	
	public EntityWithPageCount searchAllServices(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----:  searchAllServices Method :-----");
		List screeningList 			= 	null;
		List screeningListFinal 	=	new ArrayList(); 	
		List screeningListSize 		= 	null;
		Session session					    =	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			//StringBuffer queryBuf  		= 	new StringBuffer("select DISTINCT  b.msMatServiceHeaderSpTbl.materialServiceSpId,(select mmsht.materialDesc from MsMatServiceHeaderSpTbl mmsht where mmsht.materialServiceSpId= b.msMatServiceHeaderSpTbl.materialServiceSpId), b.msCustomerSpTbl.customerSpCode, (select mcst.name1 from MsCustomerSpTbl mcst where mcst.customerSpCode = b.msCustomerSpTbl.customerSpCode ),b.medicalDisciplineId.medicalDisciplineId,(select mmdt.medicalDisciplineDesc from  MasterMedicalDisciplineTbl mmdt where mmdt.medicalDisciplineId = b.medicalDisciplineId.medicalDisciplineId ) from MsServicePackRateTbl b where b.empDetailsTbl.employeeId is null  ");
			StringBuffer queryBuf = new StringBuffer("SELECT DISTINCT b.msMatServiceHeaderSpTbl.materialServiceSpId, (SELECT mmsht.materialDesc FROM MsMatServiceHeaderSpTbl mmsht WHERE mmsht.materialServiceSpId = b.msMatServiceHeaderSpTbl.materialServiceSpId), b.msCustomerSpTbl.customerSpCode, (SELECT mcst.name1 FROM MsCustomerSpTbl mcst WHERE mcst.customerSpCode = b.msCustomerSpTbl.customerSpCode), b.medicalDisciplineId.medicalDisciplineId, (SELECT mmdt.medicalDisciplineDesc FROM MasterMedicalDisciplineTbl mmdt WHERE mmdt.medicalDisciplineId = b.medicalDisciplineId.medicalDisciplineId) FROM MsServicePackRateTbl b WHERE b.empDetailsTbl.employeeId IS NULL");

				if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and  ((UPPER(b.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(b.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%')  or (UPPER(b.msCustomerSpTbl.name1) like '%"+searchString+"%')) ");
			}
			//queryBuf.append(" group by b.msMatServiceHeaderSpTbl.materialServiceSpId,b.msMatServiceHeaderSpTbl.materialDesc, b.msCustomerSpTbl.customerSpCode, b.msCustomerSpTbl.name1, b.medicalDisciplineId.medicalDisciplineId, b.medicalDisciplineId.medicalDisciplineDesc ");
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by b.msMatServiceHeaderSpTbl.materialServiceSpId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by b.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize	=	session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
			if(screeningList!=null && screeningList.size()>0){
				MsServicePackRateTbl rate		=	null;
				MsMatServiceHeaderSpTbl hdr		=	null;
				MsCustomerSpTbl cust			=	null;
				MasterMedicalDisciplineTbl md				=	null;
				for (int i = 0; i < screeningList.size(); i++) {
					Object[] obj	=	(Object[])screeningList.get(i);
					if(obj!=null && obj.length >0){
						rate		=	new MsServicePackRateTbl();
						hdr			=	new MsMatServiceHeaderSpTbl();
						cust		=	new MsCustomerSpTbl();
						md			=	new MasterMedicalDisciplineTbl();	
						if(obj[0]!=null){
							hdr.setMaterialServiceSpId(obj[0].toString());
						}
						if(obj[1]!=null){
							hdr.setMaterialDesc(obj[1].toString());
						}
						if(obj[2]!=null){
							cust.setCustomerSpCode(obj[2].toString());
						}
						if(obj[3]!=null){
							cust.setName1(obj[3].toString());
						}
						if(obj[4]!=null){
							md.setMedicalDisciplineId(Integer.parseInt(obj[4].toString()));
						}
						if(obj[5]!=null){
							md.setMedicalDisciplineDesc(obj[5].toString());
						}else {
							md.setMedicalDisciplineDesc("");
						}
						rate.setMsMatServiceHeaderSpTbl(hdr);
						rate.setMsCustomerSpTbl(cust);
						rate.setMedicalDisciplineId(md);
						screeningListFinal.add(rate);
					}
					
				}
			}
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return new EntityWithPageCount(screeningListFinal, screeningListSize.size());
	}

	
	public EntityWithPageCount searchDoctorFeeService(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		List screeningList 			= 	null;
		List screeningListFinal 	=	new ArrayList(); 	
		List screeningListSize 		= 	null;
		Session session					    =	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select b.msMatServiceHeaderSpTbl.materialServiceSpId,b.msMatServiceHeaderSpTbl.materialDesc, b.msCustomerSpTbl.customerSpCode, b.msCustomerSpTbl.name1,b.empDetailsTbl.employeeId,b.empDetailsTbl.firstName, b.empDetailsTbl.lastName from MsServicePackRateTbl b where b.msMatServiceHeaderSpTbl.materialServiceSpId ='DROP000021' ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and   ((UPPER(b.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(b.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%')  or (UPPER(b.msCustomerSpTbl.name1) like '%"+searchString+"%') or (UPPER(b.empDetailsTbl.firstName) like '%"+searchString+"%') ) ");
			}
			queryBuf.append(" group by b.msMatServiceHeaderSpTbl.materialServiceSpId,b.msMatServiceHeaderSpTbl.materialDesc, b.msCustomerSpTbl.customerSpCode, b.msCustomerSpTbl.name1,b.empDetailsTbl.employeeId,b.empDetailsTbl.firstName,b.empDetailsTbl.lastName ");
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by b.msMatServiceHeaderSpTbl.materialServiceSpId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by b.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.empDetailsTbl.firstName.lastName asc");
					break;
			}
			
			String query			=	queryBuf.toString();
			screeningListSize	=	session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
			if(screeningList!=null && screeningList.size()>0){
				MsServicePackRateTbl rate		=	null;
				MsMatServiceHeaderSpTbl hdr		=	null;
				MsCustomerSpTbl cust			=	null;
				EmpDetailsTbl emp				=	null;
				for (int i = 0; i < screeningList.size(); i++) {
					Object[] obj	=	(Object[])screeningList.get(i);
					if(obj!=null && obj.length >0){
						rate		=	new MsServicePackRateTbl();
						hdr			=	new MsMatServiceHeaderSpTbl();
						cust		=	new MsCustomerSpTbl();
						emp			=	new EmpDetailsTbl();	
						if(obj[0]!=null){
							hdr.setMaterialServiceSpId(obj[0].toString());
						}
						if(obj[1]!=null){
							hdr.setMaterialDesc(obj[1].toString());
						}
						if(obj[2]!=null){
							cust.setCustomerSpCode(obj[2].toString());
						}
						if(obj[3]!=null){
							cust.setName1(obj[3].toString());
						}
						if(obj[4]!=null){
							emp.setEmployeeId(Long.parseLong(obj[4].toString()));
						}
						if(obj[5]!=null){
							emp.setFirstName(obj[5].toString());
						}
						if(obj[6]!=null){
							emp.setLastName(obj[6].toString());
						}
						rate.setMsMatServiceHeaderSpTbl(hdr);
						rate.setMsCustomerSpTbl(cust);
						rate.setEmpDetailsTbl(emp);
						screeningListFinal.add(rate);
					}
					
				}
			}
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return new EntityWithPageCount(screeningListFinal, screeningListSize.size());
	}
	
	/** Govind
     * @param saving object into table .
     * @return boolean.
     */
	public boolean save(Object bean) {
		boolean flag 					= 	false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.save(bean);
			session.getTransaction().commit();
			flag 						= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
            session.getTransaction().rollback();			
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return flag;
	}
	// ADDED BY ANIL KUMAR
	public ArrayList<MsServicePackRateTbl> checkAvailabilityWithMedicalDisciplineOnly(MsServicePackRateTbl bean) {
		log.info("-----: checkAvailabilityWithMedicalDisciplineOnly Method :-----");
		ArrayList<MsServicePackRateTbl> list 	= 	new ArrayList<MsServicePackRateTbl>();
		Session session					    =	HibernateUtil.getSessionFactory().openSession();
		try {
			boolean firstClause 				= 	true;
			session.beginTransaction();	
			StringBuffer queryBuf     			= 	new StringBuffer();
			
			if(bean!=null){
				if(bean.getServicePackRateId()!=null && !bean.getServicePackRateId().equals("")){ //for Update
					log.info("____________Update Qry__________________");
					queryBuf.append("from MsServicePackRateTbl s where s.servicePackRateId = '"+bean.getServicePackRateId()+"'");
					if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
						queryBuf.append(" and s.msMatServiceHeaderSpTbl.materialServiceSpId = '"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"'");
					}
					if(bean.getMsCustomerSpTbl()!=null && bean.getMsCustomerSpTbl().getCustomerSpCode()!=null){
						queryBuf.append(" and s.msCustomerSpTbl.customerSpCode='"+bean.getMsCustomerSpTbl().getCustomerSpCode()+"'");
					}
					if(bean.getMasterRateTypeTbl()!=null && bean.getMasterRateTypeTbl().getRateTypeId()!=null){
						queryBuf.append(" and s.masterRateTypeTbl.rateTypeId='"+bean.getMasterRateTypeTbl().getRateTypeId()+"'");
					}
					if(bean.getMedicalDisciplineId()!=null && bean.getMedicalDisciplineId().getMedicalDisciplineId()!=null){
						queryBuf.append(" and s.medicalDisciplineId.medicalDisciplineId='"+bean.getMedicalDisciplineId().getMedicalDisciplineId()+"'");
					}
					queryBuf.append(" and s.empDetailsTbl.employeeId is null");
				}else{ //for Save
					log.info("____________save Qry__________________");
					if(bean.getMsMatServiceHeaderSpTbl()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){
						queryBuf.append("from MsServicePackRateTbl s where s.msMatServiceHeaderSpTbl.materialServiceSpId = '"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"'");
					}
					if(bean.getMsCustomerSpTbl()!=null && bean.getMsCustomerSpTbl().getCustomerSpCode()!=null){
						queryBuf.append(" and s.msCustomerSpTbl.customerSpCode='"+bean.getMsCustomerSpTbl().getCustomerSpCode()+"'");
					}
					if(bean.getMasterRateTypeTbl()!=null && bean.getMasterRateTypeTbl().getRateTypeId()!=null && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("DROP000021")){
						queryBuf.append(" and s.masterRateTypeTbl.rateTypeId='"+bean.getMasterRateTypeTbl().getRateTypeId()+"'");
					} 
					if(bean.getMedicalDisciplineId()!=null && bean.getMedicalDisciplineId().getMedicalDisciplineId()!=null  && bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("DROP000021")){
						queryBuf.append(" and s.medicalDisciplineId.medicalDisciplineId='"+bean.getMedicalDisciplineId().getMedicalDisciplineId()+"'");
					}
					queryBuf.append(" and s.empDetailsTbl.employeeId is null");
				}
				list	=	(ArrayList)session.createQuery(queryBuf.toString()).list();
			}
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return list;	
	}
	
}
