package com.cgsl.neura.medicalRecordTracking;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.administration.OTWorkListDAO;
import com.cgsl.neura.bean.FileTrackingTbl;
import com.cgsl.neura.bean.LinenChangingRegisterTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class MedicalRecordTrackingDAO {
	Utility util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(OTWorkListDAO.class);	
	SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
	
	public EntityWithPageCount searchWLForSecretary(Date fromDate,Date toDate,Integer locationId,UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search searchWLForOTNurse Method :-----");
		MedicalRecordTrackingDAO   dao = new MedicalRecordTrackingDAO();
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1				=	new SimpleDateFormat("yyyy-MM-dd HH:mm");
		long serverTime 	=	System.currentTimeMillis(); // Get current server time.
		Date date 			=	new Date(serverTime);
		List<FileTrackingTbl> screeningList = 	null;
		List<FileTrackingTbl> countList = 	null;
		int size	=	0;
		int size2	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{			
			session.beginTransaction();

			//StringBuffer queryBuf  		= 	new StringBuffer("from FileTrackingTbl f where (f.masterFileLocationTblFromLocation.fileLocationId='"+locationId+"' or (f.masterFileLocationTblToLocation.fileLocationId='"+locationId+"'  and f.status!='issued'))"); 
			StringBuffer queryBuf  		= 	new StringBuffer("from FileTrackingTbl f where (f.masterFileLocationTblFromLocation.fileLocationId='"+locationId+"' or (f.masterFileLocationTblToLocation.fileLocationId='"+locationId+"'  and f.status!='accepted')) and f.status!='accepted and transfered'");
		//	StringBuffer queryBuf=new StringBuffer("from FileTrackingTbl f where (f.masterFileLocationTblFromLocation.fileLocationId='"+locationId+"' or (f.masterFileLocationTblToLocation.fileLocationId='"+locationId+"')) and f.masterFileLocationTblFromLocation.fileAvailLocId!=null && !f.masterFileLocationTblFromLocation.fileAvailLocId.equals(locationId) && locationId!=null && f.masterFileLocationTblToLocation!=null && f.masterFileLocationTblToLocation.fileAvailLocId!=null && !locationId.equals(f.masterFileLocationTblToLocation().fileAvailLocId()) ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				Date tDate=cal2.getTime();
				queryBuf.append(" and f.fromGeneratedDate >= '"+sdf.format(fromDate)+"' and  f.fromGeneratedDate <= '"+sdf.format(toDate)+"' ");
			}else{
				queryBuf.append(" and f.fromGeneratedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(f.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(f.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(f.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(f.empDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(f.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(f.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by f.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by f.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by f.fileTrackingId desc");
					break;
			}

			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<FileTrackingTbl>) qry.list();
			/*new*/
			Long listSize2 = 0L;
			Query qry2		=	session.createQuery(query);
			countList       =   (List<FileTrackingTbl>) qry2.list();
			if(countList!=null && countList.size()>0){
				for (FileTrackingTbl ftrack : countList) {
					//JsonArray row 	= 	new JsonArray();
					Integer fileAvailLocId =  dao.fileCurrentLocation(ftrack.getPatientDetailsTbl().getPatientId());
					if(fileAvailLocId!=null && !fileAvailLocId.equals(locationId) && (ftrack.getStatus().equals("returned to MRD") || ftrack.getStatus().equals("accepted") || ftrack.getStatus().equals("accepted and transfered"))){
						//
					}else{ 
						listSize2 = listSize2+1;
					}
					}
			}
			if(listSize2!=null){
				size2	=	listSize2.intValue();
			}
			/*new*/
			
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size2);
	}
	
	public ArrayList<FileTrackingTbl> searchWLForSecretary1(Date fromDate,Date toDate,Integer locationId) {
		log.info("-----: search searchWLForSecretary1 Method :-----");
		MedicalRecordTrackingDAO   dao = new MedicalRecordTrackingDAO();
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1				=	new SimpleDateFormat("yyyy-MM-dd HH:mm");
		long serverTime 	=	System.currentTimeMillis(); // Get current server time.
		Date date 			=	new Date(serverTime);
		List<FileTrackingTbl> screeningList = 	null;
		ArrayList<FileTrackingTbl> countList = new ArrayList<FileTrackingTbl>();
		int size	=	0;
		int size2	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{			
			session.beginTransaction();

			//StringBuffer queryBuf  		= 	new StringBuffer("from FileTrackingTbl f where (f.masterFileLocationTblFromLocation.fileLocationId='"+locationId+"' or (f.masterFileLocationTblToLocation.fileLocationId='"+locationId+"'  and f.status!='issued'))"); 
			StringBuffer queryBuf  		= 	new StringBuffer("from FileTrackingTbl f where (f.masterFileLocationTblFromLocation.fileLocationId='"+locationId+"' or (f.masterFileLocationTblToLocation.fileLocationId='"+locationId+"'  and f.status!='accepted')) and f.status!='accepted and transfered'");
			//StringBuffer queryBuf=new StringBuffer("from FileTrackingTbl f where (f.masterFileLocationTblFromLocation.fileLocationId='"+locationId+"' or (f.masterFileLocationTblToLocation.fileLocationId='"+locationId+"')) and f.masterFileLocationTblFromLocation.fileAvailLocId!=null && !f.masterFileLocationTblFromLocation.fileAvailLocId.equals(locationId) && locationId!=null && f.masterFileLocationTblToLocation!=null && f.masterFileLocationTblToLocation.fileAvailLocId!=null && !locationId.equals(f.masterFileLocationTblToLocation().fileAvailLocId()) ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				Date tDate=cal2.getTime();
				queryBuf.append(" and f.fromGeneratedDate >= '"+sdf.format(fromDate)+"' and  f.fromGeneratedDate <= '"+sdf.format(toDate)+"' ");
			}else{
				queryBuf.append(" and f.fromGeneratedDate >= '"+util.getCurrentServerDate()+"'");
			}
				
			
			queryBuf.append(" order by f.fileTrackingId desc");
			
		
			String query	=	queryBuf.toString();
			/*new*/
			Long listSize2 = 0L;
			Query qry2		=	session.createQuery(query);
			countList       =   (ArrayList<FileTrackingTbl>) qry2.list();
			/*if(countList!=null && countList.size()>0){
				for (FileTrackingTbl ftrack : countList) {
					//JsonArray row 	= 	new JsonArray();
					Integer fileAvailLocId =  dao.fileCurrentLocation(ftrack.getPatientDetailsTbl().getPatientId());
					if(fileAvailLocId!=null && !fileAvailLocId.equals(locationId) && (ftrack.getStatus().equals("returned to MRD") || ftrack.getStatus().equals("accepted") || ftrack.getStatus().equals("accepted and transfered"))){
						//
					}else{ 
						listSize2 = listSize2+1;
					}
					}
			}*/
			/*if(listSize2!=null){
				size2	=	listSize2.intValue();
			}*/
			/*new*/
			
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return countList;
	}
	
	
	public Integer fileCurrentLocation(String patientId){
		boolean flag 		= 	false; 
		Integer fileAvailLocId = null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			fileAvailLocId = (Integer)session.createQuery("select f.masterFileLocationTbl.fileLocationId from FileAvailableLocationTbl f where f.patientDetailsTbl.patientId='"+patientId+"'" ).uniqueResult();
			session.getTransaction().commit();
			flag 				= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){
				 session.clear();session.close();
				 }
		}
		return fileAvailLocId;
	}
	public EntityWithPageCount searchWLForMRD(Date fromDate,Date toDate,String patientId,Integer locationId,UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search searchWLForOTNurse Method :-----");
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1				=	new SimpleDateFormat("yyyy-MM-dd HH:mm");
		long serverTime 	=	System.currentTimeMillis(); // Get current server time.
		Date date 			=	new Date(serverTime);
		List<FileTrackingTbl> screeningList = 	null;
		List<FileTrackingTbl> screeningListSize 	= 	null;
		int size	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			Date tDate=cal2.getTime();
			//queryBuf.append(" and f.fromGeneratedDate >= '"+sdf.format(fromDate)+"' and  f.fromGeneratedDate <= '"+sdf.format(toDate)+"' ");
		}
		try{			
			session.beginTransaction();
			//StringBuffer queryBuf  		= 	new StringBuffer("from FileTrackingTbl f where (f.masterFileLocationTblFromLocation.fileLocationId='"+locationId+"' or (f.masterFileLocationTblToLocation.fileLocationId='"+locationId+"'  and f.status!='issued'))");
			StringBuffer queryBuf  		= 	new StringBuffer("from FileTrackingTbl f where (f.masterFileLocationTblFromLocation.fileLocationId='"+locationId+"' or (f.masterFileLocationTblToLocation.fileLocationId='"+locationId+"' and f.status!='accepted'))"); 
			/*else{
				queryBuf.append(" and f.fromGeneratedDate >= '"+util.getCurrentServerDate()+"'");
			}*/
			if(fromDate!=null && !fromDate.equals("") && toDate!=null && !toDate.equals("") && patientId!=null && !patientId.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" f.patientDetailsTbl.patientId='"+patientId+"' and (f.fromGeneratedDate >= '"+sdf.format(fromDate)+"' and f.fromGeneratedDate <= '"+sdf.format(toDate)+"' ) ");	
			}else if(fromDate!=null && !fromDate.equals("") && toDate!=null && !toDate.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" f.fromGeneratedDate >= '"+sdf.format(fromDate)+"' and f.fromGeneratedDate <= '"+sdf.format(toDate)+"' ");
			}
			else{
				queryBuf.append(" and ");
				queryBuf.append(" f.patientDetailsTbl.patientId='"+patientId+"' ");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(f.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(f.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(f.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(f.empDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(f.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(f.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(f.masterFileLocationTblFromLocation.locationDesc) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by f.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by f.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by f.fileTrackingId desc");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(f.fileTrackingId) from FileTrackingTbl f where f.masterFileLocationTblFromLocation.fileLocationId='"+locationId+"' or (f.masterFileLocationTblToLocation.fileLocationId='"+locationId+"' and f.status!='accepted')");// and e.otShedulingTbl.empDetailsTblByNurseId.employeeId="+user.getEmpDetailsTbl().getEmployeeId()
		/*	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				Date tDate=cal2.getTime();
				queryBuf1.append(" and f.fromGeneratedDate >= '"+sdf.format(fromDate)+"' and  f.fromGeneratedDate <= '"+sdf.format(toDate)+"' ");
			}*/
			 if(fromDate!=null && !fromDate.equals("") && toDate!=null && !toDate.equals("") && patientId!=null && !patientId.equals("")){
				 queryBuf1.append(" and ");
					queryBuf1.append(" f.patientDetailsTbl.patientId='"+patientId+"' and (f.fromGeneratedDate >= '"+sdf.format(fromDate)+"' and f.fromGeneratedDate <= '"+sdf.format(toDate)+"' ) ");	
			 }
			 else if(fromDate!=null && !fromDate.equals("") && toDate!=null && !toDate.equals("")){
				 queryBuf1.append(" and ");
					queryBuf1.append(" f.fromGeneratedDate >= '"+sdf.format(fromDate)+"' and f.fromGeneratedDate <= '"+sdf.format(toDate)+"' ");
				}
			 else{
				 queryBuf1.append(" and ");
					queryBuf1.append(" f.patientDetailsTbl.patientId='"+patientId+"' ");
				}
				
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(f.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(f.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(f.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<FileTrackingTbl>) qry.list();
			screeningListSize=session.createQuery(query).list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchFileTrackingForPatient(String patientId,UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search searchWLForOTNurse Method :-----");
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1				=	new SimpleDateFormat("yyyy-MM-dd HH:mm");
		long serverTime 	=	System.currentTimeMillis(); // Get current server time.
		Date date 			=	new Date(serverTime);
		List<FileTrackingTbl> screeningList = 	null;
		int size	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from FileTrackingTbl f where f.patientDetailsTbl.patientId='"+patientId+"'  and (f.status='issued' or  f.status='returned to MRD' or f.status='accepted' or f.status='accepted and transfered')"); 

			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(f.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(f.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(f.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by f.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by f.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by f.fileTrackingId desc");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(f.fileTrackingId) from FileTrackingTbl f where f.patientDetailsTbl.patientId='"+patientId+"' and (f.status='issued' or  f.status='returned to MRD' or f.status='accepted' or f.status='accepted and transfered') ");// and e.otShedulingTbl.empDetailsTblByNurseId.employeeId="+user.getEmpDetailsTbl().getEmployeeId()

			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(f.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(f.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(f.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<FileTrackingTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
/*	public EntityWithPageCount searchFileTrackingReport(Date fromDate,Date toDate,UserProfilesTbl user, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		log.info("-----: search searchWLForOTNurse Method :-----");
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1				=	new SimpleDateFormat("yyyy-MM-dd HH:mm");
		long serverTime 	=	System.currentTimeMillis(); // Get current server time.
		Date date 			=	new Date(serverTime);
		List<FileTrackingTbl> screeningList = 	null;
		int size	=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from FileTrackingTbl f where (f.status='issued' or  f.status='returned to MRD')"); 
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				Date tDate=cal2.getTime();
				queryBuf.append(" and f.fromGeneratedDate >= '"+sdf.format(fromDate)+"' and  f.fromGeneratedDate <= '"+sdf.format(toDate)+"' ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(f.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(f.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(f.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by f.patientDetailsTbl.patientId "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by f.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by f.fileTrackingId desc");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(f.fileTrackingId) from FileTrackingTbl f where (f.status='issued' or  f.status='returned to MRD')  ");// and e.otShedulingTbl.empDetailsTblByNurseId.employeeId="+user.getEmpDetailsTbl().getEmployeeId()
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				Date tDate=cal2.getTime();
				queryBuf1.append(" and f.fromGeneratedDate >= '"+sdf.format(fromDate)+"' and  f.fromGeneratedDate <= '"+sdf.format(toDate)+"' ");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ");
				queryBuf1.append(" ((UPPER(f.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(f.patientDetailsTbl.lastName) like '%"+searchString+"%')  or (UPPER(f.patientDetailsTbl.patientId) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<FileTrackingTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}*/

	public ArrayList searchFileTrackingReport(Date fromDate,Date toDate) {
		log.info("-----: search searchFileTrackingReport Method :-----");	
		ArrayList list					=	new ArrayList();
		//	SimpleDateFormat sdf			=	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdfYear =	new SimpleDateFormat("yyyy");
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		try{
			session.beginTransaction();
			boolean firstClause 		= 	true;
			StringBuffer queryBuf  		= 	new StringBuffer("select f.patientDetailsTbl.patientId,f.patientDetailsTbl.firstName,f.patientDetailsTbl.lastName,f.masterFileLocationTblToLocation.locationDesc,f.masterFileLocationTblFromLocation.locationDesc,f.reason,f.fromGeneratedBy,f.fromGeneratedTime,f.toGeneratedBy,f.toGeneratedTime,f.acceptedBy,f.acceptedTime,f.cancelledBy,f.cancelledTime from FileTrackingTbl f ");		
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				//queryBuf.append(" ("+util.getDateFunction()+"(e.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"') ");
				queryBuf.append("  f.fromGeneratedDate >= '"+sdf.format(fromDate)+"' and f.fromGeneratedDate <= '"+sdf.format(toDate)+"'  order by f.fileTrackingId desc");
				firstClause 		= 	false;
			}
			log.info("*****queryBuf****"+queryBuf.toString());
			Query qry = session.createQuery(queryBuf.toString());
			log.info("******qry******"+qry);
			list = (ArrayList) qry.list();
			log.info("----FileTrackingReport--"+list.size());
			//session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
	     if(session.isOpen()){session.clear();session.close();}               
		}
		return list;
	}
	public String getRecentStausofPatient(String patientId,Integer requestedByLocation,Integer fileAvailableLocId){
	//	boolean flag 		= 	false; 
		String status = "";
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			status = (String)session.createQuery("select f.status from FileTrackingTbl f where f.fileTrackingId in (select max(f.fileTrackingId) from FileTrackingTbl f where f.patientDetailsTbl.patientId='"+patientId+"' and f.masterFileLocationTblFromLocation.fileLocationId='"+requestedByLocation+"' and f.masterFileLocationTblToLocation.fileLocationId='"+fileAvailableLocId+"') " ).uniqueResult();
			//FileTrackingTbl f where f.patientDetailsTbl.patientId='"+patientId+"' and f.masterFileLocationTblFromLocation.fileLocationId='"+requestedByLocation+"'
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){
				 session.clear();session.close();
				 }
		}
		return status;
	}
	
}
