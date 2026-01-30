package com.cgsl.neura.configuration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterReasonCodesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings("unchecked")
public class ReasonCodesDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(ReasonCodesDAO.class);
	@SuppressWarnings("rawtypes")
	public boolean getSaveValidation(MasterReasonCodesTbl reasonCodeBean) {		 
	  	boolean flag				          =			false;
	  	Session session  			=	 HibernateUtil.getSessionFactory().openSession();	
	  try{	  
			  session.beginTransaction();			  	
			  ArrayList list		   		  =	    (ArrayList)session.createQuery("from MasterReasonCodesTbl where reasonCode='"+reasonCodeBean.getReasonCode()+"' or reasonDesc='"+reasonCodeBean.getReasonDesc()+"'").list();	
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
				session.clear();session.close();
			}
	     }
	    	return flag;
	} 

	@SuppressWarnings("rawtypes")
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterReasonCodesTbl> li = null;
		Object[] bean = null;
		Session session  			=	 HibernateUtil.getSessionFactory().openSession();	
		try {
					
			session.beginTransaction();
			String qry       				= 	"select a.reasonCode,a.reasonDesc from MasterReasonCodesTbl a where a.reasonCode='"+code+"'";
			Query query                     =  session.createQuery(qry); 
			query.setMaxResults(1).uniqueResult();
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
				session.clear();session.close();
			}
		}
		return bean;
	}
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterReasonCodesTbl> screeningList = 	null;
		int size	=	0;
		Session session  			=	 HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterReasonCodesTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.reasonCode) like '%"+searchString+"%') or (UPPER(e.reasonDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.reasonCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.reasonDesc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.reasonId) from MasterReasonCodesTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.reasonCode) like '%"+searchString+"%') or (UPPER(e.reasonDesc) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).setMaxResults(1).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterReasonCodesTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return new EntityWithPageCount(screeningList,size);
	}
}
