package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Hashtable;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AuditLogTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.FrontOfficeTrendAnalysisVO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;



@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class FrontOfficeReportsDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(FrontOfficeReportsDAO.class);
	Utility util						=	Utility.getInstance();
	public ArrayList searchPatientCatogeryReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{
						
			session.beginTransaction();
			boolean firstClause 		= 	true;
			StringBuffer queryBuf  		= 	new StringBuffer("select  "+util.getDateFunction()+"(p.generatedDate),p.patientId,p.firstName,p.lastName,p.mobile,p.masterGenderTbl.genderDesc, p.dob, "
											+ "p.email, masterPatientcategoryTbl.patientCategoryDesc,p.patientCategoryDesc from PatientDetailsTbl p ");		
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
				firstClause 		= 	false;
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  p.masterPatientcategoryTbl.patientCategoryId not in ('1007','1012')");
				firstClause			= 	false;
			}
			
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	// Rk  27-03-2015
	public ArrayList searchPatientSourceReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(FUN_PATIENT_SOURCE_REP('"+S1+"','"+S2+"'))");
				
			list	=	(ArrayList)query.list();
			session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchPatientDataBaseReport(Date fromDate,Date toDate){
		
		ArrayList<Object[]> list					=	new ArrayList<Object[]>();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{
			session.beginTransaction();
						
			StringBuffer queryBuf  		= 	new StringBuffer("select p.patientId, "
					+ "concat(p.firstName ,concat(' ',p.lastName)),"
					+ "p.generatedDate,"
					+ "p.mobile,"
					+ "p.email,"
					+ "p.occupationDesc,"
					+ "(select pd.masterLanguageTbl.languageDesc from PatientDetailsTbl pd where pd.patientId=p.patientId),"
					+ "p.corrCity,"
					+ "(select pdt.masterNationalityTbl.nationalityDesc from PatientDetailsTbl pdt where pdt.patientId=p.patientId),"
					+ "p.dob,"
					+ "p.masterGenderTbl.genderDesc from PatientDetailsTbl p where p.patientId not like 'XT%'");
			
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append("order by p.generatedTime desc ");	
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList<Object[]>) qry.list();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	public ArrayList searchUnassignedPatientsReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId,"
					+ "concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),"
					+ "e.episodeId,"
					+ "e.generatedDate,"
					+ "e.unAssRemarks,"
					+ "concat(e.empDetailsTbl.firstName,concat(' ',e.empDetailsTbl.lastName)),"
					+ "e.masterDepartmentTbl.departmentDesc from EpisodeDetailsTbl e where e.episodeType in ('opd') and e.unassignedPractitioner = 1 ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchExternalReferralsReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer(" select e.patientDetailsTbl.patientId,"
					+ "concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),"
					+ "e.episodeId,"
					+ "e.generatedDate,"
					+ "e.patientDetailsTbl.masterPatientSourceTbl.patientSourceDesc,"
					+ "concat(e.empDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(e.empDetailsTbl.firstName,concat(' ',e.empDetailsTbl.lastName)))),"
					+ "e.masterDepartmentTbl.departmentDesc "
					+ "from EpisodeDetailsTbl e where e.episodeType in ('opd') and e.patientDetailsTbl.masterPatientSourceTbl.patientSourceDesc is not null ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchTatRegistrationDeskReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select "+util.getDateFunction()+"(p.generatedDate),p.patientId," +
					"p.firstName,p.lastName,p.startTime,p.generatedTime,p.generatedBy from PatientDetailsTbl p where p.patientId not like 'XT%'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchPatientHistoryReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId," +
					"e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName," +
					"e.patientDetailsTbl.dob,e.patientDetailsTbl.masterGenderTbl.genderDesc," +
					"e.patientDetailsTbl.mobile,e.episodeId,"+util.getDateFunction()+"(e.generatedDate) " +
					"from EpisodeDetailsTbl e where e.episodeId not like 'RTED'");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by e.patientDetailsTbl.patientId asc");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchEveningClinicsReport(Date fromDate,Date toDate){
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.generatedTime,e.patientDetailsTbl.patientId," +
					"e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName," +
					"e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob," +
					"e.masterDepartmentTbl.departmentDesc," +
					"e.empDetailsTbl.firstName,e.empDetailsTbl.lastName, " +
					"e.empDetailsTbl.masterTitleTbl.titleDesc from EpisodeDetailsTbl e where e.episodeType in ('opd') and " +
					"TO_CHAR(e.generatedTime,'%H')  between 18 and 23 ");
