package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Logger;

import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})
public class RevenueReportDAO {
	Logger log			=	Logger.getAnonymousLogger();
	Utility util						=	Utility.getInstance();
		public ArrayList searchManagementReport(){
			
			ArrayList finalList	=	 new ArrayList ();
				Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
				try{
					session.beginTransaction();
					Query query = session.createSQLQuery("select * from table(daily_management_report ())");
					finalList	=	(ArrayList)query.list();
					session.getTransaction().commit();
				}catch(Exception e){
					session.getTransaction().rollback();
					util.printStackTraceMessage(e);
					
				}
				finally {
			     if(session.isOpen()){session.close();}               
				}
				return finalList;
				}
		
		public ArrayList searchMonthDateManagementReport(){
			
			ArrayList finalList	=	 new ArrayList ();
				Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
				try{
					session.beginTransaction();
					Query query = session.createSQLQuery("select * from table(month_date_management_report ())");
					finalList	=	(ArrayList)query.list();
					session.getTransaction().commit();
				}catch(Exception e){
					session.getTransaction().rollback();
					util.printStackTraceMessage(e);
					
				}
				finally {
			     if(session.isOpen()){session.close();}               
				}
				return finalList;
				}
		
		public ArrayList searchDoctorDepartmentRevenueReport(Date fromDate,Date toDate){
			
			ArrayList finalList	=	 new ArrayList ();
			Session session  			=	HibernateUtil.getSessionFactory().getCurrentSession();	
			try{
				session.beginTransaction();
				SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
				if(fromDate!=null && toDate!=null){
					String S1		=	sdf.format(fromDate);
					String S2		=	sdf.format(toDate);
					Query query = session.createSQLQuery("select * from table(doctor_department_revenue_report('"+S1+"','"+S2+"'))");
				    finalList	=	(ArrayList)query.list();
					session.getTransaction().commit();
				}
			}catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				
			}finally {
				if(session.isOpen()){session.close();}               
			}
			return finalList;
		}

}
