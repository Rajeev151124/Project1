package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

public class CorporateServicesReportDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(CorporateServicesReportDAO.class);
	Utility util						=	Utility.getInstance();
	
	public ArrayList searchAdmissionReport(Date fromDate,Date toDate){
		//System.out.println("-----:searchAdmissionReport Method :-----");
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				
				Query query = session.createSQLQuery("select * from table(admission_report('"+S1+"','"+S2+"'))"); 
									
			list = (ArrayList) query.list();
			session.getTransaction().commit();
			}
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchDischargeReport(Date fromDate,Date toDate){
		//System.out.println("-----:searchDischargeReport Method :-----");
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				
				Query query = session.createSQLQuery("select * from table(discharge_report('"+S1+"','"+S2+"'))"); 
									
			list = (ArrayList) query.list();
			session.getTransaction().commit();
			}
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	public ArrayList searchOpConsultationReport(Date fromDate,Date toDate){
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				
				Query query = session.createSQLQuery("select * from table(op_consultation_report('"+S1+"','"+S2+"'))"); 
									
			list = (ArrayList) query.list();
			session.getTransaction().commit();
			}
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchOpDiagnosticReport(Date fromDate,Date toDate){
		//System.out.println("-----:searchOpDiagnosticReport Method :-----");
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				
				Query query = session.createSQLQuery("select * from table(op_diagnostic_report('"+S1+"','"+S2+"'))"); 
									
			list = (ArrayList) query.list();
			//System.out.println("--------------list----------------"+list.size());
			session.getTransaction().commit();
			}
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
// Added by Amulya
	public ArrayList getadmissionReportExcel(Date fromDate, Date toDate) {
		//System.out.println("-----:getadmissionReportExcel Method :-----");
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				
				Query query = session.createSQLQuery("select * from table(admission_report('"+S1+"','"+S2+"'))"); 
									
			list = (ArrayList) query.list();
			session.getTransaction().commit();
			}
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}

	public ArrayList getdischargeReportExcel(Date fromDate, Date toDate) {

		//System.out.println("-----:getdischargeReportExcel Method :-----");
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				
				Query query = session.createSQLQuery("select * from table(discharge_report('"+S1+"','"+S2+"'))"); 
									
			list = (ArrayList) query.list();
			session.getTransaction().commit();
			}
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	
	}

	public ArrayList getopConsultationReportExcel(Date fromDate, Date toDate) {
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				
				Query query = session.createSQLQuery("select * from table(op_consultation_report('"+S1+"','"+S2+"'))"); 
									
			list = (ArrayList) query.list();
			session.getTransaction().commit();
			}
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}

	public ArrayList getopDiagnosticReportExcel(Date fromDate, Date toDate) {
		//System.out.println("-----:getopDiagnosticReportExcel Method :-----");
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				
				Query query = session.createSQLQuery("select * from table(op_diagnostic_report('"+S1+"','"+S2+"'))"); 
									
			list = (ArrayList) query.list();
			//System.out.println("--------------list----------------"+list.size());
			session.getTransaction().commit();
			}
		}
		catch(Exception e){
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
