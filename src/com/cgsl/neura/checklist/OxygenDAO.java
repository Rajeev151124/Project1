package com.cgsl.neura.checklist;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.LinenChangingRegisterTbl;
import com.cgsl.neura.bean.RefrigeratorTemperatureRecordingTbl;
import com.cgsl.neura.bean.WaterCoolerCleaningTbl;
import com.cgsl.neura.fab.FabDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class OxygenDAO {
	
	org.apache.log4j.Logger log	=	Logger.getLogger(FabDAO.class);
	Utility util						=	Utility.getInstance();
	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
	
	@SuppressWarnings("unchecked")
	public EntityWithPageCount search1(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
		log.info("-----: search Floor Type Method :-----");
		List<LinenChangingRegisterTbl> screeningList = 	null;
		List<LinenChangingRegisterTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from OxygenCheckingStatusTbl e where (e.locationId='"+locId+"' or e.locationId is null)");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" (UPPER(e.oxygenId) like '%"+searchString+"%') or (UPPER(e.oxygenDate) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				//queryBuf.append(" ((UPPER(e.floorCode) like '%"+searchString+"%') or (UPPER(e.floorDesc) like '%"+searchString+"%') or (UPPER(e.masterSt");
				firstClause 		= 	false;
			}
			//sohaib
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.oxygenId "+sortD+"");
					break;
				case 1:
					String sortD1=sortDirection.equals("asc") ? "desc" : "asc";
				    queryBuf.append(" order by e.oxygenId "+sortD1+"");
				    break;
				case 2:
				    queryBuf.append(" order by e.oxygenDate "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.readingAmbulanceCylinder1 "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.readingAmbulanceCylinder2 "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.ohcCylinder1 "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.ohcCylinder2 "+sortDirection+"");
				    break; 
			    case 7:
				    queryBuf.append(" order by e.portableLifeKit "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.nursingOfficerName "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.cmoMoName "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				    break; 
			    case 12:
				    queryBuf.append(" order by e.locationId "+sortDirection+"");
				    break;     
//			    case 2:
//				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
//				    break;
//			    case 3:
//				    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
//				    break;
//			    case 4:
//				    queryBuf.append(" order by e.updatedBy "+sortDirection+"");
//				    break;
//			    case 5:
//				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
//				    break;
//			    case 6:
//				    queryBuf.append(" order by e.updatedDate "+sortDirection+"");
//				    break;
			  
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<LinenChangingRegisterTbl>) qry.list();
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
	@SuppressWarnings("unchecked")
	public EntityWithPageCount searchWccsr(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
		log.info("-----: search Floor Type Method :-----");
		List<WaterCoolerCleaningTbl> screeningList = 	null;
		List<WaterCoolerCleaningTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from WaterCoolerCleaningTbl e where (e.locationId='"+locId+"' or e.locationId is null) ");
			Date   tDate = null;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate=cal2.getTime();
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" (UPPER(e.waterCoolerId) like '%"+searchString+"%') or (UPPER(e.cleanedDate) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')");
				//queryBuf.append(" ((UPPER(e.floorCode) like '%"+searchString+"%') or (UPPER(e.floorDesc) like '%"+searchString+"%') or (UPPER(e.masterSt");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.waterCoolerId "+sortD+"");
					break;
				case 1:
					String sortD1=sortDirection.equals("asc") ? "desc" : "asc";   //sohaib
					queryBuf.append(" order by e.waterCoolerId "+sortD1+"");
				    //queryBuf.append(" order by e.cleanedDate "+sortD1+"");
				    break;
			    case 2:
			    	queryBuf.append(" order by e.cleanedDate "+sortDirection+"");
				    //queryBuf.append(" order by e.generatedTime "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.cleanedBy "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.nextDue "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.remarks "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.nsgOfficerSign "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.cmoSign "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.locationId "+sortDirection+"");
				    break;    
			 
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<WaterCoolerCleaningTbl>) qry.list();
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
	@SuppressWarnings("unchecked")
	public EntityWithPageCount searchRtrr(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
		log.info("-----: search Floor Type Method :-----");
		List<RefrigeratorTemperatureRecordingTbl> screeningList = 	null;
		List<RefrigeratorTemperatureRecordingTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}

		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from RefrigeratorTemperatureRecordingTbl e ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
				firstClause 		= 	false;
			}

			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(to_char(e.refrigeratorTempId)) like '%"+searchString+"%') or (UPPER(e.refrDate) like '%"+searchString+"%') or ((to_char(e.temp)) like '%"+searchString+"%') or (UPPER(e.shftTime) like '%"+searchString+"%') or (UPPER(e.remarks) like '%"+searchString+"%') or (UPPER(e.nsgName) like '%"+searchString+"%') or (UPPER(e.shftType) like '%"+searchString+"%') or (UPPER(e.cmoName) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.generatedDate) like '%"+searchString+"%') or (UPPER(e.masterLocationTbl.locationDesc) like '%"+searchString+"%')");
				//queryBuf.append(" ((UPPER(e.floorCode) like '%"+searchString+"%') or (UPPER(e.floorDesc) like '%"+searchString+"%') or (UPPER(e.masterSt");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.refrigeratorTempId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.refrigeratorTempId "+sortDirection+"");     //sohaib
					//String sortD1=sortDirection.equals("asc") ? "desc" : "asc";
				    //queryBuf.append(" order by e.refrDate "+sortD1+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.refrDate "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.temp "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.shftTime "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by UPPER(e.remarks) "+sortDirection+"");
				    break;    
			    case 6:
				    queryBuf.append(" order by UPPER(e.nsgName) "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.shftType "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by UPPER(e.cmoName) "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by UPPER(e.generatedBy) "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.masterLocationTbl.locationDesc "+sortDirection+"");
				    break;  
			 
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<RefrigeratorTemperatureRecordingTbl>) qry.list();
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
	
	
	@SuppressWarnings("unchecked")
	public EntityWithPageCount search2(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
		log.info("-----: search Floor Type Method :-----");
		List<LinenChangingRegisterTbl> screeningList = 	null;
		List<LinenChangingRegisterTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from OxygenCheckingStatusTbl1 e where  (e.locationId='"+locId+"'or e.locationId is null)");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" (UPPER(e.oxygenIdOHC1) like '%"+searchString+"%') or (UPPER(e.oxygenDate) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				//queryBuf.append(" ((UPPER(e.floorCode) like '%"+searchString+"%') or (UPPER(e.floorDesc) like '%"+searchString+"%') or (UPPER(e.masterSt");
				firstClause 		= 	false;
			}
			//sohaib
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.oxygenIdOHC1 "+sortD+"");
					break;
				case 1:
					String sortD1=sortDirection.equals("asc") ? "desc" : "asc";
				    queryBuf.append(" order by e.oxygenIdOHC1 "+sortD1+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.oxygenDate "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.readingAmbulanceCylinder1 "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.readingAmbulanceCylinder2 "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.ohcCylinder1 "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.ohcCylinder2 "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.portableLifeKit "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.nursingOfficerName "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.cmoMoName "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				    break;
			    case 12:
				    queryBuf.append(" order by e.locationId "+sortDirection+"");
				    break;
//			    case 0:
//					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
//					queryBuf.append(" order by e.oxygenIdOHC1 "+sortD+"");
//					break;
//				case 1:
//					String sortD1=sortDirection.equals("asc") ? "desc" : "asc";
//				    queryBuf.append(" order by e.oxygenDate "+sortD1+"");
//				    break;
//			    case 2:
//				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
//				    break;
//			    case 3:
//				    queryBuf.append(" order by e.generatedBy "+sortDirection+"");
//				    break;
//			    case 4:
//				    queryBuf.append(" order by e.updatedBy "+sortDirection+"");
//				    break;
//			    case 5:
//				    queryBuf.append(" order by e.generatedDate "+sortDirection+"");
//				    break;
//			    case 6:
//				    queryBuf.append(" order by e.updatedDate "+sortDirection+"");
//				    break;
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<LinenChangingRegisterTbl>) qry.list();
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
