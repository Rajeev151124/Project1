package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterServiceMaterialTypeTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
@SuppressWarnings({"unchecked","rawtypes"})
public class MaterialTypeDAO {
	/**
     * @param Checking Duplication of values in the Group Table .
     * @return boolean.
     */
	org.apache.log4j.Logger log	=	Logger.getLogger(MaterialTypeDAO.class);
	public boolean checkMaterialTypeAvailability(MasterServiceMaterialTypeTbl bean) {
		List<MasterServiceMaterialTypeTbl> li = null;
		boolean flag			=	false;
		Session session = null;
		try {
				session = HibernateUtil.getSessionFactory().openSession();		
				session.beginTransaction();
				String description				= 	bean.getServiceMaterialTypeDesc().toUpperCase();												
				Query query 				    = 	session.createQuery("from MasterServiceMaterialTypeTbl where serviceMaterialTypeCode='"+bean.getServiceMaterialTypeCode()+"' or (UPPER(serviceMaterialTypeDesc)='"+description+"')");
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
	
	public Object[] getMasterSerMTypeTblDetailsAudit(String code) {
		ArrayList<MasterServiceMaterialTypeTbl> li  = null;
		Object[] bean = null;
		Session session 					    	= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String qry       					= 	"select a.serviceMaterialTypeCode,a.serviceMaterialTypeDesc from MasterServiceMaterialTypeTbl a where a.serviceMaterialTypeCode='"+code+"'";
			Query query                     	=   session.createQuery(qry); 
			li 							   	 	= 	(ArrayList)query.list();
			Iterator it 						= 	li.iterator();			 
			if(it.hasNext()) {
				 bean 							=	(Object[])it.next();	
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
	
	public MasterServiceMaterialTypeTbl getMTDetails(MasterServiceMaterialTypeTbl bean,String code) {
		ArrayList list = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list										=	(ArrayList)session.createQuery(" from MasterServiceMaterialTypeTbl where serviceMaterialTypeId='"+code+"'").list();
			Iterator it									=	list.iterator();
			while(it.hasNext()) {
				bean									=	(MasterServiceMaterialTypeTbl)it.next();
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
		
		List<MasterServiceMaterialTypeTbl> screeningList = 	null;
		List<MasterServiceMaterialTypeTbl> screeningListSize = 	null;
		Session session = null;
		try{
			boolean firstClause 		= 	true;
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterServiceMaterialTypeTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.serviceMaterialTypeCode) like '%"+searchString+"%') or (UPPER(e.serviceMaterialTypeDesc) like '%"+searchString+"%')");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.serviceMaterialTypeCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.serviceMaterialTypeDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterServiceMaterialTypeTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
}