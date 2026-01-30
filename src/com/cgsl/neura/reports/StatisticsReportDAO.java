package com.cgsl.neura.reports;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes","unlikely-arg-type"})
public class StatisticsReportDAO {
	org.apache.log4j.Logger log	= Logger.getLogger(StatisticsReportDAO.class);
	Utility util = Utility.getInstance();
	
	public ArrayList AdministrativeReport(String departmentName,String payer,String patientCategory,String patientSource,String episodeType,String doctorName,String nursingStationDesc,String rateTypeDesc,String patientType,Date fromDate,Date toDate){
		ArrayList finalList					=	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
			try{
				session.beginTransaction();
				Query	query	=	 session.createSQLQuery("SELECT * FROM TABLE(FUN_STASTISTIC_REPORT(:departmentName,:payer,:patientCategory,:patientSource,:episodeType,:doctorName,:nursingStationDesc,:rateTypeDesc,:patientType,:fromDate,:toDate))");
				query.setParameter("departmentName", departmentName);
				query.setParameter("payer", payer);
				query.setParameter("patientCategory", patientCategory);
				query.setParameter("patientSource", patientSource);
				query.setParameter("episodeType", episodeType);
				query.setParameter("doctorName", doctorName);
				query.setParameter("nursingStationDesc", nursingStationDesc);
				query.setParameter("rateTypeDesc", rateTypeDesc);
				query.setParameter("patientType", patientType);
				query.setParameter("fromDate", fromDate);
				query.setParameter("toDate", tDate);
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

	public ArrayList Clinical(String departmentName,String payer,String patientCategory,String patientSource,String episodeType,String doctorName,String nursingStationDesc,String rateTypeDesc,String patientType,Date fromDate,Date toDate) {
		ArrayList finalList					=	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
			try{
				session.beginTransaction();
				Query	query	=	 session.createSQLQuery("SELECT * FROM TABLE(fun_stastistic_clnc_report(:departmentName,:payer,:patientCategory,:patientSource,:episodeType,:doctorName,:nursingStationDesc,:rateTypeDesc,:patientType,:fromDate,:toDate))");
				query.setParameter("departmentName", departmentName);
				query.setParameter("payer", payer);
				query.setParameter("patientCategory", patientCategory);
				query.setParameter("patientSource", patientSource);
				query.setParameter("episodeType", episodeType);
				query.setParameter("doctorName", doctorName);
				query.setParameter("nursingStationDesc", nursingStationDesc);
				query.setParameter("rateTypeDesc", rateTypeDesc);
				query.setParameter("patientType", patientType);
				query.setParameter("fromDate", fromDate);
				query.setParameter("toDate", tDate);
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