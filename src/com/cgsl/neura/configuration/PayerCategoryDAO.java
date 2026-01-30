package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterPayerCategoryTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked","rawtypes"})
public class PayerCategoryDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(PayerCategoryDAO.class);
	public boolean getSaveValidation(MasterPayerCategoryTbl payerCategoryBean) {	
		
	  	boolean flag				  =			false;
	  	Session session			      = 		HibernateUtil.getSessionFactory().openSession();
	  try{	  
			  session.beginTransaction();			  	
			  ArrayList list		   		  =	    (ArrayList)session.createQuery("from MasterPayerCategoryTbl where payerCategoryCode='"+payerCategoryBean.getPayerCategoryCode()+"' or payerCategoryDesc='"+payerCategoryBean.getPayerCategoryDesc()+"'").list();	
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

	public Object[] getMasterRSCTblDetailsAudit(String code) {
		
		ArrayList<MasterPayerCategoryTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.payerCategoryCode,a.payerCategoryDesc from MasterPayerCategoryTbl a where a.payerCategoryCode='"+code+"'";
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
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterPayerCategoryTbl> screeningList 		= 	null;
		List<MasterPayerCategoryTbl> screeningListSize 	= 	null;
		Session session  								=	HibernateUtil.getSessionFactory().openSession();	
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterPayerCategoryTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.payerCategoryCode) like '%"+searchString+"%') or (UPPER(e.payerCategoryDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.payerCategoryCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.payerCategoryDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterPayerCategoryTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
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