//		"to_char(e.generatedTime,'HH24') between 18 and 23 ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				//queryBuf.append(" and ("+util.getDateFunction()+"(e.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" group by e.generatedTime,e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName," +
					"e.patientDetailsTbl.lastName,e.patientDetailsTbl.masterGenderTbl.genderDesc," +
					"e.patientDetailsTbl.dob,e.masterDepartmentTbl.departmentDesc," +
					"e.empDetailsTbl.firstName,e.empDetailsTbl.lastName,e.empDetailsTbl.masterTitleTbl.titleDesc order by e.masterDepartmentTbl.departmentDesc asc ");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchTrendAnalysisReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		ArrayList list1					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Hashtable<String, FrontOfficeTrendAnalysisVO>	ht	=	new Hashtable<String, FrontOfficeTrendAnalysisVO>();
			
		 	
			Date toDate1	=	(Date)toDate.clone();
			int mon1=0;
			int mon2=0;
			int mon3=0;
			int mon4=0;
			int mon5=0;
			int year=0;
			if(toDate!=null && !toDate.equals("")){
				mon1	=	toDate.getMonth();
				year	=	1900+toDate.getYear();
				mon1--;
				if(mon1<0){
					mon1=11;
					year--;
					toDate.setYear(year);
				}
				toDate.setMonth(mon1);
				mon2	=	toDate.getMonth();
				mon1--;
				toDate.setMonth(mon1);
				mon3	=	toDate.getMonth();
				mon1--;
				toDate.setMonth(mon1);
				mon4	=	toDate.getMonth();
				mon1--;
				mon5=mon1;
			}
			String monConsolidate = "";
			if(mon1>-1 && mon1<12){
				monConsolidate=mon1+"";
			}
			if(mon2>-1 && mon2<12){
				if(monConsolidate==""){
					monConsolidate=mon2+"";
				}else{
					monConsolidate=monConsolidate+","+mon2;
				}
			}
			if(mon3>-1 && mon3<12){
				if(monConsolidate==""){
					monConsolidate=mon3+"";
				}else{
					monConsolidate=monConsolidate+","+mon3;
				}
			}
			StringBuffer queryBuf  		= 	new StringBuffer("select d.department_desc," +
					"e.first_name,e.last_name," +
					"ep.consulting_doctor_id,count(ep.episode_id)," +
					"SUBSTR(DATE(ep.generated_date),6,2) as genCol " +
					" from episode_details_tbl ep,master_department_tbl d,emp_details_tbl e where ep.consulting_dept_id=d.dept_id and ep.consulting_doctor_id=e.employee_id and  SUBSTR(DATE(ep.generated_date),6,2) in ("+mon2+","+mon3+","+mon4+","+mon5+") ");
			
			if(fromDate != null && !fromDate.equals("") && toDate1 != null && !toDate1.equals("")) {
				queryBuf.append(" and ("+util.getDateFunction()+"(ep.generated_date) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate1)+"') ");
			}
			
			queryBuf.append(" group by d.department_desc," +
					"e.first_name,e.last_name," +
					"ep.consulting_doctor_id,genCol");
			Query qry = session.createSQLQuery(queryBuf.toString());
			list = (ArrayList<Object[]>) qry.list();
			for(int i=0;i<list.size();i++){
				Object[] obj	=	(Object[])list.get(i);
				if(obj!=null){
					if(ht.containsKey(obj[3].toString())){
						FrontOfficeTrendAnalysisVO	vo	 =	(FrontOfficeTrendAnalysisVO)ht.get(obj[3].toString());
						if(obj.length>0 && obj[0]!=null){
							vo.setDeptName(obj[0].toString());
						}
						String practitioner	=	"";
						if(obj.length>1 && obj[1]!=null && !obj[1].toString().equals("")){
							practitioner	=	obj[1].toString();
						}
						if(obj.length>2 && obj[2]!=null && !obj[2].toString().equals("")){
							practitioner	=	practitioner + " " + obj[2].toString();
						}
						vo.setPractitioner(practitioner);
						if(obj.length>5 && obj[5]!=null){
							if(obj[5].equals(mon5) && obj[4]!=null && obj.length>4){ 
								vo.setMonthly1Visit(Integer.parseInt(obj[4].toString()));
						   	}
						}								
						if(obj.length>5 && obj[5]!=null){
							if(obj[5].equals(mon4) && obj[4]!=null && obj.length>4){ 
								vo.setMonthly2Visit(Integer.parseInt(obj[4].toString()));
						   	}
						}
						if(obj.length>5 && obj[5]!=null){
							if(obj[5].equals(mon3) && obj[4]!=null && obj.length>4){ 
								vo.setMonthly3Visit(Integer.parseInt(obj[4].toString()));
						   	}
						}
						if(obj.length>5 && obj[5]!=null){
							if(obj[5].equals(mon2) && obj[4]!=null && obj.length>4){ 
								vo.setMonthly4Visit(Integer.parseInt(obj[4].toString()));
						   	}
						}
						ht.remove(obj[3]);
						ht.put(obj[3].toString(), vo);
					}else{
						FrontOfficeTrendAnalysisVO vo	 =	new FrontOfficeTrendAnalysisVO();
						if(obj.length>0 && obj[0]!=null){
							vo.setDeptName(obj[0].toString());
						}
						String practitioner	=	"";
						if(obj.length>1 && obj[1]!=null && !obj[1].toString().equals("")){
							practitioner	=	obj[1].toString();
						}
						if(obj.length>2 && obj[2]!=null && !obj[2].toString().equals("")){
							practitioner	=	practitioner + " " + obj[2].toString();
						}
						vo.setPractitioner(practitioner);

						if(obj.length>5 && obj[5]!=null){
							if(obj[5].equals(mon5) && obj[4]!=null && obj.length>4){ 
								vo.setMonthly1Visit(Integer.parseInt(obj[4].toString()));
						   	}
						}									
						if(obj.length>5 && obj[5]!=null){
							if(obj[5].equals(mon4) && obj[4]!=null && obj.length>4){ 
								vo.setMonthly2Visit(Integer.parseInt(obj[4].toString()));
						   	}
					 	}
						if(obj.length>5 && obj[5]!=null){
							if(obj[5].equals(mon3) && obj[4]!=null && obj.length>4){ 
								vo.setMonthly3Visit(Integer.parseInt(obj[4].toString()));
						   	}
					 	}
						if(obj.length>5 && obj[5]!=null){
							if(obj[5].equals(mon2) && obj[4]!=null && obj.length>4){ 
								vo.setMonthly4Visit(Integer.parseInt(obj[4].toString()));
						   	}
					 	}
						ht.put(obj[3].toString(), vo);
					}
				}
			}	
			list1.add(ht);
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list1;
	}
	
	public ArrayList searchCurrentInPatientCheckList(Date fromDate,Date toDate){
		
		ArrayList<Object[]> list					=	new ArrayList<Object[]>();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select b.patientDetailsTbl.patientId,"
					+ "concat(b.patientDetailsTbl.firstName,concat(' ',b.patientDetailsTbl.lastName)),"
					+ "b.episodeDetailsTbl.episodeId,"
					+ "b.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,"
					+ "b.patientDetailsTbl.masterGenderTbl.genderDesc,"
					+ "(select bb.patientDetailsTbl.masterNationalityTbl.nationalityDesc from BookBedTbl bb where bb.bookingId=b.bookingId),"
					+ "b.episodeDetailsTbl.generatedTime,"
					+ "b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationCode,"
					+ "b.episodeDetailsTbl.masterDepartmentTblForPrimaryDoctor.departmentDesc,"
					+ "concat(b.episodeDetailsTbl.primaryEmpDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(b.episodeDetailsTbl.primaryEmpDetailsTbl.firstName,concat(' ',b.episodeDetailsTbl.primaryEmpDetailsTbl.lastName)))),"
					+ "(select bbt.episodeDetailsTbl.masterDepartmentTblAdmitingDoctor.departmentDesc from BookBedTbl bbt where bbt.bookingId=b.bookingId),"
					+ "(select concat(bbbt.episodeDetailsTbl.empDetailsTblAdmitingDoctor.masterTitleTbl.titleDesc,concat(' ',concat(bbbt.episodeDetailsTbl.empDetailsTblAdmitingDoctor.firstName,concat(' ',bbbt.episodeDetailsTbl.empDetailsTblAdmitingDoctor.lastName)))) from BookBedTbl bbbt where bbbt.bookingId=b.bookingId),"
					+ "b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,"
					+ "b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,"
					+ "b.masterBedTbl.bedName, "	
					+ "b.masterBedTbl.currentStatus,b.episodeDetailsTbl.buddyName "	
					+ "from BookBedTbl b where b.episodeDetailsTbl.status='open' and b.episodeDetailsTbl.episodeType in ('ipd','dac')");
		
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and b.generatedDate >= '"+sdf.format(fromDate)+"' and b.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by b.bookingId desc ");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
	
		return list;
	}
	public ArrayList searchProcedureEncounterList(Date fromDate, Date toDate){
		
		
		
		ArrayList<Object[]> list					=	new ArrayList<Object[]>();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			StringBuffer queryBuf  		= 	new StringBuffer("select b.patientDetailsTbl.patientId,"
					
					
					
					+ "concat(b.patientDetailsTbl.firstName,concat(b.patientDetailsTbl.lastName)),"
					+ "b.episodeDetailsTbl.episodeId,"
					+ "b.patientDetailsTbl.masterGenderTbl.genderDesc,"
					+ "b.patientDetailsTbl.dob,"
					+"concat(b.empDetailsTblForProcHealthCheck.masterTitleTbl.titleDesc,concat(' ',concat(b.empDetailsTblForProcHealthCheck.firstName,concat(' ',b.empDetailsTblForProcHealthCheck.lastName)))),"
					+ "b.msMatServiceHeaderSpTbl.materialDesc from EpisodeServiceRenderedTbl b where b.episodeDetailsTbl.episodeType in ('proc') ");   
			Calendar cal 	= 	Calendar.getInstance();
			cal.setTime(toDate);
			cal.add(Calendar.DAY_OF_YEAR, 1);
			Date toDate1	=	cal.getTime();
			
			if(fromDate != null && toDate!=null) {										
				queryBuf.append(" and b.generatedDate >= "+"'"+sdf.format(fromDate)+"' and b.generatedDate < "+"'"+sdf.format(toDate1)+"'");
			}
			queryBuf.append(" order by b.patientDetailsTbl.patientId asc");
			
			session.beginTransaction();
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();			
		}finally{
			if(session.isOpen()){session.close();}
		}
		
		return list;
	}
	//  RK   27-03-2015 
	public ArrayList searchPatientCountByAGE(Date fromDate, Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();	
			
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
			
				Query query = session.createSQLQuery("select * from table(patient_age_report('"+S1+"','"+S2+"'))");
			Calendar cal 	= 	Calendar.getInstance();
			cal.setTime(toDate);
			cal.add(Calendar.DAY_OF_YEAR, 1);
			
			list = (ArrayList) query.list();
			
			for(int i =0; i<list.size(); i++){				
				if(list.get(i)!=null){
					Object[] obj	=	(Object[])list.get(i);
					if(obj[0]!=null){
					}
				}				
			}
			session.getTransaction().commit();
		}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();			
		}finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchTestfrequencyreport(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table (Test_frequency_report('"+S1+"','"+S2+"'))");
				
			finalList	=	(ArrayList)query.list();
			
			session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return finalList;
		}
	
	public ArrayList searchTestWiseRegistrationReport(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(Test_Wise_Registration_Report ('"+S1+"','"+S2+"'))");

			finalList	=	(ArrayList)query.list();
			
			
			session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return finalList;
		}
	
	public ArrayList searchDoctorConsultationReport(Date fromDate, Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();	
			
			if(fromDate!=null && toDate!=null){
				StringBuffer queryBuf  		= 	new StringBuffer(" select e.patientDetailsTbl.patientId,e.episodeDetailsTbl.episodeId,e.empDetailsTblOnBehalfOrderBy.firstName,e.empDetailsTblOnBehalfOrderBy.lastName,e.servicePrice,(80*e.servicePrice/100),(20*e.servicePrice/100),e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.episodeDetailsTbl.generatedBy from EpisodeServiceRenderedTbl e where e.msMatServiceHeaderSpTbl.materialServiceSpId = 'DROP000021'");
				
				Calendar cal 	= 	Calendar.getInstance();
				cal.setTime(toDate);
				cal.add(Calendar.DAY_OF_YEAR, 1);
				Date toDate1	=	cal.getTime();
				
				if(fromDate != null && toDate!=null) {										
					queryBuf.append(" and e.generatedDate >= "+"'"+sdf.format(fromDate)+"' and e.generatedDate < "+"'"+sdf.format(toDate1)+"'");
				}
				queryBuf.append(" order by e.patientDetailsTbl.patientId asc");
				
				session.beginTransaction();
				Query qry = session.createQuery(queryBuf.toString());
				list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();			
		}finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchCrossRefferalReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select d.generatedDate,d.patientDetailsTbl.patientId," +
					"d.patientDetailsTbl.firstName,d.patientDetailsTbl.lastName," +
					"d.empDetailsTblByFromDoctor.firstName,d.empDetailsTblByFromDoctor.lastName," +
					"d.masterDepartmentTblByFrmSpeciality.departmentDesc," +
					"d.empDetailsTblByToDoctor.firstName,d.empDetailsTblByToDoctor.lastName," +
					"d.masterDepartmentTblByToSpeciality.departmentDesc from DocCrossReferralTbl d " +
					"where d.episodeDetailsTbl.episodeType in ('opd','hlck','proc') ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and d.generatedDate >= '"+sdf.format(fromDate)+"' and d.generatedDate < '"+sdf.format(tDate)+"'");
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	// Modified by pallavi 
	
	// RK // Procedure calling 25-03-2015
	
	public ArrayList searchAppointmentSchedulingMasterReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			
			String S1	= 	"";
			String S2	=	"";
			
			if(fromDate!=null && toDate!=null){
				S1	=	sdf.format(fromDate);
				S2	=	sdf.format(toDate);
				
				Query query = session.createSQLQuery("select * from table(fun_apont_shedul('"+S1+"','"+S2+"'))");
				
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				list	=	(ArrayList)query.list();
			
			session.getTransaction().commit();
		}
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchAdmissionsIPDEncounterReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			
			StringBuffer queryBuf = new StringBuffer("select b.patientDetailsTbl.patientId," +
					"b.episodeDetailsTbl.episodeId,"+
					"concat(b.patientDetailsTbl.firstName,concat(' ',b.patientDetailsTbl.middleName,concat(' ',b.patientDetailsTbl.lastName)))," +
					"b.patientDetailsTbl.masterGenderTbl.genderDesc," +
					"b.patientDetailsTbl.masterCountryTbl.countryDesc,b.episodeDetailsTbl.generatedDate," +
					"b.episodeDetailsTbl.generatedTime,(select divisionDesc from MasterDivisionTbl where episodeDesc=b.episodeDetailsTbl.episodeType)," +
					"concat(b.episodeDetailsTbl.empDetailsTbl.masterTitleTbl.titleDesc,concat(' ',b.episodeDetailsTbl.empDetailsTbl.firstName,concat(' ',b.episodeDetailsTbl.empDetailsTbl.middleName,concat(' ',b.episodeDetailsTbl.empDetailsTbl.lastName))))," +
					"b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc," +
					"(select ee.masterReferralSourceTbl.referralSourceDesc from EpisodeDetailsTbl ee where ee.episodeId=b.episodeDetailsTbl.episodeId)," +
					"(select ep.msCustomerSpTbl.name1 from EpisodePayerPlanTbl ep where ep.patientDetailsTbl.patientId=b.patientDetailsTbl.patientId and ep.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and ep.activePayer=1)," +
					 "b.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc, " +
					"b.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,"+
					 "b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,"+
				     "b.masterBedTbl.bedName,b.generatedBy"	+
				     " from BookBedTbl b where b.episodeDetailsTbl.episodeType in ('ipd','dac') and b.cancelFlag=0 ");
			
			
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and b.episodeDetailsTbl.generatedDate >= '"+sdf.format(fromDate)+"' and b.episodeDetailsTbl.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by b.episodeDetailsTbl.generatedTime asc");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	// Rk 27-03-2015
	
	public ArrayList searchOPDVisitReport(Date fromDate,Date toDate){
		
		ArrayList<Object[]> list = new ArrayList<Object[]>();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();
		try{
			session.beginTransaction();
			
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				
				Query query = session.createSQLQuery("select * from table(FUN_OPD_VST_DTLS('"+S1+"','"+S2+"'))");

			list	=	(ArrayList)query.list();
		}}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	// Modified searchDailyMonthlyVisitByPractitioner by pallavi
	

	// Rk 27-03-2015
	
	public ArrayList searchDailyMonthlyVisitByPractitioner(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(fun_opd_vst_PRACT('"+S1+"','"+S2+"'))");
			list	=	(ArrayList)query.list();
			session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	// Rk 27-03-2015
	public ArrayList searchDailyMonthlyVisitByClinics(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				String S1="";
			String S2="";
			
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(fun_opd_vst_clinc('"+S1+"','"+S2+"'))");

			list	=	(ArrayList)query.list();
			session.getTransaction().commit();
			}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	// End of Method
	public ArrayList searchTATAnalysisReportOPD(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{  
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select t.patientDetailsTbl.patientId,"
					+ "concat(t.patientDetailsTbl.firstName,concat(' ',t.patientDetailsTbl.lastName)),"
					+ "t.episodeDetailsTbl.episodeId,"
					+ "t.episodeDetailsTbl.generatedTime,"
					+ "(select concat(ta.empDetailsTbl.masterTitleTbl.titleDesc,concat(' ',ta.empDetailsTbl.firstName,concat(' ',ta.empDetailsTbl.lastName))) from TurnAroundConsTbl ta where ta.tatId=t.tatId),"
					+ "(select tac.episodeDetailsTbl.masterDepartmentTbl.departmentDesc from TurnAroundConsTbl tac where tac.tatId=t.tatId),"
					+ "t.episodeDetailsTbl.generatedTime,"
					+ "t.preConsTat,"  
					+ "t.consTat,"
					+ "t.checkOutTat from TurnAroundConsTbl t where t.status != 'Pending' and t.episodeDetailsTbl.episodeType in ('opd','hlck') ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and t.generatedDate >='"+sdf.format(fromDate)+"' and t.generatedDate < '"+sdf.format(tDate)+"'");
			}
			queryBuf.append(" order by t.empDetailsTbl.firstName asc,t.arrivedTat");
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	// Rk 27-03-2015
	
	public ArrayList searchNationalityWiseOPDVisits(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(FUN_OPD_VST_NATION('"+S1+"','"+S2+"'))");
				
			list	=	(ArrayList)query.list();
			session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchVisitByPractitionerHealthCheckPackage(Date fromDate,Date toDate){
	
	ArrayList<EpisodeServiceRenderedTbl> list					=	new ArrayList<EpisodeServiceRenderedTbl>();
	ArrayList list1					=	new ArrayList();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	Date   tDate = null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try{
					
		session.beginTransaction();
		
		StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeType in ('hlck') ");
		
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" and e.episodeDetailsTbl.generatedDate >= '"+sdf.format(fromDate)+"' and e.episodeDetailsTbl.generatedDate < '"+sdf.format(tDate)+"'");
		}
		queryBuf.append(" order by e.episodeDetailsTbl.empDetailsTbl.firstName,e.matServiceHeaderSpTblForBOM.materialDesc");
		Query qry = session.createQuery(queryBuf.toString());
		list = (ArrayList<EpisodeServiceRenderedTbl>) qry.list();
		
		String empID		=	"";
		String dept			=	"";
		int newCount		=	0;
		int followUpCount 	=	0;
		String practitioner	=	"";
		String pack			=	"";
		String docTitle		=	"";
		for(EpisodeServiceRenderedTbl ep:list) {
			if(ep.getEmpDetailsTblForProcHealthCheck()!=null && ep.getEmpDetailsTblForProcHealthCheck().getMasterTitleTbl()!=null){
				docTitle	=	ep.getEmpDetailsTblForProcHealthCheck().getMasterTitleTbl().getTitleDesc();
			}
			if(ep.getEmpDetailsTblForProcHealthCheck()!=null && ep.getEmpDetailsTblForProcHealthCheck().getFirstName()!=null ){
				practitioner	=	ep.getEmpDetailsTblForProcHealthCheck().getFirstName();
			}
			if(ep.getEmpDetailsTblForProcHealthCheck()!=null && ep.getEmpDetailsTblForProcHealthCheck().getLastName()!=null ){
				practitioner	=	practitioner + " " + ep.getEmpDetailsTblForProcHealthCheck().getLastName();
			}
			if(empID.equals("") || empID.equalsIgnoreCase(ep.getServiceRenderedId().toString())){
				if(empID.equals("")){
					if(ep.getMasterDepartmentTbl()!=null && ep.getMasterDepartmentTbl().getDepartmentDesc()!=null && !ep.getMasterDepartmentTbl().getDepartmentDesc().equals("")){
						dept			=	ep.getMasterDepartmentTbl().getDepartmentDesc().toString();
					}
					if(ep.getEmpDetailsTblForProcHealthCheck()!=null && ep.getEmpDetailsTblForProcHealthCheck().getFirstName()!=null ){
						practitioner	=	ep.getEmpDetailsTblForProcHealthCheck().getFirstName();
					}
					if(ep.getEmpDetailsTblForProcHealthCheck()!=null && ep.getEmpDetailsTblForProcHealthCheck().getLastName()!=null ){
						practitioner	=	practitioner + " " + ep.getEmpDetailsTblForProcHealthCheck().getLastName();
					}
					if(ep.getMatServiceHeaderSpTblForBOM()!=null && ep.getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null && !ep.getMatServiceHeaderSpTblForBOM().getMaterialDesc().equals("")){
						pack			=	ep.getMatServiceHeaderSpTblForBOM().getMaterialDesc();
					}
				}
				if(ep.getEpisodeDetailsTbl()!=null && ep.getEpisodeDetailsTbl().getMasterVisitTypeTbl()!=null && ep.getEpisodeDetailsTbl().getMasterVisitTypeTbl().getVisitTypeDesc()!=null && ep.getEpisodeDetailsTbl().getMasterVisitTypeTbl().getVisitTypeDesc().equals("Follow Up")){
					followUpCount++;
				}else if(ep.getEpisodeDetailsTbl()!=null && ep.getEpisodeDetailsTbl().getMasterVisitTypeTbl()!=null && ep.getEpisodeDetailsTbl().getMasterVisitTypeTbl().getVisitTypeDesc()!=null && ep.getEpisodeDetailsTbl().getMasterVisitTypeTbl().getVisitTypeDesc().equals("First Visit")) {
					newCount++;
				}
				empID	=	ep.getServiceRenderedId().toString();
			}else {
				Object[] obj = {docTitle+" "+practitioner,dept,pack,newCount,followUpCount};
				list1.add(obj);
				empID			=	"";
				if(empID.equals("")){
					if(ep.getMasterDepartmentTbl()!=null && ep.getMasterDepartmentTbl().getDepartmentDesc()!=null && !ep.getMasterDepartmentTbl().getDepartmentDesc().equals("")){
						dept			=	ep.getMasterDepartmentTbl().getDepartmentDesc().toString();
					}
					if(ep.getEmpDetailsTblForProcHealthCheck()!=null && ep.getEmpDetailsTblForProcHealthCheck().getFirstName()!=null && !ep.getEmpDetailsTblForProcHealthCheck().getFirstName().equals("")){
						practitioner	=	ep.getEmpDetailsTblForProcHealthCheck().getFirstName();
					}
					if(ep.getEmpDetailsTblForProcHealthCheck()!=null && ep.getEmpDetailsTblForProcHealthCheck().getLastName()!=null && !ep.getEmpDetailsTblForProcHealthCheck().getLastName().equals("")){
						practitioner	=	practitioner + " " + ep.getEmpDetailsTblForProcHealthCheck().getLastName();
					}
					if(ep.getMatServiceHeaderSpTblForBOM()!=null && ep.getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null && !ep.getMatServiceHeaderSpTblForBOM().getMaterialDesc().equals("")){
						pack			=	ep.getMatServiceHeaderSpTblForBOM().getMaterialDesc();
					}
				}
				if(ep.getEpisodeDetailsTbl()!=null && ep.getEpisodeDetailsTbl().getMasterVisitTypeTbl()!=null && ep.getEpisodeDetailsTbl().getMasterVisitTypeTbl().getVisitTypeDesc()!=null && ep.getEpisodeDetailsTbl().getMasterVisitTypeTbl().getVisitTypeDesc().equals("Follow Up")){
					followUpCount++;
				}else if(ep.getEpisodeDetailsTbl()!=null && ep.getEpisodeDetailsTbl().getMasterVisitTypeTbl()!=null && ep.getEpisodeDetailsTbl().getMasterVisitTypeTbl().getVisitTypeDesc()!=null && ep.getEpisodeDetailsTbl().getMasterVisitTypeTbl().getVisitTypeDesc().equals("First Visit")) {
					newCount++;
				}
				empID	=	ep.getServiceRenderedId().toString();
			}
		}//End for loop
		Object[] obj = {docTitle+" "+practitioner,dept,pack,newCount,followUpCount};
		list1.add(obj);
		
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	finally {
     if(session.isOpen()){session.close();}
	}
	return list1;
}
	public ArrayList searchAdviceforAdmissionIPReports(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer(" from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeType in ('hlck') ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.episodeDetailsTbl.generatedDate >= '"+sdf.format(fromDate)+"' and e.episodeDetailsTbl.generatedDate < '"+sdf.format(tDate)+"'");
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	// Rk 27-03-2015
	
	public ArrayList searchOPDTrackSheetByDoctor(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(fun_opd_trcksht('"+S1+"','"+S2+"'))");

			
			Calendar cal 	= 	Calendar.getInstance();
			cal.setTime(toDate);
			cal.add(Calendar.DAY_OF_YEAR, 1);
			finalList	=	(ArrayList)query.list();
			
			session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return finalList;
		}
public ArrayList searchHealthChecksReport(Date fromDate,Date toDate){
	
	ArrayList list					=	new ArrayList();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	Session session					=	null;
	Date   tDate = null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	try{
		session  			=	HibernateUtil.getSessionFactory().openSession();			
		session.beginTransaction();
		
		StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId,"
				+ "concat(e.patientDetailsTbl.firstName,concat(e.patientDetailsTbl.lastName)),"
				+ "e.episodeDetailsTbl.generatedTime,"
				+ "e.matServiceHeaderSpTblForBOM.materialDesc,"
				+ "( select concat(masterTitleTbl.titleDesc,concat(firstName,concat(lastName))) from EmpDetailsTbl where employeeId=e.episodeDetailsTbl.empDetailsTbl.employeeId),"
				+ "e.patientDetailsTbl.mobile,"
				+ "e.patientDetailsTbl.dob,"
				+ "e.patientDetailsTbl.masterGenderTbl.genderDesc,"
				+ "e.patientDetailsTbl.occupationDesc,"
				+ "e.patientDetailsTbl.patientSourceName,"
				+ "e.patientDetailsTbl.patientSourceEmail,"
				+ "e.patientDetailsTbl.patientSourceAddress,"
				+ "e.patientDetailsTbl.patientSourceSontactno,"
				+ "e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,"
				+ "(select ee.patientDetailsTbl.masterNationalityTbl.nationalityDesc from EpisodeServiceRenderedTbl ee where ee.serviceRenderedId=e.serviceRenderedId) from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeType in ('hlck') and e.msMatServiceHeaderSpTbl.materialServiceSpId=e.matServiceHeaderSpTblForBOM.materialServiceSpId and e.deleteFlag=1");
		
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" and e.episodeDetailsTbl.generatedDate >= '"+sdf.format(fromDate)+"' and e.episodeDetailsTbl.generatedDate < '"+sdf.format(tDate)+"'");
		}
		queryBuf.append(" order by e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc asc");
		Query qry = session.createQuery(queryBuf.toString());
		list = (ArrayList) qry.list();
		
	} catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	finally {
		if(session.isOpen()){
			session.close();
		}
	}
	return list;
}
	
