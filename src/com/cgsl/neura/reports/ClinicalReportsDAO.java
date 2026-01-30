package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

public class ClinicalReportsDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(ClinicalReportsDAO.class);
	Utility util						=	Utility.getInstance();
	SimpleDateFormat  sdf  = new SimpleDateFormat("yyyy-MMM-dd");
	// date formate change .
	SimpleDateFormat  sdf1  = new SimpleDateFormat("yyyy-MM-dd");
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public ArrayList<Object[]> getDiagDataFromFun(Date fromDate,Date toDate,String diagType,Integer locId,Integer userLocId,Integer isAdmin,Integer locationSize,String masterLocationListSize){
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList finalList	=	 new ArrayList ();
		try {
			 Query query = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				String S1 =	sdf1.format(fromDate);
				String S2 = sdf1.format(toDate); 
				session.beginTransaction();
				if(isAdmin!=0&&isAdmin!=null){//super admin
					  if(locationSize==(Integer.parseInt(masterLocationListSize))){//locations equal
						   query = session.createSQLQuery("select * from table(BFUN_DIAGNOSIS_REPORT('"+S1+"','"+S2+"','"+diagType+"','"+locId+"'))");
			    	  }else if(locationSize!=(Integer.parseInt(masterLocationListSize))){//locations not equal
			    		   query = session.createSQLQuery("select * from table(BFUN_DIAGNOSIS_REPORT('"+S1+"','"+S2+"','"+diagType+"','"+locId+"'))");
			    	  }
					}else{
						   query = session.createSQLQuery("select * from table(BFUN_DIAGNOSIS_REPORT('"+S1+"','"+S2+"','"+diagType+"',"+userLocId+"))");
			    	}
				finalList	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
			
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public ArrayList<Object[]> getVaccinationReportData(Date fromDate,Date toDate,String diagType,Integer locId,Integer locId1,Integer userLocId,Integer isAdmin,Integer locationSize,String masterLocationListSize){
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList<Object[]> list = null;
		try {
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				String S1 =	sdf.format(fromDate);
				String S2 = sdf.format(toDate);
				session.beginTransaction();
				//list = (ArrayList)session.createSQLQuery("select * from table(BFUN_DIAGNOSIS_REPORT('"+S1+"','"+S2+"','"+diagType+"'))").list();
				//list = (ArrayList)session.createSQLQuery("select * from table(BFUN_DIAGNOSIS_REPORT('"+S1+"','"+S2+"','"+diagType+"','"+locId+"','"+locId1+"')); ").list();
				//super admin
					  if(locationSize==(Integer.parseInt(masterLocationListSize))){//locations equal
						  list = (ArrayList)session.createSQLQuery("select v.patient_id, p.first_name||' '||p.middle_name||' '||p.last_name ,v.age,v.dosage, s.vaccine_desc,v.due_on,v.given_on,v.brand,v.batch,v.notes,v.new_row_flag,v.brand_desc,v.UPDATED_BY,v.location_id,v.IMMUNIZ_ITEM_ID FROM pediatric_immuniz_item_tbl v, PATIENT_DETAILS_TBL p,master_immuniz_vaccine_tbl s where s.vaccine_id=v.vaccine_id and v.PATIENT_ID=p.PATIENT_ID and v.GIVEN_ON between '"+S1+"' and '"+S2+"'   ORDER BY v.immuniz_item_id ASC").list();
			    	  }else if(locationSize!=(Integer.parseInt(masterLocationListSize))){//locations not equal
							list = (ArrayList)session.createSQLQuery("select v.patient_id, p.first_name||' '||p.middle_name||' '||p.last_name ,v.age,  s.vaccine_desc,v.due_on,v.given_on,v.batch,v.brand,v.dosage,v.notes,v.new_row_flag,v.brand_desc,v.UPDATED_BY,v.location_id,v.IMMUNIZ_ITEM_ID FROM pediatric_immuniz_item_tbl v, PATIENT_DETAILS_TBL p,master_immuniz_vaccine_tbl s where s.vaccine_id=v.vaccine_id and v.PATIENT_ID=p.PATIENT_ID and v.GIVEN_ON between '"+S1+"' and '"+S2+"' and v.LOCATION_ID='"+locId+"' ORDER BY v.immuniz_item_id ASC").list();
			    	  }
					
				session.getTransaction().commit();
			}
			
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	@SuppressWarnings("unchecked")
	public ArrayList<EpisodeDetailsTbl> patientClinicalHistory(Date fromDate,Date toDate,String diagType,Integer locId,Integer locId1,Integer userLocId,Integer isAdmin,Integer locationSize,String masterLocationListSize,String employeeId,String empCode){
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList<EpisodeDetailsTbl> list = null;
		try {
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				Date tdate=null;
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tdate=cal2.getTime();
				String S1 =	sdf.format(fromDate);
				String S2 = sdf.format(tdate);
				session.beginTransaction();
				//list = (ArrayList)session.createSQLQuery("select * from table(BFUN_DIAGNOSIS_REPORT('"+S1+"','"+S2+"','"+diagType+"'))").list();
				//list = (ArrayList)session.createSQLQuery("select * from table(BFUN_DIAGNOSIS_REPORT('"+S1+"','"+S2+"','"+diagType+"','"+locId+"','"+locId1+"')); ").list();
				if(isAdmin!=0&&isAdmin!=null){//super admin
					  if(locationSize==(Integer.parseInt(masterLocationListSize))){//locations equal
					  if(employeeId!=null && !employeeId.equals("") && empCode!=null && !empCode.equals("")){
						  //Ashok
						  list = (ArrayList<EpisodeDetailsTbl>) session.createQuery("select e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeId,'A','a','a','a','a','a',e.generatedTime from EpisodeDetailsTbl e where e.generatedDate between '"+S1+"' and '"+S2+"' and e.patientDetailsTbl.patientId='"+employeeId+"' and e.empDetailsTbl.employeeId='"+empCode+"'  ").list();
					  }else if(employeeId!=null && !employeeId.equals("")){
							  list = (ArrayList<EpisodeDetailsTbl>) session.createQuery("select e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeId,'A','a','a','a','a','a',e.generatedTime from EpisodeDetailsTbl e where e.generatedDate between '"+S1+"' and '"+S2+"' and e.patientDetailsTbl.patientId='"+employeeId+"'  ").list();
						  }else if(empCode!=null && !empCode.equals("")){
							  list = (ArrayList<EpisodeDetailsTbl>) session.createQuery("select e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeId,'A','a','a','a','a','a',e.generatedTime from EpisodeDetailsTbl e where e.generatedDate between '"+S1+"' and '"+S2+"' and e.empDetailsTbl.employeeId='"+empCode+"'  ").list();
						  }else{
							  list = (ArrayList<EpisodeDetailsTbl>) session.createQuery("select e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeId,'A','a','a','a','a','a',e.generatedTime from EpisodeDetailsTbl e where e.generatedDate between '"+S1+"' and '"+S2+"'  ").list();
						  }}else if(locationSize!=(Integer.parseInt(masterLocationListSize))){//locations equal
							  if(employeeId!=null && !employeeId.equals("") && empCode!=null && !empCode.equals("")){
								  list = (ArrayList<EpisodeDetailsTbl>) session.createQuery("select e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeId,'A','a','a','a','a','a',e.generatedTime from EpisodeDetailsTbl e where e.generatedDate between '"+S1+"' and '"+S2+"' and e.patientDetailsTbl.patientId='"+employeeId+"' and e.empDetailsTbl.employeeId='"+empCode+"' and e.userProfilesTbl.masterLocationTbl.locationId='"+locId+"'  ").list();
							  }else if(employeeId!=null && !employeeId.equals("")){
									  list = (ArrayList<EpisodeDetailsTbl>) session.createQuery("select e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeId,'A','a','a','a','a','a',e.generatedTime from EpisodeDetailsTbl e where e.generatedDate between '"+S1+"' and '"+S2+"' and e.patientDetailsTbl.patientId='"+employeeId+"' and e.userProfilesTbl.masterLocationTbl.locationId='"+locId+"' ").list();
								  }else if(empCode!=null && !empCode.equals("")){
									  list = (ArrayList<EpisodeDetailsTbl>) session.createQuery("select e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeId,'A','a','a','a','a','a',e.generatedTime from EpisodeDetailsTbl e where e.generatedDate between '"+S1+"' and '"+S2+"' and e.empDetailsTbl.employeeId='"+empCode+"' and e.userProfilesTbl.masterLocationTbl.locationId='"+locId+"' ").list();
								  }else{
									  list = (ArrayList<EpisodeDetailsTbl>) session.createQuery("select e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeId,'A','a','a','a','a','a',e.generatedTime from EpisodeDetailsTbl e where e.generatedDate between '"+S1+"' and '"+S2+"' and e.userProfilesTbl.masterLocationTbl.locationId='"+locId+"'  ").list();
								  }}
					}else{//locations equal
						  if(employeeId!=null && !employeeId.equals("") && empCode!=null && !empCode.equals("")){
							  list = (ArrayList<EpisodeDetailsTbl>) session.createQuery("select e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeId,'A','a','a','a','a','a',e.generatedTime from EpisodeDetailsTbl e where e.generatedDate between '"+S1+"' and '"+S2+"' and e.patientDetailsTbl.patientId='"+employeeId+"' and e.empDetailsTbl.employeeId='"+empCode+"' and e.userProfilesTbl.masterLocationTbl.locationId='"+userLocId+"'  ").list();
						  }else if(employeeId!=null && !employeeId.equals("")){
								  list = (ArrayList<EpisodeDetailsTbl>) session.createQuery("select e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeId,'A','a','a','a','a','a',e.generatedTime from EpisodeDetailsTbl e where e.generatedDate between '"+S1+"' and '"+S2+"' and e.patientDetailsTbl.patientId='"+employeeId+"' and e.userProfilesTbl.masterLocationTbl.locationId='"+userLocId+"' ").list();
							  }else if(empCode!=null && !empCode.equals("")){
								  list = (ArrayList<EpisodeDetailsTbl>) session.createQuery("select e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeId,'A','a','a','a','a','a',e.generatedTime from EpisodeDetailsTbl e where e.generatedDate between '"+S1+"' and '"+S2+"' and e.empDetailsTbl.employeeId='"+empCode+"' and e.userProfilesTbl.masterLocationTbl.locationId='"+userLocId+"' ").list();
							  }else{
								  list = (ArrayList<EpisodeDetailsTbl>) session.createQuery("select e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.masterTitleTbl.titleDesc,' ',e.patientDetailsTbl.firstName,' ',e.patientDetailsTbl.middleName,' ',e.patientDetailsTbl.lastName),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,e.episodeId,'A','a','a','a','a','a',e.generatedTime from EpisodeDetailsTbl e where e.generatedDate between '"+S1+"' and '"+S2+"' and e.userProfilesTbl.masterLocationTbl.locationId='"+userLocId+"'  ").list();
							  }}
				session.getTransaction().commit();
			}
			
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}

	
}
