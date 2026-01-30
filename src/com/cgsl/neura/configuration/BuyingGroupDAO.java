/*
 * Created on Oct 18, 2008
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterBuyingGroupTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

/**
 * @author Jayasree.Y
 *
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class BuyingGroupDAO {
	/**
     * @param Checking Duplication of values in the Group Table .
     * @return boolean.
     */
	org.apache.log4j.Logger log	=	Logger.getLogger(BuyingGroupDAO.class);
	public ArrayList<MasterBuyingGroupTbl> checkGroupAvailability(MasterBuyingGroupTbl bean) {
		ArrayList<MasterBuyingGroupTbl> li 	= 	new ArrayList<MasterBuyingGroupTbl>();
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String buyingDesc 				= 	bean.getBuyingGroupDesc().toUpperCase();
			String qry    					=	"";
			if(bean.getBuyingGroupId() != null && bean.getBuyingGroupId() != 0) {
				qry							=	"from MasterBuyingGroupTbl where (UPPER(buyingGroupDesc)='"+buyingDesc+"') and buyingGroupId !="+bean.getBuyingGroupId()+"";
			} else {
				qry       					= 	"from MasterBuyingGroupTbl where buyingGroupCode='"+bean.getBuyingGroupCode()+"' or (UPPER(buyingGroupDesc)='"+buyingDesc+"')";
			}
			Query query                     =  	session.createQuery(qry); 
			query.uniqueResult();
			 li 							= 	(ArrayList<MasterBuyingGroupTbl>) query.list();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return li;
	}
	/**
     * @param Checking Duplication of values in the Group Table .
     * @return boolean.
     */
	public boolean checkGroupAvailabilityForUpdate(MasterBuyingGroupTbl bean) {
		List<MasterBuyingGroupTbl> li = null;
		boolean flag =	false;
		Session session = null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String buyingDesc 				= 	bean.getBuyingGroupDesc().toUpperCase();												
			String qry       				= 	"from MasterBuyingGroupTbl where (UPPER(buyingGroupDesc)='"+buyingDesc+"')";
			Query query                     =  	session.createQuery(qry); 			
			li = query.list();
			if(li.size()>0) {
		  	 	flag					=	true;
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
		return flag;
	}
	/**
     * @param Search values in the Group Table .
     * @return ArrayList.
     */
	public ArrayList<MasterBuyingGroupTbl> search(MasterBuyingGroupTbl bean) {
		ArrayList<MasterBuyingGroupTbl> li 		= 	new ArrayList<MasterBuyingGroupTbl>();
		Session session = 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"from MasterBuyingGroupTbl";
			Query query                     =  session.createQuery(qry); 			
			li = (ArrayList<MasterBuyingGroupTbl>)query.list();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return li;
	}
	/**
     * @param Search values in the Group Table .
     * @return MasterBuyingGroupTbl.
     */
	public MasterBuyingGroupTbl getBuyingDetails(String id) {
		ArrayList<MasterBuyingGroupTbl> li = null;
		MasterBuyingGroupTbl bean = null;
		Session session = null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"from MasterBuyingGroupTbl where buyingGroupId='"+id+"'";
			Query query                     =  session.createQuery(qry); 
			query.uniqueResult();
			 li = (ArrayList)query.list();
			 Iterator it = li.iterator();			 
			 if(it.hasNext()) {
				 bean =(MasterBuyingGroupTbl)it.next();	
		  	 }
			 session.getTransaction().commit();
		}catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;
	}
	
	/**
	 * To get Buying Group details from Audit using Buying Group code
	 * @param buyingGroupCode
	 * @return
	 */
	public Object[] getBuyingGroupDetailsAudit(String buyingGroupCode) {
		ArrayList<MasterBuyingGroupTbl> list 	= null;
		Object[] bean 			= 	null;
		Session session = null;
		try {
			session  	=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       	= 	"select b.buyingGroupCode,b.buyingGroupDesc,b.telephoneNo,b.extension,b.faxNo,b.emailId from MasterBuyingGroupTbl b where b.buyingGroupCode='"+buyingGroupCode+"'";
			Query objqry        = 	session.createQuery(qry);
			objqry.uniqueResult();
			list 				= 	(ArrayList) objqry.list();
			Iterator it 		= 	list.iterator();			 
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
	
	public EntityWithPageCount searchBG(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterBuyingGroupTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterBuyingGroupTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.buyingGroupCode) like '%"+searchString+"%') or (UPPER(e.buyingGroupDesc) like '%"+searchString+"%') or  (UPPER(to_char(e.telephoneNo)) like '%"+searchString+"%') or (UPPER(to_char(e.extension)) like '%"+searchString+"%') or (UPPER(to_char(e.faxNo)) like '%"+searchString+"%') or (UPPER(e.emailId) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.buyingGroupCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.buyingGroupDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.telephoneNo "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.extension "+sortDirection+"");
					break;	
				case 5:
					queryBuf.append(" order by e.faxNo "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.emailId "+sortDirection+"");
					break;	
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.buyingGroupId) from MasterBuyingGroupTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.buyingGroupCode) like '%"+searchString+"%') or (UPPER(e.buyingGroupDesc) like '%"+searchString+"%') or  (UPPER(to_char(e.telephoneNo)) like '%"+searchString+"%') or (UPPER(to_char(e.extension)) like '%"+searchString+"%') or (UPPER(to_char(e.faxNo)) like '%"+searchString+"%') or (UPPER(e.emailId) like '%"+searchString+"%')");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterBuyingGroupTbl>) qry.list();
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