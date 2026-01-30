package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DischargeCheckListTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class DischargeCheckListDAO {
	Utility util					=	Utility.getInstance();
	org.apache.log4j.Logger log		=	Logger.getLogger(DischargeCheckListDAO.class);
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	/**
	 * @param bean
	 * @return
	 */
	public Hashtable searchFromDb1(DischargeCheckListTbl bean) {
		
		Hashtable ht 					= 	null;
		ArrayList dischargeCheckList	=	null;
		Session session  				=	HibernateUtil.getSessionFactory().openSession();	
		try {
			session.beginTransaction();
			dischargeCheckList=(ArrayList)session.createQuery("select b.episodeDetailsTbl.masterDepartmentTbl.deptId,b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc,b.masterBedTbl.bedId,b.masterBedTbl.bedName,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc ,b.episodeDetailsTbl.empDetailsTbl.employeeId,b.episodeDetailsTbl.empDetailsTbl.firstName,b.episodeDetailsTbl.empDetailsTbl.middleName,b.episodeDetailsTbl.empDetailsTbl.lastName,m.isConfirmDeath,b.episodeDetailsTbl.episodeId,m.dischargeStatus,b.patientDetailsTbl.firstName,b.patientDetailsTbl.lastName,m.dischargeType " +
															" from BookBedTbl b,MedicalDischargeDetailsTbl m,FinancialDischargeTbl f where" +
															" b.patientDetailsTbl.patientId=m.patientDetailsTbl.patientId and m.patientDetailsTbl.patientId=f.patientDetailsTbl.patientId and f.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and b.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and b.episodeDetailsTbl.episodeId=m.episodeDetailsTbl.episodeId  and f.episodeDetailsTbl.episodeId=m.episodeDetailsTbl.episodeId and b.episodeDetailsTbl.episodeId not in (select d.episodeDetailsTbl.episodeId from DischargeCheckListTbl d) ").list();
			session.getTransaction().commit();	
			MasterDepartmentTbl 	dept	=	null;
			MasterBedTbl 			bed 	= 	null;
			EmpDetailsTbl			consult	=	null;
			EpisodeDetailsTbl 		episode =	null;
			PatientDetailsTbl 		pat		=	null;
			ht		=	 new Hashtable();
			if(dischargeCheckList!=null && dischargeCheckList.size()>0){
				dept	=	 new MasterDepartmentTbl();
				bed 	=    new MasterBedTbl();
				consult	=	 new EmpDetailsTbl();
				episode =	 new EpisodeDetailsTbl();
				pat		=	 new PatientDetailsTbl();
				for (int i = 0; i < dischargeCheckList.size(); i++) {
					Object[] ob = (Object[])dischargeCheckList.get(i);
					if(ob.length>=1 && ob[0]!=null){
						dept.setDeptId(Integer.parseInt(ob[0].toString()));
					}
					if(ob.length>=2 && ob[1]!=null){
						dept.setDepartmentDesc(ob[1].toString());
					}
					if(ob.length>=3 && ob[2]!=null){
						bed.setBedId(Integer.parseInt(ob[2].toString()));
					}
					if(ob.length>=4 && ob[3]!=null){
						bed.setBedName(ob[3].toString());
					}
					if(ob.length>=5 && ob[4]!=null){
						bean.setNursingStationName(ob[4].toString());
					}
					if(ob.length>=6 && ob[5]!=null){
						bean.setRoomName(ob[5].toString());
					}
					if(ob.length>=7 && ob[6]!=null){
						consult.setEmployeeId(Long.parseLong(ob[6].toString()));
					}
					if(ob[7]!=null){
						consult.setFirstName(ob[7].toString());
					}
					if(ob[8]!=null){
						consult.setMiddleName(ob[8].toString());
					}
					if(ob[9]!=null){
						consult.setLastName(ob[9].toString());
					}
					if(ob[10]!=null && ob[10].equals("1")){
						bean.setIsDeath(true);
					}else{
						bean.setIsDeath(false);
					}
					episode.setEpisodeId(ob[11].toString());
					if(ob[12]!=null){
						bean.setDischargeStatus(ob[12].toString());
					}
					if(ob[13]!=null){
						pat.setFirstName(ob[13].toString());
					}
					if(ob[14]!=null){
						pat.setLastName(ob[14].toString());
					}
					pat.setPatientId(bean.getPatientDetailsTbl().getPatientId());
					if(ob[15]!=null){
						bean.setDischargeType(ob[15].toString());
					}
				}
				
				bean.setMasterDepartmentTbl(dept);
				bean.setMasterBedTbl(bed);
				bean.setEmpDetailsTblByConsultantId(consult);
				bean.setEpisodeDetailsTbl(episode);
				bean.setPatientDetailsTbl(pat);
				ht.put("FormBean",bean);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return ht;
	}
	
	public boolean checkRecordAvailability(DischargeCheckListTbl paramVO ) {
		
		ArrayList list		=	 null;
		Session session 		= 	HibernateUtil.getSessionFactory().openSession();
		boolean isexist		=	 false;
		try {			
			session.beginTransaction();	
			if(paramVO.getDischargeCheckListId()!=null && !paramVO.getDischargeCheckListId().equals("")){
				list=(ArrayList)session.createQuery("select d.dischargeCheckListId from  DischargeCheckListTbl d where d.dischargeCheckListId!='"+ paramVO.getDischargeCheckListId()+"'  and d.patientDetailsTbl.patientId='"+paramVO.getPatientDetailsTbl().getPatientId() +"'  and episodeDetailsTbl.episodeId='"+paramVO.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			}else{
				list=(ArrayList)session.createQuery("select d.dischargeCheckListId from  DischargeCheckListTbl d where d.patientDetailsTbl.patientId='"+paramVO.getPatientDetailsTbl().getPatientId() +"' and episodeDetailsTbl.episodeId='"+paramVO.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			}
			if(list.size()>0)
				isexist=true;
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return isexist;
	}

	public void updateMasterBed(DischargeCheckListTbl bean,Session currentSession){  	
		
		if(currentSession!=null){
			try{					
			currentSession.createQuery("update MasterBedTbl set currentStatus='RC' where bedId='"+bean.getMasterBedTbl().getBedId()+"'").executeUpdate(); 
			}catch(Exception e){
				currentSession.getTransaction().rollback();
				log.error(e);
			}
		}else{
			Session session  	=	HibernateUtil.getSessionFactory().openSession();	
			try{					
				session.beginTransaction();
				session.createQuery("update MasterBedTbl set currentStatus='RC' where bedId='"+bean.getMasterBedTbl().getBedId()+"'").executeUpdate(); 
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
				if(session.isOpen()){
					session.close();
			    }
			}
		}
	}
	  
	  /**
	   * @param fromDate
	   * @param toDate
	   * @return list of patients
	   */
	public ArrayList<DischargeCheckListTbl> search(Date fromDate,Date toDate){
		
		ArrayList<DischargeCheckListTbl> list=new ArrayList<DischargeCheckListTbl>();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			String qry="from DischargeCheckListTbl p ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")){
				qry= qry+" where "+util.getDateFunction()+"(p.createdDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry=qry+ " order by p.dischargeCheckListId desc"; 
			list=(ArrayList<DischargeCheckListTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return list;
	} 
	  
	public byte  getPatientDeathInfo(DischargeCheckListTbl addVo) {
		
		byte i			=	0;
		Session session =  HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();	
			i		=	(Byte)session.createQuery("select  isConfirmDeath from MedicalDischargeDetailsTbl m where m.patientDetailsTbl.patientId='"+addVo.getPatientDetailsTbl().getPatientId() +"' and m.episodeDetailsTbl.episodeId='"+addVo.getEpisodeDetailsTbl().getEpisodeId()+"' and m.cancelFlag=0").uniqueResult(); 
			if(i>0){
				i=1;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		
		return i;
	}  
	  

	/**
	 * getting Closed Episode Details based on from date and to date
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public ArrayList<EpisodeDetailsTbl> searchEpisodeClosed(Date fromDate,Date toDate) {
		
		ArrayList<EpisodeDetailsTbl> list	=	new ArrayList<EpisodeDetailsTbl>();
		Session session  					=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			String qry						=	"from EpisodeDetailsTbl e where e.episodeType != 'opd' and e.status ='close'";
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				qry							= 	qry+" and "+util.getDateFunction()+"(e.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry								=	qry+ " order by e.episodeId desc"; 
			list							=	(ArrayList<EpisodeDetailsTbl>)session.createQuery(qry).list();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}		return list;
	}
	
	public EntityWithPageCount searchClose(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<EpisodeDetailsTbl> screeningList		= 	null;
		List<EpisodeDetailsTbl> screeningListSize 	= 	null;
		Session session  							=	HibernateUtil.getSessionFactory().openSession();	
		try{	
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeDetailsTbl e where e.episodeType != 'opd' and e.status ='close' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and "+util.getDateFunction()+"(e.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeType) like '%"+searchString+"%') or (UPPER(e.status) like '%"+searchString+"%'))");
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.episodeType "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeDetailsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchDCL(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<Object[]> screeningList = 	null;
		int size					=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		boolean firstClause1 		= 	true;
		try{									
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.dischargeCheckListId,e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.episodeDetailsTbl.episodeId," +
					"episodeDetailsTbl.masterDepartmentTbl.departmentDesc," +
					"(select pa.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc from DischargeCheckListTbl pa where pa.dischargeCheckListId=e.dischargeCheckListId)," +
					"e.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,e.masterBedTbl.bedName," +
					"(select concat(d.episodeDetailsTbl.empDetailsTbl.firstName,concat(' ',d.episodeDetailsTbl.empDetailsTbl.lastName)) from DischargeCheckListTbl d where d.dischargeCheckListId=e.dischargeCheckListId),e.dischargeDate,e.createdTime,e.updatedBy,e.updatedDate from DischargeCheckListTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where ((e.createdDate >= '"+sdf.format(fromDate)+"' and e.createdDate < '"+sdf.format(tDate)+"') or (e.dischargeDate >= '"+sdf.format(fromDate)+"' and e.dischargeDate < '"+sdf.format(tDate)+"')) ");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or " +
						" (UPPER(e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(e.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(e.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or" +
						" (UPPER(e.episodeDetailsTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.dischargeCheckListId) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					String sortD = sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.dischargeCheckListId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.createdTime "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.masterBedTbl.bedName "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.dischargeDate "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by e.updatedDate "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.dischargeCheckListId) from DischargeCheckListTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" where ((e.createdDate >= '"+sdf.format(fromDate)+"' and e.createdDate < '"+sdf.format(tDate)+"') or (e.dischargeDate >= '"+sdf.format(fromDate)+"' and e.dischargeDate < '"+sdf.format(tDate)+"')) ");
			    firstClause1 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%')  or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or " +
						" (UPPER(e.episodeDetailsTbl.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(e.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(e.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or" +
						" (UPPER(e.episodeDetailsTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.dischargeCheckListId) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%'))");
				firstClause1		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		   if(session.isOpen()){
			   session.close();
		   }
		}
		return new EntityWithPageCount(screeningList, size);
	}	
				
}					
					
					