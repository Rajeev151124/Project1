package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterValuationClassTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes"})

public class ValuationClassDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(ValuationClassDAO.class);
	public boolean checkAACodeAvailability(MasterValuationClassTbl bean){
  		boolean flag        	= 	false;
  		Session session     	= 	HibernateUtil.getSessionFactory().getCurrentSession();
  		try{
  			session.beginTransaction();
  			String description		=	bean.getValuationClassDesc().toUpperCase();
  			Query objquery   		= 	session.createQuery("from MasterValuationClassTbl where valuationClassCode='"+bean.getValuationClassCode()+"' or(UPPER(valuationClassDesc)='"+description+"')");
  			if(objquery.list().size()>0) {
  				flag            	= 	true;
  			}
  			session.getTransaction().commit();
  		}catch(Exception e) {	
	  		session.getTransaction().rollback();
			log.error(e);
	    }finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }	
  	  	return flag;
	}
	public boolean checkavailable(MasterValuationClassTbl bean){
		ArrayList list 	= 	new ArrayList();
		boolean flag    =   false;
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getValuationClassCode().toUpperCase();
			String description		= 	bean.getValuationClassDesc().toUpperCase();	
			StringBuffer qry			    = new StringBuffer();
			if(bean.getValuationClassId()!= null){
				
                 qry.append(" select valuationClassId from MasterValuationClassTbl e where ((UPPER(e.valuationClassCode)='"+ code+"') or (UPPER(e.valuationClassDesc)='"+description+"')) and e.valuationClassId !="+bean.getValuationClassId()+" ");		
			}else{
				
			   qry.append("select valuationClassId from MasterValuationClassTbl e where (UPPER(e.valuationClassCode)='"+ code+"') or (UPPER(e.valuationClassDesc)='"+description+"') ");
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
				session.getTransaction().rollback();
				log.error(e);
				session.getTransaction().commit();
				
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return flag;
	}	
	
	public boolean update(MasterValuationClassTbl bean) {
		boolean flag        	= 	false;
		Session session 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			session.update(bean);
			session.getTransaction().commit();
			flag            	= 	true;
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
		return flag;
	}
	public Object[] getMasterValClsTblDetailsAudit(String code) {
		ArrayList<MasterValuationClassTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.valuationClassCode,a.valuationClassDesc from MasterValuationClassTbl a where a.valuationClassCode='"+code+"'";
			Query query                     =  session.createQuery(qry); 
			query.uniqueResult();
			 li 							= 	(ArrayList)query.list();
			 Iterator it 					= 	li.iterator();			 
			 if(it.hasNext()) {
				 bean 						=	(Object[])it.next();	
		  	 }
			 session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
		return bean;
	}
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterValuationClassTbl> screeningList 		= 	null;
		List<MasterValuationClassTbl> screeningListSize 	= 	null;
		Utility	util							=	Utility.getInstance();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterValuationClassTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.valuationClassDesc) like '%"+searchString+"%') or (UPPER(e.valuationClassCode) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.valuationClassCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.valuationClassDesc "+sortDirection+"");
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
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterValuationClassTbl>) qry.list();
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