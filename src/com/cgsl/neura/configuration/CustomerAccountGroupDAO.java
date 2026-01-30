package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterCustomerAccountGroupTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked"})
public class CustomerAccountGroupDAO {
	org.apache.log4j.Logger log		=	Logger.getLogger(CustomerAccountGroupDAO.class);
	
	/**
	 * To check CAGDesc Available or Not
	 * @param bean
	 * @return
	 */
	public boolean checkCAGDescAvailable(MasterCustomerAccountGroupTbl bean) {
		
		ArrayList<MasterCustomerAccountGroupTbl> list =	new ArrayList<MasterCustomerAccountGroupTbl>();;
		boolean flag				=	false;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String cagDesc       	=	bean.getCagDesc().toUpperCase();
			String qry				=	"";
			if(bean.getCagId() != null && bean.getCagId() != 0) {
				qry					=	"from MasterCustomerAccountGroupTbl where (UPPER(cagDesc)='"+cagDesc+"') and cagId != "+bean.getCagId()+"";
			} else {
				qry					=	"from MasterCustomerAccountGroupTbl where cagCode='"+bean.getCagCode()+"' or (UPPER(cagDesc)='"+cagDesc+"')";
			}
			Query queryobj 			=	session.createQuery(qry);			
			list           			=	(ArrayList<MasterCustomerAccountGroupTbl>) queryobj.list();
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
	public boolean checkPrefixAvailable(MasterCustomerAccountGroupTbl bean) {
		
		ArrayList<MasterCustomerAccountGroupTbl> list =	new ArrayList<MasterCustomerAccountGroupTbl>();
		Session session = null;
		boolean flag				=	false;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String qry       		=	"";
			if(bean.getCagId() != null && bean.getCagId() != 0) {
				qry					=	"from MasterCustomerAccountGroupTbl where  cagId != "+bean.getCagId()+"";
			} else {
				qry					=	"from MasterCustomerAccountGroupTbl";
			}
			Query queryobj 			=	session.createQuery(qry);			
			list           			=	(ArrayList<MasterCustomerAccountGroupTbl>) queryobj.list();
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
	 * To Check Number Range Available in CustomerAcountGroup Number Range
	 * @param bean
	 * @return
	 */
	public boolean checkNumberRangeAvailable(MasterCustomerAccountGroupTbl bean) {
		
  		boolean flag        		=	false;
  		Session session = null;
  		try {
  			session = HibernateUtil.getSessionFactory().openSession();
	  		session.beginTransaction();
	  		String qry				=	"";
	  		if(bean.getCagId() != null && bean.getCagId() != 0) {
				qry					=	"from MasterCustomerAccountGroupTbl WHERE ("+bean.getFromNo()+" BETWEEN fromNo AND toNo OR  "+bean.getToNo()+" BETWEEN fromNo AND toNo) AND cagId != "+bean.getCagId()+"";
			} else {
				qry					=	"from MasterCustomerAccountGroupTbl WHERE "+bean.getFromNo()+" BETWEEN fromNo AND toNo OR  "+bean.getToNo()+" BETWEEN fromNo AND toNo";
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
	 * To Check Number Range Available in VendorAcountGroup Number Range
	 * @param bean
	 * @return
	 */
	public boolean checkVendorNRAvailable(MasterCustomerAccountGroupTbl bean) {
		
  		boolean flag        		=	false;
  		Session session = null;
  		try {
  			session = HibernateUtil.getSessionFactory().openSession();
	  		session.beginTransaction();
	  		String qry              =	"from MasterVendorAccountGroupTbl WHERE "+bean.getFromNo()+" BETWEEN fromNo AND toNo OR  "+bean.getToNo()+" BETWEEN fromNo AND toNo";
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
	public boolean checkAGNRAvailable(MasterCustomerAccountGroupTbl bean) {
		
  		boolean flag        		=	false;
  		Session session = null;
  		try {
  			session = HibernateUtil.getSessionFactory().openSession();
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
	 * display CustomerAccount Group Details
	 * @param bean
	 * @return
	 */
	public MasterCustomerAccountGroupTbl displayCustomerAccountGroup(int cagId) {
		
		Session session = null;
		ArrayList<MasterCustomerAccountGroupTbl> li 	= 	new ArrayList<MasterCustomerAccountGroupTbl>();
		MasterCustomerAccountGroupTbl bean 	= 	new MasterCustomerAccountGroupTbl();
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String qry       		= 	"from MasterCustomerAccountGroupTbl where cagId='"+cagId+"'";
			li                  	=  (ArrayList<MasterCustomerAccountGroupTbl>) session.createQuery(qry).list(); 
			Iterator<MasterCustomerAccountGroupTbl> it = 	li.iterator();			 
			if(it.hasNext()) {
				 bean 				=	(MasterCustomerAccountGroupTbl)it.next();	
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
	 * getting Customer Account Group details for Audit
	 * @param code
	 * @return
	 */
	public Object[] getCustomerAccountGroupDetailsAudit(String cagId) {
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		Object[] bean 			= 	null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       	= 	"select c.cagCode,c.cagDesc,c.prefix,c.fromNo,c.toNo,c.currentNo from MasterCustomerAccountGroupTbl c where c.cagId='"+cagId+"'";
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
		
		Session session = null;
		List<MasterCustomerAccountGroupTbl> screeningList = 	null;
		int size	=	0;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterCustomerAccountGroupTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.cagCode) like '%"+searchString+"%') or (UPPER(e.cagDesc) like '%"+searchString+"%') or (UPPER(e.prefix) like '%"+searchString+"%') or (UPPER(e.fromNo) like '%"+searchString+"%') or (UPPER(e.toNo) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.cagCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.cagDesc "+sortDirection+"");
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
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.cagId) from MasterCustomerAccountGroupTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.cagCode) like '%"+searchString+"%') or (UPPER(e.cagDesc) like '%"+searchString+"%') or (UPPER(e.prefix) like '%"+searchString+"%') or (UPPER(e.fromNo) like '%"+searchString+"%') or (UPPER(e.toNo) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterCustomerAccountGroupTbl>) qry.list();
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