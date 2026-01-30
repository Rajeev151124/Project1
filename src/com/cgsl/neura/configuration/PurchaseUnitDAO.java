package com.cgsl.neura.configuration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterPurchaseUnitTbl;
import com.cgsl.neura.bean.PurchaseUnitAssignmentTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class PurchaseUnitDAO  {
	org.apache.log4j.Logger log	=	Logger.getLogger(PurchaseUnitDAO.class);
	Utility util 							= 	Utility.getInstance();
	public boolean getSaveValidation(MasterPurchaseUnitTbl purchaseUnitbean) {		 
	  	boolean flag				  =		false;
	  	Session session			      = 	HibernateUtil.getSessionFactory().openSession();
	  try{	  
			  session.beginTransaction();			  	
			  ArrayList list		   		  =	    (ArrayList)session.createQuery("from MasterPurchaseUnitTbl where purchaseUnitCode='"+purchaseUnitbean.getPurchaseUnitCode()+"' or purchaseUnitDesc='"+purchaseUnitbean.getPurchaseUnitDesc()+"'").list();	
			  session.beginTransaction().commit();
		      if(list.size()>0) {
			  flag						      =			false; 		
		      }else{
			  flag=true;
	         }
			 session.getTransaction().commit();
	     }catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
	    return flag;
	} 
	public boolean checkAvailability(MasterPurchaseUnitTbl bean) {
		
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getPurchaseUnitCode().toUpperCase();
			String description		= 	bean.getPurchaseUnitDesc().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getPurchaseUnitId()!= null){
                 qry.append(" select purchaseUnitId from MasterPurchaseUnitTbl e where ((UPPER(e.purchaseUnitCode)='"+ code+"') or (UPPER(e.purchaseUnitDesc)='"+description+"')) and e.purchaseUnitId!="+bean.getPurchaseUnitId()+" ");		
			}else{
			     qry.append("select purchaseUnitId from MasterPurchaseUnitTbl e where (UPPER(e.purchaseUnitCode)='"+ code+"') or (UPPER(e.purchaseUnitDesc)='"+description+"') ");
			}
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				    =	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	false; 
			    util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return flag;
	}
	public boolean save(MasterPurchaseUnitTbl bean){
		boolean flag        	= 	false;
		Session session     	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			session.save(bean);				
			session.getTransaction().commit();
			flag            	= 	true;
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return flag;
	}

	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterPurchaseUnitTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.purchaseUnitCode,a.purchaseUnitDesc from MasterPurchaseUnitTbl a where a.purchaseUnitCode='"+code+"'";
			Query query                     =  session.createQuery(qry); 
			query.uniqueResult();
			 li 							= 	(ArrayList)query.list();
			 Iterator it 					= 	li.iterator();			 
			 if(it.hasNext()) {
				 bean 						=	(Object[])it.next();	
		  	 }
			 session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
	    	if(session.isOpen()){
				session.close();
			}
	    }
		return bean;
	}
	public Object[] getMasterPUnitTblDetailsAudit(String code) {
		ArrayList<MasterPurchaseUnitTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.purchaseUnitCode,a.purchaseUnitDesc from MasterPurchaseUnitTbl a where a.purchaseUnitCode='"+code+"'";
			Query query                     =  session.createQuery(qry); 
			query.uniqueResult();
			 li 							= 	(ArrayList)query.list();
			 Iterator it 					= 	li.iterator();			 
			 if(it.hasNext()) {
				 bean 						=	(Object[])it.next();	
		  	 }
			 session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return bean;
	}
	public String searchLocToSeAssign(PurchaseUnitAssignmentTbl assignBean) {	
		 
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String listOfLocations 	= 	"";
		Session session     	= 	HibernateUtil.getSessionFactory().openSession();
		try{	
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select l.masterLocationTbl.locationId from PurchaseUnitAssignmentTbl l where l.masterServiceEntityTbl.serviceEntityId="+assignBean.getMasterServiceEntityTbl().getServiceEntityId()+" and l.masterPurchaseUnitTbl.purchaseUnitId='"+assignBean.getMasterPurchaseUnitTbl().getPurchaseUnitId()+"'").list();
			if(list.size() > 0) {
			   for(int i=0;i<list.size();i++) {
				   if(i == 0) {
					   listOfLocations	=	list.get(i).toString();
				   } else {
					   listOfLocations 	= 	listOfLocations+","+list.get(i).toString();  
				   }
			   }
			}	
			session.getTransaction().commit(); 
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return listOfLocations;
	}
	/**
	 * To delete the Assignment from table
	 * @param assignBean PurchaseUnitAssignmentTbl .
     */
	public void deleteLocToSeAssign(PurchaseUnitAssignmentTbl assignBean) {
		
		Session session     	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query objqry		=	session.createQuery("delete from PurchaseUnitAssignmentTbl l where l.masterServiceEntityTbl.serviceEntityId="+assignBean.getMasterServiceEntityTbl().getServiceEntityId()+" and l.masterPurchaseUnitTbl.purchaseUnitId='"+assignBean.getMasterPurchaseUnitTbl().getPurchaseUnitId()+"'");
			objqry.executeUpdate();
			session.getTransaction().commit();		
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }	
	}
	/**
	 * To check whether the Location is assigned to Service Entity or not
     * @param assignBean PurchaseUnitAssignmentTbl .
     * @return boolean.
     */
	public boolean checkAvailability(PurchaseUnitAssignmentTbl bean) {
		
		boolean isAssign		=	false;
		ArrayList<PurchaseUnitAssignmentTbl> list = 	new ArrayList<PurchaseUnitAssignmentTbl>();
		Session session     	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from PurchaseUnitAssignmentTbl l where l.masterServiceEntityTbl.serviceEntityId='"+bean.getMasterServiceEntityTbl().getServiceEntityId()+"' and l.masterPurchaseUnitTbl.purchaseUnitId='"+bean.getMasterPurchaseUnitTbl().getPurchaseUnitId()+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<PurchaseUnitAssignmentTbl>) objqry.list();
			if(list.size() > 0) {
				isAssign 		= 	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return isAssign;
	}
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterPurchaseUnitTbl> screeningList 	= 	null;
		int size									=	0;
		Session session     						= 	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterPurchaseUnitTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.purchaseUnitCode) like '%"+searchString+"%') or (UPPER(e.purchaseUnitDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.purchaseUnitCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.purchaseUnitDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;			
				case 6:
					queryBuf.append(" order by e.updatedDateTime "+sortDirection+"");
					break;		
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.purchaseUnitId) from MasterPurchaseUnitTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.purchaseUnitCode) like '%"+searchString+"%') or (UPPER(e.purchaseUnitDesc) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterPurchaseUnitTbl>) qry.list();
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
}
