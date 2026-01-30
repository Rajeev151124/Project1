package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterCheckoutTypeTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class CheckOutTypeDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(CheckOutTypeDAO.class);

	/**
	 * To Check CheckOutType code Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterCheckoutTypeTbl> checkAvailable(MasterCheckoutTypeTbl bean) {
		
		Session session = null;
		ArrayList<MasterCheckoutTypeTbl> list 	= 	new ArrayList<MasterCheckoutTypeTbl>();
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String checkoutTypeDesc		=	bean.getCheckoutTypeDesc().toUpperCase();
			String qry			=	"";
			qry					=	"from MasterCheckoutTypeTbl e where UPPER(e.checkoutTypeDesc)='"+checkoutTypeDesc+"'";
			
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterCheckoutTypeTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	
	/**
	 * To Check SaveCheckOutType code Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterCheckoutTypeTbl> saveCheckAvailable(MasterCheckoutTypeTbl bean) {
		
		Session session = null;
		ArrayList<MasterCheckoutTypeTbl> list 	= 	new ArrayList<MasterCheckoutTypeTbl>();
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String checkoutTypeDesc		=	bean.getCheckoutTypeDesc().toUpperCase();
			String checkoutTypeCode		=	bean.getCheckoutTypeCode().toUpperCase();
			String qry			=	"";
			qry					=	"from MasterCheckoutTypeTbl e where UPPER(e.checkoutTypeDesc)='"+checkoutTypeDesc+"' or UPPER(e.checkoutTypeCode)='"+checkoutTypeCode+"'";
			
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterCheckoutTypeTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	
	/**
	 * To Display checkout based on checkout id
	 * @param checkoutTypeId
	 * @return
	 */
	public ArrayList<MasterCheckoutTypeTbl> display(int checkoutTypeId)	{
		
		Session session = null;
		ArrayList<MasterCheckoutTypeTbl> list 	=	new ArrayList<MasterCheckoutTypeTbl>();
		try {
			session 	= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterCheckoutTypeTbl e where e.checkoutTypeId='"+checkoutTypeId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterCheckoutTypeTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}

	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterCheckoutTypeTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterCheckoutTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.checkoutTypeDesc) like '%"+searchString+"%') or (UPPER(e.checkoutTypeCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.checkoutTypeCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.checkoutTypeDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.checkoutTypeCode asc");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.checkoutTypeId) from MasterCheckoutTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.checkoutTypeDesc) like '%"+searchString+"%') or (UPPER(e.checkoutTypeCode) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterCheckoutTypeTbl>) qry.list();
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
	
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterCheckoutTypeTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.checkoutTypeCode,a.checkoutTypeDesc from MasterCheckoutTypeTbl a where a.checkoutTypeCode='"+code+"'";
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
	
}
