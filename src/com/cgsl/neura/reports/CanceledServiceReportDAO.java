package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})

public class CanceledServiceReportDAO {

	org.apache.log4j.Logger log	= Logger.getLogger(CanceledServiceReportDAO.class);
	Utility util = Utility.getInstance();
	SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());	
	public ArrayList getCanceledServiceReport(Date fromDate,Date toDate,String serviceGroup){
		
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
			StringBuffer queryBuf = new StringBuffer("select ep.patientDetailsTbl.patientId,"
					+ "concat(ep.patientDetailsTbl.firstName,concat(ep.patientDetailsTbl.lastName)),"
					+ "ep.episodeDetailsTbl.episodeId,"
					+ "ep.generatedDate,ep.patientDetailsTbl.mobile,"
					+ "ep.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpDesc,"
					+ "ep.msMatServiceHeaderSpTbl.materialDesc,"
					+ "concat(ep.episodeDetailsTbl.empDetailsTbl.firstName,concat(' ',ep.episodeDetailsTbl.empDetailsTbl.lastName)),"
					//+ "(concat(ep.episodeDetailsTbl.empDetailsTbl.firstName,concat(' ',ep.episodeDetailsTbl.empDetailsTbl.middleName),concat(' ',ep.episodeDetailsTbl.empDetailsTbl.lastName))),"
					+ "ep.cancelledRemarks,"
					+ "ep.generatedBy,"
					+ "ep.cancelledDate,"
					+ "ep.cancelledByWhom from EpisodeServiceRenderedTbl ep where  ep.deleteFlag=0 ");
			if(serviceGroup!=null && serviceGroup.equalsIgnoreCase("radiology")){
				queryBuf.append(" and ep.masterMaterialGroupSpTbl.materialGroupSpId=38 ");
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and date(ep.cancelledDate) >= '"+sdf.format(fromDate)+"' and date(ep.cancelledDate) < '"+sdf.format(tDate)+"'");
			}			
			queryBuf.append(" order by ep.cancelledDate desc ");
			session.beginTransaction();
			finalList = (ArrayList<Object[]>) session.createQuery(queryBuf.toString()).list();
			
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
	
	public ArrayList getOTSurgeryReport(Date fromDate,Date toDate){
		
		ArrayList finalList = new ArrayList();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			StringBuffer queryBuf = new StringBuffer("select "
					+ "t.otWorklistTbl.otShedulingTbl.patientDetailsTbl.patientId,"
					+ "concat(t.otWorklistTbl.otShedulingTbl.patientDetailsTbl.firstName,concat(t.otWorklistTbl.otShedulingTbl.patientDetailsTbl.lastName)),"
					+ "concat(t.otWorklistTbl.otShedulingTbl.empDetailsTblBySurgeonId.firstName,concat(t.otWorklistTbl.otShedulingTbl.empDetailsTblBySurgeonId.lastName)),"
					+ "t.otWorklistTbl.otShedulingTbl.masterDepartmentTbl.departmentDesc,"
					+ "b.masterBedTbl.bedName,"
					+ "b.masterRateTypeTbl.rateTypeDesc, "
					+ "t.otWorklistTbl.otShedulingTbl.msMatServiceHeaderSpTbl.materialDesc,"
					+ "t.otWorklistTbl.otShedulingTbl.otRequestDetailsTbl.bookingType,"
					+ "t.otWorklistTbl.otShedulingTbl.startTime,"
					+ "t.patArrivedTat,"
					+ "t.checkInOrTat,"
					+ "t.otWorklistTbl.otShedulingTbl.startTime,"
					+ "t.otWorklistTbl.otShedulingTbl.endTime,"
					+ "t.otWorklistTbl.otShedulingTbl.status, "
					+"t.otWorklistTbl.otShedulingTbl.operationDate,e.msCustomerSpTbl.name1 "
					+ "from TurnAroundOtTbl t,BookBedTbl b, EpisodePayerPlanTbl e where t.otWorklistTbl.otShedulingTbl.episodeDetailsTbl.episodeId = b.episodeDetailsTbl.episodeId "
					+ "and t.otWorklistTbl.otShedulingTbl.episodeDetailsTbl.episodeId = e.episodeDetailsTbl.episodeId and t.otWorklistTbl.otShedulingTbl.patientDetailsTbl.patientId = e.patientDetailsTbl.patientId and e.activePayer=1");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and t.otWorklistTbl.otShedulingTbl.operationDate >= '"+sdf.format(fromDate)+"' and t.otWorklistTbl.otShedulingTbl.operationDate < '"+sdf.format(tDate)+"'");
			}			
			session.beginTransaction();
			finalList = (ArrayList)session.createQuery(queryBuf.toString()).list();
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