public ArrayList searchAdvisedReport(Date fromDate,Date toDate){
	
	ArrayList list					=	new ArrayList();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	Session session					=	null;
	Date   tDate = null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	try{
		session  			=	HibernateUtil.getSessionFactory().openSession();			
		session.beginTransaction();
		StringBuffer queryBuf  		= 	new StringBuffer("select e.generatedDate,e.patientDetailsTbl.patientId," +
				"concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))," +
				"e.episodeDetailsTbl.episodeId,e.patientDetailsTbl.dob, e.patientDetailsTbl.masterGenderTbl.genderDesc, " +
				"(select p.turnAroundConsTbl.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc from PatientPhysicianAdviceTbl p where p.patientPhysicianAdviceId=e.patientPhysicianAdviceId)," +
				"(select concat(p.turnAroundConsTbl.empDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(p.turnAroundConsTbl.empDetailsTbl.firstName,concat(' ',p.turnAroundConsTbl.empDetailsTbl.lastName)))) from PatientPhysicianAdviceTbl p where p.patientPhysicianAdviceId=e.patientPhysicianAdviceId )," +
				"e.userProfilesTbl.userName,e.remarks " +
				"from PatientPhysicianAdviceTbl e where e.isAdmissionAdvice=1 and e.episodeDetailsTbl.episodeType not in ('ipd','emg','dac') ") ;
		
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
		}
		Query qry = session.createQuery(queryBuf.toString());
		list = (ArrayList) qry.list();
		
	} catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	finally {
		if(session.isOpen()){
			session.close();
		}
	}
	return list;
}

