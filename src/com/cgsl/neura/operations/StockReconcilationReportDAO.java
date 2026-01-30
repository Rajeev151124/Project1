package com.cgsl.neura.operations;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.StockReconciliation;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.reports.FrontOfficeReportsDAO;
import com.cgsl.neura.utility.Utility;

public class StockReconcilationReportDAO {
	org.apache.log4j.Logger log			=	Logger.getLogger(FrontOfficeReportsDAO.class);
	Utility util						=	Utility.getInstance();

	@SuppressWarnings("unchecked")
	public ArrayList<StockReconciliation> bmwReqReport(Date fromDate,Date toDate,String storeId,Integer locId,Integer locId1,Integer userLocId,Integer isAdmin,Integer locationSize,String masterLocationListSize){
		
		//SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		ArrayList<StockReconciliation> list	=	 null;
		Session session = null;
		
		session 	= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{	
			session.beginTransaction();
			StringBuffer queryBuf	=	new StringBuffer(" from StockReconciliation p where p.approvalFlag=1 and storeId='"+storeId +"' ");
			 if(isAdmin != null && isAdmin!=0){//super admin
				  if(locationSize==(Integer.parseInt(masterLocationListSize))){//locations equal
				   	  queryBuf.append(" and p.locationId in ('"+locId+"','"+locId1+"') ");
		    	  }else if(locationSize!=(Integer.parseInt(masterLocationListSize))){//locations not equal
					  queryBuf.append(" and p.locationId = '"+locId+"' ");
		    	  }
				}else{
		    		queryBuf.append(" and p.locationId = '"+userLocId+"' ");
		    	}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and p.generatedDate>= '"+sdf.format(fromDate)+"' and p.generatedDate< '"+sdf.format(tDate)+"'");
			}
			list		=	(ArrayList<StockReconciliation>)session.createQuery(queryBuf.toString()).list();
			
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
