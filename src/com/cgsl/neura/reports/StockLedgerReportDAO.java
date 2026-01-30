package com.cgsl.neura.reports;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes","unlikely-arg-type"})
public class StockLedgerReportDAO {

	org.apache.log4j.Logger log			=	Logger.getLogger(StockLedgerReportDAO.class);
	Utility util						=	Utility.getInstance();
	
	public ArrayList getstockLedgerReport(Date fromDate,Date toDate,String storeId,String material){			
		
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				
			}
			session.beginTransaction();
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(product_ledger_new_report('"+S1+"','"+S2+"','"+material+"',"+storeId+"))"); 
									
			list = (ArrayList) query.list();
			session.getTransaction().commit();
			}
		}
		catch(Exception e){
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