public ArrayList searchOPtoIPconversionReport(Date fromDate,Date toDate) {
	
	ArrayList finalList	=	 new ArrayList();
	Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
	try{
			
		session.beginTransaction();
		
		SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
		String S1="";
		String S2="";
		if(fromDate!=null && toDate!=null){
			S1		=	sdf.format(fromDate);
			S2		=	sdf.format(toDate);
			
			Query query = session.createSQLQuery("select * from table(op_to_ip_convert_rep('"+S1+"','"+S2+"'))");
			
			finalList	=	(ArrayList)query.list();
		}
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}finally {
		if(session.isOpen()){
			session.close();
		}
	}
	return finalList;
}

/*public ArrayList searchOPtoIPconversionReport(Date fromDate,Date toDate) {
	
	ArrayList finalList					=	new ArrayList();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	Date   tDate = null;
	
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	try{
		session.beginTransaction();

		boolean firstClause 		= 	true;
		StringBuffer queryBuf 		= 	new StringBuffer(" select c.patientId,c.patientFullName,c.masterGenderTbl.genderDesc,c.dob,c.opVisitId,c.ipVisitId,c.generatedTime,c.masterDepartmentTbl.departmentDesc,c.generatedBy from OutPatientToInPatientTransferTbl c   ");
		///StringBuffer queryBuf 		= 	new StringBuffer(" select c.empDetailsTbl.employeeId,c.patientFullNamefrom OutPatientToInPatientTransferTbl c where  ");
		if(isAdmin!=0){//super admin
			  if(locationSize==(Integer.parseInt(masterLocationListSize))){//locations equal
				  queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c.masterLocationTbl.locationId in ('"+locId+"','"+locId1+"') ");
				firstClause 		= 	false;
	    	  }else if(locationSize!=(Integer.parseInt(masterLocationListSize))){//locations not equal
	    		  queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c.masterLocationTbl.locationId = "+locId+" ");
				firstClause 		= 	false;
	    	  }
			}else{
				 queryBuf.append(firstClause ? " where " : " and ");
	    		queryBuf.append("  c.masterLocationTbl.locationId = "+userLocId+" ");
	    		firstClause 		= 	false;
	    	}
		
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {//
			 queryBuf.append(firstClause ? " where " : " and ");
			//queryBuf.append(" and ("+util.getDateFunction()+"(e.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
			queryBuf.append("  (c.generatedDate) >= '"+sdf.format(fromDate)+"' and (c.generatedDate) < '"+sdf.format(tDate)+"'");
			firstClause 		= 	false;
		}
		Query qry = session.createQuery(queryBuf.toString());
		finalList = (ArrayList) qry.list();
	
		//session.getTransaction().commit();
	}catch(Exception e){
		//session.getTransaction().rollback();
		util.printStackTraceMessage(e);
		log.error(e);
	}
	finally {
     if(session.isOpen()){session.close();}
	}
	return finalList;
}*/
	//For Endoscopy
