package com.cgsl.neura.canteenManagement;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.CanteenMgmtHeaderTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.reports.IntransitReportDAO;
import com.cgsl.neura.utility.Utility;

	public class CanteenMgmtReportsDAO {
		
		org.apache.log4j.Logger log	= Logger.getLogger(CanteenCustomerDBAction.class);
		IntransitReportDAO dao = new IntransitReportDAO();
		Utility util = Utility.getInstance();
		SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
		
		//scroll report
		@SuppressWarnings("unchecked")
		public ArrayList getScrollReportData(Date fromDate,Date toDate,String userName,Date fromDateAndTime,Date toDateAndTime){
			log.info("-----:  getScrollReportData Method :-----");
			ArrayList<CanteenMgmtHeaderTbl> 	list		=	null;
			
			SimpleDateFormat		sdf	=	new SimpleDateFormat(util.getDateFormat());
			//SimpleDateFormat		sdf1=	new SimpleDateFormat("dd-MMM-yy hh:mm:ss aa");//2015-05-09 19:09:51.0
			SimpleDateFormat		sdf1=	new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");//2015-05-09 19:09:51.0
			SimpleDateFormat		sdf2=	new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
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
				//self payment
				StringBuffer queryBuf  		= 	new StringBuffer("from CanteenMgmtHeaderTbl p where  p.generatedBy like '"+userName+"'");
				if(fromDateAndTime!=null && toDateAndTime!=null){
					queryBuf.append(" and p.generatedDateTime >= '"+sdf2.format(fromDateAndTime)+"' and p.generatedDateTime < '"+sdf2.format(toDateAndTime)+"'");
				}else if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("") ) {
					queryBuf.append(" and p.generatedDateTime >= '"+sdf2.format(fromDate)+"' and p.generatedDateTime < '"+sdf2.format(toDate)+"'");
				}
				list	 =	(ArrayList<CanteenMgmtHeaderTbl>) session.createQuery(queryBuf.toString()).list();
				
			}catch(Exception e){
				e.printStackTrace();
			}
			finally {
		         if(session.isOpen()){session.close();}               
				}
			return list;
		}
	

		
		//item wise reports
		@SuppressWarnings({ "unchecked", "rawtypes" })
		public ArrayList searchReport(Date fromDate, Date toDate){
			log.info("-----: searchReport DAO Method :-----");
			ArrayList<Object[]> finalList = new ArrayList<Object[]>();
			java.util.Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				 StringBuffer queryBuf = new StringBuffer("select m.canteenMgmtHeaderTbl.canteenMgmtHdrId,"
							+"m.masterItemCreationTbl.itemId,"
							+ "m.masterItemCreationTbl.itemDesc,"
							+ "m.masterItemCreationTbl.masterProductCategoryTbl.productCategoryDesc,"
							+ "m.masterItemCreationTbl.masterUnitTbl.unitDesc,"
							+ "m.masterItemCreationTbl.price,"
							+ "m.qty,"
							//+ "m.canteenMgmtHeaderTbl.totalCgstAmt,"
							//+ "m.canteenMgmtHeaderTbl.totalSgstAmt,"
							//+ "m.canteenMgmtHeaderTbl.totalAmt,"
							//+ "m.canteenMgmtHeaderTbl.grandTotalAmt,"
							+ "m.itemWiseDiscountAmt,"
							+ "(m.qty*m.masterItemCreationTbl.price)-(m.itemWiseDiscountAmt),"
							+ "m.canteenMgmtHeaderTbl.generatedBy,"
				            + "m.canteenMgmtHeaderTbl.generatedDateTime from CanteenMgmtItemTbl m where   m.canteenMgmtHeaderTbl.paymentFlag ='1'");
	                
	                if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
	    				queryBuf.append(" and  date(m.canteenMgmtHeaderTbl.generatedDateTime) >= '"+sdf.format(fromDate)+"' and date(m.canteenMgmtHeaderTbl.generatedDateTime) < '"+sdf.format(tDate)+"' order by m.canteenMgmtHeaderTbl.canteenMgmtHdrId ");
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
		
		
//refund reports
		@SuppressWarnings({ "unchecked", "rawtypes" })
		public ArrayList searchReport1(Date fromDate, Date toDate){
			log.info("-----: refund report  Method :-----");
			ArrayList<Object[]> finalList = new ArrayList<Object[]>();
			java.util.Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				 StringBuffer queryBuf = new StringBuffer("select m.canteenMgmtHeaderTbl.canteenMgmtHdrId,"
							+"m.masterItemCreationTbl.itemId,"
							+ "m.masterItemCreationTbl.itemDesc,"
							+ "m.masterItemCreationTbl.masterProductCategoryTbl.productCategoryDesc,"
							+ "m.masterItemCreationTbl.masterUnitTbl.unitDesc,"
							+ "m.masterItemCreationTbl.price,"
							+ "m.returnQty,"
							//+ "m.canteenMgmtHeaderTbl.totalCgstAmt,"
							//+ "m.canteenMgmtHeaderTbl.totalSgstAmt,"
							//+ "m.canteenMgmtHeaderTbl.totalAmt,"
							//+ "m.canteenMgmtHeaderTbl.grandTotalAmt,"	(m.masterItemCreationTbl.price*m.returnQty)-(m.itemWiseDiscountAmt),
							+ "(m.masterItemCreationTbl.price*m.returnQty)-(m.itemWiseRetDiscountAmt),"
							+ "m.canteenMgmtHeaderTbl.generatedBy,"
				            + "m.canteenMgmtHeaderTbl.generatedDateTime from CanteenMgmtItemTbl m where (m.refundFlag ='1' or m.canteenMgmtHeaderTbl.isCancel=1)");
	                
	                if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
	    				queryBuf.append(" and  date(m.canteenMgmtHeaderTbl.generatedDateTime) >= '"+sdf.format(fromDate)+"' and date(m.canteenMgmtHeaderTbl.generatedDateTime) < '"+sdf.format(tDate)+"' order by m.canteenMgmtHeaderTbl.canteenMgmtHdrId ");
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
		
	// invoice sale reports
		@SuppressWarnings({ "unchecked", "rawtypes" })
		public ArrayList searchReport2(Date fromDate, Date toDate){
			log.info("-----: searchReport DAO Method :-----");
			ArrayList<Object[]> finalList = new ArrayList<Object[]>();
			java.util.Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				 StringBuffer queryBuf = new StringBuffer("select m.canteenMgmtHdrId,"	//0
							+"m.payMode,"		//1
							//+"m.totalAmt,"
							//+"m.totalCgstAmt,"
							//+"m.totalSgstAmt,"
							+"m.disAmt,"		//2
							+"m.refundAmt,"		//3
							//+"COALESCE(m.grandTotalAmt,0)+COALESCE(m.disAmt,0),"
							//+"(m.grandTotalAmt)+(m.disAmt),"		//commenting
							+"m.grandTotalAmt,"	//4=4+2
							+"m.payStatus,"     //5
							//+"COALESCE(m.grandTotalAmt+m.disAmt,0)-COALESCE(m.disAmt,0)-COALESCE(m.refundAmt,0),"
							//+"(m.grandTotalAmt)-(m.refundAmt),"	//6=4-3
							//+"COALESCE(m.grandTotalAmt,0)-COALESCE(m.refundAmt,0),"
							+"m.generatedBy,"	//7
				            + "m.generatedDateTime from CanteenMgmtHeaderTbl m where m.paymentFlag ='1'");	//8
	                
	                if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
	    				queryBuf.append(" and  date(m.generatedDateTime) >= '"+sdf.format(fromDate)+"' and date(m.generatedDateTime) < '"+sdf.format(tDate)+"' order by m.canteenMgmtHdrId ");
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
		
//Customer wise credit report
		@SuppressWarnings({ "unchecked", "rawtypes" })
		public ArrayList searchReport3(Date fromDate, Date toDate){
			log.info("-----: searchReport DAO Method :-----");
			ArrayList<Object[]> finalList = new ArrayList<Object[]>();
			java.util.Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				 StringBuffer queryBuf = new StringBuffer("select m.canteenMgmtHeaderTbl.canteenMgmtHdrId,"
							+"m.masterItemCreationTbl.itemId,"
							+ "m.masterItemCreationTbl.itemDesc,"
							+ "m.masterItemCreationTbl.masterProductCategoryTbl.productCategoryDesc,"
							+ "m.masterItemCreationTbl.masterUnitTbl.unitDesc,"
							+ "m.masterItemCreationTbl.price,"
							+ "m.qty,"
							//+ "m.canteenMgmtHeaderTbl.totalCgstAmt,"
							//+ "m.canteenMgmtHeaderTbl.totalSgstAmt,"
							//+ "m.canteenMgmtHeaderTbl.totalAmt,"
							//+ "m.canteenMgmtHeaderTbl.grandTotalAmt,"
							+ "m.canteenMgmtHeaderTbl.refundAmt,"
							+ "m.canteenMgmtHeaderTbl.payMode,"
							+ "m.canteenMgmtHeaderTbl.payStatus,"
							+ "m.canteenMgmtHeaderTbl.masterCanteencustomerTbl.custmorName,"
							+ "m.masterItemCreationTbl.price*m.qty,"
							+ "m.itemWiseDiscountAmt,"
							+ "m.canteenMgmtHeaderTbl.generatedBy,"
				            + "m.canteenMgmtHeaderTbl.generatedDateTime from CanteenMgmtItemTbl m where   m.canteenMgmtHeaderTbl.payMode ='credit' ");
	                
	                if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
	    				queryBuf.append(" and  date(m.canteenMgmtHeaderTbl.generatedDateTime) >= '"+sdf.format(fromDate)+"' and date(m.canteenMgmtHeaderTbl.generatedDateTime) < '"+sdf.format(tDate)+"' order by m.canteenMgmtHeaderTbl.canteenMgmtHdrId ");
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
