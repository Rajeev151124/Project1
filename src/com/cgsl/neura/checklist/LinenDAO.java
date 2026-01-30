package com.cgsl.neura.checklist;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CisfFormDetailsTbl;
import com.cgsl.neura.bean.EssencialMedicalTbl;
import com.cgsl.neura.bean.FirstInformationReportTbl;
import com.cgsl.neura.bean.HealthRegisterDetailsTbl;
import com.cgsl.neura.bean.HivMopngReportTbl;
import com.cgsl.neura.bean.LinenChangingRegisterTbl;
import com.cgsl.neura.fab.FabDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class LinenDAO {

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
			StringBuffer queryBuf  		= 	new StringBuffer("from LinenChangingRegisterTbl e where (e.locationId='"+locId+"' or e.locationId is null)");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				
				queryBuf.append("  and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" (UPPER(e.linenId) like '%"+searchString+"%') or (UPPER(e.linenDate) like '%"+searchString+"%') or (UPPER(e.manualTraumaCareTrolley) like '%"+searchString+"%') or (UPPER(e.emergencyBed1) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.nsgSupervisorSign) like '%"+searchString+"%')");
				//queryBuf.append(" ((UPPER(e.floorCode) like '%"+searchString+"%') or (UPPER(e.floorDesc) like '%"+searchString+"%') or (UPPER(e.masterSt");
				firstClause 		= 	false;
			}
			//queryBuf.append("order by e.linenId desc ");    //sohaib
			switch(sortColumn) {
			    case 1:
				    queryBuf.append(" order by e.linenDate "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.manualTraumaCareTrolley "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.emergencyBed1 "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.emergencyBed2 "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.doctorExamTable "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.recoveryBed1 "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.recoveryBed2 "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.ohcTrolleyStretcher "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.ambulanceStretcher "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.anyOthers "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.remarks "+sortDirection+"");
				    break;
			    case 12:
				    queryBuf.append(" order by e.changedBy "+sortDirection+"");
				    break;
			    case 13:
				    queryBuf.append(" order by e.nsgSupervisorSign "+sortDirection+"");
				    break;
				case 14:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 15:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;
				case 16:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
				case 17:
					queryBuf.append(" order by e.updatedDate "+sortDirection+"");
			        break;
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
	public EntityWithPageCount search2(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Floor Type Method :-----");
		List<HealthRegisterDetailsTbl> screeningList = 	null;
		List<HealthRegisterDetailsTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from HealthRegisterDetailsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.HealthRegisterId) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
			    case 1:
				    queryBuf.append(" order by e.HealthRegisterId "+sortDirection+"");
				    break;
			   
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<HealthRegisterDetailsTbl>) qry.list();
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
	public EntityWithPageCount searchCSD(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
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
			StringBuffer queryBuf  		= 	new StringBuffer("from CovidScreenDetailsTbl e where (e.locationId='"+locId+"'or e.locationId is null )");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			
				queryBuf.append("and  e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.covidDate) like '%"+searchString+"%') or (UPPER(e.patName) like '%"+searchString+"%') or (UPPER(e.age) like '%"+searchString+"%')or (UPPER(e.gender) like '%"+searchString+"%') or (UPPER(to_char(e.mobile)) like '%"+searchString+"%') "
						+ "or (UPPER(e.aadharNo) like '%"+searchString+"%') or (UPPER(e.contractName) like '%"+searchString+"%') or (UPPER(e.superviserName) like '%"+searchString+"%') or (UPPER(e.supMobileNo) like '%"+searchString+"%') "
								+ "or (UPPER(e.shutdown) like '%"+searchString+"%') or (UPPER(e.sympamatic) like '%"+searchString+"%') or (UPPER(e.travelHistory) like '%"+searchString+"%') or (UPPER(e.rtpcrDetails) like '%"+searchString+"%') or (UPPER(e.vaccineDetais) like '%"+searchString+"%')"
										+ " or (UPPER(e.localAddress) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.generatedTime) like '%"+searchString+"%') or (UPPER(e.locationId) like '%"+searchString+"%')");
			
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append("order by e.generatedTime "+sortD+"");
					break;
			    case 1:
				    queryBuf.append(" order by e.covidDate "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.patName "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.age "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.gender "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.mobile "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.aadharNo "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.contractName "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.superviserName "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.supMobileNo "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.shutdown "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.sympamatic "+sortDirection+"");
				    break;
			    case 12:
				    queryBuf.append(" order by e.travelHistory "+sortDirection+"");
				    break;
			    case 13:
				    queryBuf.append(" order by e.rtpcrDetails "+sortDirection+"");
				    break;
				case 14:
					queryBuf.append(" order by e.vaccineDetais "+sortDirection+"");
					break;
				case 15:
					queryBuf.append(" order by e.rtpcrDetails "+sortDirection+"");
					break;
				case 16:
					queryBuf.append(" order by e.localAddress "+sortDirection+"");
					break;
				case 17:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 18:
					queryBuf.append(" order by e.locationId "+sortDirection+"");
					break;
				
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
	public EntityWithPageCount searchHR(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
		log.info("-----: search Floor Type Method :-----");
		List<HealthRegisterDetailsTbl> screeningList = 	null;
		List<HealthRegisterDetailsTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("from HealthRegisterDetailsTbl e where (e.locationId='"+locId+"' or e.locationId is null) ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			
				queryBuf.append("and  e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" (UPPER(e.HealthRegisterId) like '%"+searchString+"%') or (UPPER(e.wkrName) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			//sohaib
			switch(sortColumn) {
			 	case 0:
			 		String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			    	queryBuf.append(" order by e.HealthRegisterId "+sortD+"");
			    	break;
			    case 1:
			    	queryBuf.append(" order by e.HealthRegisterId "+sortDirection+"");
			    	break;
			    case 2:
			    	queryBuf.append(" order by e.wkrName "+sortDirection+"");
			    	break;
			    case 3:
			    	queryBuf.append(" order by e.consName "+sortDirection+"");
			    	break;
			    case 4:
			    	queryBuf.append(" order by e.department "+sortDirection+"");
			    	break;
			    case 5:
			    	queryBuf.append(" order by e.age "+sortDirection+"");
			    	break;
			    case 6:
			    	queryBuf.append(" order by e.gender "+sortDirection+"");
			    	break;
			    case 7:
			    	queryBuf.append(" order by e.distransferDate "+sortDirection+"");
			    	break;
			    case 8:
			    	queryBuf.append(" order by e.distransfer "+sortDirection+"");
			    	break;
			    case 9:
			    	queryBuf.append(" order by e.jobNature "+sortDirection+"");
			    	break;
			    case 10:
			    	queryBuf.append(" order by e.jobNature "+sortDirection+"");
			    	break;
			    case 11:
			    	queryBuf.append(" order by e.rawMaterials "+sortDirection+"");
			    	break;
			    case 12:
			    	queryBuf.append(" order by e.medExamDate "+sortDirection+"");
			    	break;
			    case 13:
			    	queryBuf.append(" order by e.result "+sortDirection+"");
			    	break;
			    case 14:
			    	queryBuf.append(" order by e.signSymtoms "+sortDirection+"");
			    	break;
			    case 15:
			    	queryBuf.append(" order by e.testResults "+sortDirection+"");
			    	break;
			    case 16:
			    	queryBuf.append(" order by e.fitWork "+sortDirection+"");
			    	break;
			    case 17:
			    	queryBuf.append(" order by e.resDate "+sortDirection+"");
			    	break;
			    case 18:
			    	queryBuf.append(" order by e.department "+sortDirection+"");
			    	break;
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<HealthRegisterDetailsTbl>) qry.list();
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
	public EntityWithPageCount search3(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Floor Type Method :-----");
		List<HivMopngReportTbl> screeningList = 	null;
		List<HivMopngReportTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from HivMopngReportTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.hivReportId) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
			    case 1:
				    queryBuf.append(" order by e.hivReportId "+sortDirection+"");
				    break;
			   
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<HivMopngReportTbl>) qry.list();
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
	public EntityWithPageCount searchHMR(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
		log.info("-----: search Floor Type Method :-----");
		List<HivMopngReportTbl> screeningList = 	null;
		List<HivMopngReportTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("from HivMopngReportTbl e where (e.locationId='"+locId+"' or e.locationId is null) ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			
				queryBuf.append("and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" (UPPER(e.generatedTime) like '%"+searchString+"%') or (UPPER(e.reportingYear) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append("order by e.generatedTime "+sortD+"");
					break;
				case 1:
					queryBuf.append("order by e.hivReportId "+sortDirection+"");
					break;
			    case 2:
			    	queryBuf.append(" order by e.reportingYear "+sortDirection+"");
			    	break;
			    case 3:
			    	queryBuf.append(" order by e.generatedBy "+sortDirection+"");
			    	break;
			    case 4:
			    	queryBuf.append(" order by e.generatedDate "+sortDirection+"");
			    	break;
			    case 5:
			    	queryBuf.append(" order by e.generatedTime "+sortDirection+"");
			    	break;
			    
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<HivMopngReportTbl>) qry.list();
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
	public EntityWithPageCount search4(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Floor Type Method :-----");
		List<CisfFormDetailsTbl> screeningList = 	null;
		List<CisfFormDetailsTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from CisfFormDetailsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.cvdFormId) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
			    case 1:
				    queryBuf.append(" order by e.cvdFormId "+sortDirection+"");
				    break;
			   
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<CisfFormDetailsTbl>) qry.list();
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
	public EntityWithPageCount searchCisf(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
		log.info("-----: search Floor Type Method :-----");
		List<CisfFormDetailsTbl> screeningList = 	null;
		List<CisfFormDetailsTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from CisfFormDetailsTbl e where (e.locationId='"+locId+"' or e.locationId is null )");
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
				queryBuf.append(" (UPPER(e.cvdFormId) like '%"+searchString+"%') or (UPPER(e.name) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			//queryBuf.append("order by e.cvdFormId desc");
			switch(sortColumn) {
				case 0:
			    	//String sortD=sortDirection.equals("asc") ? "desc" : "asc";       //sohaib
				    queryBuf.append(" order by e.cvdFormId "+sortDirection+"");
				    break;
			    case 1:
			    	//String sortD=sortDirection.equals("asc") ? "desc" : "asc";
				    queryBuf.append(" order by e.cvdFormId "+sortDirection+"");
				    break;
			    case 2:
				    queryBuf.append(" order by e.name "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.gender "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.age "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.idNo "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.mobile "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.cvdTestDateOn "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.cvdTestStatus "+sortDirection+"");
				    break;
			   /* case 9:
				    queryBuf.append(" order by e.quarFrom "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.quarTo "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.testPositiveOn "+sortDirection+"");
				    break;
			    case 12:
				    queryBuf.append(" order by e.testStatus "+sortDirection+"");
				    break;
			    case 13:
				    queryBuf.append(" order by e.retestOn "+sortDirection+"");
				    break;
				case 14:
					queryBuf.append(" order by e.reTest "+sortDirection+"");
					break;
				case 15:
					queryBuf.append(" order by e.quarPeriod "+sortDirection+"");
					break;
				case 16:
					queryBuf.append(" order by e.temp "+sortDirection+"");
					break;
				case 17:
					queryBuf.append(" order by e.spo2 "+sortDirection+"");
					break;
				case 18:
					queryBuf.append(" order by e.pr "+sortDirection+"");
					break;
				case 19:
					queryBuf.append(" order by e.asympto "+sortDirection+"");
					break;
				case 20:
					queryBuf.append(" order by e.fitDuty "+sortDirection+"");
					break;*/
				case 21:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				/*case 22:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
			        break;*/
				case 23:
					queryBuf.append(" order by e.generatedTime "+sortDirection+"");
			        break;
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<CisfFormDetailsTbl>) qry.list();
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
	public EntityWithPageCount searchFIR(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
		log.info("-----: search Floor Type Method :-----");
		List<FirstInformationReportTbl> screeningList = 	null;
		List<FirstInformationReportTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("from FirstInformationReportTbl e where (e.locationId='"+locId+"' or e.locationId is null)");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				
				queryBuf.append(" and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" (UPPER(e.firId) like '%"+searchString+"%') or (UPPER(e.patientId) like '%"+searchString+"%') or (UPPER(e.patientName) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			//queryBuf.append("order by e.firId desc");   sohaib
			switch(sortColumn) {
				case 0:
				    queryBuf.append(" order by e.firId "+sortDirection+"");
				    break;
				case 1:
				    queryBuf.append(" order by e.patientId "+sortDirection+"");
				    break;    
				case 2:
				    queryBuf.append(" order by e.patientName "+sortDirection+"");
				    break;
			    case 3:
				    queryBuf.append(" order by e.printDate "+sortDirection+"");
				    break;
			    case 4:
				    queryBuf.append(" order by e.desg "+sortDirection+"");
				    break;
			    case 5:
				    queryBuf.append(" order by e.empCode "+sortDirection+"");
				    break;
			    case 6:
				    queryBuf.append(" order by e.reportTimeOhc "+sortDirection+"");
				    break;
			    case 7:
				    queryBuf.append(" order by e.department "+sortDirection+"");
				    break;
			    case 8:
				    queryBuf.append(" order by e.section "+sortDirection+"");
				    break;
			    case 9:
				    queryBuf.append(" order by e.hospArrivalTime "+sortDirection+"");
				    break;
			    case 10:
				    queryBuf.append(" order by e.age "+sortDirection+"");
				    break;
			    case 11:
				    queryBuf.append(" order by e.gender "+sortDirection+"");
				    break;
			    case 12:
				    queryBuf.append(" order by e.address "+sortDirection+"");
				    break;
			    case 13:
				    queryBuf.append(" order by e.byStander "+sortDirection+"");
				    break;
			    case 14:
				    queryBuf.append(" order by e.status "+sortDirection+"");
				    break;
				case 15:
					queryBuf.append(" order by e.advisedRest "+sortDirection+"");
					break;
				case 16:
					queryBuf.append(" order by e.provisionalDiagnosis "+sortDirection+"");
					break;
				case 17:
					queryBuf.append(" order by e.referTo "+sortDirection+"");
					break;
				case 18:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 19:
					queryBuf.append(" order by e.generatedTime "+sortDirection+"");
					break;
				case 20:
					queryBuf.append(" order by e.locationId "+sortDirection+"");
					break;
				case 21:
					queryBuf.append(" order by e.status "+sortDirection+"");
					break;
				case 22:
					queryBuf.append(" order by e.advisedRest "+sortDirection+"");
					break;
				case 23:
					queryBuf.append(" order by e.provisionalDiagnosis "+sortDirection+"");
					break;
				case 24:
					queryBuf.append(" order by e.givenTreatment "+sortDirection+"");
					break;
				case 25:
					queryBuf.append(" order by e.referTo "+sortDirection+"");
					break;
				case 26:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 27:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
			        break;
				case 28:
					queryBuf.append(" order by e.generatedTime "+sortDirection+"");
			        break;
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<FirstInformationReportTbl>) qry.list();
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
	public EntityWithPageCount search5(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search Floor Type Method :-----");
		List<FirstInformationReportTbl> screeningList = 	null;
		List<FirstInformationReportTbl> screeningListSize 	= 	null;
		Utility	util							=	new Utility();
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from FirstInformationReportTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.firId) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
			    case 1:
				    queryBuf.append(" order by e.firId "+sortDirection+"");
				    break;
			   
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<FirstInformationReportTbl>) qry.list();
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
	public EntityWithPageCount searchEssesMed(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,Integer locId) {
		log.info("-----: search Floor Type Method :-----");
		List<EssencialMedicalTbl> screeningList = 	null;
		List<EssencialMedicalTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("from EssencialMedicalTbl e  where (e.locationId='"+locId+"' or e.locationId is null )");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			
				queryBuf.append("and e.generatedDate >= '"+sdf.format(fromDate)+"' and e.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" (UPPER(e.essMedId) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.essencialmeddate) like '%"+searchString+"%')or (UPPER(e.generatedDate) like '%"+searchString+"%') ");
				//queryBuf.append(" ((UPPER(e.floorCode) like '%"+searchString+"%') or (UPPER(e.floorDesc) like '%"+searchString+"%') or (UPPER(e.masterSt");
				firstClause 		= 	false;
			}
			//queryBuf.append("order by e.essMedId desc");    //sohaib
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.essMedId "+sortDirection+"");    //sohaib
					break;
			    case 1:
				    queryBuf.append(" order by e.essMedId "+sortDirection+"");
				    break;
			    case 2:
			    	queryBuf.append(" order by e.aed "+sortDirection+"");
				    //queryBuf.append(" order by e.essMedId "+sortDirection+"");
				    break;
			    case 3:
			    	queryBuf.append(" order by e.nebulizationmachine "+sortDirection+"");
				    //queryBuf.append(" order by e.aed "+sortDirection+"");
				    break;
			    case 4:
			    	queryBuf.append(" order by e.cardiacmonitor "+sortDirection+"");
				    //queryBuf.append(" order by e.nebulizationmachine "+sortDirection+"");
				    break;
			    case 5:
			    	 queryBuf.append(" order by e.streaminheller "+sortDirection+"");
				    //queryBuf.append(" order by e.cardiacmonitor "+sortDirection+"");
				    break;
			    case 6:
			    	 queryBuf.append(" order by e.asuctionappr "+sortDirection+"");
				    //queryBuf.append(" order by e.streaminheller "+sortDirection+"");
				    break;
			    case 7:
			    	queryBuf.append(" order by e.glucometerkit "+sortDirection+"");
				    //queryBuf.append(" order by e.asuctionappr "+sortDirection+"");
				    break;
			    case 8:
			    	queryBuf.append(" order by e.pulseoximeter "+sortDirection+"");
				    //queryBuf.append(" order by e.glucometerkit "+sortDirection+"");
				    break;
			    case 9:
			    	 queryBuf.append(" order by e.weighingmachine "+sortDirection+"");
				    //queryBuf.append(" order by e.pulseoximeter "+sortDirection+"");
				    break;
			    case 10:
			    	queryBuf.append(" order by e.portableoxygen "+sortDirection+"");
				    //queryBuf.append(" order by e.weighingmachine "+sortDirection+"");
				    break;
			    case 11:
			    	queryBuf.append(" order by e.generatedDate "+sortDirection+"");
				    //queryBuf.append(" order by e.portableoxygen "+sortDirection+"");
				    break;
			    case 12:
				    queryBuf.append(" order by e.locationId "+sortDirection+"");
				    break;
			 
			}
			String query			=	queryBuf.toString();
			log.info("_______________"+query);
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EssencialMedicalTbl>) qry.list();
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