public ArrayList searchTATAnalysisForEndoscopy(Date fromDate,Date toDate){
	
	ArrayList list					=	new ArrayList();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	Date   tDate = null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try{  
		session.beginTransaction();
		StringBuffer queryBuf  		= 	new StringBuffer("select e.episodeServiceRenderedTbl.patientDetailsTbl.patientId,"				
				+ "e.episodeServiceRenderedTbl.orderId,"
				+ "e.episodeServiceRenderedTbl.generatedTime,"
				+"e.arrivedTime,"
				+"e.procedureStart,"
				+"e.procedureTime from EpisodeStatusTbl e where e.episodeServiceRenderedTbl.masterMaterialGroupSpTbl.materialGroupSpId='215'");				
				
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" and e.generatedDate >='"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
		}
		Query qry = session.createQuery(queryBuf.toString());
		list = (ArrayList) qry.list();
		
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	finally {
     if(session.isOpen()){session.close();}
	}
	return list;
}

public ArrayList searchTATAnalysisForENT(Date fromDate,Date toDate){
	
	
	ArrayList list					=	new ArrayList();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	Date   tDate = null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try{  
		session.beginTransaction();
		StringBuffer queryBuf  		= 	new StringBuffer("select e.episodeServiceRenderedTbl.patientDetailsTbl.patientId,"				
				+ "e.episodeServiceRenderedTbl.orderId,"
				+ "e.episodeServiceRenderedTbl.generatedTime,"
				+"e.arrivedTime,"
				+"e.procedureStart,"
				+"e.procedureTime from EpisodeStatusTbl e where e.episodeServiceRenderedTbl.masterMaterialGroupSpTbl.materialGroupSpId='24'");				
				
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" and e.generatedDate >='"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
		}
		Query qry = session.createQuery(queryBuf.toString());
		list = (ArrayList) qry.list();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	finally {
     if(session.isOpen()){session.close();}
	}
	return list;
}

public ArrayList searchTATAnalysisForNUclearMed(Date fromDate,Date toDate){
	
	
	ArrayList list					=	new ArrayList();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	Date   tDate = null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try{  
		session.beginTransaction();
		StringBuffer queryBuf  		= 	new StringBuffer("select nm.nuclearMedPatientResultTbl.nuclearMedPatAckTbl.patientDetailsTbl.patientId,"				
				+ "nm.nuclearMedPatientResultTbl.nuclearMedPatAckTbl.episodeServiceRenderedTbl.orderId,"
				+ "nm.nuclearMedPatientResultTbl.nuclearMedPatAckTbl.episodeServiceRenderedTbl.generatedTime,"
				+"nm.nuclearMedPatientResultTbl.nuclearMedPatAckTbl.generatedTime,"
				+"nm.nuclearMedPatientResultTbl.generatedTime,"
				+"nm.generatedTime from NuclearMedPatResultAuthTbl nm where nm.authorised='1'");				
				
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" and nm.generatedDate >='"+sdf.format(fromDate)+"' and nm.generatedDate < '"+sdf.format(tDate)+"'");
		}
		Query qry = session.createQuery(queryBuf.toString());
		list = (ArrayList) qry.list();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	finally {
     if(session.isOpen()){session.close();}
	}
	return list;
}


