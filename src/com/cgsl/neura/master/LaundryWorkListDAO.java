package com.cgsl.neura.master;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterLaundryItemTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class LaundryWorkListDAO {
	Utility util				=	Utility.getInstance();
	UtilityDAO udao 				= 	 UtilityDAO.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(LaundryWorkListDAO.class);	
	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");

	public EntityWithPageCount searchLaundryRequestItems(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		
		SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
		List<EpisodeDetailsTbl> screeningList		= 	null;
		List<EpisodeDetailsTbl> screeningListSize 	= 	null;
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
			StringBuffer queryBuf  		= 	new StringBuffer("select l.masterFromStoreTbl.storeDesc,l.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,l.masterLaundryItemTbl.itemDesc,l.masterLaundryItemTbl.itemId,l.quantity,l.requestBy,l.generatedDate,l.status,l.laundryRequestId from LaundryRequestTbl l where l.status='Pending' ");
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ("+util.getDateFunction()+"(l.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				queryBuf.append(" and l.generatedDate >= '"+sdf.format(fromDate)+"' and l.generatedDate <= '"+sdf.format(tDate)+"'");
			}else{
				queryBuf.append(" and l.generatedDate >= '"+util.getCurrentServerDate()+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(l.masterFromStoreTbl.storeDesc) like '%"+searchString+"%') or (UPPER(l.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc) like '%"+searchString+"%') or (UPPER(l.masterLaundryItemTbl.itemDesc) like '%"+searchString+"%')  or (UPPER(l.masterLaundryItemTbl.itemId) like '%"+searchString+"%') or (UPPER(l.laundryRequestId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.status) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+searchString+"%') or (UPPER(e.orderId) like '%"+searchString+"%'))");
			}
			
			String query			=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeDetailsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	//Added by vijaykumar.t
	public EntityWithPageCount searchLaundryStore(String itemName,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		List<MasterLaundryItemTbl> screeningList		= 	null;
		List<MasterLaundryItemTbl> screeningListSize 	= 	null;
		boolean Clause = true;
		
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select m.itemDesc,m.itemId,m.quantity from MasterLaundryItemTbl m");
				if(itemName!=null)
				{
					queryBuf.append(Clause ? " where " : " and ");
					queryBuf.append(" m.itemDesc='"+itemName+"' ");
					Clause = false;
				}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and (UPPER(m.itemDesc) like '%"+searchString+"%')");
			}
			String query			=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterLaundryItemTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchLaundryStore1(String itemName,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat) {
		
		List<MasterLaundryItemTbl> screeningList		= 	null;
		List<MasterLaundryItemTbl> screeningListSize 	= 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select m.itemDesc,m.itemId,m.quantity from MasterLaundryItemTbl m");
				
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" where (UPPER(m.itemDesc) like '%"+searchString+"%')");
			}
			
			String query			=	queryBuf.toString();
			screeningListSize = session.createQuery(query).list();
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterLaundryItemTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}


}
