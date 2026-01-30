package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.ChartOfAccountsTbl;
import com.cgsl.neura.bean.MasterCoaSeAssignmentTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked","rawtypes"})
public class ChartOfAccountDAO {
	
	org.apache.log4j.Logger log	=	Logger.getLogger(ChartOfAccountDAO.class);
	public boolean checkGLCodeAvailability(ChartOfAccountsTbl bean) {
  		boolean flag        	= 	false;
  		List list=null;
  		Session session = null;
  		try{  		
	  		session     	    = 	HibernateUtil.getSessionFactory().openSession();
	  		session.beginTransaction();
	  		String chartOfAccDesc 		= 	bean.getChartOfAccountsDesc().toUpperCase();
			String qry			=	"";
			if(bean.getChartOfAccountsId() != null && bean.getChartOfAccountsId() != 0) {
				qry				=	"from ChartOfAccountsTbl where (UPPER(chartOfAccountsDesc)='"+chartOfAccDesc+"') and chartOfAccountsId != "+bean.getChartOfAccountsId()+"";
			 } else {
				qry				=	 "from ChartOfAccountsTbl where chartOfAccountsCode='"+bean.getChartOfAccountsCode()+"' or (UPPER(chartOfAccountsDesc)='"+chartOfAccDesc+"')";
			   }
	  	    list  		        = 	session.createQuery(qry).list();
	  		if(list.size()>0) {
	  			flag            	= 	true;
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
  		return flag;
	}
	public Object[] getMasterGLTblDetailsAudit(String code) {
		ArrayList<ChartOfAccountsTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.masterLanguageTbl.languageId,a.chartOfAccountsCode,a.chartOfAccountsDesc,a.lengthOfGlAccount,a.controllingIntegration,a.chartOfAccountsBlocked from ChartOfAccountsTbl a where a.chartOfAccountsCode='"+code+"'";
			Query query                     =  session.createQuery(qry); 
			query.uniqueResult();
			 li 							= 	(ArrayList)query.list();
			 Iterator it 					= 	li.iterator();			 
			 if(it.hasNext()) {
				 bean 						=	(Object[])it.next();	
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
	//Assignment dao:
	public boolean checkRecordAvailability(Integer chartOfAccountsId) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from MasterCoaSeAssignmentTbl m where m.chartOfAccountsTbl.chartOfAccountsId='"+chartOfAccountsId+"'").list(); 
			 if(list.size()>0){
				 isexist				=	true;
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
		 return isexist;
	}
	public boolean checkRecordAvailabilityForSerEnt(Integer ser_id) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from MasterCoaSeAssignmentTbl m where m.masterServiceEntityTbl.serviceEntityId='"+ser_id+"'").list(); 
			 if(list.size()>0){
				 isexist				=	true;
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
		 return isexist;
	}
	public String search(MasterCoaSeAssignmentTbl gl) {
		ArrayList list 					= 	new ArrayList();
		String listOfParams 		= 	"";
		 Session session = null;
		try {
				 session 			= 	HibernateUtil.getSessionFactory().openSession();
				 session.beginTransaction();
				list				=	(ArrayList<Object>)session.createQuery("select l.masterServiceEntityTbl.serviceEntityId from MasterCoaSeAssignmentTbl l where l.chartOfAccountsTbl.chartOfAccountsId="+gl.getChartOfAccountsTbl().getChartOfAccountsId()+"").list();
				if(list.size()>0) {
					for(int i=0;i<list.size();i++) {
						if(i==0) {
							listOfParams	= 	list.get(i).toString();
						}else {
							listOfParams	= 	listOfParams+","+list.get(i).toString();  
						}
					}
				}
				session.getTransaction().commit();
		 }catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		 }finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return listOfParams;
	}
	public boolean checkRecordAvailabilityForSerEntUpdate(Integer ser_id , Integer chartOfAccountsId) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from MasterCoaSeAssignmentTbl m where m.chartOfAccountsTbl.chartOfAccountsId != '"+chartOfAccountsId+"'and m.masterServiceEntityTbl.serviceEntityId='"+ser_id+"'").list(); 
			 if(list.size()>0){
				 isexist				=	true;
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
		 return isexist;
	}
	public void deleteMastrToSeAssign(MasterCoaSeAssignmentTbl seavo) {
		Session session 		= 	null;
		try{
			session 			= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry			=	session.createQuery("delete from MasterCoaSeAssignmentTbl l where l.chartOfAccountsTbl.chartOfAccountsId="+seavo.getChartOfAccountsTbl().getChartOfAccountsId()+" ");
			qry.executeUpdate();
			session.getTransaction().commit();		
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}	
	}
	public EntityWithPageCount searchCOA(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<ChartOfAccountsTbl> screeningList = 	null;
		int size	=	0;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from ChartOfAccountsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.chartOfAccountsCode) like '%"+searchString+"%') or (UPPER(e.chartOfAccountsDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.chartOfAccountsCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.chartOfAccountsDesc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.chartOfAccountsId) from ChartOfAccountsTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.chartOfAccountsCode) like '%"+searchString+"%') or (UPPER(e.chartOfAccountsDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<ChartOfAccountsTbl>) qry.list();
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
	public String searchId(MasterCoaSeAssignmentTbl gl) {
		ArrayList list 					= 	new ArrayList();
		String listOfParams 		= 	"";
		 Session session = null;
		try {
				 session 			= 	HibernateUtil.getSessionFactory().openSession();
				 session.beginTransaction();
				list				=	(ArrayList<Object>)session.createQuery("select l.coaSeAssignmentId from MasterCoaSeAssignmentTbl l where l.chartOfAccountsTbl.chartOfAccountsId="+gl.getChartOfAccountsTbl().getChartOfAccountsId()+"").list();
				if(list.size()>0) {
					for(int i=0;i<list.size();i++) {
						if(i==0) {
							listOfParams	= 	list.get(i).toString();
						}else {
							listOfParams	= 	listOfParams+","+list.get(i).toString();  
						}
					}
				}
				session.getTransaction().commit();
		 }catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		 }finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return listOfParams;
	}
}