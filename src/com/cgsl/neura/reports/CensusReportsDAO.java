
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

public class CensusReportsDAO {
	org.apache.log4j.Logger log	= Logger.getLogger(MrdReportsDAO.class);
	Utility util = Utility.getInstance();
	
	/*public ArrayList CensusReportInformation(Date fromDate,Date toDate,String fromTime,String toTime){
				
		ArrayList finalList					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateTimeFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Query	query	=	 session.createSQLQuery("SELECT * FROM TABLE(FUN_STAT_CENSUS_RPT(:fromDate,:toDate))");
			query.setParameter("fromDate", sdf.format(fromDate));
			query.setParameter("toDate", sdf.format(toDate));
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
	}*/
	public ArrayList CensusSummary(Date fromDate,Date toDate){
		
		
		ArrayList finalList					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy HH:mm");
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		//Date   tDate = null;
		/*if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}*/
			try{
				session.beginTransaction();
				Query	query	=	 session.createSQLQuery("select * from table(FUN_CENSUS_SUMMRY_RPT(:fromDate,:toDate))");
				
				query.setParameter("fromDate",sdf.format(fromDate));
				query.setParameter("toDate", sdf.format(toDate));
				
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
	public ArrayList CensusDetails(Date fromDate,Date toDate){
		
		
		ArrayList finalList					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				Query	query	=	 session.createSQLQuery("select * from table(FUN_CENSUS_DETAILS_RPT(:fromDate,:toDate))");
				query.setParameter("fromDate",sdf.format(fromDate));
				query.setParameter("toDate", sdf.format(toDate));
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

