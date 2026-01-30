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
public class LuxuryTaxReportDAO {

	org.apache.log4j.Logger log			=	Logger.getLogger(LuxuryTaxReportDAO.class);
	Utility util						=	Utility.getInstance();
	SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());	
	
	public ArrayList searchTax(Date fromDate,Date toDate){
		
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
			
			StringBuffer queryBuf = new StringBuffer("select l.patientDetailsTbl.patientId,l.patientDetailsTbl.firstName,l.patientDetailsTbl.lastName,l.episodeDetailsTbl.episodeId,l.msServicePackRateTbl.masterRateTypeTbl.rateTypeDesc,l.confirmedQty,l.servicePrice,l.luxuryTaxAmount,l.serviceAlias,l.generatedBy,l.generatedDate from EpisodeServiceRenderedTbl l where l.deleteFlag=1 and l.msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' and l.luxuryTaxAmount>0 and l.episodeDetailsTbl.status='close' ");
			
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and date(l.generatedDate) >= '"+sdf.format(fromDate)+"' and date(l.generatedDate) < '"+sdf.format(tDate)+"'");
			}			
			queryBuf.append(" order by l.generatedDate desc ");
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
	
}
