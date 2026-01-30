package com.cgsl.neura.inventory;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

public class ItemWiseStoreDAOction extends DispatchAction { 
	org.apache.log4j.Logger log			=	Logger.getLogger(ItemWiseStoreDAOction.class);
	Utility util						=	Utility.getInstance();
	
	@SuppressWarnings("rawtypes")
	public ArrayList Report(Date fromDate,Date toDate,String fromStore,String toStore){			
		ArrayList list					=	new ArrayList();
		SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		try{
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
				//log.info("*****toDate*****"+tDate);
			}
			session.beginTransaction();
			String start_date="";
			String end_date="";
			if(fromDate!=null && toDate!=null){
				start_date		=	sdf.format(fromDate);
				end_date		=	sdf.format(toDate);
				Query query = session.createSQLQuery("select * from table(item_wise_storetostore_transfer_report('"+start_date+"','"+end_date+"','"+fromStore+"','"+toStore+"'))");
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

