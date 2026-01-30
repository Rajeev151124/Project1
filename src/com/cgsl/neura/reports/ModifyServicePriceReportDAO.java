package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

public class ModifyServicePriceReportDAO {

	org.apache.log4j.Logger log	= Logger.getLogger(CanceledServiceReportDAO.class);
	Utility util = Utility.getInstance();
	SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());	
	public ArrayList getModifyServicePriceReport(Date fromDate,Date toDate,String serviceGroup){
		log.info("-----: getModifyServicePriceReport DAO Method :-----");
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
			StringBuffer queryBuf = new StringBuffer("select ep.patientDetailsTbl.patientId,"
					+ "concat(ep.patientDetailsTbl.firstName,concat(ep.patientDetailsTbl.lastName)),"
					+ "ep.episodeDetailsTbl.episodeId,"
					+ "ep.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpDesc,"
					+ "ep.msMatServiceHeaderSpTbl.materialDesc,"
					//+ "(select concat(ep.episodeDetailsTbl.empDetailsTbl.firstName,concat(' ',ep.episodeDetailsTbl.empDetailsTbl.middleName),concat(' ',ep.episodeDetailsTbl.empDetailsTbl.lastName)) from EpisodeServiceRenderedTbl eps where eps.serviceRenderedId=ep.serviceRenderedId),"
					+ "(select charge from MsServicePackRateTbl where ep.msServicePackRateTbl.servicePackRateId=servicePackRateId),"
					+ "ep.servicePrice,"
					+ "ep.deleteFlag,"
					+ "ep.updatedBy,"
					+ "ep.updatedDate from EpisodeServiceRenderedTbl ep where ep.captureFrom='Change Service Price' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and date(ep.updatedDate) >= '"+sdf.format(fromDate)+"' and date(ep.updatedDate) < '"+sdf.format(tDate)+"'");
				queryBuf.append(" order by date(ep.updatedDate) desc ");
			}
			log.info("--------"+ queryBuf);
			finalList = (ArrayList<Object[]>) session.createQuery(queryBuf.toString()).list();
			
			session.getTransaction().commit();
			log.info("list size-------"+finalList.size());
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
