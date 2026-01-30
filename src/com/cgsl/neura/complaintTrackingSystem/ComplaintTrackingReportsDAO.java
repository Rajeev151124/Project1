package com.cgsl.neura.complaintTrackingSystem;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

public class ComplaintTrackingReportsDAO {
	org.apache.log4j.Logger log	= Logger.getLogger(ComplaintTrackingReportsDAO.class);
	Utility util = Utility.getInstance();
	SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public ArrayList getComplaintGivenBetweenPeriodOfTime(Date fromDate,Date toDate){
		log.info("-----: getComplaintGivenBetweenPeriodOfTime DAO Method :-----");
		ArrayList<Object[]> finalList = new ArrayList<Object[]>();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer("select c.complaintNo,c.complaintDesc,c.fromDeptId.departmentDesc,c.toDeptId.departmentDesc,c.complaintGivenBy,c.complaintDateTime,c.resolvedDateTime,c.tatDiff,c.remarks,c.status,c.statusRemarks,c.updatedBy,c.updateDateTime,c.inprocessBy,c.pendingBy,c.pendingWithVendorBy,c.closeBy from ComplaintRecordingTbl c where c.status in('Open','Close','In Process','Pending','Pending With Vendor') ");
			 
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ");
				queryBuf.append(" c.generatedDate >= '"+sdf.format(fromDate)+"' and  c.generatedDate <= '"+sdf.format(toDate)+"'");
			}
			  queryBuf.append(" order by c.complaintNo  desc ");
			finalList = (ArrayList<Object[]>) session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.clear();session.close();}
		}
		return finalList;
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public ArrayList getBioMedicalReport(Date fromDate,Date toDate){
		log.info("-----: getBioMedicalReport DAO Method :-----");
		ArrayList<Object[]> finalList = new ArrayList<Object[]>();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer("select c.complaintNo,c.complaintDesc,c.fromDeptId.departmentDesc,c.toDeptId.departmentDesc,c.equipmentName,c.complaintGivenBy,c.complaintDateTime,c.resolvedDateTime,c.tatDiff,c.status,c.remarks,c.statusRemarks from ComplaintRecordingTbl c where c.toDeptId.deptId='1208' and c.status in('Open','Close','In Process','Pending','Pending With Vendor') ");
			 queryBuf.append(" and ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" c.generatedDate >= '"+sdf.format(fromDate)+"' and  c.generatedDate <= '"+sdf.format(toDate)+"'");
			}
			 queryBuf.append(" order by c.complaintNo  desc ");
			finalList = (ArrayList<Object[]>) session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.clear();session.close();}
		}
		return finalList;
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public ArrayList getComplaintCancelledReport(Date fromDate,Date toDate){
		log.info("-----: getComplaintCancelledReport DAO Method :-----");
		ArrayList<Object[]> finalList = new ArrayList<Object[]>();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer("select c.complaintNo,c.complaintDesc,c.fromDeptId.departmentDesc,c.toDeptId.departmentDesc,c.equipmentName,c.complaintGivenBy,c.complaintDateTime,c.status,c.cancelledBy,c.cancelledDate,c.cancelledRemarks from ComplaintRecordingTbl c where c.status='Cancel' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ");
				queryBuf.append(" c.complaintCancelDate >= '"+sdf.format(fromDate)+"' and c.complaintCancelDate <= '"+sdf.format(toDate)+"'");
			}
			 queryBuf.append(" order by c.complaintNo  desc ");
			finalList = (ArrayList<Object[]>) session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.clear();session.close();}
		}
		return finalList;
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public ArrayList getPMSSchedulingReport(Date fromDate,Date toDate){
		log.info("-----: getPMSSchedulingReport DAO Method :-----");
		ArrayList<Object[]> finalList = new ArrayList<Object[]>();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer("select c.equipmentCode,c.equipmentDesc,c.model,c.serialNo,c.manufacturer,c.dealer,c.pmsSchedule,c.pmsStatus,c.scheduleOpenDateTime,c.scheduleBy,c.updatedBy,c.updateDatetime,c.cancelBy,c.cancelRemarks,c.cancelDate,c.pmsId from PmsDetailsTbl c where c.pmsStatus in('Opened','opened','Cancel') ");
			 queryBuf.append(" and ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" c.generatedDate >= '"+sdf.format(fromDate)+"' and  c.generatedDate <= '"+sdf.format(toDate)+"'");
			}
			 queryBuf.append(" order by c.pmsId  desc ");
			finalList = (ArrayList<Object[]>) session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.clear();session.close();}
		}
		return finalList;
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public ArrayList getPMSServiceReport(Date fromDate,Date toDate){
		log.info("-----: getPMSServiceReport DAO Method :-----");
		ArrayList<Object[]> finalList = new ArrayList<Object[]>();
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer("select c.equipmentCode,c.equipmentDesc,c.model,c.serialNo,c.pmsSchedule,c.pmsStatus,c.remarks,c.accessoriesUsed,c.sparesReplaced,c.consumablesUsed,c.downTimeTaken,c.serviceDoneBy,c.pmsId from PmsDetailsTbl c where c.pmsStatus in('Open','Close','Cancel','Cancelled','In Process','Pending','Completed') ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ");
				queryBuf.append(" c.pmsDate >= '"+sdf.format(fromDate)+"' and  c.pmsDate <= '"+sdf.format(toDate)+"'");
			}
			 queryBuf.append(" order by c.pmsId  desc ");
			finalList = (ArrayList<Object[]>) session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.clear();session.close();}
		}
		return finalList;
	}
	
	
}
