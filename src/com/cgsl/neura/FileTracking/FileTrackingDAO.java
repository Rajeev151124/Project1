package com.cgsl.neura.FileTracking;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class FileTrackingDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(FileTrackingDAO.class);
	Utility	util							=	Utility.getInstance();
	SimpleDateFormat sdf 					=	new SimpleDateFormat(util.getDateFormat());
	
		public boolean save(Object fct) {
			log.info("-----: SAVE :-------");
			boolean flag 					= 	false;
			Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				session.save(fct);
				session.getTransaction().commit();
				flag 						= 	true;
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
	            session.getTransaction().rollback();			
			}
			finally{
				 if(session.isOpen()){session.clear();session.close();}
			}
			return flag;
		}		
	
		public EntityWithPageCount searchFileCreationDetails(Date fromDate,Date toDate,String patientId,String patientName,Integer locationVal,String lastEpiId,Date lastEpisodeDate,String caseSheetID,Date lastEpiFromDate,Date lastEpiToDate, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
			log.info("-----: searchFileCreationDetails Method :-----");
			SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
			List<Object[]> screeningList		= 	null;
			int listSize						=	0;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				StringBuffer queryBuf = new StringBuffer("select m.patientDetailsTbl.patientId,m.patientName,m.caseSheetId,m.episodeDetailsTbl.episodeId,m.lastEpisodeDate,m.locationId,m.fileStatus,m.fileCreationId from FileCreationTbl m where m.fileStatus='1' ");
				
				if(patientId!=null && !patientId.equals("") && patientName!=null && !patientName.equals("") && caseSheetID!=null && !caseSheetID.equals("") && locationVal!=null && !locationVal.equals("") && lastEpiId!=null && !lastEpiId.equals("") && lastEpisodeDate!=null && !lastEpisodeDate.equals("")  ){
			        queryBuf.append(" and ");
					queryBuf.append(" m.patientDetailsTbl.patientId = '"+patientId+"' and m.patientName = '"+patientName+"' and m.caseSheetId = '"+caseSheetID+"' and m.locationId = '"+locationVal+"' and m.episodeDetailsTbl.episodeId = '"+lastEpiId+"' and m.lastEpisodeDate = '"+sdf.format(lastEpisodeDate)+"' ");
				}
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("") && lastEpiFromDate!=null && !lastEpiFromDate.equals("") && lastEpiToDate!=null && !lastEpiToDate.equals("") ){
			        queryBuf.append(" and ");
					queryBuf.append(" m.genDate between '" + sdf.format(fromDate) + "' and  '" + sdf.format(toDate) + "' and  ( m.lastEpisodeDate between '"+sdf.format(lastEpiFromDate)+"' and '"+sdf.format(lastEpiToDate)+"') ");
				}
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" m.genDate between '" + sdf.format(fromDate) + "' and  '" + sdf.format(toDate) + "' ");
					
				}
				if(lastEpiFromDate != null && !lastEpiFromDate.equals("") && lastEpiToDate != null && !lastEpiToDate.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" m.lastEpisodeDate between '" + sdf.format(lastEpiFromDate) + "' and  '" + sdf.format(lastEpiToDate) + "' ");
				}
				if(searchString!=null && !searchString.equals("")) {					
					queryBuf.append(" and ( (UPPER(m.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(m.patientName) like '%"+searchString+"%') or (UPPER(m.caseSheetId) like '%"+searchString+"%') or (UPPER(m.episodeDetailsTbl.episodeId) like '%"+searchString+"%') )");
				}
				
				  StringBuffer queryBuf1  		= 	new StringBuffer("select count(m.fileCreationId) from FileCreationTbl m where m.fileStatus = '1' ");
					 
				  if(patientId!=null && !patientId.equals("") && patientName!=null && !patientName.equals("") && caseSheetID!=null && !caseSheetID.equals("") && locationVal!=null && !locationVal.equals("") && lastEpiId!=null && !lastEpiId.equals("") && lastEpisodeDate!=null && !lastEpisodeDate.equals("")  ){
				        queryBuf1.append(" and ");
						queryBuf1.append(" m.patientDetailsTbl.patientId = '"+patientId+"' and m.patientName = '"+patientName+"' and m.caseSheetId = '"+caseSheetID+"' and m.locationId = '"+locationVal+"' and m.episodeDetailsTbl.episodeId = '"+lastEpiId+"' and m.lastEpisodeDate = '"+sdf.format(lastEpisodeDate)+"' ");
					}
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("") && lastEpiFromDate!=null && !lastEpiFromDate.equals("") && lastEpiToDate!=null && !lastEpiToDate.equals("") ){
				        queryBuf1.append(" and ");
						queryBuf1.append(" m.genDate between '" + sdf.format(fromDate) + "' and  '" + sdf.format(toDate) + "' and  ( m.lastEpisodeDate between '"+sdf.format(lastEpiFromDate)+"' and '"+sdf.format(lastEpiToDate)+"') ");
					}
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")){
						queryBuf1.append(" and ");
						queryBuf1.append(" m.genDate between '" + sdf.format(fromDate) + "' and  '" + sdf.format(toDate) + "' ");
						
					}
					if(lastEpiFromDate != null && !lastEpiFromDate.equals("") && lastEpiToDate != null && !lastEpiToDate.equals("")){
						queryBuf1.append(" and ");
						queryBuf1.append(" m.lastEpisodeDate between '" + sdf.format(lastEpiFromDate) + "' and  '" + sdf.format(lastEpiToDate) + "' ");
					}
					if(searchString!=null && !searchString.equals("")) {					
						queryBuf1.append(" and ( (UPPER(m.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(m.patientName) like '%"+searchString+"%') or (UPPER(m.caseSheetId) like '%"+searchString+"%') or (UPPER(m.episodeDetailsTbl.episodeId) like '%"+searchString+"%') )");
					}
					String qury=queryBuf1.toString();
						Long size				=   (Long)session.createQuery(qury).uniqueResult();
						if(size!=null){
							listSize			=	size.intValue();
						}
						String query			=	queryBuf.toString();
						Query qry = session.createQuery(query).setMaxResults(pageSize);
						qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
						screeningList = (List<Object[]>) qry.list();
						session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
		         if(session.isOpen()){
	        	 	session.close();
		         }
			}
			return new EntityWithPageCount(screeningList,listSize);
		}
		
		public EntityWithPageCount searchInactiveFileCreationDetails(Date fromDate,Date toDate,String patientId,String patientName,Integer locationVal,String lastEpiId,Date lastEpisodeDate,String caseSheetID,Date lastEpiFromDate,Date lastEpiToDate, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
			log.info("-----: searchFileCreationDetails Method :-----");
			SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
			List<Object[]> screeningList		= 	null;
			int listSize						=	0;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				StringBuffer queryBuf = new StringBuffer("select m.patientDetailsTbl.patientId,m.patientName,m.caseSheetId,m.episodeDetailsTbl.episodeId,m.lastEpisodeDate,m.locationId,m.fileStatus,m.fileCreationId from FileCreationTbl m where m.fileStatus='0' ");
				
				if(patientId!=null && !patientId.equals("") && patientName!=null && !patientName.equals("") && caseSheetID!=null && !caseSheetID.equals("") && locationVal!=null && !locationVal.equals("") && lastEpiId!=null && !lastEpiId.equals("") && lastEpisodeDate!=null && !lastEpisodeDate.equals("")  ){
			        queryBuf.append(" and ");
					queryBuf.append(" m.patientDetailsTbl.patientId = '"+patientId+"' and m.patientName = '"+patientName+"' and m.caseSheetId = '"+caseSheetID+"' and m.locationId = '"+locationVal+"' and m.episodeDetailsTbl.episodeId = '"+lastEpiId+"' and m.lastEpisodeDate = '"+sdf.format(lastEpisodeDate)+"' ");
				}
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("") && lastEpiFromDate!=null && !lastEpiFromDate.equals("") && lastEpiToDate!=null && !lastEpiToDate.equals("") ){
			        queryBuf.append(" and ");
					queryBuf.append(" m.genDate between '" + sdf.format(fromDate) + "' and  '" + sdf.format(toDate) + "' and  ( m.lastEpisodeDate between '"+sdf.format(lastEpiFromDate)+"' and '"+sdf.format(lastEpiToDate)+"') ");
				}
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" m.genDate between '" + sdf.format(fromDate) + "' and  '" + sdf.format(toDate) + "' ");
					
				}
				if(searchString!=null && !searchString.equals("")) {					
					queryBuf.append(" and ( (UPPER(m.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(m.patientName) like '%"+searchString+"%') or (UPPER(m.caseSheetId) like '%"+searchString+"%') or (UPPER(m.episodeDetailsTbl.episodeId) like '%"+searchString+"%') )");
				}
				
				  StringBuffer queryBuf1  		= 	new StringBuffer("select count(m.fileCreationId) from FileCreationTbl m where m.fileStatus = '0' ");
					 
				  if(patientId!=null && !patientId.equals("") && patientName!=null && !patientName.equals("") && caseSheetID!=null && !caseSheetID.equals("") && locationVal!=null && !locationVal.equals("") && lastEpiId!=null && !lastEpiId.equals("") && lastEpisodeDate!=null && !lastEpisodeDate.equals("")  ){
					  queryBuf1.append(" and ");
					  queryBuf1.append(" m.patientDetailsTbl.patientId = '"+patientId+"' and m.patientName = '"+patientName+"' and m.caseSheetId = '"+caseSheetID+"' and m.locationId = '"+locationVal+"' and m.episodeDetailsTbl.episodeId = '"+lastEpiId+"' and m.lastEpisodeDate = '"+sdf.format(lastEpisodeDate)+"' ");
					}
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("") && lastEpiFromDate!=null && !lastEpiFromDate.equals("") && lastEpiToDate!=null && !lastEpiToDate.equals("") ){
						queryBuf1.append(" and ");
						queryBuf1.append(" m.genDate between '" + sdf.format(fromDate) + "' and  '" + sdf.format(toDate) + "' and  ( m.lastEpisodeDate between '"+sdf.format(lastEpiFromDate)+"' and '"+sdf.format(lastEpiToDate)+"') ");
					}
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")){
						queryBuf1.append(" and ");
						queryBuf1.append(" m.genDate between '" + sdf.format(fromDate) + "' and  '" + sdf.format(toDate) + "' ");
						
					}
					if(searchString!=null && !searchString.equals("")) {					
						queryBuf1.append(" and ( (UPPER(m.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(m.patientName) like '%"+searchString+"%') or (UPPER(m.caseSheetId) like '%"+searchString+"%') or (UPPER(m.episodeDetailsTbl.episodeId) like '%"+searchString+"%') )");
					}
						Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
						if(size!=null){
							listSize			=	size.intValue();
						}
						String query			=	queryBuf.toString();
						Query qry = session.createQuery(query).setMaxResults(pageSize);
						qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
						screeningList = (List<Object[]>) qry.list();
						session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
		         if(session.isOpen()){
	        	 	session.close();
		         }
			}
			return new EntityWithPageCount(screeningList,listSize);
		}
		public EntityWithPageCount searchRequestData(Date fromDate,Date toDate,String patientId,String patientName,Integer locationVal,String lastEpiId,Date lastEpisodeDate,String caseSheetID, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
			log.info("-----: searchRequestData Method :-----");
			SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
			List<Object[]> screeningList		= 	null;
			int listSize						=	0;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				StringBuffer queryBuf = new StringBuffer("select m.patientDetailsTbl.patientId,m.patientName,m.caseSheetId,m.episodeDetailsTbl.episodeId,m.lastEpisodeDate,m.reqToLoc,m.raisedBy,m.fileStatus,m.fileCreationId from FileCreationTbl m where m.isRequest='1' and (m.isRejected='0' or isConfirmReq='0') ");
				
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")){
			        queryBuf.append(" and ");
					queryBuf.append(" m.genDate between '" + sdf.format(fromDate) + "' and  '" + sdf.format(toDate) + "' ");
				}
				
				if(patientId!=null && !patientId.equals("") && patientName!=null && !patientName.equals("") && caseSheetID!=null && !caseSheetID.equals("") && locationVal!=null && !locationVal.equals("") && lastEpiId!=null && !lastEpiId.equals("") && lastEpisodeDate!=null && !lastEpisodeDate.equals("")  ){
			        queryBuf.append(" and ");
					queryBuf.append(" m.patientDetailsTbl.patientId = '"+patientId+"' and m.patientName = '"+patientName+"' and m.caseSheetId = '"+caseSheetID+"' and m.locationId = '"+locationVal+"' and m.episodeDetailsTbl.episodeId = '"+lastEpiId+"' and m.lastEpisodeDate = '"+sdf.format(lastEpisodeDate)+"' ");
				}
				
				if(searchString!=null && !searchString.equals("")) {					
					queryBuf.append(" and ( (UPPER(m.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(m.patientName) like '%"+searchString+"%') or (UPPER(m.caseSheetId) like '%"+searchString+"%') or (UPPER(m.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  )");
				}
				
				  StringBuffer queryBuf1  		= 	new StringBuffer("select count(m.fileCreationId) from FileCreationTbl m where m.isRequest = '1' and (m.isRejected='0' or isConfirmReq='0') ");
					
				  if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")){
				        queryBuf1.append(" and ");
						queryBuf1.append(" m.genDate between '" + sdf.format(fromDate) + "' and  '" + sdf.format(toDate) + "'");
					}
				  
				  if(patientId!=null && !patientId.equals("") && patientName!=null && !patientName.equals("") && caseSheetID!=null && !caseSheetID.equals("") && locationVal!=null && !locationVal.equals("") && lastEpiId!=null && !lastEpiId.equals("") && lastEpisodeDate!=null && !lastEpisodeDate.equals("")  ){
				        queryBuf1.append(" and ");
						queryBuf1.append(" m.patientDetailsTbl.patientId = '"+patientId+"' and m.patientName = '"+patientName+"' and m.caseSheetId = '"+caseSheetID+"' and m.locationId = '"+locationVal+"' and m.episodeDetailsTbl.episodeId = '"+lastEpiId+"' and m.lastEpisodeDate = '"+sdf.format(lastEpisodeDate)+"' ");
					}
					
					if(searchString!=null && !searchString.equals("")) {					
						queryBuf1.append(" and ( (UPPER(m.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(m.patientName) like '%"+searchString+"%') or (UPPER(m.caseSheetId) like '%"+searchString+"%') or (UPPER(m.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  )");
					}
						Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
						if(size!=null){
							listSize			=	size.intValue();
						}
						String query			=	queryBuf.toString();
						Query qry = session.createQuery(query).setMaxResults(pageSize);
						qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
						screeningList = (List<Object[]>) qry.list();
						session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
		         if(session.isOpen()){
	        	 	session.close();
		         }
			}
			return new EntityWithPageCount(screeningList,listSize);
		}
		public EntityWithPageCount searchFileTransferRequest(Date fromDate,Date toDate,String patientId,String patientName,String locationVal,String lastEpiId,Date lastEpisodeDate,String caseSheetID,Date lastEpiFromDate,Date lastEpiToDate, Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
			log.info("-----: searchFileTransferRequest Method :-----");
			SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
			List<Object[]> screeningList		= 	null;
			int listSize						=	0;
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				StringBuffer queryBuf = new StringBuffer("select m.patientDetailsTbl.patientId,m.patientName,m.caseSheetId,m.episodeDetailsTbl.episodeId,m.lastEpisodeDate,m.locationId,m.fileStatus,m.fileCreationId from FileCreationTbl m where m.fileStatus='1' ");
				
				if(patientId!=null && !patientId.equals("") && patientName!=null && !patientName.equals("") && caseSheetID!=null && !caseSheetID.equals("") && locationVal!=null && !locationVal.equals("") && lastEpiId!=null && !lastEpiId.equals("") && lastEpisodeDate!=null && !lastEpisodeDate.equals("")  ){
			        queryBuf.append(" and ");
					queryBuf.append(" m.patientDetailsTbl.patientId = '"+patientId+"' and m.patientName = '"+patientName+"' and m.caseSheetId = '"+caseSheetID+"' and m.locationId = '"+locationVal+"' and m.episodeDetailsTbl.episodeId = '"+lastEpiId+"' and m.lastEpisodeDate = '"+sdf.format(lastEpisodeDate)+"' ");
				}
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("") && lastEpiFromDate!=null && !lastEpiFromDate.equals("") && lastEpiToDate!=null && !lastEpiToDate.equals("") ){
			        queryBuf.append(" and ");
					queryBuf.append(" m.genDate between '" + sdf.format(fromDate) + "' and  '" + sdf.format(toDate) + "' and  ( m.lastEpisodeDate between '"+sdf.format(lastEpiFromDate)+"' and '"+sdf.format(lastEpiToDate)+"') ");
				}
				if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" m.genDate between '" + sdf.format(fromDate) + "' and  '" + sdf.format(toDate) + "' ");
				}
				if(lastEpiFromDate != null && !lastEpiFromDate.equals("") && lastEpiToDate != null && !lastEpiToDate.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" m.lastEpisodeDate between '" + sdf.format(lastEpiFromDate) + "' and  '" + sdf.format(lastEpiToDate) + "' ");
				}
				if(locationVal != null && !locationVal.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" m.locationId = '" + locationVal + "' ");
				}
				if(searchString!=null && !searchString.equals("")) {					
					queryBuf.append(" and ( (UPPER(m.patientDetailsTbl.patientId) like '%"+searchString.toUpperCase()+"%') or (UPPER(m.patientName) like '%"+searchString.toUpperCase()+"%') or (UPPER(m.caseSheetId) like '%"+searchString.toUpperCase()+"%') or (UPPER(m.episodeDetailsTbl.episodeId) like '%"+searchString.toUpperCase()+"%'))");
				}
				
				  StringBuffer queryBuf1  		= 	new StringBuffer("select count(m.fileCreationId) from FileCreationTbl m where m.fileStatus = '1' ");
					 
				  if(patientId!=null && !patientId.equals("") && patientName!=null && !patientName.equals("") && caseSheetID!=null && !caseSheetID.equals("") && locationVal!=null && !locationVal.equals("") && lastEpiId!=null && !lastEpiId.equals("") && lastEpisodeDate!=null && !lastEpisodeDate.equals("")  ){
				        queryBuf1.append(" and ");
						queryBuf1.append(" m.patientDetailsTbl.patientId = '"+patientId+"' and m.patientName = '"+patientName+"' and m.caseSheetId = '"+caseSheetID+"' and m.locationId = '"+locationVal+"' and m.episodeDetailsTbl.episodeId = '"+lastEpiId+"' and m.lastEpisodeDate = '"+sdf.format(lastEpisodeDate)+"' ");
					}
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("") && lastEpiFromDate!=null && !lastEpiFromDate.equals("") && lastEpiToDate!=null && !lastEpiToDate.equals("") ){
				        queryBuf1.append(" and ");
						queryBuf1.append(" m.genDate between '" + sdf.format(fromDate) + "' and  '" + sdf.format(toDate) + "' and  ( m.lastEpisodeDate between '"+sdf.format(lastEpiFromDate)+"' and '"+sdf.format(lastEpiToDate)+"') ");
					}
					if(locationVal != null && !locationVal.equals("")){
						queryBuf1.append(" and ");
						queryBuf1.append(" m.locationId = '" + locationVal + "' ");
					}
					if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")){
						queryBuf1.append(" and ");
						queryBuf1.append(" m.genDate between '" + sdf.format(fromDate) + "' and  '" + sdf.format(toDate) + "' ");
					}
					if(lastEpiFromDate != null && !lastEpiFromDate.equals("") && lastEpiToDate != null && !lastEpiToDate.equals("")){
						queryBuf1.append(" and ");
						queryBuf1.append(" m.lastEpisodeDate between '" + sdf.format(lastEpiFromDate) + "' and  '" + sdf.format(lastEpiToDate) + "' ");
					}
					if(searchString!=null && !searchString.equals("")) {					
						queryBuf1.append(" and ( (UPPER(m.patientDetailsTbl.patientId) like '%"+searchString.toUpperCase()+"%') or (UPPER(m.patientName) like '%"+searchString.toUpperCase()+"%') or (UPPER(m.caseSheetId) like '%"+searchString.toUpperCase()+"%')  or (UPPER(m.episodeDetailsTbl.episodeId) like '%"+searchString.toUpperCase()+"%'))");
					}
						Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
						if(size!=null){
							listSize			=	size.intValue();
						}
						String query			=	queryBuf.toString();
						Query qry = session.createQuery(query).setMaxResults(pageSize);
						qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
						screeningList = (List<Object[]>) qry.list();
						session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				util.printStackTraceMessage(e);
				log.error(e);
			}
			finally {
		         if(session.isOpen()){
	        	 	session.close();
		         }
			}
			return new EntityWithPageCount(screeningList,listSize);
		}
}
