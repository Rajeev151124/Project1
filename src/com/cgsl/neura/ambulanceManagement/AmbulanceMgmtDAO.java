package com.cgsl.neura.ambulanceManagement;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import com.cgsl.neura.bean.AmbulanceFuelRefillingTbl;
import com.cgsl.neura.bean.AmbulanceServiceManagementTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.hrBean.TrainingCardTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class AmbulanceMgmtDAO {

	org.apache.log4j.Logger log	=	Logger.getLogger(AmbulanceMgmtDAO.class);
	Utility util						=	Utility.getInstance();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	
	/*public EntityWithPageCount searchAfr(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		Date date = new Date();
		List<AmbulanceFuelRefillingTbl> screeningList = 	null;
		int size	=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session     	= 	HibernateUtil.getSessionFactory().openSession();
		try{		
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from AmbulanceFuelRefillingTbl a where '"+sdf.format(date)+"' <= "+util.getDateFunction()+"(a.generatedDateTime) ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and "+util.getDateFunction()+"(a.generatedDateTime) >= '"+sdf.format(fromDate)+"' and "+util.getDateFunction()+"(a.generatedDateTime) < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" (UPPER(a.refillDate) like '%"+searchString+"%')");
			
			}
			
			switch(sortColumn) {
			case 1:
		    	String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			    queryBuf.append(" order by a.generatedDateTime "+sortD+"");
			    break;    
			    case 2:
				    queryBuf.append(" order by a.refillDate "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by a.openingKms "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by a.closingKms "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by a.totalKms "+sortDirection+"");
				    break;
				case 6:
					queryBuf.append(" order by a.fuelRefilled "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by a.remarks "+sortDirection+"");
			        break;
				case 8:
					queryBuf.append(" order by a.generatedBy "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by a.generatedDateTime "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(a.fuelRefillId) from AmbulanceFuelRefillingTbl a where '"+sdf.format(date)+"' <= "+util.getDateFunction()+"(a.generatedDateTime) ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				//queryBuf1.append(" and ("+util.getDateFunction()+"(e.date) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				queryBuf1.append(" and "+ util.getDateFunction()+"(a.generatedDateTime) >= '"+sdf.format(fromDate)+"' and "+util.getDateFunction()+ "(a.generatedDateTime) < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and (UPPER(a.refillDate) like '%"+searchString+"%')");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query			=	queryBuf.toString();
			Query qry 		= 	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<AmbulanceFuelRefillingTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, size);
	}*/
	public EntityWithPageCount searchAfr(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session     	= 	null;
		List<AmbulanceFuelRefillingTbl> screeningList         = 	null;
		List<AmbulanceFuelRefillingTbl> screeningListSize 	= 	null;
				
		try{		
			session =HibernateUtil.getSessionFactory().openSession();
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select a.fuelRefillId,a.refillDate,a.vehicleNo,a.openingKms,a.closingKms,a.totalKms,a.fuelRefilled,a.remarks,a.generatedBy,a.generatedDateTime from AmbulanceFuelRefillingTbl a ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" date(a.generatedDateTime) >= '"+sdf.format(fromDate)+"' and date(a.generatedDateTime) < '"+sdf.format(tDate)+"'");
				firstClause 		= 	false;
				
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(a.vehicleNo) like '%"+searchString+"%') or (UPPER(to_char(a.refillDate)) like '%"+searchString+"%') or (UPPER(to_char(a.generatedDateTime)) like '%"+searchString+"%') or (UPPER(to_char(a.openingKms)) like '%"+searchString+"%') or (UPPER(to_char(a.closingKms)) like '%"+searchString+"%') or (UPPER(to_char(a.totalKms)) like '%"+searchString+"%') or (UPPER(to_char(a.fuelRefilled)) like '%"+searchString+"%') or (UPPER(a.remarks) like '%"+searchString+"%')  or (UPPER(a.generatedBy) like '%"+searchString+"%')");
				
			
			}
			queryBuf.append(" group by a.fuelRefillId,a.refillDate,a.vehicleNo,a.openingKms,a.closingKms,a.totalKms,a.fuelRefilled,a.remarks,a.generatedBy,a.generatedDateTime");
			switch(sortColumn) {
			case 0:
		    	String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			    queryBuf.append(" order by a.fuelRefillId "+sortD+"");
			    break;
			  /*case 1:
				    queryBuf.append(" order by a.fuelRefillId "+sortDirection+"");
				    break;*/
			    case 1:
				    queryBuf.append(" order by a.vehicleNo "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by a.refillDate "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by a.openingKms "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by a.closingKms "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by a.totalKms "+sortDirection+"");
				    break;
				case 6:
					queryBuf.append(" order by a.fuelRefilled "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by a.remarks "+sortDirection+"");
			        break;
				case 8:
					queryBuf.append(" order by a.generatedBy "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by a.generatedDateTime "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<AmbulanceFuelRefillingTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public ArrayList<Object[]> afrReport(Date fromDate, Date toDate) {
		log.info("--------: getmonthlyCeoDashBoardValues method Started :-------");
		ArrayList<Object[]> list     	= 	new ArrayList<Object[]>();	
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			Date date				=	new Date(System.currentTimeMillis());
			String S1="";
			String S2="";
			if(fromDate!=null && toDate!=null){
				S1		=	sdf.format(fromDate);
				S2		=	sdf.format(toDate);
			}
			SQLQuery query			=	session.createSQLQuery("select *from ambulance_fuel_refilling_tbl where date(generated_date_time) between '"+S1+"' and '"+S2+"' ");
			list                    =   (ArrayList<Object[]>)query.list();
			session.getTransaction().commit();
		}catch (Exception e) { 
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return list;
	}
	@SuppressWarnings("unchecked")
	public EntityWithPageCount searchASM(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Floor Type Method :-----");
		List<AmbulanceServiceManagementTbl> screeningList = 	null;
		List<AmbulanceServiceManagementTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.asmId,e.vehicleNumber,e.itemName,e.masterLocationTbl.locationDesc,e.model,e.company,e.serviceProviderNo,e.insuranceUpto,e.fcUpto,e.servicedOn,e.nextServiceDue,e.remarks,e.generatedBy,e.generatedDate,e.generatedTime from AmbulanceServiceManagementTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.vehicleNumber) like '%"+searchString+"%') or (UPPER(e.itemName) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%')  or (UPPER(e.model) like '%"+searchString+"%') or (UPPER(e.company) like '%"+searchString+"%') or (UPPER(e.serviceProviderNo) like '%"+searchString+"%') or (UPPER(to_char(e.insuranceUpto)) like '%"+searchString+"%')  or (UPPER(to_char(e.fcUpto)) like '%"+searchString+"%') or (UPPER(to_char(e.servicedOn)) like '%"+searchString+"%') or (UPPER(to_char(e.nextServiceDue)) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')");
				//queryBuf.append(" ((UPPER(e.floorCode) like '%"+searchString+"%') or (UPPER(e.floorDesc) like '%"+searchString+"%') or (UPPER(e.masterSt");
				firstClause 		= 	false;
			}
			//queryBuf.append("order by e.asmId desc");
			switch(sortColumn) {
			    case 0:
				    queryBuf.append(" order by e.asmId "+sortDirection+"");
				    break;
			    case 1:
				    queryBuf.append(" order by e.vehicleNumber "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.itemName "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.masterLocationTbl.locationDesc "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.model "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.company "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.serviceProviderNo "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.insuranceUpto "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.fcUpto "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.servicedOn "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.nextServiceDue "+sortDirection+"");
				    break;
			    /*case 11:
				    queryBuf.append(" order by e.remarks "+sortDirection+"");
				    break;*/
				case 11:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 12:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
			        break;
				/*case 14:
					queryBuf.append(" order by e.generatedTime "+sortDirection+"");
			        break;*/
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<AmbulanceServiceManagementTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
}
