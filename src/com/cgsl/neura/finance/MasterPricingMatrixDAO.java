package com.cgsl.neura.finance;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.MasterPricingMatrixHeaderTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsServicePackRateTbl;
import com.cgsl.neura.bean.RoleAssignmentHeaderTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class MasterPricingMatrixDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(MasterPricingMatrixDAO.class);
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
	
	public ArrayList<MsServicePackRateTbl> getServiceRateDocDetails(String matId,String customerCode) {
		ArrayList<MsServicePackRateTbl> list 	= 	null;
		Session session					    =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			Query objqry 						= 	session.createQuery("from MsServicePackRateTbl b where b.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and b.msCustomerSpTbl.customerSpCode='"+customerCode+"' and b.empDetailsTbl.employeeId is null order by servicePackRateId");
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
		List screeningList 			= 	null;
		List screeningListSize 			= 	null;
		Session session				=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select b.msMatServiceHeaderSpTbl.materialServiceSpId,b.msMatServiceHeaderSpTbl.materialDesc, b.msCustomerSpTbl.customerSpCode, b.msCustomerSpTbl.name1 from MsServicePackRateTbl b where  b.empDetailsTbl.employeeId is null ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and  ((UPPER(b.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(b.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%')  or (UPPER(b.msCustomerSpTbl.name1) like '%"+searchString+"%')) ");
			}
			queryBuf.append(" group by b.msMatServiceHeaderSpTbl.materialServiceSpId,b.msMatServiceHeaderSpTbl.materialDesc, b.msCustomerSpTbl.customerSpCode, b.msCustomerSpTbl.name1 ");
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by b.msCustomerSpTbl.name1 "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by b.msMatServiceHeaderSpTbl.materialDesc asc ");
					break;
				case 2:
					queryBuf.append(" order by b.msMatServiceHeaderSpTbl.materialServiceSpId "+sortDirection+"");
					break;
					
			}
			String query			=	queryBuf.toString();
			StringBuffer hql1  		= 	new StringBuffer("select count(b.servicePackRateId) from MsServicePackRateTbl b where  b.empDetailsTbl.employeeId is null ");
			StringBuffer queryBuf1  				= 	new StringBuffer(hql1);
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and  ((UPPER(b.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%') or (UPPER(b.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%')  or (UPPER(b.msCustomerSpTbl.name1) like '%"+searchString+"%')) ");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			screeningListSize=session.createQuery(query).list();
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List) qry.list();
			session.getTransaction().commit();
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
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
	public boolean checkAvailabilityForPricingMatrix(MasterPricingMatrixHeaderTbl bean){
		boolean flag=true;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			List list				=	session.createQuery("from MasterPricingMatrixHeaderTbl where masterPatientcategoryTbl.patientCategoryId='"+bean.getMasterPatientcategoryTbl().getPatientCategoryId()+"' and masterRateTypeTbl.rateTypeId='"+bean.getMasterRateTypeTbl().getRateTypeId()+"' ").list();
			if(list!=null && list.size()>0){
				flag=false;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	public ArrayList searchPricingMatrixAssign(MasterPricingMatrixHeaderTbl header) {
		ArrayList noOfLine		=	null;			
		Session session 		= 	null;
		try {			
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();	
			noOfLine 			= 	(ArrayList) session.createQuery(" from MasterPricingMatrixItemTbl i where  i.masterPricingMatrixHeaderTbl.pricingMatrixHeaderId=(select r.pricingMatrixHeaderId from  MasterPricingMatrixHeaderTbl r where r.masterPatientcategoryTbl.patientCategoryId='"+header.getMasterPatientcategoryTbl().getPatientCategoryId()+"' and r.masterRateTypeTbl.rateTypeId='"+header.getMasterRateTypeTbl().getRateTypeId()+"')").list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return noOfLine;		
	}
}
