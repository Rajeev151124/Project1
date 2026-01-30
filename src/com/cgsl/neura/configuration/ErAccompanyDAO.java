package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterErAccompanyTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

/**
 * @author Divya Ch
 *
 */
@SuppressWarnings({"unchecked",	"rawtypes"})
public class ErAccompanyDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(ErAccompanyDAO.class);
	/**
	 * To Check erAccompany code Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterErAccompanyTbl> checkAvailable(MasterErAccompanyTbl bean) {
		
		Session session = null;
		ArrayList<MasterErAccompanyTbl> list 	= 	new ArrayList<MasterErAccompanyTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String erAccompanyDesc 	= 	bean.getErAccompanyDesc().toUpperCase();
			String qry			=	"";
			qry					=	"from MasterErAccompanyTbl e where (UPPER(e.erAccompanyDesc)='"+erAccompanyDesc+"')";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterErAccompanyTbl>) objqry.list();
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
	 * To Check erAccompany code Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterErAccompanyTbl> saveCheckAvailable(MasterErAccompanyTbl bean) {
		
		ArrayList<MasterErAccompanyTbl> list 	= 	new ArrayList<MasterErAccompanyTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String erAccompanyDesc 	= 	bean.getErAccompanyDesc().toUpperCase();
			String erAccompanyCode	=	bean.getErAccompanyCode().toUpperCase();
			String qry			=	"";
			qry					=	"from MasterErAccompanyTbl e where UPPER(e.erAccompanyDesc)='"+erAccompanyDesc+"' or UPPER(e.erAccompanyCode)='"+erAccompanyCode+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterErAccompanyTbl>) objqry.list();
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
	 * To Display erAccompany based on erAccompany id
	 * @param erAccompanyId
	 * @return
	 */
	public ArrayList<MasterErAccompanyTbl> display(int erAccompanyId)	{
		
		ArrayList<MasterErAccompanyTbl> list 	=	new ArrayList<MasterErAccompanyTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterErAccompanyTbl e where e.erAccompanyId='"+erAccompanyId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterErAccompanyTbl>) objqry.list();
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
	 * To search erAccompany  
	 * @return EntityWithPageCount
	 */
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		Session session = null;
		List<MasterErAccompanyTbl> screeningList = 	null;
		int size	=	0;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterErAccompanyTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.erAccompanyDesc) like '%"+searchString+"%') or (UPPER(e.erAccompanyCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.erAccompanyCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.erAccompanyDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.erAccompanyCode asc");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.erAccompanyId) from MasterErAccompanyTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.erAccompanyDesc) like '%"+searchString+"%') or (UPPER(e.erAccompanyCode) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterErAccompanyTbl>) qry.list();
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
	/**
	 * get erAccompany details  
	 * @return object
	 */
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterErAccompanyTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String qry       				= 	"select a.erAccompanyCode,a.erAccompanyDesc from MasterErAccompanyTbl a where a.erAccompanyCode='"+code+"'";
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