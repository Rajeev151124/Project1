package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DiabeticChartTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.LabResultTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterWardTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class NursingDiabeticDAO  {
	Utility util 	= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(NursingDiabeticDAO.class);
	public ArrayList getFetchDiabeticDetails(DiabeticChartTbl ndiabeticbean) { 
		
		ArrayList diabeticlist	=	null;		
		List list1 		=	null;
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			list1 =session.createQuery("select b.patientDetailsTbl.patientId,b.episodeDetailsTbl.episodeId,b.masterDepartmentTbl.deptId,b.masterDepartmentTbl.departmentDesc,b.masterBedTbl.bedId,b.masterBedTbl.bedName,b.masterWardTbl.wardId,b.masterWardTbl.wardName ,b.empDetailsTbl.employeeId,b.empDetailsTbl.firstName,b.empDetailsTbl.middleName,b.empDetailsTbl.lastName,r.result,r.resultId from BookBedTbl b ,LabResultTbl r where  r.resultId not in (select d.labResultTbl.resultId from DiabeticChartTbl d where d.patientDetailsTbl.patientId='"+ndiabeticbean.getPatientDetailsTbl().getPatientId()+"') and  b.patientDetailsTbl.patientId='"+ndiabeticbean.getPatientDetailsTbl().getPatientId()+"' and b.episodeDetailsTbl.episodeType!='opd' and "+util.getDateFunction()+"(b.dateFrom)<='"+util.getCurrentServerDate()+"' and "+util.getDateFunction()+"(b.dateTo)>='"+util.getCurrentServerDate()+"' and r.masterTestTbl.testId=1001 and r.patientDetailsTbl.patientId='"+ndiabeticbean.getPatientDetailsTbl().getPatientId()+"' and r.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId order by r.resultId" ).list();
			MasterDepartmentTbl dept	=	 null;
			MasterBedTbl bed 			=	 null;
			MasterWardTbl ward			=	 null;
			EmpDetailsTbl emp			=	 null;
			EpisodeDetailsTbl episode	=	 null;
			PatientDetailsTbl pat 		= 	 null;
			LabResultTbl      result    =	 null;
			if(list1!=null && list1.size()>0){
				dept	=	new MasterDepartmentTbl();
				bed 	= 	new MasterBedTbl();
				ward	=	new MasterWardTbl();
				emp		=	new EmpDetailsTbl();
				episode	= 	new EpisodeDetailsTbl();
				pat		= 	new PatientDetailsTbl();
				result	=	new LabResultTbl();
				diabeticlist	=	new ArrayList();	
				for (int i = 0; i < list1.size(); i++) {
					Object[] ob=( Object[])list1.get(i);
					pat.setPatientId(ob[0].toString());
				    episode.setEpisodeId(ob[1].toString());
				    dept.setDeptId(Integer.parseInt(ob[2].toString()));
					dept.setDepartmentDesc(ob[3].toString());
					bed.setBedId(Integer.parseInt(ob[4].toString()));
					bed.setBedName(ob[5].toString());
					ward.setWardId(Integer.parseInt(ob[6].toString()));
					ward.setWardName(ob[7].toString());
					emp.setEmployeeId(Long.parseLong(ob[8].toString()));
					if(ob[9]!=null){
						emp.setFirstName(ob[9].toString());
					}
					if(ob[10]!=null){
						emp.setMiddleName(ob[10].toString());
					}
					if(ob[11]!=null){
						emp.setLastName(ob[11].toString());
					}
					ndiabeticbean.setBloodSugar(ob[12].toString());
					if(ob[13]!=null){
						result.setResultId(ob[13].toString());
					}
				}
				ndiabeticbean.setLabResultTbl(result);
				ndiabeticbean.setMasterDepartmentTbl(dept);
				ndiabeticbean.setMasterBedTbl(bed);
				ndiabeticbean.setMasterWardTbl(ward);
				ndiabeticbean.setEmpDetailsTblByConsultantId(emp);
				ndiabeticbean.setPatientDetailsTbl(pat);
				ndiabeticbean.setEpisodeDetailsTbl(episode);
				diabeticlist.add(ndiabeticbean);
			}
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
		return diabeticlist;	    
	}
	
	public boolean getNursingAssessmentDoneOrNot(DiabeticChartTbl nurseDiabeticBean) {
		
		boolean flag	=	false;
		List 	list	=	null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try	{				
			session.beginTransaction();	
			list	=	session.createQuery("from NurseAssessmentFormTbl n where n.patientDetailsTbl.patientId='"+nurseDiabeticBean.getPatientDetailsTbl().getPatientId()+"'").list();
			if(list!=null &&  list.size()>0) {
				flag=true;			 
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
		return flag;	  
	}	
	
	public boolean checkUpdateStatus(DiabeticChartTbl ndbean) {		 
		
		boolean flag	=	false;
		List	list	=	null;
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			list=session.createQuery("from DiabeticChartTbl d where bloodSugar='"+ndbean.getBloodSugar()+"' and insulinOrdered='"+ndbean.getInsulinOrdered()+"' and doseOrdered='"+ndbean.getDoseOrdered()+"' and d.empDetailsTblByDoctorOrderedId.employeeId='"+ndbean.getEmpDetailsTblByDoctorOrderedId().getEmployeeId()+"'and doseGiven='"+ndbean.getDoseGiven()+"'").list();
			if(list!=null && list.size()>0) {
				flag=true;			 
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
		return flag;
	} 
	
	public boolean getEmergencyPatient(DiabeticChartTbl nurseBean){
		
		boolean flag	=	false;
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String patientid=nurseBean.getPatientDetailsTbl().getPatientId();
			String episodeid=nurseBean.getEpisodeDetailsTbl().getEpisodeId();
			String ob = (String)session.createQuery("select episodeType from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+patientid+"' and e.episodeId='"+episodeid+"' and e.status='open'").uniqueResult();
			if(ob.equals("emg")) {
				flag=true;			 
			}else {
				flag=false;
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
		return flag;	  
	}
	
	/**
	 * @param fromDate
	 * @param toDate
	 * @return list of patients
	 */
	
	public ArrayList<DiabeticChartTbl> search(Date fromDate,Date toDate){
		ArrayList<DiabeticChartTbl> list=new ArrayList<DiabeticChartTbl>();
		Session session 		= 	null;
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		session  				=	HibernateUtil.getSessionFactory().openSession();
		try{						
			session.beginTransaction();
			String qry="from DiabeticChartTbl p ";
			if(fromDate!=null && !fromDate.equals("")&& toDate!=null && !toDate.equals("")){
				qry= qry+" where "+util.getDateFunction()+"(p.createdDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'";
			}
			qry=qry+ " order by p.diabeticChartId desc"; 
			list=(ArrayList<DiabeticChartTbl>)session.createQuery(qry).list();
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
	
	public EntityWithPageCount searchDC(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(util.getDateFormat());
		List<DiabeticChartTbl> screeningList 		= 	null;
		List<DiabeticChartTbl> screeningListSize 	= 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			boolean firstClause 		= 	true;					
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from DiabeticChartTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" where "+util.getDateFormat()+"(e.createdDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"'");
			    firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.bloodSugar) like '%"+searchString+"%') or (UPPER(e.insulinOrdered) like '%"+searchString+"%') or (UPPER(e.doseOrdered) like '%"+searchString+"%') or (UPPER(e.createdTime) like '%"+searchString+"%') or (UPPER(e.diabeticChartId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.diabeticChartId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.createdDate "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			
			screeningListSize		=	session.createQuery(query).list();
			Query qry 				=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<DiabeticChartTbl>) qry.list();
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

}//End class.

 

		