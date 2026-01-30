package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.classic.Session;

import com.cgsl.neura.bean.MasterPostingPeriodVariantTbl;
import com.cgsl.neura.bean.ServiceEntityFiscalPostingVariantTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({"unchecked","rawtypes"})
public class PostingPeriodVariantDAO {	
	/**
     * To Check master PostingPeriodVariant Available with code and description
     * @param loc MasterPostingPeriodVariantTbl
     * @return ArrayList.
     */
	org.apache.log4j.Logger log	=	Logger.getLogger(PostingPeriodVariantDAO.class);
	public ArrayList checkCodeAvailability(MasterPostingPeriodVariantTbl bean) {
		
		ArrayList list 							=	null;
		Session session 						= 	null;
		try {
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String desc           			=   bean.getPostingPeriodVariantCodeDesc().toUpperCase();
				String qry       				= 	" from MasterPostingPeriodVariantTbl where postingPeriodVariantCode='"+bean.getPostingPeriodVariantCode() +"' or (UPPER(postingPeriodVariantCodeDesc) = '"+desc+ "')" ;
				Query queryobj 					= 	session.createQuery(qry);			
				list           					= 	(ArrayList) queryobj.list();
				
				session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
	    }
		return list;
	}	
	/**
     * get the account Details from Code
     * @param loc MasterPostingPeriodVariantTbl
     * @return ArrayList.
     */
	public MasterPostingPeriodVariantTbl getPostingPeriodVariantDetails(MasterPostingPeriodVariantTbl code) {
		ArrayList<MasterPostingPeriodVariantTbl> li = null;
		MasterPostingPeriodVariantTbl bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       				= 	"from MasterPostingPeriodVariantTbl where postingPeriodVariantId='"+code.getPostingPeriodVariantId()+"'";
			li                  			=  (ArrayList) session.createQuery(qry).list(); 
			 Iterator it = li.iterator();			 
			 if(it.hasNext()) {
				 bean =(MasterPostingPeriodVariantTbl)it.next();	
		  	 }
			 session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
		}
		return bean;
	}	
	/**
	 * To get Account Key details from Audit using Account key code
     * @param code String .
     * @return Object.
     */
	public Object[] getPostingPeriodVariantDetailsAudit(String code) {
		ArrayList<MasterPostingPeriodVariantTbl> li = null;
		Object[] bean = null;
		Session session 					= 	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry                      =	"select a.postingPeriodVariantCode,a.postingPeriodVariantCodeDesc from MasterPostingPeriodVariantTbl a where a.postingPeriodVariantCode='"+code+"'";
			Query query                     =  session.createQuery(qry); 
			query.uniqueResult();
			 li 							= 	(ArrayList)query.list();
			 Iterator it 					= 	li.iterator();			 
			 if(it.hasNext()) {
				 bean 						=	(Object[])it.next();	
		  	 }
			 session.getTransaction().commit();
		}catch (Exception e) {	
			e.printStackTrace();
		}
		return bean;
	}
	/**
	 * Checking availability of assignment in previous values with code
	 * @param paramVO
	 * returns boolean
	 */
	public boolean checkRecordAvailability(ServiceEntityFiscalPostingVariantTbl bean ) {
		ArrayList list			= 	null;
		Session session 		= 	null;
		boolean isexist			=	false;
		try {
			 session 			= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list				=	(ArrayList)session.createQuery(" from  ServiceEntityFiscalPostingVariantTbl m where m.masterServiceEntityTbl.serviceEntityId="+bean.getMasterServiceEntityTbl().getServiceEntityId()+" and m.masterLocationTbl.locationId="+bean.getMasterLocationTbl().getLocationId()+" and m.masterFyVariantTbl.fyVariantId="+bean.getMasterFyVariantTbl().getFyVariantId()+"").list();
			 
			 if(list.size()>0){
				 isexist		=	true;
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
	/**
	 * Serching of service entity and Fiscal variant asignments
	 * @param paramVO
	 * @return String
	 */
	public ServiceEntityFiscalPostingVariantTbl searchAssign(ServiceEntityFiscalPostingVariantTbl bean) {
		ServiceEntityFiscalPostingVariantTbl ser=new ServiceEntityFiscalPostingVariantTbl();
		Session session			=	null;
		try{
			session 			= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			ser=(ServiceEntityFiscalPostingVariantTbl)session.createQuery("from ServiceEntityFiscalPostingVariantTbl m where m.masterServiceEntityTbl.serviceEntityId="+bean.getMasterServiceEntityTbl().getServiceEntityId()+"  and m.masterLocationTbl.locationId="+bean.getMasterLocationTbl().getLocationId()+" and m.masterFyVariantTbl.fyVariantId="+bean.getMasterFyVariantTbl().getFyVariantId()+"").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
	    }finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return ser;
	}
	/**
	 * delete assignments of service entity and fiscal varients
	 * @param paramVO
	 */
	public void delete(ServiceEntityFiscalPostingVariantTbl bean) {
		Session session 		= 	null;
		 try{
			session 			= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			Query qry 			=	session.createQuery("delete  from ServiceEntityFiscalPostingVariantTbl f where f.masterServiceEntityTbl.serviceEntityId='"+bean.getMasterServiceEntityTbl().getServiceEntityId()+"'");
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
	/**
	 * To get dept id from DepartmentDivisionAssignmentTbl details with serviceEntity   
     * @param code object .
     * @return list.
     */
	public ArrayList getSeToFyDetailsAudit(ServiceEntityFiscalPostingVariantTbl vo) {
		ArrayList li 			=	null;			
		Session session 		= 	null;
		try {
			session  			=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       	= 	"select m.masterPostingPeriodVariantTbl.postingPeriodVariantId from ServiceEntityFiscalPostingVariantTbl m where m.masterServiceEntityTbl.serviceEntityId ='"+vo.getMasterServiceEntityTbl().getServiceEntityId()+"' and m.masterLocationTbl.locationId="+vo.getMasterLocationTbl().getLocationId()+" and m.masterFyVariantTbl.fyVariantId="+vo.getMasterFyVariantTbl().getFyVariantId()+"";
			Query query         = 	session.createQuery(qry); 				
			 li 				= 	(ArrayList)query.list();
			session.getTransaction().commit();
		}catch(Exception e){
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
	 * Checking availability of assignment in previous values with code
	 * @param paramVO
	 * returns boolean
	 */
	public boolean checkPostingPeriodAvailabilityforUpdate(ServiceEntityFiscalPostingVariantTbl bean ) {
		ArrayList list			= 	null;
		Session session 		= 	null;
		boolean isexist			=	false;
		try {
			 session 			= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list				=	(ArrayList)session.createQuery(" from  ServiceEntityFiscalPostingVariantTbl m where m.masterPostingPeriodVariantTbl.postingPeriodVariantId="+bean.getMasterPostingPeriodVariantTbl().getPostingPeriodVariantId()+" and m.serviceEntityFiscalPostingVariantId!="+bean.getServiceEntityFiscalPostingVariantId()+"").list();
			 
			 if(list.size()>0){
				 isexist		=	true;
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
	
	public EntityWithPageCount search(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<MasterPostingPeriodVariantTbl> screeningList 	= 	null;
		int size											=	0;
		Session session  									=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			boolean firstClause1 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MasterPostingPeriodVariantTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.postingPeriodVariantCode) like '%"+searchString+"%') or (UPPER(e.postingPeriodVariantCodeDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
				case 1:
					queryBuf.append(" order by e.postingPeriodVariantCode "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.postingPeriodVariantCodeDesc "+sortDirection+"");
					break;
			}
			StringBuffer queryBuf1  		= 	new StringBuffer(" select count(e.postingPeriodVariantId) from MasterPostingPeriodVariantTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" (UPPER(e.postingPeriodVariantCode) like '%"+searchString+"%') or (UPPER(e.postingPeriodVariantCodeDesc) like '%"+searchString+"%') ");
				firstClause1 		= 	false;
			}
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			String query	=	queryBuf.toString();
			Query qry		=	session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList 	= 	(List<MasterPostingPeriodVariantTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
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