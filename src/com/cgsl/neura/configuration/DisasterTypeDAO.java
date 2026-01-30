package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterErDisasterTypeTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
/**
 * @author Ajay Kumar
 *
 */
@SuppressWarnings({"unchecked",	"rawtypes"})
public class DisasterTypeDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(DisasterTypeDAO.class);
	/**
	 * To Check Disaster Type description Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterErDisasterTypeTbl> checkAvailable(MasterErDisasterTypeTbl bean) {
		
		ArrayList<MasterErDisasterTypeTbl> list 	= 	new ArrayList<MasterErDisasterTypeTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String erDisasterTypeDesc 	= 	bean.getErDisasterTypeDesc().toUpperCase();
			String qry			=	"";
			qry					=	"from MasterErDisasterTypeTbl e where (UPPER(e.erDisasterTypeDesc)='"+erDisasterTypeDesc+"')";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterErDisasterTypeTbl>) objqry.list();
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
	 * To Check SaveDisasterType code Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterErDisasterTypeTbl> saveCheckAvailable(MasterErDisasterTypeTbl bean) {
		
		Session session = null;
		ArrayList<MasterErDisasterTypeTbl> list 	= 	new ArrayList<MasterErDisasterTypeTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String erDisasterTypeDesc		=	bean.getErDisasterTypeDesc().toUpperCase();
			String erDisasterTypeCode		=	bean.getErDisasterTypeCode().toUpperCase();
			String qry			=	"";
			qry					=	"from MasterErDisasterTypeTbl e where UPPER(e.erDisasterTypeDesc)='"+erDisasterTypeDesc+"' or UPPER(e.erDisasterTypeCode)='"+erDisasterTypeCode+"'";
			
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterErDisasterTypeTbl>) objqry.list();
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
	 * To Display Disaster Type based on Disaster id
	 * @param erDisasterTypeId
	 * @return
	 */
	public ArrayList<MasterErDisasterTypeTbl> display(int erDisasterTypeId)	{
		
		Session session = null;
		ArrayList<MasterErDisasterTypeTbl> list 	=	new ArrayList<MasterErDisasterTypeTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterErDisasterTypeTbl e where e.erDisasterTypeId='"+erDisasterTypeId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterErDisasterTypeTbl>) objqry.list();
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
		
		List<MasterErDisasterTypeTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterErDisasterTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.erDisasterTypeDesc) like '%"+searchString+"%') or (UPPER(e.erDisasterTypeCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.erDisasterTypeCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.erDisasterTypeDesc "+sortDirection+"");   
					break;
				default:
					queryBuf.append(" order by e.erDisasterTypeCode asc");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.erDisasterTypeId) from MasterErDisasterTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.erDisasterTypeDesc) like '%"+searchString+"%') or (UPPER(e.erDisasterTypeCode) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterErDisasterTypeTbl>) qry.list();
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
	 * get Disaster Type details  
	 * @return object
	 */
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MasterErDisasterTypeTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.erDisasterTypeCode,a.erDisasterTypeDesc from MasterErDisasterTypeTbl a where a.erDisasterTypeCode='"+code+"'";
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