package com.cgsl.neura.master;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.CssdStoreTbl;
import com.cgsl.neura.bean.InspectionAssemblyZoneTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","unlikely-arg-type"})
	public class CssdWLDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(CssdWLDAO.class);
	Utility 	util				=	Utility.getInstance();
	
	//rajababu
	public EntityWithPageCount searchCssdWL(Date fromDate,Date toDate,String setName,Long setId,String setCode1,String deptId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		List<Object[]> screeningListSize 	= 	null; // count perpose by Rahiman
		boolean Clause = true;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select i.masterNursingStationTbl.nursingStationDesc,i.masterSetTbl.setDesc,i.masterSetTbl.setId,i.requestQty,i.requestBy,i.generatedDate,i.itemIssueDate,i.status,i.requestId,i.masterSetTbl.setCode,i.checkFlag,i.issuedQty from CssdRequestDetailsTbl i where i.status in ('Pending','Issued','Accepted','Recall','RecallSucess') ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and i.dateOfRequest >= '"+sdf.format(fromDate)+"' and   i.dateOfRequest <= '"+sdf.format(toDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and i.dateOfRequest >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(setId!=null && setId>0){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.masterSetTbl.setId='"+setId+"' ");
				Clause = false;
			}
			//if(setCode1!=null && setCode1>0){
			if(setCode1!=null && !setCode1.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.masterSetTbl.setCode='"+setCode1+"' ");
				Clause = false;
			}
			if(deptId!=null && !deptId.equals("") ){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.masterNursingStationTbl.nursingStationId='"+deptId+"' ");
				Clause = false;
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and((UPPER(i.masterSetTbl.setDesc) like '%"+searchString+"%')  or (UPPER(i.masterSetTbl.setCode) like '%"+searchString+"%') or (UPPER(i.requestBy) like '%"+searchString+"%') or (UPPER(i.status) like '%"+searchString+"%') or (UPPER(i.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%')  or (UPPER(to_char(i.masterSetTbl.setId)) like '%"+searchString+"%') )");
			}
			//sohaib
			switch(sortColumn) {
			case 0:
				queryBuf.append(" order by i.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
				break;
			case 1:
				queryBuf.append(" order by i.masterSetTbl.setDesc "+sortDirection+"");
				break;
			case 2:
				queryBuf.append(" order by i.masterSetTbl.setId "+sortDirection+"");
				break;
			case 3:
				queryBuf.append(" order by i.masterSetTbl.setCode "+sortDirection+"");
				break;
			case 4:
				queryBuf.append(" order by i.requestQty "+sortDirection+"");
				break;
			case 5:
				queryBuf.append(" order by i.requestBy "+sortDirection+"");
				break;
			case 6:
				queryBuf.append(" order by i.generatedDate "+sortDirection+"");
				break;
			case 7:
				queryBuf.append(" order by i.itemIssueDate "+sortDirection+"");
				break;
			case 8:
				queryBuf.append(" order by i.status "+sortDirection+"");
				break;
			case 9:
				//queryBuf.append(" order by i.masterSetTbl.setCode "+sortDirection+"");
				queryBuf.append(" order by i.requestId "+sortDirection+"");
				break;
			case 10:
				queryBuf.append(" order by i.issuedQty "+sortDirection+"");
				break;
			case 11:
				queryBuf.append(" order by i.issuedQty "+sortDirection+"");
				break;	
		}
//			switch(sortColumn) {
//				case 0:
//					queryBuf.append(" order by i.requestId desc");
//					break;
//				case 1:
//					queryBuf.append(" order by i.masterSetTbl.setDesc "+sortDirection+"");
//					break;
//				case 2:
//					queryBuf.append(" order by i.masterSetTbl.setId "+sortDirection+"");
//					break;
//				case 3:
//					queryBuf.append(" order by i.requestQty "+sortDirection+"");
//					break;
//				case 4:
//					queryBuf.append(" order by i.requestBy "+sortDirection+"");
//					break;
//				case 5:
//					queryBuf.append(" order by i.dateOfRequest "+sortDirection+"");
//					break;
//				case 6:
//					queryBuf.append(" order by i.itemIssueDate "+sortDirection+"");
//					break;
//				case 7:
//					queryBuf.append(" order by i.status "+sortDirection+"");
//					break;
//				case 8:
//					queryBuf.append(" order by i.status "+sortDirection+"");
//					break;
//				case 9:
//					//queryBuf.append(" order by i.masterSetTbl.setCode "+sortDirection+"");
//					queryBuf.append(" order by i.requestId "+sortDirection+"");
//					break;
//				case 10:
//					queryBuf.append(" order by i.checkFlag "+sortDirection+"");
//					break;
//				case 11:
//					queryBuf.append(" order by i.issuedQty "+sortDirection+"");
//					break;	
//			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.requestId) from CssdRequestDetailsTbl i where i.status in ('Pending','Issued','Accepted','Recall','RecallSucess') ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and   i.dateOfRequest >= '"+sdf.format(fromDate)+"' and i.dateOfRequest <= '"+sdf.format(toDate)+"'");
				Clause = false;
			}else{
				queryBuf1.append(" and  i.dateOfRequest >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(setId!=null && !setId.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append("i.masterSetTbl.setId='"+setId+"' ");
				Clause = false;
			}
			if(setCode1!=null && !setCode1.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" i.masterSetTbl.setCode='"+setCode1+"' ");
				Clause = false;
			}
			if(deptId!=null && !deptId.equals("") ){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" i.masterNursingStationTbl.nursingStationId='"+deptId+"' ");
				Clause = false;
			}
			
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
				
			}
			
			String query			=	queryBuf.toString();
			log.info("-------"+query);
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
		
		return new EntityWithPageCount(screeningList,screeningListSize.size()); //Size added by Rahiman
		
	}
	//shravani
	public EntityWithPageCount searchRejectedSets(Date fromDate,Date toDate,String setName,Long setId,String setCode3, String deptId3,String status,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		List<Object[]> screeningListSize 	= 	null; // count perpose by Rahiman
		Date   tDate 						= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("select i.masterNursingStationTbl.nursingStationDesc,i.masterSetTbl.setDesc,i.masterSetTbl.setId,i.requestId,i.issuedQty,i.recievedBy,i.recievedComments,i.generatedDate,i.masterSterilizationTbl.sterlDesc,i.status,i.masterSetTbl.setCode from CssdRequestDetailsTbl i where i.status in ('Rejected','Decontamination','Inspection','Returned','RecallSucess') ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and i.dateOfRequest >= '"+sdf.format(fromDate)+"' and   i.dateOfRequest <= '"+sdf.format(toDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and i.dateOfRequest >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(setId!=null && setId>0){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.masterSetTbl.setId='"+setId+"' ");
				Clause = false;
			}
			if(setCode3!=null && !setCode3.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.masterSetTbl.setCode='"+setCode3+"' ");
				Clause = false;
			}
			if(deptId3!=null && !deptId3.equals("") ){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.masterNursingStationTbl.nursingStationId='"+deptId3+"'");
				Clause = false;
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(i.masterSetTbl.setCode) like '%"+searchString+"%') or (UPPER(i.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(i.status) like '%"+searchString+"%') or (UPPER(i.recievedBy) like '%"+searchString+"%') or (UPPER(i.recievedComments) like '%"+searchString+"%') or (UPPER(i.masterSetTbl.setDesc) like '%"+searchString+"%') or (UPPER(i.masterSterilizationTbl.sterlDesc) like '%"+searchString+"%')  or (UPPER(i.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(to_char(i.masterSetTbl.setId)) like '%"+searchString+"%')   )");
			}
			//sohaib
			switch(sortColumn) {       
			case 0:
				queryBuf.append(" order by i.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
				break;
			case 1:
				queryBuf.append(" order by i.masterSetTbl.setDesc "+sortDirection+"");
				break;
			case 2:
				queryBuf.append(" order by i.masterSetTbl.setId "+sortDirection+"");
				break;
			case 3:
				queryBuf.append(" order by i.masterSetTbl.setCode "+sortDirection+"");
				break;
			case 4:
				queryBuf.append(" order by i.requestId "+sortDirection+"");
				break;
			case 5:
				queryBuf.append(" order by i.issuedQty "+sortDirection+"");
				break;
			case 6:
				queryBuf.append(" order by i.recievedBy "+sortDirection+"");
				break;
			case 7:
				queryBuf.append(" order by i.recievedComments "+sortDirection+"");
				break;
			case 8:
				queryBuf.append(" order by i.generatedDate "+sortDirection+"");
				break;
			case 9:
				queryBuf.append(" order by i.masterSterilizationTbl.sterlDesc "+sortDirection+"");
				break;
			case 10:
				queryBuf.append(" order by i.status "+sortDirection+"");
				break;
			case 11:
				queryBuf.append(" order by i.masterSetTbl.setCode "+sortDirection+"");
				break;
				
				
		}
//			switch(sortColumn) {
//				case 0:
//					queryBuf.append(" order by i.generatedDate desc");
//					break;
//				case 1:
//					queryBuf.append(" order by i.masterSetTbl.setDesc "+sortDirection+"");
//					break;
//				case 2:
//					queryBuf.append(" order by i.masterSetTbl.setId "+sortDirection+"");
//					break;
//				case 3:
//					queryBuf.append(" order by i.requestId "+sortDirection+"");
//					break;
//				case 4:
//					queryBuf.append(" order by i.issuedQty "+sortDirection+"");
//					break;
//				case 5:
//					queryBuf.append(" order by i.recievedBy "+sortDirection+"");
//					break;
//				case 6:
//					queryBuf.append(" order by i.recievedComments "+sortDirection+"");
//					break;
//				case 7:
//					queryBuf.append(" order by i.dateOfRequest "+sortDirection+"");
//					break;
//				case 8:
//					queryBuf.append(" order by i.masterSterilizationTbl.sterlDesc "+sortDirection+"");
//					break;
//				case 9:
//					queryBuf.append(" order by i.status "+sortDirection+"");
//					break;
//				case 10:
//					queryBuf.append(" order by i.masterSetTbl.setCode "+sortDirection+"");
//					break;
//					
//					
//			}
			 StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.requestId) from CssdRequestDetailsTbl i where i.status in ('Rejected','Decontamination','Inspection','Returned','RecallSucess') ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and   i.dateOfRequest >= '"+sdf.format(fromDate)+"' and i.dateOfRequest <= '"+sdf.format(tDate)+"'");
				countClause = false;
			}else{
				queryBuf1.append(" and  i.dateOfRequest >= '"+util.getCurrentServerDate()+"'");
				countClause = false;
			}
			if(setId!=null && setId>0){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" i.masterSetTbl.setId='"+setId+"' ");
				countClause = false;
			}
			if(setCode3!=null && !setCode3.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" i.masterSetTbl.setCode='"+setCode3+"' ");
				countClause = false;
			}
			if(deptId3!=null && !deptId3.equals("") ){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" i.masterNursingStationTbl.nursingStationId='"+deptId3+"' ");
				countClause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(i.masterSetTbl.setCode) like '%"+searchString+"%')  or (UPPER(i.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%'))");
			}
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			
			if(size!=null){
				
			}
			String query			=	queryBuf.toString();
			log.info(" -------------------"+ query);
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
		return new EntityWithPageCount(screeningList,screeningListSize.size()); //Size added by Rahiman
	}
	//shravani
	public EntityWithPageCount searchCssdMaterilas(String setId,String setCode,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		List<Object[]> screeningList		= 	null;
		int listSize						=	0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean Clause = true;
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select p.itemDesc,p.referenceNo,p.quantity from MasterItemTbl p ");
			if(setId != null && !setId.equals("")) {
				queryBuf.append(" where p.masterSetTbl.setId = '"+setId+"'");
			}
			if(setCode!=null && !setCode.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("  p.masterSetTbl.setCode='"+setCode+"' ");
				Clause = false;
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
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(p.masterSetTbl.setId) from MasterItemTbl p ");
			if(setId != null && !setId.equals("")) {
				queryBuf1.append(" where p.masterSetTbl.setId = '"+setId+"'");
			}
			if(setCode!=null && !setCode.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append("  p.masterSetTbl.setCode='"+setCode+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(p.itemDesc) like '%"+searchString+"%'))" );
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
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList,listSize);
	}
	//SHRAVANI
	public int updateCssdRequestColumnStatus(String id,String status){
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
		int  i              = 	0;    
		try{
			session.beginTransaction();
			i =	session.createQuery("update CssdRequestDetailsTbl b set b.status='"+status+"'  where b.requestId="+id+" ").executeUpdate(); 
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return i;
	}
	//pallavi
	public EntityWithPageCount searchSetCssdsWL(Date fromDate,Date toDate,String setName, Long setId,String setCode2,String deptId2,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		List<Object[]> screeningListSize 	= 	null; // count perpose by Rahiman
		Date   tDate 						= 	null;
		boolean Clause = true;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			
			
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  			= 	new StringBuffer("select (select e.nursingStationDesc from MasterNursingStationTbl e where e.nursingStationId=i.masterNursingStationTbl.nursingStationId),i.masterSetTbl.setDesc,i.masterSetTbl.setId,i.sendSetId,i.requestQty,i.sentBy,i.generatedDate,i.masterSterilizationTbl.sterlDesc,i.status,i.masterSetTbl.setCode,i.batchNo from CssdSendSetDetailsTbl i where i.status in('Pending','Decontamination','Inspection','Accepted','Rejected','Resent','Miscllaneous') and i.isExpired=0 ");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and i.dateOfRequest >= '"+sdf.format(fromDate)+"' and   i.dateOfRequest <= '"+sdf.format(toDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and i.dateOfRequest >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(setId!=null && !setId.equals("") && setId>0 ){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.masterSetTbl.setId='"+setId+"' ");
				Clause = false;
			}
			if(setCode2!=null && !setCode2.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.masterSetTbl.setCode='"+setCode2+"' ");
				Clause = false;
			}
			if((deptId2!=null && !deptId2.equals(""))){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.masterNursingStationTbl.nursingStationId='"+deptId2+"' ");
				Clause = false;
			}
		
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and((UPPER(i.masterSetTbl.setDesc) like '%"+searchString+"%')  or (UPPER(i.status) like '%"+searchString+"%')  or (UPPER(i.masterSetTbl.setCode) like '%"+searchString+"%') or (UPPER(i.sentBy) like '%"+searchString+"%') or (UPPER(i.masterSterilizationTbl.sterlDesc) like '%"+searchString+"%') or (UPPER(i.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(to_char(i.masterSetTbl.setId)) like '%"+searchString+"%')  )");
			}
			//sohaib
			switch(sortColumn) {
			case 0:
				queryBuf.append(" order by i.masterNursingStationTbl.nursingStationId "+sortDirection+"");  
				break;
			case 1:
				queryBuf.append(" order by i.masterSetTbl.setDesc "+sortDirection+"");
				break;
			case 2:
				queryBuf.append(" order by i.masterSetTbl.setId "+sortDirection+"");
				break;
			case 3:
				queryBuf.append(" order by i.masterSetTbl.setCode "+sortDirection+"");
				break;	
			case 4:
				queryBuf.append(" order by i.sendSetId "+sortDirection+"");
				break;
			case 5:
				queryBuf.append(" order by i.requestQty "+sortDirection+"");
				break;
			case 6:
				queryBuf.append(" order by i.sentBy "+sortDirection+"");
				break;
			case 7:
				queryBuf.append(" order by i.generatedDate "+sortDirection+"");
				break;
			case 8:
				queryBuf.append(" order by i.masterSterilizationTbl.sterlDesc "+sortDirection+"");
				break;
			case 9:
				queryBuf.append(" order by i.status "+sortDirection+"");
				break;
			case 10:
				queryBuf.append(" order by i.masterSetTbl.setCode "+sortDirection+"");
				break;
		}
//			switch(sortColumn) {
//				case 0:
//					queryBuf.append(" order by i.generatedDate desc");
//					break;
//				case 1:
//					queryBuf.append(" order by i.masterSetTbl.setDesc "+sortDirection+"");
//					break;
//				case 2:
//					queryBuf.append(" order by i.masterSetTbl.setId "+sortDirection+"");
//					break;
//				case 3:
//					queryBuf.append(" order by i.sendSetId "+sortDirection+"");
//					break;
//				case 4:
//					queryBuf.append(" order by i.requestQty "+sortDirection+"");
//					break;
//				case 5:
//					queryBuf.append(" order by i.sentBy "+sortDirection+"");
//					break;
//				case 6:
//					queryBuf.append(" order by i.dateOfRequest "+sortDirection+"");
//					break;
//				case 7:
//					queryBuf.append(" order by i.masterSterilizationTbl.sterlDesc "+sortDirection+"");
//					break;
//				case 8:
//					queryBuf.append(" order by i.status "+sortDirection+"");
//					break;
//				case 9:
//					queryBuf.append(" order by i.masterSetTbl.setCode "+sortDirection+"");
//					break;
//			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.sendSetId) from CssdSendSetDetailsTbl i where i.status in('Pending','Decontamination','Inspection','Accepted','Rejected','Resent','Miscllaneous') and i.isExpired=0");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and   i.dateOfRequest >= '"+sdf.format(fromDate)+"' and i.dateOfRequest <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf1.append(" and  i.dateOfRequest >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(setName!=null && !setName.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" i.masterSetTbl.setDesc='"+setName+"' ");
				Clause = false;
			}
			if(setId!=null && !setId.equals("") && setId>0){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append("i.masterSetTbl.setId='"+setId+"' ");
				Clause = false;
			}
			if(setCode2!=null && !setCode2.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" i.masterSetTbl.setCode='"+setCode2+"' ");
				Clause = false;
			}
			if(deptId2!=null && !deptId2.equals("") ){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" i.masterNursingStationTbl.nursingStationId='"+deptId2+"' ");
				Clause = false;
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(i.masterSetTbl.setDesc) like '%"+searchString+"%')  or (UPPER(i.masterSetTbl.setCode) like '%"+searchString+"%'))");
			}
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(size!=null){
			}
			String query			=	queryBuf.toString();
			log.info("--------------------"+ query);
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
		return new EntityWithPageCount(screeningList,screeningListSize.size());//Size added by Rahiman
		
	}
	public EntityWithPageCount searchExpCssdStore(Date fromDate,Date toDate,String setName2,Long setId2,String setCode2,String batchNo,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		List<Object[]> screeningListSize 	= 	null; // count perpose by Rahiman
		Date   tDate 						= 	null;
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
			
			StringBuffer queryBuf  		= 	new StringBuffer("select i.masterSetTbl.setDesc," +
					"i.masterSetTbl.setId," +
					"i.sendSetId," +
					"iaz.batchNo," +
					"iaz.expiryDate," +
					"i.masterSterilizationTbl.sterlDesc,i.status,i.masterSetTbl.setCode," +
					"(select sum(quantity) from CssdStoreTbl where masterSetTbl.setId=i.masterSetTbl.setId and batchNo=iaz.batchNo and "+util.getDateFunction()+"(expiryDate) <= '"+util.getCurrentServerDate()+"') from CssdSendSetDetailsTbl i , InspectionAssemblyZoneTbl iaz " +
					"where (i.status in ('ETO','AutoClaveProcess') or i.isExpired=1 ) and i.sendSetId=iaz.cssdSendSetDetailsTbl.sendSetId  and iaz.expiryDate <= '"+util.getCurrentServerDate()+"' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and iaz.expiryDate >= '"+sdf.format(fromDate)+"' and   iaz.expiryDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and "+util.getDateFunction()+"(iaz.expiryDate) <= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(setId2!=null && setId2>0){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("i.masterSetTbl.setId='"+setId2+"' ");
				Clause = false;
			}
			if(setCode2!=null && !setCode2.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("i.masterSetTbl.setCode='"+setCode2+"' ");
				Clause = false;
			}
			if(batchNo!=null && !batchNo.equals("") ){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" iaz.batchNo='"+batchNo+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and((UPPER( i.masterSetTbl.setDesc) like '%"+searchString+"%')  or (UPPER(i.masterSetTbl.setCode) like '%"+searchString+"%')  or (UPPER(iaz.batchNo) like '%"+searchString+"%') or (UPPER(i.masterSterilizationTbl.sterlDesc) like '%"+searchString+"%') or (UPPER(i.status) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by  i.masterSetTbl.setDesc "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by i.masterSetTbl.setId "+sortDirection+"");
					break;
				
				case 2:
					queryBuf.append(" order by i.masterSterilizationTbl.sterlDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by i.masterSetTbl.setCode "+sortDirection+"");
					break;
				
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.sendSetId) from CssdSendSetDetailsTbl i , InspectionAssemblyZoneTbl iaz " +
					"where (i.status in ('ETO','AutoClaveProcess') or i.isExpired=1 ) and i.sendSetId=iaz.cssdSendSetDetailsTbl.sendSetId  and iaz.expiryDate <= '"+util.getCurrentServerDate()+"'  ");
			
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and iaz.expiryDate >= '"+sdf.format(fromDate)+"' and   iaz.expiryDate <= '"+sdf.format(tDate)+"'");
				countClause = false;
			}else{
				queryBuf1.append(" and iaz.expiryDate <= '"+util.getCurrentServerDate()+"'");
				countClause = false;
			}
			if(setId2!=null && setId2>0){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append("i.masterSetTbl.setId='"+setId2+"' ");
				countClause = false;
			}
			if(setCode2!=null && !setCode2.equals("")){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append("i.masterSetTbl.setCode='"+setCode2+"' ");
				countClause = false;
			}
			if(batchNo!=null && !batchNo.equals("") ){
				queryBuf1.append(countClause ? " where " : " and ");
				queryBuf1.append(" iaz.batchNo='"+batchNo+"' ");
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
		return new EntityWithPageCount(screeningList,screeningListSize.size()); // count perpose by Rahiman
		
	}
	
	public EntityWithPageCount searchExpRejectCssdStore(Date fromDate,Date toDate,String setName3,Long setId3,String setCode3,String batchNo,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		Date   tDate 						= 	null;
		boolean Clause = true;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select i.masterSetTbl.setDesc," +
					"i.masterSetTbl.setId," +
					"i.masterSetTbl.setCode,"+
					"i.requestId," +
					"iaz.batchNo," +
					"iaz.expiryDate," +
					"i.masterSterilizationTbl.sterlDesc,i.status from CssdRequestDetailsTbl i ,InspectionAssemblyZoneTbl iaz " +
					"where (i.status in ('ETO','AutoClaveProcess') or i.isExpired=1 ) and i.requestId=iaz.cssdRequestDetailsTbl.requestId  and iaz.expiryDate <= '"+util.getCurrentServerDate()+"' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and i.dateOfRequest >= '"+sdf.format(fromDate)+"' and   i.dateOfRequest <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and i.dateOfRequest >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(setId3!=null && setId3>0){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("i.masterSetTbl.setId='"+setId3+"' ");
				Clause = false;
			}
			if(setCode3!=null && setCode3.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("i.masterSetTbl.setCode='"+setCode3+"' ");
				Clause = false;
			}
			if(batchNo!=null && !batchNo.equals("") ){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" iaz.batchNo='"+batchNo+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and((UPPER( i.masterSetTbl.setDesc) like '%"+searchString+"%')  or (UPPER(i.masterSetTbl.setCode) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by  i.masterSetTbl.setDesc "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by i.masterSetTbl.setId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by i.masterSetTbl.setCode "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by i.requestId "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by iaz.batchNo "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by iaz.expiryDate "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by i.masterSterilizationTbl.sterlDesc "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by i.status "+sortDirection+"");
					break;
				
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.requestId) from CssdRequestDetailsTbl i where i.status in ('ETO','AutoClaveProcess') or i.isExpired=1 ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and  i.dateOfRequest >= '"+sdf.format(fromDate)+"' and i.dateOfRequest <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf1.append(" and  i.dateOfRequest >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(setId3!=null && !setId3.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append("i.masterSetTbl.setId='"+setId3+"' ");
				Clause = false;
			}
			if(setCode3!=null && setCode3.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append("i.masterSetTbl.setCode='"+setCode3+"' ");
				Clause = false;
			}
			if(batchNo!=null && !batchNo.equals("") ){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" iaz.batchNo='"+batchNo+"' ");
				Clause = false;
			}
			
			Long size				=   (Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			
			if(size!=null){
				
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
	public EntityWithPageCount searchCssdStore(Date fromDate,Date toDate,Long setId1,String setCode1, String batchNo,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		
		List<Object[]> screeningList		= 	null;
		List<Object[]> screeningListSize 	= 	null; // count perpose by Rahiman
		boolean Clause = true;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			
			
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.masterSetTbl.setId,e.masterSetTbl.setDesc,e.masterSetTbl.setCode,e.quantity,e.batchNo,e.expiryDate,e.masterSetTbl.masterSterilizationTbl.sterlDesc from CssdStoreTbl e where e.quantity>0 and e.expiryDate>'"+util.getCurrentServerDate()+"'");
			
			if(setId1!=null && setId1>0){
				queryBuf.append(" and e.masterSetTbl.setId='"+setId1+"' ");
				Clause = false;
			}
			if(setCode1!=null && !setCode1.equals("")){
				queryBuf.append(" and e.masterSetTbl.setCode='"+setCode1+"' ");
				Clause = false;
			}
			if(batchNo!=null && !batchNo.equals("") ){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" and e.batchNo='"+batchNo+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER( e.masterSetTbl.setDesc) like '%"+searchString+"%')  or (UPPER(e.masterSetTbl.setCode) like '%"+searchString+"%') or (UPPER(e.batchNo) like '%"+searchString+"%')  or (UPPER(e.masterSetTbl.masterSterilizationTbl.sterlDesc) like '%"+searchString+"%')))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by  e.expiryDate asc");
					break;
				case 1:
					queryBuf.append(" order by e.masterSetTbl.setDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by  e.masterSetTbl.setCode "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by  e.quantity "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.batchNo "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.expiryDate "+sortDirection+"");
						break;
				case 6:
					queryBuf.append(" order by e.masterSetTbl.masterSterilizationTbl.sterlDesc "+sortDirection+"");
						break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(e.cssdStoreId) from CssdStoreTbl e where e.quantity>0 and e.expiryDate>'"+util.getCurrentServerDate()+"'");
			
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
	public CssdStoreTbl getStoreByBatchAndExpDate(String setId,String batchNo,Date expDate) {
		CssdStoreTbl storeBean = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
		try{
			session.beginTransaction();
			storeBean = (CssdStoreTbl)session.createQuery(" from CssdStoreTbl cs where cs.masterSetTbl.setId='"+setId+"' and cs.batchNo='"+batchNo+"' and cs.expiryDate='"+sdf.format(expDate)+"' ").uniqueResult(); 
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return storeBean;
	}
	public CssdStoreTbl getStoreByBatchNoAndQty(String setId,String batchNo,String qty) {
		CssdStoreTbl storeBean = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			storeBean = (CssdStoreTbl)session.createQuery(" from CssdStoreTbl cs where cs.masterSetTbl.setId='"+setId+"' and cs.batchNo='"+batchNo+"' and cs.quantity>='"+qty+"' order by generatedDate").setMaxResults(1).uniqueResult(); 
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return storeBean;
	}
	
	public CssdStoreTbl getStoreByBatchNoAndQtyWhileStockUpdate(String setId,String batchNo,String qty) {
		CssdStoreTbl storeBean = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			storeBean = (CssdStoreTbl)session.createQuery(" from CssdStoreTbl cs where cs.masterSetTbl.setId='"+setId+"' and cs.batchNo='"+batchNo+"'  order by generatedDate").setMaxResults(1).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return storeBean;
	}
	
	
	public InspectionAssemblyZoneTbl getInspectionDetails(String inspId ) {
		
		InspectionAssemblyZoneTbl	bean	=	null;
		Session session  				=	HibernateUtil.getSessionFactory().openSession();
		try {						
			session.beginTransaction();
			session.getTransaction().commit();
			bean							=	(InspectionAssemblyZoneTbl)session.createQuery("FROM InspectionAssemblyZoneTbl p WHERE p.inspId='"+inspId+"'").uniqueResult();
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return bean;
	}
	

	
}