public ArrayList searchTATAnalysisForCardiology(Date fromDate,Date toDate){
	
	
	ArrayList list					=	new ArrayList();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	
	Date   tDate = null;
	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
		Calendar cal2					=	Calendar.getInstance();
		cal2.setTime(toDate);
		cal2.add(Calendar.DAY_OF_YEAR, 1);
		tDate=cal2.getTime();
	}
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try{  
		session.beginTransaction();
		StringBuffer queryBuf  		= 	new StringBuffer("select e.episodeServiceRenderedTbl.patientDetailsTbl.patientId,"				
				+ "e.episodeServiceRenderedTbl.orderId,"
				+ "e.episodeServiceRenderedTbl.generatedTime,"
				+"e.arrivedTime,"
				+"e.procedureStart,"
				+"e.procedureTime from EpisodeStatusTbl e where e.episodeServiceRenderedTbl.masterMaterialGroupSpTbl.materialGroupSpId='20'");				
				
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			queryBuf.append(" and e.generatedDate >='"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
		}
		Query qry = session.createQuery(queryBuf.toString());
		list = (ArrayList) qry.list();
		
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	finally {
     if(session.isOpen()){session.close();}
	}
	return list;
}
//Divya.y
	public ArrayList searchCurrentOccupancyReport(){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			Query query = session.createSQLQuery("select * from table(bfun_current_occupation_rpt()) ");
			finalList	=	(ArrayList)query.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return finalList;
		}
	
	
	public ArrayList searchIppatientlistReport(){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
		try{
			session.beginTransaction();
			Query query = session.createSQLQuery("select * from table(bfun_inpatient_report()) ");
			finalList	=	(ArrayList)query.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return finalList;
		}
	
	public ArrayList searchDischargesBetweenAPeriodOfTime(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_discharge_btwn_period_time1('"+S1+"','"+S2+"'))");
			
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchFollowUpsBetweenAPeriodOfTime(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_followup_btwn_period_time('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchAdmissionsBetweenAPeriodOfTime(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_admission_report('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchRegistrationsBetweenAPeriodOfTime(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_patient_registration_report('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	//searchMonthlyRegistrationAgeAndGender
	public ArrayList searchMonthlyRegistrationAgeAndGender(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(BFUN_MONTH_REG_GEN_AGE('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchMonthlyRegistrationArea(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_month_reg_district('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchMonthlyRegistrationDoctorAndDept(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(BFUN_MONTH_REG_DOC_DEPT('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchMonthlyRegistrationCategory(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(BFUN_MONTH_REG_PATCAT('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchMonthlyRegistrationPayer(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(BFUN_MONTH_REG_Cash('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	//MONTHLY ADMISSIONS
	public ArrayList searchMonthlyAdmissionAgeAndGender(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_adm_month_age_gender('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchMonthlyAdmissionArea(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_adm_month_district('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchMonthlyAdmissionDoctorAndDept(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_adm_month_doctor('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchMonthlyAdmissionCategory(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_adm_month_pat_cat('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchMonthlyAdmissionPayer(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_adm_month_cash('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	//MONTHLY FOLLOW UPS
		public ArrayList searchMonthlyFollowUpAgeAndGender(Date fromDate,Date toDate){
			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			try{
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(bfun_month_followup_age_gender('"+S1+"','"+S2+"'))");
					list	=	(ArrayList)query.list();
					session.getTransaction().commit();
			}}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
		     if(session.isOpen()){session.close();}               
			}
			return list;
		}
		public ArrayList searchMonthlyFollowUpArea(Date fromDate,Date toDate){
			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			try{
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(bfun_month_followup_district('"+S1+"','"+S2+"'))");
					list	=	(ArrayList)query.list();
					session.getTransaction().commit();
			}}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
		     if(session.isOpen()){session.close();}               
			}
			return list;
		}
		public ArrayList searchMonthlyFollowUpDoctorAndDept(Date fromDate,Date toDate){
			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			try{
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(bfun_month_followup_doctor('"+S1+"','"+S2+"'))");
					list	=	(ArrayList)query.list();
					session.getTransaction().commit();
			}}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
		     if(session.isOpen()){session.close();}               
			}
			return list;
		}
		public ArrayList searchMonthlyFollowUpCategory(Date fromDate,Date toDate){
			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			try{
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(bfun_month_followup_category('"+S1+"','"+S2+"'))");
					list	=	(ArrayList)query.list();
					session.getTransaction().commit();
			}}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
		     if(session.isOpen()){session.close();}               
			}
			return list;
		}
		public ArrayList searchMonthlyFollowUpPayer(Date fromDate,Date toDate){
			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			try{
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdf.format(fromDate);
					S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(bfun_month_followup_payer('"+S1+"','"+S2+"'))");
					list	=	(ArrayList)query.list();
					session.getTransaction().commit();
			}}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
		     if(session.isOpen()){session.close();}               
			}
			return list;
		}
	//MONTHLY DISCHARGES
	public ArrayList searchMonthlyDischargeAgeAndGender(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_discharge_months_age_gender('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchMonthlyDischargeArea(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_discharge_months_district('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchMonthlyDischargeDoctorAndDept(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_discharge_months_doctor_dept('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchMonthlyDischargeCategory(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_discharge_months_category('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchMonthlyDischargePayer(Date fromDate,Date toDate){
		
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_discharge_months_cash('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	//YEARLY REGISTRATIONS
	public ArrayList searchYearlyRegistrationAgeAndGender(Date fromDate,Date toDate){
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdfYear=	new SimpleDateFormat("yyyy");
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdfYear.format(fromDate);
				S2		=	sdfYear.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_years_reg_age_gender('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchYearlyRegistrationArea(Date fromDate,Date toDate){
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdfYear=	new SimpleDateFormat("yyyy");
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdfYear.format(fromDate);
				S2		=	sdfYear.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_years_reg_district('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchYearlyRegistrationDoctorAndDept(Date fromDate,Date toDate){
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdfYear.format(fromDate);
				S2		=	sdfYear.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_years_reg_doctor_dept('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchYearlyRegistrationCategory(Date fromDate,Date toDate){
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdfYear.format(fromDate);
				S2		=	sdfYear.format(toDate);
				Query query = session.createSQLQuery("select * from table(bfun_years_reg_pat_cat('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	public ArrayList searchYearlyRegistrationPayer(Date fromDate,Date toDate){
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdfYear.format(fromDate);
				S2		=	sdfYear.format(toDate);
				Query query = session.createSQLQuery("select * from table(BFUN_YEAR_REG_PAYER('"+S1+"','"+S2+"'))");
				list	=	(ArrayList)query.list();
				session.getTransaction().commit();
		}}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return list;
	}
	
	//YEARLY ADMISSIONS
		public ArrayList searchYearlyAdmissionAgeAndGender(Date fromDate,Date toDate){
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			try{
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdfYear.format(fromDate);
					S2		=	sdfYear.format(toDate);
					Query query = session.createSQLQuery("select * from table(bfun_years_adm_age_gender('"+S1+"','"+S2+"'))");
					list	=	(ArrayList)query.list();
					session.getTransaction().commit();
			}}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
		     if(session.isOpen()){session.close();}               
			}
			return list;
		}
		public ArrayList searchYearlyAdmissionArea(Date fromDate,Date toDate){
			ArrayList list					=	new ArrayList();
			new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			try{
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdfYear.format(fromDate);
					S2		=	sdfYear.format(toDate);
					Query query = session.createSQLQuery("select * from table(bfun_years_adm_district('"+S1+"','"+S2+"'))");
					list	=	(ArrayList)query.list();
					session.getTransaction().commit();
			}}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
		     if(session.isOpen()){session.close();}               
			}
			return list;
		}
		public ArrayList searchYearlyAdmissionDoctorAndDept(Date fromDate,Date toDate){
			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			try{
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdfYear.format(fromDate);
					S2		=	sdfYear.format(toDate);
					Query query = session.createSQLQuery("select * from table(bfun_years_adm_doctor_dept('"+S1+"','"+S2+"'))");
					list	=	(ArrayList)query.list();
					session.getTransaction().commit();
			}}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
		     if(session.isOpen()){session.close();}               
			}
			return list;
		}
		public ArrayList searchYearlyAdmissionCategory(Date fromDate,Date toDate){
			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			try{
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdfYear.format(fromDate);
					S2		=	sdfYear.format(toDate);
					Query query = session.createSQLQuery("select * from table(bfun_years_adm_pat_cat('"+S1+"','"+S2+"'))");
					list	=	(ArrayList)query.list();
					session.getTransaction().commit();
			}}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
		     if(session.isOpen()){session.close();}               
			}
			return list;
		}
		public ArrayList searchYearlyAdmissionPayer(Date fromDate,Date toDate){
			
			
			ArrayList list					=	new ArrayList();
			SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			try{
				session.beginTransaction();
				String S1="";
				String S2="";
				if(fromDate!=null && toDate!=null){
					S1		=	sdfYear.format(fromDate);
					S2		=	sdfYear.format(toDate);
					Query query = session.createSQLQuery("select * from table(BFUN_YEAR_ADMISSION_PAYER('"+S1+"','"+S2+"'))");
					list	=	(ArrayList)query.list();
					session.getTransaction().commit();
			}}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
		     if(session.isOpen()){session.close();}               
			}
			return list;
		}
		
		//YEARLY FOLLOW UPS
				public ArrayList searchYearlyFollowUpAgeAndGender(Date fromDate,Date toDate){
					
					
					ArrayList list					=	new ArrayList();
					SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
					Session session 				= 	HibernateUtil.getSessionFactory().openSession();
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						Calendar cal2					=	Calendar.getInstance();
						cal2.setTime(toDate);
						cal2.add(Calendar.DAY_OF_YEAR, 1);
					}
					try{
						session.beginTransaction();
						String S1="";
						String S2="";
						if(fromDate!=null && toDate!=null){
							S1		=	sdfYear.format(fromDate);
							S2		=	sdfYear.format(toDate);
							Query query = session.createSQLQuery("select * from table(bfun_years_followup_age_gender('"+S1+"','"+S2+"'))");
							list	=	(ArrayList)query.list();
							session.getTransaction().commit();
					}}catch(Exception e){
						session.getTransaction().rollback();
						log.error(e);
					}
					finally {
				     if(session.isOpen()){session.close();}               
					}
					return list;
				}
				public ArrayList searchYearlyFollowUpArea(Date fromDate,Date toDate){
					
					
					ArrayList list					=	new ArrayList();
					SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
					Session session 				= 	HibernateUtil.getSessionFactory().openSession();
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						Calendar cal2					=	Calendar.getInstance();
						cal2.setTime(toDate);
						cal2.add(Calendar.DAY_OF_YEAR, 1);
					}
					try{
						session.beginTransaction();
						String S1="";
						String S2="";
						if(fromDate!=null && toDate!=null){
							S1		=	sdfYear.format(fromDate);
							S2		=	sdfYear.format(toDate);
							Query query = session.createSQLQuery("select * from table(bfun_years_followup_district('"+S1+"','"+S2+"'))");
							list	=	(ArrayList)query.list();
							session.getTransaction().commit();
					}}catch(Exception e){
						session.getTransaction().rollback();
						log.error(e);
					}
					finally {
				     if(session.isOpen()){session.close();}               
					}
					return list;
				}
				public ArrayList searchYearlyFollowUpDoctorAndDept(Date fromDate,Date toDate){
					
					
					ArrayList list					=	new ArrayList();
					SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
					Session session 				= 	HibernateUtil.getSessionFactory().openSession();
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						Calendar cal2					=	Calendar.getInstance();
						cal2.setTime(toDate);
						cal2.add(Calendar.DAY_OF_YEAR, 1);
					}
					try{
						session.beginTransaction();
						String S1="";
						String S2="";
						if(fromDate!=null && toDate!=null){
							S1		=	sdfYear.format(fromDate);
							S2		=	sdfYear.format(toDate);
							Query query = session.createSQLQuery("select * from table(bfun_years_followup_doctor('"+S1+"','"+S2+"'))");
							list	=	(ArrayList)query.list();
							session.getTransaction().commit();
					}}catch(Exception e){
						session.getTransaction().rollback();
						log.error(e);
					}
					finally {
				     if(session.isOpen()){session.close();}               
					}
					return list;
				}
				public ArrayList searchYearlyFollowUpCategory(Date fromDate,Date toDate){
					
					
					ArrayList list					=	new ArrayList();
					SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
					Session session 				= 	HibernateUtil.getSessionFactory().openSession();
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						Calendar cal2					=	Calendar.getInstance();
						cal2.setTime(toDate);
						cal2.add(Calendar.DAY_OF_YEAR, 1);
					}
					try{
						session.beginTransaction();
						String S1="";
						String S2="";
						if(fromDate!=null && toDate!=null){
							S1		=	sdfYear.format(fromDate);
							S2		=	sdfYear.format(toDate);
							Query query = session.createSQLQuery("select * from table(bfun_years_followup_pat_category('"+S1+"','"+S2+"'))");
							list	=	(ArrayList)query.list();
							session.getTransaction().commit();
					}}catch(Exception e){
						session.getTransaction().rollback();
						log.error(e);
					}
					finally {
				     if(session.isOpen()){session.close();}               
					}
					return list;
				}
				public ArrayList searchYearlyFollowUpPayer(Date fromDate,Date toDate){
					
					
					ArrayList list					=	new ArrayList();
					SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
					Session session 				= 	HibernateUtil.getSessionFactory().openSession();
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						Calendar cal2					=	Calendar.getInstance();
						cal2.setTime(toDate);
						cal2.add(Calendar.DAY_OF_YEAR, 1);
					}
					try{
						session.beginTransaction();
						String S1="";
						String S2="";
						if(fromDate!=null && toDate!=null){
							S1		=	sdfYear.format(fromDate);
							S2		=	sdfYear.format(toDate);
							Query query = session.createSQLQuery("select * from table(BFUN_YEAR_FOLLOWUP_PAYER('"+S1+"','"+S2+"'))");
							list	=	(ArrayList)query.list();
							session.getTransaction().commit();
					}}catch(Exception e){
						session.getTransaction().rollback();
						log.error(e);
					}
					finally {
				     if(session.isOpen()){session.close();}               
					}
					return list;
				}


			//YEARLY DISCHARGES
			public ArrayList searchYearlyDischargeAgeAndGender(Date fromDate,Date toDate){
				
				
				ArrayList list					=	new ArrayList();
				SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
				Session session 				= 	HibernateUtil.getSessionFactory().openSession();
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
				}
				try{
					session.beginTransaction();
					String S1="";
					String S2="";
					if(fromDate!=null && toDate!=null){
						S1		=	sdfYear.format(fromDate);
						S2		=	sdfYear.format(toDate);
						Query query = session.createSQLQuery("select * from table(bfun_years_discharge_age_gender('"+S1+"','"+S2+"'))");
						list	=	(ArrayList)query.list();
						session.getTransaction().commit();
				}}catch(Exception e){
					session.getTransaction().rollback();
					log.error(e);
				}
				finally {
			     if(session.isOpen()){session.close();}               
				}
				return list;
			}
			public ArrayList searchYearlyDischargeArea(Date fromDate,Date toDate){
				
				
				ArrayList list					=	new ArrayList();
				SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
				Session session 				= 	HibernateUtil.getSessionFactory().openSession();
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
				}
				try{
					session.beginTransaction();
					String S1="";
					String S2="";
					if(fromDate!=null && toDate!=null){
						S1		=	sdfYear.format(fromDate);
						S2		=	sdfYear.format(toDate);
						Query query = session.createSQLQuery("select * from table(bfun_years_discharge_district('"+S1+"','"+S2+"'))");
						list	=	(ArrayList)query.list();
						session.getTransaction().commit();
				}}catch(Exception e){
					session.getTransaction().rollback();
					log.error(e);
				}
				finally {
			     if(session.isOpen()){session.close();}               
				}
				return list;
			}
			public ArrayList searchYearlyDischargeDoctorAndDept(Date fromDate,Date toDate){
				
				
				ArrayList list					=	new ArrayList();
				SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
				Session session 				= 	HibernateUtil.getSessionFactory().openSession();
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
				}
				try{
					session.beginTransaction();
					String S1="";
					String S2="";
					if(fromDate!=null && toDate!=null){
						S1		=	sdfYear.format(fromDate);
						S2		=	sdfYear.format(toDate);
						Query query = session.createSQLQuery("select * from table(bfun_years_discharge_doctor('"+S1+"','"+S2+"'))");
						list	=	(ArrayList)query.list();
						session.getTransaction().commit();
				}}catch(Exception e){
					session.getTransaction().rollback();
					log.error(e);
				}
				finally {
			     if(session.isOpen()){session.close();}               
				}
				return list;
			}
			public ArrayList searchYearlyDischargeCategory(Date fromDate,Date toDate){
				
				
				ArrayList list					=	new ArrayList();
				SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
				Session session 				= 	HibernateUtil.getSessionFactory().openSession();
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
				}
				try{
					session.beginTransaction();
					String S1="";
					String S2="";
					if(fromDate!=null && toDate!=null){
						S1		=	sdfYear.format(fromDate);
						S2		=	sdfYear.format(toDate);
						Query query = session.createSQLQuery("select * from table(bfun_years_discharge_pat_category('"+S1+"','"+S2+"'))");
						list	=	(ArrayList)query.list();
						session.getTransaction().commit();
				}}catch(Exception e){
					session.getTransaction().rollback();
					log.error(e);
				}
				finally {
			     if(session.isOpen()){session.close();}               
				}
				return list;
			}
			public ArrayList searchYearlyDischargePayer(Date fromDate,Date toDate){
				
				
				ArrayList list					=	new ArrayList();
				SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
				Session session 				= 	HibernateUtil.getSessionFactory().openSession();
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
				}
				try{
					session.beginTransaction();
					String S1="";
					String S2="";
					if(fromDate!=null && toDate!=null){
						S1		=	sdfYear.format(fromDate);
						S2		=	sdfYear.format(toDate);
						Query query = session.createSQLQuery("select * from table(BFUN_YEARS_DISCHARGE_PAYER('"+S1+"','"+S2+"'))");
						list	=	(ArrayList)query.list();
						session.getTransaction().commit();
				}}catch(Exception e){
					session.getTransaction().rollback();
					log.error(e);
				}
				finally {
			     if(session.isOpen()){session.close();}               
				}
				return list;
			}
	// *** Added by Sunayana Mehar ***
			public ArrayList searchPatientAuditLogReport(String patientId){
				
				ArrayList<AuditLogTbl> list					=	new ArrayList<AuditLogTbl>();
				Session session 	= 	HibernateUtil.getSessionFactory().openSession();
				try{
					session.beginTransaction();	
					StringBuffer queryBuf  		        = 	new StringBuffer("  from AuditLogTbl p ");
					 if(patientId != null && !patientId.equals("") ) {										
						queryBuf.append(" where p.primarykeyValue='"+patientId+"' ");
						}
						session.beginTransaction();
						Query qry = session.createQuery(queryBuf.toString());
						list = (ArrayList<AuditLogTbl>) qry.list();
						session.getTransaction().commit();
				  }catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
					session.getTransaction().rollback();			
				  }finally{
					if(session.isOpen()){session.close();}
				 }
				return list;
			}	
	//added by varshini
			public ArrayList searchPatientReferralReport(Date fromDate,Date toDate){
				
				ArrayList list					=	new ArrayList();
				SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
				Session session 	= 	HibernateUtil.getSessionFactory().openSession();
				Date   tDate = null;
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
				}
				try{
					session.beginTransaction();
					StringBuffer queryBuf 		= 	new StringBuffer(" select e.patientDetailsTbl.patientId,e.episodeId, " +
													 "concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)), " +
													 "concat(e.empDetailsTbl.firstName,concat(' ',e.empDetailsTbl.lastName)),"+
													 "e.masterDepartmentTbl.departmentDesc," +
													 "e.patientDetailsTbl.masterPatientSourceTbl.patientSourceDesc," +
													 "e.patientDetailsTbl.patientSourceName," +
													 "e.patientDetailsTbl.patientSourceAddress," +
													 "e.patientDetailsTbl.patientSourceEmail," +
													 "e.patientDetailsTbl.patientSourceSontactno," +
													 "e.generatedBy,e.generatedTime " +
													 " from EpisodeDetailsTbl e where ");
					
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						queryBuf.append(" date(e.generatedDate) >= '"+sdf.format(fromDate)+"' and date(e.generatedDate) < '"+sdf.format(tDate)+"'");
					}
					Query qry = session.createQuery(queryBuf.toString());
					list = (ArrayList) qry.list();
					
				}catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
				}
				finally {
		         if(session.isOpen()){session.close();}
				}
				return list;
			}
			public ArrayList searchRegistrationDiscountReport(Date fromDate,Date toDate) {
				
				ArrayList list					=	new ArrayList();
				SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
				Session session 	= 	HibernateUtil.getSessionFactory().openSession();
				Date   tDate = null;
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
				}
				try{
					session.beginTransaction();
					StringBuffer queryBuf 		= 	new StringBuffer(" select e.patientId,concat(e.firstName,concat(' ',e.lastName)),e.masterGenderTbl.genderDesc,e.dob,e.mobile,e.registrationFee, e.discAmount,e.netAmount,e.dueFlag,e.discountRemarks,e.generatedBy,e.generatedTime from PatientDetailsTbl  e where ");
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						queryBuf.append(" date(e.generatedTime) >= '"+sdf.format(fromDate)+"' and date(e.generatedTime) < '"+sdf.format(tDate)+"'");
					}
					Query qry = session.createQuery(queryBuf.toString());
					list = (ArrayList) qry.list();
				}catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
				}
				finally {
		         if(session.isOpen()){session.close();}
				}
				return list;
			}
			public ArrayList searchInpatientDueReportReport(){
				
				ArrayList list = new ArrayList();
				Session session = HibernateUtil.getSessionFactory().openSession();
				try{
					session.beginTransaction();
					list	=	(ArrayList)session.createSQLQuery("select * from table(fun_curr_in_pat_outstand_rpt())").list();
					session.getTransaction().commit();
				}catch(Exception e){
					session.getTransaction().rollback();
					log.error(e);
				}
				finally {
					if(session.isOpen()){session.close();}               
				}
				return list;
			}
			
			public ArrayList ReferralDoctorReport(Date fromDate,Date toDate,String id){
				
				ArrayList list = new ArrayList();
				SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
				Session session = HibernateUtil.getSessionFactory().openSession();
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
				}
				
				try{
					session.beginTransaction();
					String S1="";
					String S2="";
					if(fromDate!=null && toDate!=null){
						S1		=	sdf.format(fromDate);
						S2		=	sdf.format(toDate);
						Query query = session.createSQLQuery("select * from table(fun_referral_doctor_visit_rpt('"+S1+"','"+S2+"' ,'"+id+"'))");
						list	=	(ArrayList)query.list();
						session.getTransaction().commit();
				}
				}catch(Exception e){
					session.getTransaction().rollback();
					log.error(e);
				}
				finally {
					if(session.isOpen()){session.close();}               
				}
				return list;
			}
			public ArrayList searchPatientCategoryChangeReport(Date fromDate,Date toDate){
				log.info("-----: search searchPatientCatogeryReport Method :-----");
				ArrayList list					=	new ArrayList();
				SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
				Session session 	= 	HibernateUtil.getSessionFactory().openSession();
				Date   tDate = null;
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
				}
				try{
								
					session.beginTransaction();
					boolean firstClause 		= 	true;
					StringBuffer queryBuf  		= 	new StringBuffer("select  "+util.getDateFunction()+"(p.generatedTime),p.patientDetailsTbl.patientId,p.patientDetailsTbl.firstName,p.fromCategory, "
							+ "p.toCategory,p.generatedBy, p.aliasName from PatientCategoryChangeReportTbl p  ");		
					
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						queryBuf.append(firstClause ? " where " : " and ");
//						//queryBuf.append(" ("+util.getDateFunction()+"(e.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
					queryBuf.append("  p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
						firstClause 		= 	false;
				}
//					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
//						queryBuf.append(firstClause ? " where " : " and ");
//						queryBuf.append("  p.masterPatientcategoryTbl.patientCategoryId not in ('1007','1012') and  p.aliasFlag not in ('0') ");
//						firstClause			= 	false;
//					}
					
					log.info("*****queryBuf****"+queryBuf.toString());
					Query qry = session.createQuery(queryBuf.toString());
					log.info("******qry******"+qry);
					list = (ArrayList) qry.list();
					//System.out.println("----PatientCatogeryReport--"+list.size());
					//session.getTransaction().commit();
				}catch(Exception e){
					//session.getTransaction().rollback();
					util.printStackTraceMessage(e);
					log.error(e);
				}
				finally {
		         if(session.isOpen()){session.close();}
				}
				return list;
			}
			public ArrayList searchTransferPractititonerReport(Date fromDate, Date toDate) {
				log.info("-----:  searchTransferPractititonerReport Method :-----");
				ArrayList list					=	new ArrayList();
				SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
				Session session 	= 	HibernateUtil.getSessionFactory().openSession();
				Date   tDate = null;
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					Calendar cal2					=	Calendar.getInstance();
					cal2.setTime(toDate);
					cal2.add(Calendar.DAY_OF_YEAR, 1);
					tDate=cal2.getTime();
				}
				try{
					session.beginTransaction();
					boolean firstClause 		= 	true;
					//StringBuffer queryBuf  		= 	new StringBuffer("select a.patientDetailsTbl.patientId,concat(a.patientDetailsTbl.firstName,concat(' ',a.patientDetailsTbl.lastName)),a.episodeDetailsTbl.episodeId,a.generatedBy,a.masterDepartmentTblByFromtranspractdept.departmentDesc,concat(a.empDetailsTblByFromtranspractemp.masterTitleTbl.titleDesc,concat(' ',a.empDetailsTblByFromtranspractemp.firstName,concat(' ',a.empDetailsTblByFromtranspractemp.lastName))),a.masterDepartmentTblByTotranspractdept.departmentDesc,concat(a.empDetailsTblByTotranspractemp.masterTitleTbl.titleDesc,concat(' ',a.empDetailsTblByTotranspractemp.firstName,concat(' ',a.empDetailsTblByTotranspractemp.lastName))),a.remarksDesc,a.generatedDateTime from AuditTransferPractTbl a");
					StringBuffer queryBuf  		= 	new StringBuffer("select a.patientDetailsTbl.patientId,concat(a.patientDetailsTbl.firstName,concat(' ',a.patientDetailsTbl.lastName)),a.episodeDetailsTbl.episodeId,a.generatedBy,a.masterDepartmentTblByFromtranspractdept.departmentDesc,concat(a.empDetailsTblByFromtranspractemp.masterTitleTbl.titleDesc,concat(' ',a.empDetailsTblByFromtranspractemp.firstName,concat(' ',a.empDetailsTblByFromtranspractemp.lastName))),a.masterDepartmentTblByTotranspractdept.departmentDesc,concat(a.empDetailsTblByTotranspractemp.masterTitleTbl.titleDesc,concat(' ',a.empDetailsTblByTotranspractemp.firstName,concat(' ',a.empDetailsTblByTotranspractemp.lastName))), a.generatedDateTime from AuditTransferPractTbl a");
					/*if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						queryBuf.append(" where a.generatedDateTime >= '"+sdf.format(fromDate)+"' and a.generatedDateTime < '"+sdf.format(tDate)+"'");
					}*/
					// below lines added by balu
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						queryBuf.append(firstClause ? " where " : " and ");
						//queryBuf.append(" ("+util.getDateFunction()+"(e.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
						queryBuf.append("  a.generatedDate >= '"+sdf.format(fromDate)+"' and a.generatedDate < '"+sdf.format(tDate)+"'");
						firstClause 		= 	false;
					}
					/*if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
						queryBuf.append(firstClause ? " where " : " and ");
						//queryBuf.append("  p.masterPatientcategoryTbl.patientCategoryId not in ('1007','1012') and  p.aliasFlag not in ('0') ");
						firstClause			= 	false;
					}
					*/
					Query qry = session.createQuery(queryBuf.toString());
					list = (ArrayList) qry.list();
				}catch(Exception e){
					util.printStackTraceMessage(e);
					log.error(e);
				}
				finally {
			     if(session.isOpen()){session.close();}
				}
				return list;
			}
}