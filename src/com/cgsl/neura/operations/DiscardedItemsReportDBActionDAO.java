package com.cgsl.neura.operations;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DiscardItemsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

public class DiscardedItemsReportDBActionDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(DiscardedItemsReportDBActionDAO.class);
	Utility util						=	Utility.getInstance();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	@SuppressWarnings("unchecked")
	public ArrayList<DiscardItemsTbl> discardedItemsReport(Date fromDate,Date toDate,Integer locId,Integer locId1,Integer userLocId,Integer isAdmin,Integer locationSize,String masterLocationListSize,Integer store,String discardMethod){
		
		ArrayList<DiscardItemsTbl> list	=	 null;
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
			 StringBuffer queryBuf	=	new StringBuffer(" from DiscardItemsTbl p where p.aprrovalFlag='1'");
			 
			 if(isAdmin!=0){//super admin
				  if(locationSize==(Integer.parseInt(masterLocationListSize))){//locations equal
				   	  queryBuf.append(" and p.masterLocationTbl.locationId in ('"+locId+"','"+locId1+"') ");
		    	  }else if(locationSize!=(Integer.parseInt(masterLocationListSize))){//locations not equal
					  queryBuf.append(" and p.masterLocationTbl.locationId = '"+locId+"' ");
		    	  }
				}else{
		    		queryBuf.append(" and p.masterLocationTbl.locationId = '"+userLocId+"' ");
		    	}
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					queryBuf.append(" and p.generatedDate >= '"+sdf.format(fromDate)+"' and p.generatedDate < '"+sdf.format(tDate)+"'");
				}
				if(store !=null && store>0){
					queryBuf.append(" and p.storeId = '"+store+"' ");
				}
				if(discardMethod !=null && !discardMethod.equals("")){
					queryBuf.append(" and p.discardMethod = '"+discardMethod+"' ");
				}
				Query qry	=	session.createQuery(queryBuf.toString());
				list = (ArrayList<DiscardItemsTbl>) qry.list();	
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
}
