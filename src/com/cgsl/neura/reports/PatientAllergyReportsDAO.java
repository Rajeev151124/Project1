package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AllergyDetailsTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

public class PatientAllergyReportsDAO {
	//org.apache.log4j.Logger log			=	Logger.getLogger(ExternalReferraltoDoctorReportDAO.class);
	Utility util						=	Utility.getInstance();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	public ArrayList<AllergyDetailsTbl> patAllergyReport(Date fromDate,Date toDate){
		
		ArrayList<AllergyDetailsTbl> list	=	 null;
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		try{	
			Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			session.beginTransaction();
			boolean firstClause 		= 	true;
			 StringBuffer queryBuf	=	new StringBuffer(" from AllergyDetailsTbl a where ");
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append("a.recordedDate >= '"+sdf.format(fromDate)+"' and a.recordedDate < '"+sdf.format(tDate)+"'");
				}
				Query qry	=	session.createQuery(queryBuf.toString());
				list = (ArrayList<AllergyDetailsTbl>) qry.list();	
				session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			//log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return list;
	}
}
