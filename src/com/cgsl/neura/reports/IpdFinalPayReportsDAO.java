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
public class IpdFinalPayReportsDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(IpdFinalPayReportsDAO.class);
	Utility util						=	Utility.getInstance();
	SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
	public ArrayList<Object[]> dailyWiseIpdFinalReport(Date fromDate,Date toDate){
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList<Object[]> list = null;
		try {
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				String S1 =	sdf.format(fromDate);
				String S2 = sdf.format(toDate);
				session.beginTransaction();
				list = (ArrayList)session.createSQLQuery("select * from table(ipd_final_rpt('"+S1+"','"+S2+"'))").list();
				session.getTransaction().commit();
			}
			
		} catch(Exception e){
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
