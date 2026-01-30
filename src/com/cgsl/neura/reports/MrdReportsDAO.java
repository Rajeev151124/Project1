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

@SuppressWarnings({"rawtypes","unlikely-arg-type"})
public class MrdReportsDAO {
	org.apache.log4j.Logger log	= Logger.getLogger(MrdReportsDAO.class);
	Utility util = Utility.getInstance();
	
	public ArrayList MortalityCasesConsolidateInformation(Date fromDate,Date toDate){
		
		
		ArrayList finalList					=	new ArrayList();
		SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
		String S1="";
		String S2="";
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			S1		=	sdf.format(fromDate);
			S2		=	sdf.format(toDate);
		}
		try{
			session.beginTransaction();
			Query	query	=	 session.createQuery("select patientId, patientName,dob,gender,doa,dod,physician,speciality,location,consultingDoctorId,causeOfDeath from PatientDeathTbl where dod between '"+S1+"' and '"+S2+"' ");
			finalList	=	(ArrayList)query.list();
			session.getTransaction().commit();
			
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
	        if(session.isOpen()){
	        	 session.close();
	         }
		}
		return finalList;
	}
	
	public ArrayList MonthlyMortalityList(Date fromDate,Date toDate){
		
		
		ArrayList finalList					=	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
		String S1="";
		String S2="";
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			S1		=	sdf.format(fromDate);
			S2		=	sdf.format(toDate);
		}
		try{
			session.beginTransaction();
			
			Query	query	=	 session.createQuery("select patientId, patientName,dob,gender,doa,dod,physician,causeOfDeath from PatientDeathTbl where dod between '"+S1+"' and '"+S2+"' ");
			finalList	=	(ArrayList)query.list();
			session.getTransaction().commit();
			
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
	        if(session.isOpen()){
	        	 session.close();
	         }
		}
		return finalList;
	}
	
	public ArrayList PhysicianwiseMortalityList(Date fromDate,Date toDate){
		
		
		ArrayList finalList					=	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
		String S1="";
		String S2="";
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
			S1		=	sdf.format(fromDate);
			S2		=	sdf.format(toDate);
		}
		try{
			session.beginTransaction();
			Query	query	=	 session.createSQLQuery(" select * from table(FUN_DEATH_PHY_DETLS('"+S1+"','"+S2+"'))");
			finalList	=	(ArrayList)query.list();
			session.getTransaction().commit();
			
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
	        if(session.isOpen()){
	        	 session.close();
	         }
		}
		return finalList;
	}
		
	public ArrayList MonthlyMortalityStats(Date fromDate,Date toDate){
		
		
		ArrayList finalList					=	new ArrayList();
		SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
		String S1="";
		String S2="";
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
			S1		=	sdf.format(fromDate);
			S2		=	sdf.format(toDate);
		}
		try{
			session.beginTransaction();
			Query	query	=	 session.createSQLQuery(" select * from table(FUN_DEATH_DETLS('"+S1+"','"+S2+"'))");
			finalList	=	(ArrayList)query.list();
			session.getTransaction().commit();
			
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
	        if(session.isOpen()){
	        	 session.close();
	         }
		}
		return finalList;
	}
	public ArrayList AgeWiseMortalityList(Date fromDate,Date toDate){
		
		
		ArrayList finalList					=	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
		String S1="";
		String S2="";
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
			S1		=	sdf.format(fromDate);
			S2		=	sdf.format(toDate);
		}
		try{
			session.beginTransaction();
			
			Query	query	=	 session.createSQLQuery("select * from table(FUN_DEATH_AGE_DETLS('"+S1+"','"+S2+"'))");
			finalList	=	(ArrayList)query.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
	        if(session.isOpen()){
	        	 session.close();
	         }
		}
		return finalList;
	}
	public ArrayList MedicalRecordsReport(Date fromDate,Date toDate){
		
		
		ArrayList finalList					=	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
		String S1="";
		String S2="";
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
			S1		=	sdf.format(fromDate);
			S2		=	sdf.format(toDate);
		}
		try{
			session.beginTransaction();
			
			Query	query	=	 session.createSQLQuery("select * from TABLE(FUN_MED_CHECK_NOTES('"+S1+"','"+S2+"'))");
			finalList	=	(ArrayList)query.list();
			session.getTransaction().commit();
			
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}finally {
	        if(session.isOpen()){
	        	 session.close();
	         }
		}
		return finalList;
	}
}
