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
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})

public class BedMgmtReportsDAO {
	org.apache.log4j.Logger log	= Logger.getLogger(BedMgmtReportsDAO.class);
	Utility util = Utility.getInstance();
	SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
	
	public ArrayList getRoomAllocationTrackSheet(Date fromDate,Date toDate){
		
		ArrayList<Object[]> finalList = new ArrayList<Object[]>();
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
			StringBuffer queryBuf = new StringBuffer("select bb.patientDetailsTbl.patientId,bb.patientDetailsTbl.firstName,bb.patientDetailsTbl.lastName,bb.episodeDetailsTbl.episodeId,bb.dateFrom,"
					+ "bb.empDetailsTbl.firstName,bb.empDetailsTbl.lastName,bb.masterRateTypeTbl.rateTypeDesc,"
					+ "bb.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,bb.masterBedTbl.bedName,"
					+ "(select ep.msCustomerSpTbl.name1 from EpisodePayerPlanTbl ep where ep.activePayer=1 and ep.episodeDetailsTbl.episodeId=bb.episodeDetailsTbl.episodeId) "
					+ "from BookBedTbl bb where bb.episodeDetailsTbl.status='open' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and (bb.dateFrom >= '"+sdf.format(fromDate)+"' and bb.dateFrom < '"+sdf.format(tDate)+"') or ( bb.dateTo >='"+sdf.format(fromDate)+"' and bb.dateTo < '"+sdf.format(tDate)+"') ");
			}
			queryBuf.append(" order by bb.bookingId desc ");
			finalList = (ArrayList<Object[]>) session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}
	//START OF SHRAVANI
	public ArrayList getBedStatistics(){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session = HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			Query	query	=	 session.createSQLQuery("SELECT * FROM TABLE(BED_STATISTICS_REPORT_CALL())");
			finalList	=	(ArrayList)query.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	//START OF SHRAVANI
	public ArrayList getBedCategoryWiseOccupancyReport(){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			Query	query	=	 session.createSQLQuery("select * from table(FUN_BED_CAT_OCCP_DTLS())");
			finalList	=	(ArrayList)query.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}               
		}
		return finalList;
	}
	public ArrayList getbedMovementReport(Date fromDate,Date toDate){
		
		ArrayList finalList	=	 new ArrayList ();
		Session session  	=	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			String S1 = sdf.format(fromDate);
			String S2 = sdf.format(toDate);
			Query	query1	=	 session.createSQLQuery("SELECT * FROM TABLE(FUN_BED_MANAGEMENT_SYSTEM('"+S1+"','"+S2+"'))");
			finalList	=	(ArrayList)query1.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.close();}               
		}
		return finalList;
	}

	public ArrayList getBedTransferDetails(Date fromDate,Date toDate,String patientId){
		ArrayList<Object[]> finalList = new ArrayList<Object[]>();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
		String S1 = sdf.format(fromDate);
		String S2 = sdf.format(toDate);
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			Query	query1	=	 session.createSQLQuery("select * from table(fun_bed_transfer_report('"+S1+"','"+S2+"'))");
			finalList	=	(ArrayList)query1.list();

			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return finalList;
	}

	
}
