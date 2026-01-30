package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterAccountAssignmentTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes"})

public class AccountAssignmentDAO {
	org.apache.log4j.Logger log	= Logger.getLogger(AccountAssignmentDAO.class);
	
	public boolean checkAACodeAvailability(MasterAccountAssignmentTbl bean){
  		
  		
  		ArrayList list 	= 	new ArrayList();
		boolean flag    =   false;
		Utility	util							=	Utility.getInstance();
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String code 	 = 	bean.getAccountAssignmentCode().toUpperCase();
			String description =  bean.getAccountAssignmentDesc().toUpperCase();
			StringBuffer  qry	=	new StringBuffer();
			if(bean.getAccountAssignmentId()!=null){
				
				qry.append("select accountAssignmentId from MasterAccountAssignmentTbl e where ((UPPER(e.accountAssignmentCode)='"+ code+"') or (UPPER(e.accountAssignmentDesc)='"+description+"')) and e.accountAssignmentId !="+bean.getAccountAssignmentId()+" ");
			}else{
				qry.append("select accountAssignmentId from MasterAccountAssignmentTbl e where (UPPER(e.accountAssignmentCode)='"+ code+"') or (UPPER(e.accountAssignmentDesc)='"+description+"') ");
			}
			Query objqry 		= 	session.createQuery(qry.toString());
			list 				=	(ArrayList) objqry.list();
			
			if(list!=null && list.size()>0){
				flag   	= 	false; 
			}else{
				flag	=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			flag   	= 	false; 
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return flag;	
	}
	
	public boolean save(MasterAccountAssignmentTbl bean){
		boolean flag        	= 	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			session.save(bean);				
			session.getTransaction().commit();
			flag            	= 	true;
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
		
	public boolean update(MasterAccountAssignmentTbl bean) {
		boolean flag        	= 	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			session.update(bean);
			session.getTransaction().commit();
			flag            	= 	true;
		}catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	public Object[] getMasterAATblDetailsAudit(String code) {
		ArrayList<MasterAccountAssignmentTbl> li = null;
		Object[] bean = null;
		Session session  =	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry       				= 	"select a.accountAssignmentCode,a.accountAssignmentDesc from MasterAccountAssignmentTbl a where a.accountAssignmentCode='"+code+"'";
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
		
		List<MasterAccountAssignmentTbl> screeningList 		= 	null;
		List<MasterAccountAssignmentTbl> screeningListSize 	= 	null;
		Utility	util							=	Utility.getInstance();
		Session session  						=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterAccountAssignmentTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.accountAssignmentDesc) like '%"+searchString+"%') or (UPPER(e.accountAssignmentCode) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.updatedBy) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.accountAssignmentCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.accountAssignmentDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.updatedBy "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.updatedDateTime "+sortDirection+"");
				
					break;
						}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterAccountAssignmentTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
}