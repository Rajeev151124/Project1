package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterVendorAccountGroupTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings("unchecked")
public class VendorAccountGroupDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(VendorAccountGroupDAO.class);
	
	/**
	 * To check VAGDesc Available or Not
	 * @param bean
	 * @return
	 */
	public boolean checkVAGDescAvailable(MasterVendorAccountGroupTbl bean) {
		
		ArrayList<MasterVendorAccountGroupTbl> list =	new ArrayList<MasterVendorAccountGroupTbl>();;
		boolean flag				=	false;
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String vagDesc       	=	bean.getVagDesc().toUpperCase();
			String vagCode       	=	bean.getVagCode().toUpperCase();
			String qry				=	"";
			if(bean.getVagId() != null && bean.getVagId() != 0) {
				qry					=	"from MasterVendorAccountGroupTbl where ((UPPER(vagDesc)='"+vagDesc+"') or (UPPER(vagCode)='"+vagCode+"') ) and vagId != "+bean.getVagId()+"";
			} else {
				qry					=	"from MasterVendorAccountGroupTbl where vagCode='"+vagCode+"' or (UPPER(vagDesc)='"+vagDesc+"')";
			}
			Query queryobj 			=	session.createQuery(qry);			
			list           			=	(ArrayList<MasterVendorAccountGroupTbl>) queryobj.list();
			session.getTransaction().commit();
			if(list.size() > 0) {
	  	 		flag				=	true;
	  	 	}
		} catch(Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
		return flag;
	}
	
	/**
	 * To check Prefix Available or not
	 * @param bean
	 * @return
	 */
	public boolean checkPrefixAvailable(MasterVendorAccountGroupTbl bean) {
		
		ArrayList<MasterVendorAccountGroupTbl> list =	new ArrayList<MasterVendorAccountGroupTbl>();;
		boolean flag				=	false;
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry				=	"";
			if(bean.getVagId() != null && bean.getVagId() != 0) {
				qry					=	"from MasterVendorAccountGroupTbl where vagId != "+bean.getVagId()+"";
			} else {
				qry					=	"from MasterVendorAccountGroupTbl";
			}
			Query queryobj 			=	session.createQuery(qry);			
			list           			=	(ArrayList<MasterVendorAccountGroupTbl>) queryobj.list();
			session.getTransaction().commit();
			if(list.size() > 0) {
	  	 		flag				=	true;
	  	 	}
		} catch(Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
		return flag;
	}
	
	/**
	 * To Check Number Range Available in VendorAcountGroup Number Range
	 * @param bean
	 * @return
	 */
	public boolean checkNumberRangeAvailable(MasterVendorAccountGroupTbl bean) {
		
  		boolean flag        		=	false;
  		Session session  		=	HibernateUtil.getSessionFactory().openSession();
  		try {
	  		session.beginTransaction();
	  		String qry				=	"";
			if(bean.getVagId() != null && bean.getVagId() != 0) {
				qry					=	"from MasterVendorAccountGroupTbl WHERE ("+bean.getFromNo()+" BETWEEN fromNo AND toNo OR  "+bean.getToNo()+" BETWEEN fromNo AND toNo) AND vagId != "+bean.getVagId()+"";
			} else {
				qry					=	"from MasterVendorAccountGroupTbl WHERE "+bean.getFromNo()+" BETWEEN fromNo AND toNo OR  "+bean.getToNo()+" BETWEEN fromNo AND toNo";
			}
	  	  	Query objquery   		=	session.createQuery(qry);
	  	  	if(objquery.list().size() > 0) {
	  			flag            	=	true;
	  		}
	  	  	session.getTransaction().commit();
	  	  	return flag;
	  	} catch(Exception e) {	
	  		session.getTransaction().rollback();
			log.error(e);
	    }finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
  		return flag;
	}

	/**
	 * To Check Number Range Available in CustomerAcountGroup Number Range
	 * @param bean
	 * @return
	 */
	public boolean checkCustomerNRAvailable(MasterVendorAccountGroupTbl bean) {
		
  		boolean flag        		=	false;
  		Session session  		=	HibernateUtil.getSessionFactory().openSession();
  		try {
	  		session.beginTransaction();
	  		String qry              =	"from MasterCustomerAccountGroupTbl WHERE "+bean.getFromNo()+" BETWEEN fromNo AND toNo OR  "+bean.getToNo()+" BETWEEN fromNo AND toNo";
	  	  	Query objquery   		=	session.createQuery(qry);
	  	  	if(objquery.list().size() > 0) {
	  			flag            	=	true;
	  		}
	  	  	session.getTransaction().commit();
	  	  	return flag;
	  	} catch(Exception e) {	
	  		session.getTransaction().rollback();
			log.error(e);
	    }finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
  		return flag;
	}
	
	/**
	 * To Check Number Range Available in AcountGroup Number Range
	 * @param bean
	 * @return
	 */
	public boolean checkAGNRAvailable(MasterVendorAccountGroupTbl bean) {
		
  		boolean flag        		=	false;
  		Session session  		=	HibernateUtil.getSessionFactory().openSession();
  		try {
	  		session.beginTransaction();
	  		String qry              =	"from MasterAccountGroupTbl WHERE "+bean.getFromNo()+" BETWEEN fromNo AND toNo OR  "+bean.getToNo()+" BETWEEN fromNo AND toNo";
	  	  	Query objquery   		=	session.createQuery(qry);
	  	  	if(objquery.list().size() > 0) {
	  			flag            	=	true;
	  		}
	  	  	session.getTransaction().commit();
	  	  	return flag;
	  	} catch(Exception e) {	
	  		session.getTransaction().rollback();
			log.error(e);
	    }finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
  		return flag;
	}
	
	/**
	 * display VendorAccount Group Details
	 * @param bean
	 * @return
	 */
	public MasterVendorAccountGroupTbl displayVendorAccountGroup(int vagId) {
		
		ArrayList<MasterVendorAccountGroupTbl> li 	= 	new ArrayList<MasterVendorAccountGroupTbl>();
		MasterVendorAccountGroupTbl bean 	= 	new MasterVendorAccountGroupTbl();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry       		= 	"from MasterVendorAccountGroupTbl where vagId='"+vagId+"'";
			li                  	=  (ArrayList<MasterVendorAccountGroupTbl>) session.createQuery(qry).list(); 
			Iterator<MasterVendorAccountGroupTbl> it = 	li.iterator();			 
			if(it.hasNext()) {
				 bean 				=	(MasterVendorAccountGroupTbl)it.next();	
		  	}
			session.getTransaction().commit();
		} catch(Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
		return bean;
	}

	/**
	 * getting Vendor Account Group details for Audit
	 * @param code
	 * @return
	 */
	public Object[] getVendorAccountGroupDetailsAudit(String vagId) {
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		Object[] bean 			= 	null;
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry       	= 	"select v.vagDesc,v.prefix,v.fromNo,v.toNo,v.currentNo from MasterVendorAccountGroupTbl v where v.vagId='"+vagId+"'";
			Query objqry        = 	session.createQuery(qry);
			objqry.uniqueResult();
			list 				= 	(ArrayList<Object>)objqry.list();
			Iterator<Object> it = 	list.iterator();			 
			if(it.hasNext()) {
				 bean 			=	(Object[])it.next();	
		  	}
			session.getTransaction().commit();
		} catch (Exception e) {	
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
		
		List<MasterVendorAccountGroupTbl> screeningList = 	null;
		int size	=	0;
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterVendorAccountGroupTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.vagCode) like '%"+searchString+"%') or (UPPER(e.vagDesc) like '%"+searchString+"%') or (UPPER(e.prefix) like '%"+searchString+"%') or (UPPER(e.fromNo) like '%"+searchString+"%') or (UPPER(e.toNo) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.vagCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.vagDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.prefix "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.fromNo "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.toNo "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;	
				case 7:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;	
				case 8:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;			
				case 9:
					queryBuf.append(" order by e.updatedDateTime "+sortDirection+"");
					break;		
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.vagId) from MasterVendorAccountGroupTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.vagCode) like '%"+searchString+"%') or (UPPER(e.vagDesc) like '%"+searchString+"%') or (UPPER(e.prefix) like '%"+searchString+"%') or (UPPER(e.fromNo) like '%"+searchString+"%') or (UPPER(e.toNo) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterVendorAccountGroupTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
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