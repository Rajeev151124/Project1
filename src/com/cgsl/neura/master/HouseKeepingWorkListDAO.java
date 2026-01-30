package com.cgsl.neura.master;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.HousekeepingProcessTbl;
import com.cgsl.neura.bean.LaundryRequestItemTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class HouseKeepingWorkListDAO {
	Utility util				=	Utility.getInstance();
	UtilityDAO udao 			= 	UtilityDAO.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(HouseKeepingWorkListDAO.class);	
	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
	
	public EntityWithPageCount searchBedMaintenenceDetails2(Date fromDate,Date toDate,String floorId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<Object[]> screeningList = 	null;
		int size									=	0;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select distinct(hp.masterBedTbl.bedId),hp.masterBedTbl.bedName,hp.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,hp.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,hp.masterBedTbl.currentStatus,hp.generatedBy from HousekeepingProcessTbl hp  where  ((hp.masterBedTbl.currentStatus='RC' and hp.masterBedTbl.saveFlag=1) or (hp.confirmFlag=1 and hp.maintenanceDoneRemarks IS NOT NULL and hp.masterBedTbl.currentStatus='M'))");
			
			if(floorId!=null){
				queryBuf.append("and hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId='"+floorId+"'");
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and hp.masterBedTbl.generatedDate >= '"+sdf.format(fromDate)+"' and hp.masterBedTbl.generatedDate < '"+sdf.format(tDate)+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and((UPPER(hp.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%')   or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or (UPPER(hp.masterBedTbl.currentStatus) like '%"+searchString+"%') or (UPPER(hp.generatedBy) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by hp.masterBedTbl.bedId "+sortD+"");
					break;	
				default:
					queryBuf.append(" order by hp.masterBedTbl.bedId desc");
					break;
			}
			String query			=	queryBuf.toString();
			
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(hp.masterBedTbl.bedId) from HousekeepingProcessTbl hp where ((hp.masterBedTbl.currentStatus='RC' and hp.masterBedTbl.saveFlag=1) or (hp.confirmFlag=1 and hp.maintenanceDoneRemarks IS NOT NULL and hp.masterBedTbl.currentStatus='M'))");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and((UPPER(hp.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%')   or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or (UPPER(hp.masterBedTbl.currentStatus) like '%"+searchString+"%') or (UPPER(hp.generatedBy) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			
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
	
	public EntityWithPageCount searchLaundryRequestItems(Date fromDate,Date toDate,String fromStore,String toStore,Long requestId,String status,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		Date   tDate 						= 	null;
		int listSize						=	0;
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
			//Latest Query
			StringBuffer queryBuf  			= 	new StringBuffer("select i.laundryRequestItemId,i.laundryRequestTbl.masterStoreTblByStoreId.storeDesc,i.laundryRequestTbl.masterStoreTblByForToStoreId.storeDesc,i.generatedBy,i.laundryRequestTbl.approvedBy,i.laundryRequestTbl.generatedDate,i.status,i.requestedQuantity,i.reqddiscardQuantity,i.masterLaundryItemTbl.itemId from LaundryRequestItemTbl i where i.status in ('Pending','accept','Partial Issued','Partial Approved','Partially Issued')"); 
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and i.generatedDate >= '"+sdf.format(fromDate)+"' and   i.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and i.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			
			if(fromStore!=null && !fromStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.laundryRequestTbl.masterStoreTblByStoreId.storeId='"+fromStore+"' ");
				Clause = false;
			}
			if(toStore!=null && !toStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("i.laundryRequestTbl.masterStoreTblByForToStoreId='"+toStore+"' ");
				Clause = false;
			}
			
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and((UPPER(i.status) like '%"+searchString+"%')) or ((UPPER(i.laundryRequestTbl.masterStoreTblByStoreId.storeDesc) like '%"+searchString+"%'))  or ((UPPER(i.laundryRequestTbl.masterStoreTblByForToStoreId.storeDesc) like '%"+searchString+"%')) or ((UPPER(i.generatedBy) like '%"+searchString+"%')) or ((UPPER(i.laundryRequestTbl.approvedBy) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by i.laundryRequestItemId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by i.laundryRequestTbl.masterStoreTblByStoreId.storeDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by i.laundryRequestTbl.masterStoreTblByForToStoreId.storeDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by i.generatedBy "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by i.laundryRequestTbl.approvedBy "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by i.generatedTime "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by i.status "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.laundryRequestItemId) from LaundryRequestItemTbl i where i.status in ('Pending','accept','Partial Issued','Partial Approved','Partially Issued')");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and   i.generatedDate >= '"+sdf.format(fromDate)+"' and i.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf1.append(" and  i.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(fromStore!=null && !fromStore.equals("")){
				
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" i.masterStoreTblByStoreId.storeId='"+fromStore+"' ");
				Clause = false;
			}
			if(toStore!=null && !toStore.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append("i.laundryRequestTbl.masterStoreTblByForToStoreId.storeId='"+toStore+"' ");
				Clause = false;
			}
			
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and((UPPER(i.status) like '%"+searchString+"%')) or ((UPPER(i.laundryRequestTbl.masterStoreTblByStoreId.storeDesc) like '%"+searchString+"%'))  or ((UPPER(i.laundryRequestTbl.masterStoreTblByForToStoreId.storeDesc) like '%"+searchString+"%')) or ((UPPER(i.generatedBy) like '%"+searchString+"%')) or ((UPPER(i.laundryRequestTbl.approvedBy) like '%"+searchString+"%'))");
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
	public boolean updateLaundryRequestTblForCancelledItem(String laundryRequestId,String dicsardBy,String discardReason,String discardDate,String status) {
		
		
		boolean flag 						= 	false;
		Session session						= 	HibernateUtil.getSessionFactory().openSession();
		try {
			String hqlQuery 				=	"";
			session.beginTransaction();
			hqlQuery 						= 	"update LaundryRequestTbl l set l.cancelledBy='"+dicsardBy+"', l.cancelledReason='"+discardReason+
												"',l.cancelledDate='"+discardDate+"',l.status ='"+status+"' where l.laundryRequestId="+Long.parseLong(laundryRequestId);
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	
	public EntityWithPageCount searchLaundryMaterilas(String itemId,String itemCode,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		List<Object[]> screeningList		= 	null;
		int listSize						=	0;
		Session session  					=	HibernateUtil.getSessionFactory().openSession();
		boolean Clause 						=	true;
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select p.itemDesc,p.itemId,p.quantity from MasterLaundryItemTbl p");
			
			if(itemId != null && !itemId.equals("")) {
				queryBuf.append(" where p.itemId = '"+itemId+"'");
			}
			if(itemCode!=null && !itemCode.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("  p.itemCode='"+itemCode+"' ");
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
				queryBuf.append(" order by p.itemCode "+sortDirection+"");
				break;
			case 3:
				queryBuf.append(" order by p.quantity "+sortDirection+"");
				break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(p.itemId) from MasterLaundryItemTbl p ");
			if(itemId != null && !itemId.equals("")) {
				queryBuf1.append(" where p.itemId = '"+itemId+"'");
			}
			if(itemCode!=null && !itemCode.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append("  p.itemCode='"+itemCode+"' ");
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

	public ArrayList searchCheckListItems() {
		ArrayList list						=	 null;		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" from MasterHousekeepingMaintanceItemTbl m  " ).list();
			
			session.getTransaction().commit();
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
	public EntityWithPageCount searchPendingServices(Date fromDate,Date toDate,String floorId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		
		List<Object[]> screeningList = 	null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select hp.masterBedTbl.bedId,hp.masterBedTbl.bedName,hp.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,hp.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,hp.masterHousekeepingMaintanceItemTbl.itemDesc,hp.remarks,hp.quantity,hp.maintainceProcessId from HousekeepingProcessTbl hp  where hp.checkFlag='0' ");
			if(util.isNotEmpty(floorId)) {
				queryBuf.append(" and hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId='"+floorId+"'");
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				
				queryBuf.append(" and date(hp.generatedDate) >= '"+sdf.format(fromDate)+"' and date(hp.generatedDate) < '"+sdf.format(tDate)+"'");
			}else{
					queryBuf.append(" and date(hp.generatedDate) >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and((UPPER(hp.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%')   or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or (UPPER(hp.masterHousekeepingMaintanceItemTbl.itemDesc) like '%"+searchString+"%') or (UPPER(hp.remarks) like '%"+searchString+"%'))");
			}
		
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by hp.masterBedTbl.bedId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by hp.masterBedTbl.bedName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by hp.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by hp.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc "+sortDirection+"");
					break;		
				default:
					queryBuf.append(" order by hp.maintainceProcessId desc");
					break;
			}
			String query			=	queryBuf.toString();
			
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(hp.maintainceProcessId) from HousekeepingProcessTbl hp  where hp.checkFlag='0'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and date(hp.generatedDate) >= '"+sdf.format(fromDate)+"' and date(hp.generatedDate) < '"+sdf.format(tDate)+"'");
			}else{
					queryBuf1.append(" and date(hp.generatedDate) >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and((UPPER(hp.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%')   or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or (UPPER(hp.masterHousekeepingMaintanceItemTbl.itemDesc) like '%"+searchString+"%') or (UPPER(hp.remarks) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
			}
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningList.size());
	}
	public EntityWithPageCount searchHKConfirmServices(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		
		List<Object[]> screeningList = 	null;
		Date   tDate = null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate=cal2.getTime();
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select hp.masterBedTbl.bedId,hp.masterBedTbl.bedName,hp.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,hp.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,hp.masterHousekeepingMaintanceItemTbl.itemDesc,hp.remarks,hp.quantity,hp.maintainceProcessId,hp.checkStatus,hp.checkFlag from HousekeepingProcessTbl hp  where hp.checkFlag='1' and hp.confirmFlag='0'");
			
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				
				queryBuf.append(" and hp.generatedDate >= '"+sdf.format(fromDate)+"' and hp.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
					queryBuf.append(" and hp.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			
		
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by hp.masterBedTbl.bedId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by hp.masterBedTbl.bedName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by hp.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by hp.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc "+sortDirection+"");
					break;		
				default:
					queryBuf.append(" order by hp.maintainceProcessId desc");
					break;
			}
			String query			=	queryBuf.toString();
			
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(hp.maintainceProcessId) from HousekeepingProcessTbl hp  where hp.checkFlag='1' and hp.confirmFlag='0'");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and hp.generatedDate >= '"+sdf.format(fromDate)+"' and hp.generatedDate < '"+sdf.format(tDate)+"'");
			}else{
					queryBuf1.append(" and hp.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
			}
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningList.size());
	}
	public ArrayList <HousekeepingProcessTbl> getHouseKeepingProcessList(String maintenanceProceeId){
		
		ArrayList<HousekeepingProcessTbl>	list        =   null;
		Session session			=HibernateUtil.getSessionFactory().openSession();
		try{
			list				=new ArrayList<HousekeepingProcessTbl>();
			session.beginTransaction();
			list	=(ArrayList<HousekeepingProcessTbl>)session.createQuery("from HousekeepingProcessTbl h where h.maintainceProcessId= '"+maintenanceProceeId+"' and h.checkFlag='1' ").list();
			
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
		}finally {
	         if(session.isOpen()){session.close();}
			}
		return list;
		
	}
	
	public int updateBedStatus(int bedID,String status,byte value) {
		
		int i = 0;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i									=	(int)session.createQuery("update MasterBedTbl  b set b.currentStatus='"+status+"', b.saveFlag='"+value+"' where b.bedId="+bedID+"").executeUpdate();
			session.getTransaction().commit();
		} 
		catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return i;
	}
	
	public int updateBedStatus(int bedID,String status) {
		
		int i = 0;
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			i									=	(int)session.createQuery("update MasterBedTbl  b set b.currentStatus='"+status+"' where b.bedId="+bedID+"").executeUpdate();
			session.getTransaction().commit();
		} 
		catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return i;
	}
	
	
	public ArrayList <HousekeepingProcessTbl> fetchAuthorizationCheckList(int bedId){
		
		
		ArrayList<HousekeepingProcessTbl>	list        =   null;
		Session session			=HibernateUtil.getSessionFactory().openSession();
		try{
			list				=new ArrayList<HousekeepingProcessTbl>();
			session.beginTransaction();
			list	=(ArrayList<HousekeepingProcessTbl>)session.createQuery("from HousekeepingProcessTbl h where h.masterBedTbl.bedId= '"+bedId+"' and h.checkFlag='1' ").list();
			
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
		}finally {
	         if(session.isOpen()){session.close();}
			}
		return list;
		
	}
	
	public EntityWithPageCount searchBedMaintenenceDetails1(Date fromDate,Date toDate,String floorId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		
		
		List<Object[]> screeningList 		= 	null;
		int size							=	0;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf=null;
			StringBuffer queryBuf1 =null;
			if(floorId!=null && !floorId.equals("")) {
			 queryBuf  		= 	new StringBuffer("select distinct(b.bedId),b.bedName,b.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,b.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,b.nursingCategoryTbl.masterFloorTbl.floorDesc,b.currentStatus,b.generatedBy from MasterBedTbl b where  (b.currentStatus in('A','O','B','FD','M','MD','RC'))  and b.nursingCategoryTbl.masterFloorTbl.floorId="+floorId+"");
			}else {
				 queryBuf  		= 	new StringBuffer("select distinct(b.bedId),b.bedName,b.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,b.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,b.nursingCategoryTbl.masterFloorTbl.floorDesc,b.currentStatus,b.generatedBy from MasterBedTbl b where  (b.currentStatus in('A','O','B','FD','M','MD','RC'))  ");

			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and((UPPER(b.bedName) like '%"+searchString+"%') or (UPPER(b.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%')   or (UPPER(b.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(b.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or (UPPER(b.currentStatus) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by b.bedId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by b.bedName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by b.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by b.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by b.nursingCategoryTbl.masterFloorTbl.floorDesc "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by b.currentStatus "+sortDirection+"");
					break;	
				default:
					queryBuf.append(" order by b.bedId desc");
					break;
			}
			String query					=	queryBuf.toString();
			if(floorId!=null && !floorId.equals("")) {
			 queryBuf1  		= 	new StringBuffer("select count(b.bedId) from MasterBedTbl b where (b.currentStatus in('A','O','B','FD','M','MD','RC'))  and b.nursingCategoryTbl.masterFloorTbl.floorId="+floorId+"");
			}else {
				 queryBuf1  		= 	new StringBuffer("select count(b.bedId) from MasterBedTbl b where (b.currentStatus in('A','O','B','FD','M','MD','RC'))  ");
			}
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and((UPPER(b.bedName) like '%"+searchString+"%') or (UPPER(b.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%')   or (UPPER(b.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(b.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%') or (UPPER(b.currentStatus) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			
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
	
	
	public EntityWithPageCount searchMaintenenceDetails1(Date fromDate,Date toDate,String floorId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<Object[]> screeningList 		= 	null;
		if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
			Calendar cal2					=	Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
		}
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select distinct(hp.masterBedTbl.bedId),hp.masterBedTbl.bedName,hp.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,hp.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc,hp.masterBedTbl.currentStatus,hp.maintainceProcessId from HousekeepingProcessTbl hp  where hp.confirmFlag=0 and (hp.maintenanceDoneRemarks IS NOT NULL and hp.masterBedTbl.currentStatus='M') and hp.checkStatus='unChecked' and hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorId="+floorId+"");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and((UPPER(hp.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%')   or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by hp.masterBedTbl.bedId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by hp.masterBedTbl.bedName "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by hp.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by hp.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc "+sortDirection+"");
					break;		
				default:
					queryBuf.append(" order by hp.masterBedTbl.bedId desc");
					break;
			}
			String query					=	queryBuf.toString();
			
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(hp.masterBedTbl.bedId) from HousekeepingProcessTbl hp where hp.confirmFlag=0 and (hp.maintenanceDoneRemarks IS NOT NULL and hp.masterBedTbl.currentStatus='M') and hp.checkStatus='unChecked'");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and((UPPER(hp.masterBedTbl.bedName) like '%"+searchString+"%') or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%')   or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc) like '%"+searchString+"%') or (UPPER(hp.masterBedTbl.nursingCategoryTbl.masterFloorTbl.floorDesc) like '%"+searchString+"%'))");
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
			}
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningList.size());
	}
	public ActionForward updateStatus(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		
		try{
			boolean saveflag	=	false;
			Long employeID   =  0l; 
			
			if(request.getParameter("employeID")!=null && !request.getParameter("employeID").equals("")){
				employeID = Long.parseLong(request.getParameter("employeID"));
			}
			if(saveflag){
				if(employeID==0){
					response.setContentType("text/html");
					PrintWriter out 	= 	response.getWriter();
					out.flush();
					response.getWriter().print("success");
					if(!response.isCommitted()) {
						return mapping.findForward("success");
					} else {
						return null;
					}
				}
			}
	    }catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status", "Failed to updated");
			return mapping.findForward("failure");
		}
		request.setAttribute("status", "Successfully updated");
		return mapping.findForward("success");
	}

	// by suresh fetchLaundryRequestItemToStore
	public ArrayList <LaundryRequestItemTbl> fetchLaundryRequestItem(String laundryId){
		
		
		
		ArrayList<LaundryRequestItemTbl>	list        =   null;
		Session session			=HibernateUtil.getSessionFactory().openSession();
		try{
			list				=new ArrayList<LaundryRequestItemTbl>();
			session.beginTransaction();    
			list	=(ArrayList<LaundryRequestItemTbl>)session.createQuery("from LaundryRequestItemTbl l where l.laundryRequestItemId='"+laundryId+"' and l.status='accept'").list();
			
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
		}finally {
	         if(session.isOpen()){session.close();}
			}
		return list;
		
	}
	
	
	// by suresh for floor work list to accept
	
	
	public EntityWithPageCount searchLaundryRequestItemsForAccept(Date fromDate,Date toDate,String fromStore,String toStore,Long requestId,String status,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(datFormat);
		List<Object[]> screeningList		= 	null;
		Date   tDate 						= 	null;
		int listSize						=	0;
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
			//Latest Query laundryRequestTbl
			StringBuffer queryBuf			= 	new StringBuffer("select i.laundryRequestItemId," +
					"i.laundryRequestTbl.masterStoreTblByStoreId.storeDesc," +
					"i.laundryRequestTbl.masterStoreTblByForToStoreId.storeDesc," +
					"i.generatedBy," +
					"i.laundryRequestTbl.generatedDate," +
					"i.status," +
					"i.requestedQuantity," +
					"i.reqddiscardQuantity," +
					"i.masterLaundryItemTbl.itemDesc,i.issuedQuantity,i.issueComments,i.itemIssueDate,i.masterLaundryItemTbl.itemId" +
					" from LaundryRequestItemTbl i where i.status in ('Pending','Issued','Partial Issued','Partially Issued','accept','floorWiseAccept')");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and i.generatedDate >= '"+sdf.format(fromDate)+"' and   i.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf.append(" and i.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			
			if(fromStore!=null && !fromStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append(" i.laundryRequestTbl.masterStoreTblByStoreId.storeId='"+fromStore+"' ");
				Clause = false;
			}
			if(toStore!=null && !toStore.equals("")){
				queryBuf.append(Clause ? " where " : " and ");
				queryBuf.append("i.laundryRequestTbl.masterStoreTblByForToStoreId='"+toStore+"' ");
				Clause = false;
			}
			
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(i.status) like '%"+searchString+"%') or (UPPER(i.laundryRequestTbl.masterStoreTblByStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.laundryRequestTbl.masterStoreTblByForToStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.generatedBy) like '%"+searchString+"%') or (UPPER(i.laundryRequestTbl.approvedBy) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by i.laundryRequestItemId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by i.laundryRequestTbl.masterStoreTblByStoreId.storeDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by i.laundryRequestTbl.masterStoreTblByForToStoreId.storeDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by i.generatedBy "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by i.laundryRequestTbl.approvedBy "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by i.generatedTime "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by i.status "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by i.rejectedReasons "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer("select count(i.laundryRequestItemId) from LaundryRequestItemTbl i where i.status in ('Pending','Issued','Partial Issued','Partially Issued','accept','floorWiseAccept')");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf1.append(" and   i.generatedDate >= '"+sdf.format(fromDate)+"' and i.generatedDate <= '"+sdf.format(tDate)+"'");
				Clause = false;
			}else{
				queryBuf1.append(" and  i.generatedDate >= '"+util.getCurrentServerDate()+"'");
				Clause = false;
			}
			if(fromStore!=null && !fromStore.equals("")){
				
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append(" i.masterStoreTblByStoreId.storeId='"+fromStore+"' ");
				Clause = false;
			}
			if(toStore!=null && !toStore.equals("")){
				queryBuf1.append(Clause ? " where " : " and ");
				queryBuf1.append("i.masterStoreTblByForToStoreId.storeId='"+toStore+"' ");
				Clause = false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(" and ((UPPER(i.status) like '%"+searchString+"%') or (UPPER(i.laundryRequestTbl.masterStoreTblByStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.laundryRequestTbl.masterStoreTblByForToStoreId.storeDesc) like '%"+searchString+"%') or (UPPER(i.generatedBy) like '%"+searchString+"%') or (UPPER(i.laundryRequestTbl.approvedBy) like '%"+searchString+"%'))");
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
	
	public ArrayList <LaundryRequestItemTbl> fetchLaundryRequestItemToAccept(String laundryId){
		
				
		ArrayList<LaundryRequestItemTbl>	list        =   null;
		Session session			=HibernateUtil.getSessionFactory().openSession();
		try{
			list				=new ArrayList<LaundryRequestItemTbl>();
			session.beginTransaction();    
			list	=(ArrayList<LaundryRequestItemTbl>)session.createQuery("from LaundryRequestItemTbl l where l.laundryRequestItemId= '"+laundryId+"' and l.status in ('Pending','Issued','accept')").list();
			
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
		}finally {
	         if(session.isOpen()){session.close();}
			}
		return list;
		
	}
	
}
