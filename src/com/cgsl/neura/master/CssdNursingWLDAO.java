package com.cgsl.neura.master;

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


/**
 * may 2015
 * @author shravani
 * @version
 */
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class CssdNursingWLDAO {

	org.apache.log4j.Logger log		=	Logger.getLogger(CssdNursingWLDAO.class);
	Utility 	util				=	Utility.getInstance();
	
	public EntityWithPageCount searchRequestSets(Date fromDate,Date toDate,String setName1,String departmentName1,Long setId1,String setCode1,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		List<Object[]> screeningListSize 	= 	null; // count perpose by Rahiman
		Date   tDate = null;
		boolean Clause = true;
		boolean countClause = true;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.masterNursingStationTbl.nursingStationDesc,e.masterSetTbl.setDesc,e.masterSetTbl.setId,e.masterSetTbl.setCode,e.requestId,e.issuedQty,e.requestBy,e.masterSterilizationTbl.sterlDesc,e.generatedDate,e.itemIssueDate,e.status from CssdRequestDetailsTbl e where e.status in ('Rejected','Accepted','Issued','Returned','Recall','RecallSucess') ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.dateOfRequest >= '"+sdf.format(fromDate)+"' and e.dateOfRequest <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and e.dateOfRequest >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(setName1!=null && !setName1.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("  e.masterSetTbl.setId='"+setName1+"' ");
				Clause = false;
			}
			
			if(setId1!=null && setId1>0){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("  e.masterSetTbl.setId='"+setId1+"'");
				Clause = false;
			}
			if(setCode1!=null && !setCode1.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("  e.masterSetTbl.setCode='"+setCode1+"'");
				Clause = false;
			}
			if(departmentName1!=null && !departmentName1.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("  e.masterNursingStationTbl.nursingStationId='"+departmentName1+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and((UPPER(e.masterSetTbl.setCode) like '%"+searchString+"%') or (UPPER(e.masterSetTbl.setDesc) like '%"+searchString+"%') or (UPPER(e.masterSterilizationTbl.sterlDesc) like '%"+searchString+"%')  or (UPPER(e.status) like '%"+searchString+"%') or (UPPER(e.requestBy) like '%"+searchString+"%'))");
				Clause = false;
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.itemIssueDate desc");
					break;
				case 1:
					queryBuf.append(" order by e.masterSetTbl.setDesc "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.masterSetTbl.setId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterSetTbl.setCode "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.requestId "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.requestQty "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.requestBy "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.typeOfSterilization "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.dateOfRequest "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by e.itemIssueDate  "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by e.status  "+sortDirection+"");
					break;
				
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.requestId) from CssdRequestDetailsTbl e where e.status in ('Rejected','Accepted','Issued','Returned','Recall','RecallSucess') ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and e.dateOfRequest >= '"+sdf.format(fromDate)+"' and e.dateOfRequest <= '"+sdf.format(tDate)+"'");
				countClause = false;
			}else{
				queryBuf1.append(" and e.dateOfRequest >= '"+util.getCurrentServerDate()+"'");
				countClause = false;
			}
			if(setName1!=null && !setName1.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" e.masterSetTbl.setId='"+setName1+"' ");
				countClause = false;
			}
			
			if(setId1!=null && setId1>0){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append (" e.masterSetTbl.setId='"+setId1+"'");
				countClause = false;
			}
			if(setCode1!=null && !setCode1.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append("  e.masterSetTbl.setCode='"+setCode1+"'");
				countClause = false;
			}
			if(departmentName1!=null && !departmentName1.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append("  e.masterNursingStationTbl.nursingStationId='"+departmentName1+"' ");
				countClause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and((UPPER(e.masterSetTbl.setCode) like '%"+searchString+"%') or (UPPER(e.masterSetTbl.setDesc) like '%"+searchString+"%'))");
				countClause = false;
			}
			
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list(); // count perpose by Rahiman
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList,screeningListSize.size());
	}
	public EntityWithPageCount searchRejectSets(Date fromDate,Date toDate,String setName2,String departmentName2,Long setId2,String setCode2,Long sendSetID,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		List<Object[]> screeningListSize 	= 	null; // count perpose by Rahiman
		Date   tDate = null;
		boolean Clause = true;
		boolean countClause = true;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.masterNursingStationTbl.nursingStationDesc,e.masterSetTbl.setDesc,e.masterSetTbl.setId,e.sendSetId,e.requestQty,e.rejectedBy,e.rejectedReason,e.generatedDate,e.status,e.masterSetTbl.setCode from CssdSendSetDetailsTbl e where e.status='Rejected' ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and e.dateOfRequest >= '"+sdf.format(fromDate)+"' and e.dateOfRequest <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and e.dateOfRequest >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(setId2!=null && setId2>0){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" e.masterSetTbl.setId='"+setId2+"'");
				Clause = false;
			}
			if(setCode2!=null && !setCode2.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" e.masterSetTbl.setCode='"+setCode2+"'");
				Clause = false;
			}
			if(departmentName2!=null && !departmentName2.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("  e.masterNursingStationTbl.nursingStationId='"+departmentName2+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and((UPPER(e.masterSetTbl.setCode) like '%"+searchString+"%') or (UPPER(e.masterSetTbl.setDesc) like '%"+searchString+"%') or (UPPER(e.rejectedBy) like '%"+searchString+"%') or (UPPER(e.rejectedReason) like '%"+searchString+"%'))");
				Clause = false;
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.generatedDate desc");
					break;
				case 1:
					queryBuf.append(" order by e.masterSetTbl.setDesc "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.masterSetTbl.setId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.requestQty "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.rejectedBy "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.rejectedReason "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.dateOfRequest "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.status  "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.dateOfRequest "+sortDirection+"");
					break;
				
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.sendSetId) from CssdSendSetDetailsTbl  e where e.status='Rejected' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append("and  e.dateOfRequest >= '"+sdf.format(fromDate)+"' and e.dateOfRequest <= '"+sdf.format(tDate)+"'");
				countClause = false;
			}else{
				queryBuf1.append("and e.dateOfRequest >= '"+util.getCurrentServerDate()+"'");
				countClause = false;
			}
			if(setId2!=null && setId2>0){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append (" e.masterSetTbl.setId='"+setId2+"'");
				countClause = false;
			}
			if(setCode2!=null && !setCode2.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" e.masterSetTbl.setCode='"+setCode2+"'");
				countClause = false;
			}
			if(departmentName2!=null && !departmentName2.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append("  e.masterNursingStationTbl.nursingStationId='"+departmentName2+"' ");
				countClause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and((UPPER(e.masterSetTbl.setCode) like '%"+searchString+"%') or (UPPER(e.masterSetTbl.setDesc) like '%"+searchString+"%'))");
				countClause = false;
			}
			
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list(); // count perpose by Rahiman
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			
			session.getTransaction().commit();
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList,screeningListSize.size());
	}
	//shravani
		public EntityWithPageCount searchCssdMaterilas(String setId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
			
			List<Object[]> screeningList		= 	null;
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{			
				session.beginTransaction();
				StringBuffer queryBuf  		= 	new StringBuffer("select p.itemDesc,p.referenceNo,p.quantity from MasterItemTbl p ");
				if(setId != null && !setId.equals("")) {
					queryBuf.append(" where p.masterSetTbl.setId = '"+setId+"'");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ((UPPER(p.itemDesc) like '%"+searchString+"%'))" );
				 }
				switch(sortColumn) {
				case 0:
					queryBuf.append(" order by p.itemDesc "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by p.itemDesc "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by p.referenceNo "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by p.quantity "+sortDirection+"");
					break;
				}
				String query			=	queryBuf.toString();
				Query qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<Object[]>) qry.list();
				session.getTransaction().commit();
			} catch(Exception e) {
				util.printStackTraceMessage(e);
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
		    }
			return new EntityWithPageCount(screeningList,screeningList.size());
		}
}