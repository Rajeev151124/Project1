package com.cgsl.neura.reports.dao;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class RadiologyReportsDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(RadiologyReportsDAO.class);
	Utility	util				=	Utility.getInstance();
	
	public ArrayList getRadiologyReport(Date fromDate,Date toDate){
		ArrayList<Object[]> list = new ArrayList<Object[]>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf2           =	new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
			if(fromDate!=null && toDate!=null){
				String S1		    =	sdf2.format(fromDate);
				String S2		    =	sdf2.format(toDate);
				Query query =   session.createSQLQuery(" select * from table (FUN_RAD_OPD_DTLS('"+S1+"','"+S2+"'))");
				list     	=	(ArrayList)query.list();
			}
			session.getTransaction().commit();
		}catch(Exception e){;
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
   
	public ArrayList getRadiologySummaryReport(Date fromDate,Date toDate){
		ArrayList summaryList = null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Query	query	=	 session.createSQLQuery("select * from table(fun_rad_opd_summ(:start_date,:End_date))");
			Calendar cal 	= 	Calendar.getInstance();
			cal.setTime(toDate);
			cal.add(Calendar.DAY_OF_YEAR, 1);
			Date toDate1	=	cal.getTime();
			query.setParameter("start_date", fromDate);
			query.setParameter("End_date", toDate1);
			summaryList =  (ArrayList)query.list();
		}catch(Exception e){;
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){session.close();}
		}
		return summaryList;
	}
	public ArrayList<Object[]> getRadiologyTatReport(Date fromDate,Date toDate){
		ArrayList<Object[]> list		=	new ArrayList<Object[]>();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf2           =	new SimpleDateFormat("yyyy-MM-dd");
		try{
			session.beginTransaction();
			if(fromDate!=null && toDate!=null){
				String S1		    =	sdf2.format(fromDate);
				String S2		    =	sdf2.format(toDate);
				Query query =   session.createSQLQuery(" select * from table (fun_radiology_tat_rpt('"+S1+"','"+S2+"'))");
				list     	=	(ArrayList)query.list();
			}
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
}
