package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})
public class HospitalBusinessReportDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(FrontOfficeReportsDAO.class);
	Utility util						=	Utility.getInstance();
	
	public ArrayList searchDoctorWiseCurrentInPatient(){
		
		
			ArrayList finalList	=	 new ArrayList ();
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
			try{
				session.beginTransaction();
				Query query = session.createSQLQuery("select * from table(doctor_wise_current_in_patient()) ");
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
	
	
	
	public ArrayList searchDeptPendingList(Date fromDate,Date toDate){
		
		
			ArrayList finalList	=	 new ArrayList ();
			SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
			try{
				session.beginTransaction();
				String S1 ="";
				String S2 ="";
				if(fromDate!=null && toDate!=null){
					S1		    =	sdf.format(fromDate);
					S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(fun_department_wise_pending_list_report('"+S1+"','"+S2+"'))");
				finalList	=	(ArrayList)query.list();
				session.getTransaction().commit();
			}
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
 	
	public ArrayList searchIpdReport(Date fromDate,Date toDate){
 		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			String S1 ="";
			String S2 ="";
			if(fromDate!=null && toDate!=null){
				S1		    =	sdf.format(fromDate);
				S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(fun_ipd_report('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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
 		
	public ArrayList searchHospitalBusinessReport(Date fromDate,Date toDate){
 		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			String S1 ="";
			String S2 ="";
			if(fromDate!=null && toDate!=null){
				S1		    =	sdf.format(fromDate);
				S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(fun_hos_business_rpt('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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

	public ArrayList searchDeptWiseDiagnstAmtCountReport(Date fromDate,Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			String S1 ="";
			String S2 ="";
			if(fromDate!=null && toDate!=null){
				S1		    =	sdf.format(fromDate);
				S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(dept_wise_diagnst_amt_count_report('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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

	public ArrayList searchOPDDoctorWiseCollectionReport(Date fromDate,Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			String S1 ="";
			String S2 ="";
			if(fromDate!=null && toDate!=null){
				S1		    =	sdf.format(fromDate);
				S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(opd_doctor_wise_collection_report('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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

	public ArrayList searchInhouseDoctorEarningReport(Date fromDate, Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			String S1 ="";
			String S2 ="";
			if(fromDate!=null && toDate!=null){
				S1		    =	sdf.format(fromDate);
				S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(inhouse_doctor_earning_report('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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

	public ArrayList searchOPDDeptWiseDoctorCollectionReport(Date fromDate,Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			String S1 ="";
			String S2 ="";
			if(fromDate!=null && toDate!=null){
				S1		    =	sdf.format(fromDate);
				S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(opd_dept_wise_doctor_collection_report('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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

	public ArrayList searchOPDSalesReport(Date fromDate, Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			String S1 ="";
			String S2 ="";
			if(fromDate!=null && toDate!=null){
				S1		    =	sdf.format(fromDate);
				S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(opd_sales_report('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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
	
	public ArrayList searchIPDBusinessReport(Date fromDate, Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			String S1 ="";
			String S2 ="";
			if(fromDate!=null && toDate!=null){
				S1		    =	sdf.format(fromDate);
				S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(fun_hos_business_ipd_rpt('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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
	public ArrayList searchDepartmentWiseDoctorWisepatientCountReport(Date fromDate, Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			String S1 ="";
			String S2 ="";
			if(fromDate!=null && toDate!=null){
				S1		    =	sdf.format(fromDate);
				S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(Department_Wise_Doctor_Wise_patient_Count('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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
	
	
	public ArrayList searchDoctorWiseIntensiveReport(Date fromDate, Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			String S1 ="";
			String S2 ="";
			if(fromDate!=null && toDate!=null){
				S1		    =	sdf.format(fromDate);
				S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(doctor_wise_intensive_report('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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
	
	public ArrayList searchDeptWiseDoctorBusiness(Date fromDate, Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			String S1 ="";
			String S2 ="";
			if(fromDate!=null && toDate!=null){
				S1		    =	sdf.format(fromDate);
				S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(Dept_Wise_Doctor_Business('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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
	public ArrayList searchDailyMISReport(Date fromDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			String S1 ="";
			if(fromDate!=null){
				S1		    =	sdf.format(fromDate);
				Query query = session.createSQLQuery("select * from table(fun_daily_mis('"+S1+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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
	public ArrayList searchDepartmentWiseBusinessForIPDReport(Date fromDate, Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			if(fromDate!=null && toDate!=null){
				String S1		    =	sdf.format(fromDate);
				String S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(md_desk_ip_nonip_pack_rpt('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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
	//opd diag final 
	public ArrayList searchOpdDiagnosisFinalReport(Date fromDate, Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			if(fromDate!=null && toDate!=null){
				String S1		    =	sdf.format(fromDate);
				String S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(opd_diag_final_report('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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
	
	//Dailysis Report
	public ArrayList searchDailysisReport(Date fromDate, Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			if(fromDate!=null && toDate!=null){
				String S1		    =	sdf.format(fromDate);
				String S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(DAILYSIS_RPT('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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
	
	
	
	//Doctor wise Investigation Report

	public ArrayList searchDoctorWiseInvestigation(Date fromDate, Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			if(fromDate!=null && toDate!=null){
				String S1		    =	sdf.format(fromDate);
				String S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(DOC_WISE_INVES_CASH_CORP_OPD_RPT('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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
	
	
	//Doctor Performance Report

	public ArrayList searchDoctoPerformanceReport(Date fromDate, Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			if(fromDate!=null && toDate!=null){
				String S1		    =	sdf.format(fromDate);
				String S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(fun_doc_perfomance_rpt('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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

	
	
	
	//Daily Sales report

	
	public ArrayList searchDailySalesreport(Date fromDate, Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			if(fromDate!=null && toDate!=null){
				String S1		    =	sdf.format(fromDate);
				String S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(DAILY_SLES_RPT('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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
	

	
	//Monthly MIS Report

	public ArrayList searchMonthlyMISReport(Date fromDate, Date toDate) {
		
 		ArrayList list				=	new ArrayList();
 		SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
 		Session session 	        = 	HibernateUtil.getSessionFactory().getCurrentSession();
 		try{
			session.beginTransaction();
			if(fromDate!=null && toDate!=null){
				String S1		    =	sdf.format(fromDate);
				String S2		    =	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(fun_monthly_mis_rpt('"+S1+"','"+S2+"'))"); 
				list	    =	(ArrayList)query.list();
			}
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
	
	
}
