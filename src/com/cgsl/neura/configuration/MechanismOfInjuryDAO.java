package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MsMechanismOfInjTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
/**
 * @author Ajay Kumar
 *
 */
@SuppressWarnings({"unchecked",	"rawtypes"})
public class MechanismOfInjuryDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(MechanismOfInjuryDAO.class);

	/**
	 * To Check Mechanism Of Injury code Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MsMechanismOfInjTbl> checkAvailable(MsMechanismOfInjTbl bean) {
		
		ArrayList<MsMechanismOfInjTbl> list 	= 	new ArrayList<MsMechanismOfInjTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String mechanismOfInjDesc		=	bean.getMechanismOfInjDesc().toUpperCase();
			String qry			=	"";
			qry					=	"from MsMechanismOfInjTbl e where UPPER(e.mechanismOfInjDesc)='"+mechanismOfInjDesc+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MsMechanismOfInjTbl>) objqry.list();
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
	 * To Check SaveMechanism Of Injury code Available 
	 * @param bean
	 * @return
	 */
	public ArrayList<MsMechanismOfInjTbl> saveCheckAvailable(MsMechanismOfInjTbl bean) {
		
		ArrayList<MsMechanismOfInjTbl> list 	= 	new ArrayList<MsMechanismOfInjTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String mechanismOfInjDesc		=	bean.getMechanismOfInjDesc().toUpperCase();
			String mechanismOfInjCode		=	bean.getMechanismOfInjCode().toUpperCase();
			String qry			=	"";
			qry					=	"from MsMechanismOfInjTbl e where UPPER(e.mechanismOfInjDesc)='"+mechanismOfInjDesc+"' or UPPER(e.mechanismOfInjCode)='"+mechanismOfInjCode+"'";
			
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MsMechanismOfInjTbl>) objqry.list();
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
	 * To Display Mechanism Of Injury code based on  id
	 * @param mechanismOfInjId
	 * @return
	 */
	public ArrayList<MsMechanismOfInjTbl> display(int mechanismOfInjId)	{
		
		Session session = null;
		ArrayList<MsMechanismOfInjTbl> list 	=	new ArrayList<MsMechanismOfInjTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MsMechanismOfInjTbl e where e.mechanismOfInjId='"+mechanismOfInjId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MsMechanismOfInjTbl>) objqry.list();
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
		
		List<MsMechanismOfInjTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MsMechanismOfInjTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.mechanismOfInjDesc) like '%"+searchString+"%') or (UPPER(e.mechanismOfInjCode) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.mechanismOfInjCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.mechanismOfInjDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.mechanismOfInjCode asc");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.mechanismOfInjId) from MsMechanismOfInjTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.mechanismOfInjDesc) like '%"+searchString+"%') or (UPPER(e.mechanismOfInjCode) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MsMechanismOfInjTbl>) qry.list();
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
	 * get Mechanism Of Injury details  
	 * @return object
	 */
	public Object[] getMasterRSCTblDetailsAudit(String code) {
		ArrayList<MsMechanismOfInjTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.mechanismOfInjCode,a.mechanismOfInjDesc from MsMechanismOfInjTbl a where a.mechanismOfInjCode='"+code+"'";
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
