package com.cgsl.neura.canteenManagement;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CanteenMgmtItemTbl;
import com.cgsl.neura.bean.MasterCategoryTbl;
import com.cgsl.neura.bean.MasterItemCreationTbl;
import com.cgsl.neura.bean.MasterProductCategoryTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class CanteenManagementDAO {
	Utility util 				= 	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(CanteenManagementDAO.class);
	
	public EntityWithPageCount getCategoryList(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: getCategoryList Method :-----");
		List<MasterCategoryTbl> screeningList = 	null;
		int size	=	0;
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select categoryId,categoryDesc from MasterCategoryTbl ");
			
						
			Long listSize	=	(Long)session.createQuery(queryBuf.toString()).uniqueResult();
			if(listSize != null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(size);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterCategoryTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, size);
	}
	
	public ArrayList getCategoryList() {
		log.info("-----: getCategoryList Method :-----");
		ArrayList<MasterProductCategoryTbl> list              			 =   null;
		try{
			Session session  	=	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list =	 (ArrayList) session.createQuery("select productCategoryId,productCategoryDesc from MasterProductCategoryTbl ").list();
			 session.close();
			 } catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList getFavItemsForCanteen(String productCategoryId){
		//System.out.println("-------:searchBed:-------");
		ArrayList mainList				=	new ArrayList();
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
		//	List nurActivityList = session.createQuery("select nursingStationId,nursingStationDesc from MasterNursingStationTbl where masterFloorTbl.floorId="+vo.getFloorId()+" ").list();
			List nurActivityList = session.createQuery("select mic.itemId,mic.itemDesc from MasterItemCreationTbl mic where mic.masterProductCategoryTbl.productCategoryId='"+productCategoryId+"' and mic.isFavorite=1 ").list();
			Iterator nurIt = nurActivityList.iterator();
			while(nurIt.hasNext()){
				MasterItemCreationTbl mNurse = new MasterItemCreationTbl();
				Object[] nursingObj = (Object[])nurIt.next();
				mainList.add(nursingObj);
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return mainList;
	}
	
	public ArrayList displayHoldHdrRecords(String canteenMgmtHdrId) {
		log.info("-----: displayHoldHdrRecords Method :-----");
		ArrayList hdrList					=	null;
		Session session  				=	HibernateUtil.getSessionFactory().openSession();	
		try {
			session.beginTransaction();
			hdrList						=	(ArrayList)session.createQuery("from CanteenMgmtHeaderTbl where canteenMgmtHdrId='"+canteenMgmtHdrId+"'  order by canteenMgmtHdrId").list();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return hdrList;
	}
	public ArrayList displayHoldItemRecords(String canteenMgmtHdrId) {
		log.info("-----: displayHoldItemRecords Method :-----");
		ArrayList itemList					=	null;
		Session session  				=	HibernateUtil.getSessionFactory().openSession();	
		try {
			session.beginTransaction();
			itemList						=	(ArrayList)session.createQuery("from CanteenMgmtItemTbl where canteenMgmtHeaderTbl.canteenMgmtHdrId='"+canteenMgmtHdrId+"'  order by itemLineNumber").list();
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return itemList;
	}
	
	public ArrayList getCanteenItemRecords(String canteenMgmtHdrId,HttpServletRequest req) {
		log.info("-----: getCanteenItemRecords Method :-----");
		ArrayList itemList					=	null;
		Session session  				=	HibernateUtil.getSessionFactory().openSession();	
		try {
			session.beginTransaction();
			itemList						=	(ArrayList)session.createQuery("from CanteenMgmtItemTbl where canteenMgmtHeaderTbl.canteenMgmtHdrId='"+canteenMgmtHdrId+"' and availableForSaleFlag=1  order by itemLineNumber").list();
			req.setAttribute("itemList", itemList);
			session.getTransaction().commit();
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return itemList;
	}
	
	public EntityWithPageCount searchHoldRecordsSFS(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Method :-----");
		//List<CanteenMgmtHeaderTbl> screeningList = 	null;
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			/*StringBuffer queryBuf  		= 	new StringBuffer("select c.canteenMgmtHdrId,c.payMode,c.grandTotalAmt,c.isHold,(select c.masterCanteencustomerTbl.custmorName from CanteenMgmtHeaderTbl c,MasterCanteenCustomerTbl m where c.masterCanteencustomerTbl.customerId=m.customerId),c.masterCanteencustomerTbl.custmorName,c.holdBy,"
					+ "c.totalAmt,c.totalCgstAmt,c.totalSgstAmt from CanteenMgmtHeaderTbl c where c.isHold=1 ");*/
			StringBuffer queryBuf  		= 	new StringBuffer("from CanteenMgmtHeaderTbl c where c.isHold=1 and c.paymentFlag=0 and c.custPayFlag=0 order by c.canteenMgmtHdrId desc ");
			if(searchString!=null && !searchString.equals("")){
				//queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" and ((UPPER(c.canteenMgmtHdrId) like '%"+searchString+"%') or (UPPER(c.payMode) like '%"+searchString+"%')  )");
				firstClause 		= 	false;
			}			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by c.canteenMgmtHdrId "+sortDirection);
					break;
				case 2:
					queryBuf.append(" order by c.payMode "+sortDirection);
					break;
				default:
					queryBuf.append(" order by c.canteenMgmtHdrId asc");
					break;
			}
			
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(c.canteenMgmtHdrId) from CanteenMgmtHeaderTbl c where c.isHold=1 and c.paymentFlag=0 and c.custPayFlag=0 ");
			if(searchString!=null && !searchString.equals("")){
				//queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" and ((UPPER(c.canteenMgmtHdrId) like '%"+searchString+"%') or (UPPER(c.payMode) like '%"+searchString+"%')  )");
				firstClause1 		= 	false;
			}
			
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize != null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			//screeningList 	= 	(List<CanteenMgmtHeaderTbl>) qry.list();
			screeningList 	= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, size);
	}
	public EntityWithPageCount searchCustomerRecordsSFS(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: searchCustomerRecordsSFS Method :-----");
		//List<CanteenMgmtHeaderTbl> screeningList = 	null;
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			/*StringBuffer queryBuf  		= 	new StringBuffer("select c.canteenMgmtHdrId,c.payMode,c.grandTotalAmt,c.isHold,(select c.masterCanteencustomerTbl.custmorName from CanteenMgmtHeaderTbl c,MasterCanteenCustomerTbl m where c.masterCanteencustomerTbl.customerId=m.customerId),c.masterCanteencustomerTbl.custmorName,c.holdBy,"
					+ "c.totalAmt,c.totalCgstAmt,c.totalSgstAmt from CanteenMgmtHeaderTbl c where c.isHold=1 ");*/
			StringBuffer queryBuf  		= 	new StringBuffer("from CanteenMgmtHeaderTbl c where c.paymentFlag=1 and c.custPayFlag=0 and c.payMode='credit'  order by c.canteenMgmtHdrId desc");
			if(searchString!=null && !searchString.equals("")){
				//queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" and ((UPPER(c.canteenMgmtHdrId) like '%"+searchString+"%') or (UPPER(c.payMode) like '%"+searchString+"%')  )");
				firstClause 		= 	false;
			}			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by c.canteenMgmtHdrId "+sortDirection);
					break;
				case 2:
					queryBuf.append(" order by c.payMode "+sortDirection);
					break;
				default:
					queryBuf.append(" order by c.canteenMgmtHdrId asc");
					break;
			}
			
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(c.canteenMgmtHdrId) from CanteenMgmtHeaderTbl c where c.paymentFlag=1 and c.custPayFlag=0 and c.payMode='credit' ");
			if(searchString!=null && !searchString.equals("")){
				//queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" and ((UPPER(c.canteenMgmtHdrId) like '%"+searchString+"%') or (UPPER(c.payMode) like '%"+searchString+"%')  )");
				firstClause1 		= 	false;
			}
			
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize != null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			//screeningList 	= 	(List<CanteenMgmtHeaderTbl>) qry.list();
			screeningList 	= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, size);
	}
	public EntityWithPageCount searchCancelBillSFS(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Method :-----");
		//List<CanteenMgmtHeaderTbl> screeningList = 	null;
		SimpleDateFormat sdf					=	new SimpleDateFormat(util.getDateFormat());
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
			
		}
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			/*StringBuffer queryBuf  		= 	new StringBuffer("select c.canteenMgmtHdrId,c.payMode,c.grandTotalAmt,c.isHold,(select c.masterCanteencustomerTbl.custmorName from CanteenMgmtHeaderTbl c,MasterCanteenCustomerTbl m where c.masterCanteencustomerTbl.customerId=m.customerId),c.masterCanteencustomerTbl.custmorName,c.holdBy,"
					+ "c.totalAmt,c.totalCgstAmt,c.totalSgstAmt from CanteenMgmtHeaderTbl c where c.isHold=1 ");*/
			StringBuffer queryBuf  		= 	new StringBuffer("from CanteenMgmtHeaderTbl c where c.paymentFlag=1 and c.isCancel=0 and c.isReturn=0 and c.custPayFlag=0  order by canteenMgmtHdrId desc ");
			
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and Date(c.generatedDateTime) >= '"+sdf.format(fromDate)+"' and Date(c.generatedDateTime) < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				//queryBuf.append(firstClause ? " where " : " and ");
				//queryBuf.append(" and (UPPER(c.canteenMgmtHdrId) like '%"+searchString+"%')");
				queryBuf.append(" and ((UPPER(c.canteenMgmtHdrId) like '%"+searchString+"%') or (UPPER(c.payMode) like '%"+searchString+"%')  )");
				firstClause 		= 	false;
			}			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by c.canteenMgmtHdrId "+sortDirection);
					break;
				case 2:
					queryBuf.append(" order by c.payMode "+sortDirection);
					break;
				default:
					queryBuf.append(" order by c.canteenMgmtHdrId asc");
					break;
			}
			
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(c.canteenMgmtHdrId) from CanteenMgmtHeaderTbl c where c.paymentFlag=1 and c.isCancel=0 and c.custPayFlag=0 ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and Date(c.generatedDateTime) >= '"+sdf.format(fromDate)+"' and Date(c.generatedDateTime) < '"+sdf.format(tDate)+"'");
			}
			
			if(searchString!=null && !searchString.equals("")){
				//queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" and ((UPPER(c.canteenMgmtHdrId) like '%"+searchString+"%') or (UPPER(c.payMode) like '%"+searchString+"%')  )");
				firstClause1 		= 	false;
			}
			
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize != null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			//screeningList 	= 	(List<CanteenMgmtHeaderTbl>) qry.list();
			screeningList 	= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, size);
	}
	
	public EntityWithPageCount searchReturnBillSFS(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Method :-----");
		//List<CanteenMgmtHeaderTbl> screeningList = 	null;
		List<Object[]> screeningList = 	null;
		int size	=	0;
		Session session							=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			/*StringBuffer queryBuf  		= 	new StringBuffer("select c.canteenMgmtHdrId,c.payMode,c.grandTotalAmt,c.isHold,(select c.masterCanteencustomerTbl.custmorName from CanteenMgmtHeaderTbl c,MasterCanteenCustomerTbl m where c.masterCanteencustomerTbl.customerId=m.customerId),c.masterCanteencustomerTbl.custmorName,c.holdBy,"
					+ "c.totalAmt,c.totalCgstAmt,c.totalSgstAmt from CanteenMgmtHeaderTbl c where c.isHold=1 ");*/
			//StringBuffer queryBuf  		= 	new StringBuffer("from CanteenMgmtHeaderTbl c where c.paymentFlag=1 and c.isCancel=0 and c.isReturn=0 and c.isReturn=0");
			StringBuffer queryBuf  		= 	new StringBuffer("from CanteenMgmtHeaderTbl c where c.paymentFlag=1 and c.isCancel=0 and c.isReturn=0 and c.custPayFlag=0 order by c.canteenMgmtHdrId desc ");
			if(searchString!=null && !searchString.equals("")){
				//queryBuf.append(firstClause ? " where " : " and ");
			//	queryBuf.append(" and (UPPER(c.canteenMgmtHdrId) like '%"+searchString+"%')");
				queryBuf.append(" and ((UPPER(c.canteenMgmtHdrId) like '%"+searchString+"%') or (UPPER(c.payMode) like '%"+searchString+"%')  )");
				firstClause 		= 	false;
			}			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by c.canteenMgmtHdrId "+sortDirection);
					break;
				case 2:
					queryBuf.append(" order by c.payMode "+sortDirection);
					break;
				default:
					queryBuf.append(" order by c.canteenMgmtHdrId asc");
					break;
			}
			
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(c.canteenMgmtHdrId) from CanteenMgmtHeaderTbl c where c.paymentFlag=1 and c.isCancel=0 and c.isReturn=0 and c.custPayFlag=0 ");
			if(searchString!=null && !searchString.equals("")){
				//queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" and ((UPPER(c.canteenMgmtHdrId) like '%"+searchString+"%') or (UPPER(c.payMode) like '%"+searchString+"%')  )");
				firstClause1 		= 	false;
			}
			
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize != null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			//screeningList 	= 	(List<CanteenMgmtHeaderTbl>) qry.list();
			screeningList 	= 	(List<Object[]>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, size);
	}
	
	/**
	 * author venkatesham 
	 * @return integer
	 */
	public Integer getCurrentTokenNumber() {
		log.info(" -- start getCurrentTokenNumber for canteen method Excution -- ");
		Integer currentTokenNo		=	0;
		try {
			Session session  	=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String qry       	=   "select max(tokenNo) from CanteenMgmtHeaderTbl where date(generatedDateTime) = '"+util.getCurrentServerDate()+"'";
			Query query         =  	session.createQuery(qry);
			currentTokenNo				=	(Integer)query.uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			 
			log.error(e);
		}
		return currentTokenNo;
	}
}
