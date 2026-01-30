package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked","rawtypes"})
public class RateTypeDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(RateTypeDAO.class);
	public boolean getSaveValidation(MasterRateTypeTbl rateTypeBean) {	
		
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean flag				          =			false;
		  try{	  
			  session.beginTransaction();	
			  ArrayList list		   		  =	    (ArrayList)session.createQuery("from MasterRateTypeTbl where (UPPER(rateTypeCode)='"+rateTypeBean.getRateTypeCode().toUpperCase()+"') or (UPPER(rateTypeDesc)='"+rateTypeBean.getRateTypeDesc().toUpperCase()+"')").list();	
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
		
		ArrayList<MasterRateTypeTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.rateTypeCode,a.rateTypeDesc from MasterRateTypeTbl a where a.rateTypeCode='"+code+"'";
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
		
		List<MasterRateTypeTbl> screeningList 	= 	null;
		int size								=	0;
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterRateTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.rateTypeCode) like '%"+searchString+"%') or (UPPER(e.rateTypeDesc) like '%"+searchString+"%')or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			String sortD=sortDirection.equals("asc") ? "desc" : "asc";
			switch(sortColumn) {				
				case 1:
					queryBuf.append(" order by e.rateTypeCode "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.rateTypeDesc "+sortD+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.rateTypeId) from MasterRateTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.rateTypeCode) like '%"+searchString+"%') or (UPPER(e.rateTypeDesc) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterRateTypeTbl>) qry.list();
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
