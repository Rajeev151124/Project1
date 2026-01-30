package com.cgsl.neura.complaintTrackingSystem;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.PmsDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

public class PMSDetailsDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(PMSDetailsDAO.class);
	Utility	util							=	Utility.getInstance();
	SimpleDateFormat sdf 					=	new SimpleDateFormat(util.getDateFormat());
		public boolean save(Object pms) {
			log.info("-----: SAVE :-------");
			boolean flag 					= 	false;
			Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				session.save(pms);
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
		@SuppressWarnings("unchecked")
		public EntityWithPageCount searchPmsDetails(Date fromDate,Date toDate,Long pageNo,String maintainBy,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer deptID) {
			log.info("-----: searchPmsDetails Method :-----");
			SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
			List<Object[]> screeningList		= 	null;
			int listSize									=	0;
		
	    	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
			}
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				
				StringBuffer queryBuf = new StringBuffer("select m.equipmentCode,m.equipmentDesc,m.model,m.serialNo,m.pmsSchedule,m.pmsStatus,m.generatedDate,m.pmsRemarks,m.downTimeTaken,m.maintainBy,m.pmsId from PmsDetailsTbl m where m.pmsStatus in('Opened','Cancel','In Process','Pending','Completed') ");
						
				 if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("") && maintainBy !=null && !maintainBy.equals("")) {
					 queryBuf.append(" and ");
						queryBuf.append(" m.maintainBy='"+maintainBy+"' and (m.generatedDate >= '"+sdf.format(fromDate)+"' and m.generatedDate <= '"+sdf.format(toDate)+"' ) ");
				}else if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")){
					 queryBuf.append(" and ");
					 queryBuf.append(" m.generatedDate >= '"+sdf.format(fromDate)+"' and   m.generatedDate <= '"+sdf.format(toDate)+"'");
				}else if(maintainBy !=null && !maintainBy.equals("")){
					 queryBuf.append(" and ");
					 queryBuf.append(" m.maintainBy='"+maintainBy+"'");
				}
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" ( (UPPER(m.serialNo) like '%"+searchString+"%') or (UPPER(m.pmsStatus) like '%"+searchString+"%') )");
				}
				switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by m.pmsId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by m.equipmentCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by m.equipmentDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by m.model "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by m.serialNo "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by m.pmsSchedule "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by m.maintainBy "+sortDirection+"");
					break;
				
			}
				
				 StringBuffer queryBuf1  		= 	new StringBuffer("select count(m.pmsId) from PmsDetailsTbl m where m.pmsStatus in('Opened','Cancel','In Process','Pending','Completed') " );
				 if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("") && maintainBy !=null && !maintainBy.equals("")) {
					 queryBuf1.append(" and ");
					 queryBuf1.append(" m.maintainBy='"+maintainBy+"' and (m.generatedDate >= '"+sdf.format(fromDate)+"' and m.generatedDate <= '"+sdf.format(toDate)+"' ) ");
				  }else if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")){
						 queryBuf1.append(" and ");
						 queryBuf1.append(" m.generatedDate >= '"+sdf.format(fromDate)+"' and   m.generatedDate <= '"+sdf.format(toDate)+"'");
				  }else if(maintainBy !=null && !maintainBy.equals("")){
						 queryBuf1.append(" and ");
						 queryBuf1.append(" m.maintainBy='"+maintainBy+"'");
					}
				if(searchString!=null && !searchString.equals("")){
						queryBuf1.append(" and ");
						queryBuf1.append(" (  (UPPER(m.serialNo) like '%"+searchString+"%')  or (UPPER(m.pmsStatus) like '%"+searchString+"%') )");
					}
					Long size				=   (Long)session.createQuery(queryBuf1.toString()).setMaxResults(1).uniqueResult();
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
		@SuppressWarnings("unchecked")
		public EntityWithPageCount searchUpdatePmsDetails(Date fromDate,Date toDate,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String datFormat,Integer deptID) {
			log.info("-----: searchUpdatePmsDetails Method :-----");
			SimpleDateFormat sdf						=	new SimpleDateFormat(datFormat);
			List<Object[]> screeningList		= 	null;
			int listSize									=	0;
	    	if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				Calendar cal2					=	Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				   
			}
	    	
			Session session  			=	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				
				StringBuffer queryBuf = new StringBuffer("select m.equipmentCode,m.equipmentDesc,m.model,m.serialNo,m.pmsSchedule,m.scheduleOpenDateTime,m.pmsStatus,m.scheduleBy,m.pmsId from PmsDetailsTbl m where (m.pmsStatus in('Opened','opened','Cancel')) ");
						
				 if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) { 
					 queryBuf.append( " and ");
					  queryBuf.append(" m.generatedDate >= '"+sdf.format(fromDate)+"' and   m.generatedDate <= '"+sdf.format(toDate)+"'");
					}
				 else{
					queryBuf.append(" and ");
					queryBuf.append(" m.generatedDate > '"+util.getCurrentServerDate()+"'");
				}
			
				if(searchString!=null && !searchString.equals("")){
					queryBuf.append(" and ");
					queryBuf.append(" (("+util.getTimeFunction()+"(m.equipmentCode) like '%"+searchString+"%') or  (UPPER(m.serialNo) like '%"+searchString+"%') or (UPPER(m.pmsStatus) like '%"+searchString+"%') or (UPPER(m.equipmentDesc) like '%"+searchString+"%') or (UPPER(m.model) like '%"+searchString+"%') or (UPPER(m.pmsSchedule) like '%"+searchString+"%') or (UPPER(to_char(m.scheduleOpenDateTime)) like '%"+searchString+"%')  )");
				}
				
				switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by m.pmsId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by m.equipmentCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by m.equipmentDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by m.model "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by m.serialNo "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by m.pmsSchedule "+sortDirection+"");
					break;
				
			}
				
				 StringBuffer queryBuf1  		= 	new StringBuffer("select count(m.pmsId) from PmsDetailsTbl m where (m.pmsStatus in('Opened','opened','Cancel')) " );
				 if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
					 queryBuf1.append(" and ");
					  queryBuf1.append(" m.generatedDate >= '"+sdf.format(fromDate)+"' and   m.generatedDate <= '"+sdf.format(toDate)+"'");
					}
				 else{
						queryBuf1.append(" and ");
						queryBuf1.append(" m.generatedDate >= '"+util.getCurrentServerDate()+"'");
					}
				
					if(searchString!=null && !searchString.equals("")){
						queryBuf1.append(" and ");
						queryBuf1.append(" (("+util.getTimeFunction()+"(m.equipmentCode) like '%"+searchString+"%') or (UPPER(m.serialNo) like '%"+searchString+"%') or (UPPER(m.pmsStatus) like '%"+searchString+"%'))");
					}
					Long size				=   (Long)session.createQuery(queryBuf1.toString()).setMaxResults(1).uniqueResult();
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
@SuppressWarnings({ "unchecked", "rawtypes" })
public PmsDetailsTbl getPmsDetails(PmsDetailsTbl code) {
			ArrayList<PmsDetailsTbl> li = null;
			PmsDetailsTbl bean = null;
			Session session 					= 	null;
			try {
				session  			=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String qry       				= 	"from PmsDetailsTbl where pmsId='"+code.getPmsId()+"'";
				Query query                     =  session.createQuery(qry); 
				query.setMaxResults(1).uniqueResult();
				 li = (ArrayList)query.list();
				 Iterator it = li.iterator();			 
				 if(it.hasNext()) {
					 bean =(PmsDetailsTbl)it.next();	
			  	 }
				 session.getTransaction().commit();
			}catch (Exception e) {	
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.clear();session.close();
				}
			}
			return bean;
		}
@SuppressWarnings("rawtypes")
public boolean getSchedule(Long equipCode){
	log.info("-----: checkAvailabilityForRoleAssignment :------");
	boolean flag=true;
	Session session			=	HibernateUtil.getSessionFactory().openSession();
	try{
		session.beginTransaction();
		List list				=	session.createQuery("from PmsDetailsTbl where equipmentCode="+equipCode+" and pmsStatus in('Opened','opened') ").list();
		if(list!=null && list.size()>0){
			flag=false;
		}
		session.getTransaction().commit();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.clear();session.close();
		}
	}
	return flag;
}
}
				