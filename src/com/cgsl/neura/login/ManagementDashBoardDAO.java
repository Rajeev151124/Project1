package com.cgsl.neura.login;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.SQLQuery;
import org.hibernate.Session;

import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})
public class ManagementDashBoardDAO {
	Utility util									=	Utility.getInstance();
	org.apache.log4j.Logger log						=	Logger.getLogger(ManagementDashBoardDAO.class);	
	
	public ArrayList searchIndoor(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(fun_coo_dash_indoor_rpt('"+S1+"','"+S2+"'))");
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
	
	public ArrayList searchOutdoor(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(fun_coo_dash_outdoor_rpt('"+S1+"','"+S2+"'))");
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
	
	public ArrayList searchInvestigation(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(fun_coo_dash_inves_rpt('"+S1+"','"+S2+"'))");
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
	
	public ArrayList searchBedUsage(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(fun_coo_dash_bed_usage_rpt('"+S1+"','"+S2+"'))");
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
	public ArrayList searchOpdReport(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(fun_coo_dash_busi_opd_rpt('"+S1+"','"+S2+"'))");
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
	public ArrayList searchIpdReport(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(fun_coo_dash_busi_ipd_rpt('"+S1+"','"+S2+"'))");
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
	
	public ArrayList searchDischarge(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(fun_coo_dashadm_dis_anlyrpt('"+S1+"','"+S2+"'))");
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
	
	public ArrayList searchDischargeAnalysis(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(fun_coo_dashadm_dis_anly_rpt('"+S1+"','"+S2+"'))");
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
	
	public ArrayList searchRevenue(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(fun_coo_dash_tot_rev_rpt('"+S1+"','"+S2+"'))");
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
	
	public ArrayList searchSummary(Date fromDate,Date toDate) {
		ArrayList list     			= 	new ArrayList();		
		SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(fromDate!=null && toDate!=null){
				String S1		=	sdf.format(fromDate);
				String S2		=	sdf.format(toDate);
				SQLQuery query			=	session.createSQLQuery("select * from table(fun_coo_dash_summary_rpt('"+S1+"','"+S2+"'))");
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
