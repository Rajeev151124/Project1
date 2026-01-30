package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterControlAreaTbl;
import com.cgsl.neura.bean.MasterControlAssgnmtTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked","rawtypes"})
public class ControllingAreaDAO {
	
	org.apache.log4j.Logger log	=	Logger.getLogger(ControllingAreaDAO.class);
	public boolean checkAACodeAvailability(MasterControlAreaTbl bean){
  		boolean flag        	= 	false;
  		Session session = null;
  		try {
  			session     	= 	HibernateUtil.getSessionFactory().openSession();
  	  		session.beginTransaction();
  	  		String qry          	= 	"from MasterControlAreaTbl a where a.controlAreaCode='"+bean.getControlAreaCode()+"'";
  	  	  	Query objquery   		= 	session.createQuery(qry);
  	  	  	if(objquery.list().size()>0) {
  	  			flag            	= 	true;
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
  	  	return flag;
	}
	public boolean save(MasterControlAreaTbl bean){
		boolean flag        	= 	false;
		Session session = null;
		try {
			session 	= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.save(bean);				
			session.getTransaction().commit();
			flag = 	true;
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
	public ArrayList<MasterControlAreaTbl> checkAvailableControlArea(MasterControlAreaTbl bean) {
		ArrayList<MasterControlAreaTbl> list 	= 	new ArrayList<MasterControlAreaTbl>();
		Session session = null;
		try {
			session		=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String controlAreaDesc 		= 	bean. getControlAreaDesc();
			String qry			=	"";
			if(bean.getControlAreaId() != null && bean.getControlAreaId() != 0) {
				qry				=	"from MasterControlAreaTbl where controlAreaDesc='"+controlAreaDesc+"' and controlAreaId != "+bean.getControlAreaId()+"";
			} else {
				qry				=	"from MasterControlAreaTbl where controlAreaCode='"+bean.getControlAreaCode()+"' or controlAreaDesc='"+controlAreaDesc+"'";
			}
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterControlAreaTbl>) objqry.list();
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

	public boolean update(MasterControlAreaTbl bean) {
		boolean flag        	= 	false;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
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
	//Assignment dao:
	public boolean checkRecordAvailability(Integer controlAreaId) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list						=	(ArrayList)session.createQuery(" from MasterControlAssgnmtTbl m where m.masterControlAreaTbl.controlAreaId='"+controlAreaId+"'").list(); 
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
			session = HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from MasterControlAssgnmtTbl m where m.masterServiceEntityTbl.serviceEntityId='"+ser_id+"'").list(); 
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
	public String search(MasterControlAssgnmtTbl gl) {
		ArrayList list 					  = 	new ArrayList();
		Session session = null;
		String listOfParams 		      = 	"";
		try {
			session = HibernateUtil.getSessionFactory().openSession();
				 session.beginTransaction();
				list				      =	(ArrayList<Object>)session.createQuery("select l.masterServiceEntityTbl.serviceEntityId from MasterControlAssgnmtTbl l where l.masterControlAreaTbl.controlAreaId="+gl.getMasterControlAreaTbl().getControlAreaId()+"").list();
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
	public boolean checkRecordAvailabilityForSerEntUpdate(Integer ser_id , Integer controlAreaId) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from MasterControlAssgnmtTbl m where m.masterControlAreaTbl.controlAreaId != '"+controlAreaId+"'and m.masterServiceEntityTbl.serviceEntityId='"+ser_id+"'").list(); 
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
	public void deleteMastrToSeAssign(MasterControlAssgnmtTbl seavo) {
		Session session 		       = 	null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry			=	session.createQuery("delete from MasterControlAssgnmtTbl l where l.masterControlAreaTbl.controlAreaId="+seavo.getMasterControlAreaTbl().getControlAreaId()+" ");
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
	public Object[] getMasterContAreaTblDetailsAudit(String code) {
		ArrayList<MasterControlAreaTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"select a.chartOfAccountsTbl.chartOfAccountsId,a.masterCurrencyTbl.currencyId,a.masterServiceEntityTbl.serviceEntityId,a.masterCostCenterHierarchyTbl.costCenterHierarchyId,a.masterFyVariantTbl.fyVariantId,a.controlAreaCode,a.controlAreaDesc from MasterControlAreaTbl a where a.controlAreaCode='"+code+"'";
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
	public EntityWithPageCount searchCA(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterControlAreaTbl> screeningList = 	null;
		Session session = null;
		int size = 0;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterControlAreaTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.controlAreaCode) like '%"+searchString+"%') or (UPPER(e.controlAreaDesc) like '%"+searchString+"%') or (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.controlAreaCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.controlAreaDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityDesc "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			StringBuffer queryBuf1  = 	new StringBuffer("select count(e.controlAreaId) from MasterControlAreaTbl e ");
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterControlAreaTbl>) qry.list();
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