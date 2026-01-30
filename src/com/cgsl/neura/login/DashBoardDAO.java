package com.cgsl.neura.login;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.SQLQuery;
import org.hibernate.Session;

import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})
public class DashBoardDAO {
	Utility util									=	Utility.getInstance();
	org.apache.log4j.Logger log						=	Logger.getLogger(DashBoardDAO.class);	
	
	public ArrayList getOPNetCollection(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(mgmt_dashbd_refund_outstanding('"+S1+"','"+S2+"'))");
				list                    =   (ArrayList)query.list();
			}
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	
	public ArrayList getCashCollectionByCashCredit(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(mgmt_dashbd_total_collection('"+S1+"','"+S2+"'))");
				list                    =   (ArrayList)query.list();
			}
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	public ArrayList getDailyNetCollection(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(mgmt_dashbd_daily_collection('"+S1+"','"+S2+"'))");
			list                    =   (ArrayList)query.list();
			}
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	
	public ArrayList getIPPatientCount(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(mgmt_dashbd_tot_patient_count('"+S1+"','"+S2+"'))");
				list                    =   (ArrayList)query.list();
			}
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}

	public ArrayList getLoginRevenueDashBoardReport(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(login_dashboard_report('"+S1+"','"+S2+"'))");
				list                    =   (ArrayList)query.list();
			}
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	
	
}
