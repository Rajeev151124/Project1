package com.cgsl.neura.bioMedicalWasteManagement;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.reports.FrontOfficeReportsDAO;
import com.cgsl.neura.utility.Utility;

public class BMWReportDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(FrontOfficeReportsDAO.class);
	Utility util						=	Utility.getInstance();
	@SuppressWarnings("rawtypes")
	public ArrayList bmwReport(Date fromDate,Date toDate, String color){
		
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
			StringBuffer queryBuf  		= 	new StringBuffer("from BMWDispensingTbl p ");		
			
			if (fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			    queryBuf.append(firstClause ? " where " : " and ");
			    queryBuf.append(" p.collectedDateTime >= :fromDate and p.collectedDateTime < :toDate");
			    firstClause = false;
			}

			if (color != null && !color.equals("")) {
			    queryBuf.append(firstClause ? " where " : " and ");
			    queryBuf.append(" p.color = :color");
			    firstClause = false;
			}

			Query qry = session.createQuery(queryBuf.toString());
			if (fromDate != null && toDate != null) {
			    qry.setParameter("fromDate", fromDate);
			    qry.setParameter("toDate", tDate);
			}
			if (color != null && !color.equals("")) {
			    qry.setParameter("color", color);
			}
			list = (ArrayList) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
}
