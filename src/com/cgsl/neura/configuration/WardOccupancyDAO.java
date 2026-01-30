package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterWardOccupancyTypeTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked","rawtypes"})

public class WardOccupancyDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(WardOccupancyDAO.class);
	public boolean getSaveValidation(MasterWardOccupancyTypeTbl wardOccupancyBean) {	
		
	  	boolean flag				          =			false;
	  	Session session			      = 		HibernateUtil.getSessionFactory().openSession();
	  try{	  
			  session.beginTransaction();			  	
			  ArrayList list		   		  =	    (ArrayList)session.createQuery("from MasterWardOccupancyTypeTbl where businessTransactionType='"+wardOccupancyBean.getBusinessTransactionType()+"' or wardOccupancyTypeDesc='"+wardOccupancyBean.getWardOccupancyTypeDesc()+"'").list();	
		      if(list.size()>0) {
			  flag						      =			false; 		
		      }else{
			  flag=true;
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

	public Object[] getMasterRSCTblDetailsAudit(String code) {
		
		ArrayList<MasterWardOccupancyTypeTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.businessTransactionType,a.wardOccupancyTypeDesc,a.masterCountryTbl.countryId from MasterWardOccupancyTypeTbl a where a.businessTransactionType='"+code+"'";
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
		
		List<MasterWardOccupancyTypeTbl> screeningList = 	null;
		List<MasterWardOccupancyTypeTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterWardOccupancyTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.businessTransactionType) like '%"+searchString+"%') or (UPPER(e.wardOccupancyTypeDesc) like '%"+searchString+"%') or (UPPER(e.masterCountryTbl.countryDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {				
				case 1:
					queryBuf.append(" order by e.businessTransactionType "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.wardOccupancyTypeDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterCountryTbl.countryDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterWardOccupancyTypeTbl>) qry.list();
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
