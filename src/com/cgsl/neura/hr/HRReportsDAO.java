package com.cgsl.neura.hr;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.reports.PharmacyReportsDAO;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes","unlikely-arg-type"})
public class HRReportsDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(PharmacyReportsDAO.class);
	Utility util						=	Utility.getInstance();
	
	
	public ArrayList searchESIReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();			
		}
		try{
			session.beginTransaction();
			boolean firstClause 		= 	true;			
			StringBuffer queryBuf  		= 	new StringBuffer("select e.employeeProfDetailsTbl.employeeId,e.employeeProfDetailsTbl.firstName,e.employeeProfDetailsTbl.lastName,e.employeeProfDetailsTbl.esiNo,(select es.monCtc from  EmpSalaryDetailsTbl es where es.employeeProfDetailsTbl.employeeId=e.employeeProfDetailsTbl.employeeId),e.presentDays,e.generatedDate,e.generatedBy from EmpMonthAttendanceTbl e" );
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and "); 
				queryBuf.append("e.generatedDate >='"+sdf.format(fromDate)+"' and e.generatedDate <= '"+sdf.format(tDate)+"'");
				firstClause 		= 	false;
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchKYCReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();			
		}
		try{
			session.beginTransaction();
			boolean firstClause 		= 	true;			
			StringBuffer queryBuf  		= 	new StringBuffer("select e.employeeProfDetailsTbl.employeeId,e.employeeProfDetailsTbl.firstName,e.employeeProfDetailsTbl.lastName,e.employeeProfDetailsTbl.bankAc,e.aadharNo,e.employeeProfDetailsTbl.panNo,(select epd.birthDate from EmployeePersonalDetailsTbl epd where epd.employeeProfDetailsTbl.employeeId=e.employeeProfDetailsTbl.employeeId),e.generatedBy,e.generatedDate from EmployeeContactDetailsTbl e" );
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and "); 
				queryBuf.append("e.generatedDate >='"+sdf.format(fromDate)+"' and e.generatedDate <= '"+sdf.format(tDate)+"'");
				firstClause 		= 	false;
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchProbationListReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();			
		}
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.employeeId,e.firstName,e.lastName,e.masterHrDepartmentTbl.deptHrDesc,e.dateOfJoining,e.dateOfConfirmation,e.generatedBy,e.generatedDate from  EmployeeProfDetailsTbl e where e.masterHrEmpTypeTbl.empHrId='1001' " );
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append("and  e.generatedDate >='"+sdf.format(fromDate)+"' and e.generatedDate <= '"+sdf.format(tDate)+"'");
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchEPFReportReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();			
		}
		try{
			session.beginTransaction();
			boolean firstClause 		= 	true;			
			StringBuffer queryBuf  		= 	new StringBuffer("select e.employeeProfDetailsTbl.employeeId,e.employeeProfDetailsTbl.firstName,e.employeeProfDetailsTbl.lastName,e.employeeProfDetailsTbl.pfNo,e.employeeProfDetailsTbl.uan,e.basicSalary,e.generatedBy,generatedDate from EmpSalaryDetailsTbl e" );
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and "); 
				queryBuf.append("e.generatedDate >='"+sdf.format(fromDate)+"' and e.generatedDate <= '"+sdf.format(tDate)+"'");
				firstClause 		= 	false;
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	public ArrayList searchIncrementListReport(Date fromDate,Date toDate){
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();			
		}
		try{
			session.beginTransaction();
			boolean firstClause 		= 	true;			
			StringBuffer queryBuf  		= 	new StringBuffer("select e.employeeId,e.firstName,e.lastName,e.dateOfJoining,e.incrementDt,e.generatedBy,e.generatedDate from EmployeeProfDetailsTbl e" );
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and "); 
				queryBuf.append("e.generatedDate >='"+sdf.format(fromDate)+"' and e.generatedDate <= '"+sdf.format(tDate)+"'");
				firstClause 		= 	false;
			}
			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchPaySheetReport(Date fromDate,Date toDate) {
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);			
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(hr_report('"+S1+"','"+S2+"'))");
			
			list = (ArrayList) query.list();
			session.getTransaction().commit();
		}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	public ArrayList searchNetSalaryReportReport(Date fromDate,Date toDate) {
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);			
		}
		try{
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
			  S1		=	sdf.format(fromDate);
			  S2		=	sdf.format(toDate);
			  Query query = session.createSQLQuery("select * from table(hr_net_salary_report('"+S1+"','"+S2+"'))");
			  list = (ArrayList) query.list();
			  session.getTransaction().commit();
		}
		}catch(Exception e){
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
