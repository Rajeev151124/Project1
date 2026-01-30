package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.classic.Session;

import com.cgsl.neura.bean.MasterAccountKeyTbl;
import com.cgsl.neura.bean.MasterGroupTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked","rawtypes"})

public class AccountKeyDAO {
	
	/**
     * To Check master AccountKey Available with code and description
     * @param loc MasterAccountKeyTbl
     * @return ArrayList.
     */
	org.apache.log4j.Logger log	=	Logger.getLogger(AccountKeyDAO.class);
	public ArrayList checkAKCodeAvailability(MasterAccountKeyTbl msq) {
		
		ArrayList list 							=	null;
		Session session 						= 	null;
		try {
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String accountKeyDesc           =   msq.getAccountKeyDesc().toUpperCase();
				String qry       				= 	" from MasterAccountKeyTbl where accountKeyCode='"+msq. getAccountKeyCode() +"' or   (UPPER(accountKeyDesc) = '"+accountKeyDesc+ "')" ;
				Query queryobj 					= 	session.createQuery(qry);			
				list           					= 	(ArrayList) queryobj.list();
				
				session.getTransaction().commit();
		}catch (Exception e) {	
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
     * get the account Details from Code
     * @param loc MasterAccountKeyTbl
     * @return ArrayList.
     */
	public MasterAccountKeyTbl getAccountKeyDetails(MasterAccountKeyTbl code) {
		ArrayList<MasterAccountKeyTbl> li = null;
		MasterAccountKeyTbl bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"from MasterAccountKeyTbl where accountKeyId='"+code.getAccountKeyId()+"'";
			li                  			=  (ArrayList) session.createQuery(qry).list(); 
			 Iterator it = li.iterator();			 
			 if(it.hasNext()) {
				 bean =(MasterAccountKeyTbl)it.next();	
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
	
	/**
	 * To get Account Key details from Audit using Account key code
     * @param code String .
     * @return Object.
     */
	public Object[] getAccountKeyDetailsAudit(String code) {
		ArrayList<MasterGroupTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry                      =	"select a.accountKeyCode,a.accountKeyDesc from MasterAccountKeyTbl a where a.accountKeyCode='"+code+"'";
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
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterAccountKeyTbl> screeningList = 	null;
		Session session  =	HibernateUtil.getSessionFactory().openSession();
		int size	=	0;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterAccountKeyTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("(UPPER(e.accountKeyCode) like '%"+searchString+"%') or (UPPER(e.accountKeyDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.accountKeyCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.accountKeyDesc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.accountKeyId) from MasterAccountKeyTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.accountKeyCode) like '%"+searchString+"%') or (UPPER(e.accountKeyDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterAccountKeyTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	
}