package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.SalesOrganizationTbl;
import com.cgsl.neura.bean.SalesorgDivAssgmntTbl;
import com.cgsl.neura.bean.SalesorgRefmediumAssgmntTbl;
import com.cgsl.neura.bean.SeSalesorgAssgmntTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class SalesOrganizationDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(LocationDAO.class);
	
	/**
     * To Check Location Available with code and description
     * @param bean SalesOrganizationTbl
     * @return ArrayList.
     */
	public boolean checkAvailability(SalesOrganizationTbl bean) {
		
		Utility util 							= 	Utility.getInstance();
		ArrayList list 	 = 	new ArrayList();
		boolean flag     =   false;
		Session session  =   null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String desc		= 	bean.getSalesOrganizationDesc().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getSalesOrganizationId()!= null){
                 qry.append("from SalesOrganizationTbl where (UPPER(salesOrganizationDesc)='"+desc+"') and salesOrganizationId != "+bean.getSalesOrganizationId()+"");		
			}else{
			     qry.append("from SalesOrganizationTbl where salesOrganizationCode='"+bean.getSalesOrganizationCode()+"' or (UPPER(salesOrganizationDesc)='"+desc+"')");
			}
			Query objqry 		    = 	session.createQuery(qry.toString());
			list 				    =	(ArrayList) objqry.list();
			if(list!=null && list.size()>0){
				flag   	=  false; 
			}else{
				flag	=  true; 
			}
			session.getTransaction().commit();
		}catch(Exception e){
			    flag   	= 	false; 
			    util.printStackTraceMessage(e);
			    log.error(e);
				session.getTransaction().rollback();
				session.getTransaction().commit();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}		
		return flag;
	}	
	/**
     * To Display Location based on locationId
     * @param locationId integer
     * @return ArrayList.
     */
	public ArrayList<SalesOrganizationTbl> displaySaleOrg(int salesId)	{
		
		ArrayList<SalesOrganizationTbl> list 	= 	new ArrayList<SalesOrganizationTbl>();
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			= 	"from SalesOrganizationTbl where salesOrganizationId='"+salesId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<SalesOrganizationTbl>) objqry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;	
	}	
	
	public Object[] getSalesDetailsAudit(String code) {
		
		ArrayList<SalesOrganizationTbl> list 	= 	new ArrayList<SalesOrganizationTbl>();
		Object[] bean 			= 	null;
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry       	= 	"select l.masterCurrencyTbl.currencyId,l.salesOrganizationCode,l.salesOrganizationDesc,l.address from SalesOrganizationTbl l where l.salesOrganizationCode='"+code+"'";
			Query objqry        = 	session.createQuery(qry);
			objqry.uniqueResult();
			list 				= 	(ArrayList)objqry.list();
			Iterator it 		= 	list.iterator();			 
			if(it.hasNext()) {
				 bean 			=	(Object[])it.next();	
		  	}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return bean;
	}	
	/**
	 * To check whether the Location is assigned to Service Entity or not
     * @param assignBean LocationSeAssignmentTbl .
     * @return boolean.
     */
	public boolean isSalesAssignedToSe(SeSalesorgAssgmntTbl assignBean) {
		
		boolean isAssign		=	false;
		ArrayList<SeSalesorgAssgmntTbl> list = 	new ArrayList<SeSalesorgAssgmntTbl>();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String qry 			="";
			if(assignBean.getSeSalesorgAssgmntId()!=null){
				qry 			= 	"from SeSalesorgAssgmntTbl l where l.masterServiceEntityTbl.serviceEntityId="+assignBean.getMasterServiceEntityTbl().getServiceEntityId()+" and l.masterLocationTbl.locationId="+assignBean.getMasterLocationTbl().getLocationId()+" and l.seSalesorgAssgmntId!="+assignBean.getSeSalesorgAssgmntId()+"";
			}else{
				qry 			= 	"from SeSalesorgAssgmntTbl l where l.masterServiceEntityTbl.serviceEntityId="+assignBean.getMasterServiceEntityTbl().getServiceEntityId()+" and l.masterLocationTbl.locationId="+assignBean.getMasterLocationTbl().getLocationId()+"";
			}
			
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<SeSalesorgAssgmntTbl>) objqry.list();
			if(list.size() > 0) {
				isAssign 		= 	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return isAssign;
	}	
	/**
	 * To Search Locations assigned for Service Entity
     * @param assignBean SeSalesorgAssgmntTbl .
     * @return String.
     */
	public SeSalesorgAssgmntTbl searchSalesToSeAssign(SeSalesorgAssgmntTbl assignBean) {	
		
		SeSalesorgAssgmntTbl bean=	new SeSalesorgAssgmntTbl();
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try{	
			session.beginTransaction();
			bean				=	(SeSalesorgAssgmntTbl)session.createQuery("from SeSalesorgAssgmntTbl l where l.masterServiceEntityTbl.serviceEntityId="+assignBean.getMasterServiceEntityTbl().getServiceEntityId()+" and l.masterLocationTbl.locationId="+assignBean.getMasterLocationTbl().getLocationId()+"").uniqueResult(); 
			session.getTransaction().commit(); 
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return bean;
	}	
	/**
	 * Govindaraju
	 * salesorg to division assignment methods
	 */
	public boolean checkRecordAvailability(Integer salesOrganizationId) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from SalesorgDivAssgmntTbl m where m.salesOrganizationTbl.salesOrganizationId='"+salesOrganizationId+"'").list(); 
			 if(list.size()>0){
				 isexist				=	true;
			 }
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		 return isexist;
	}
	public boolean checkRecordAvailabilityDivEnt(Integer divisionId) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from SalesorgDivAssgmntTbl m where m.masterDivisionTbl.divisionId='"+divisionId+"'").list(); 
			 if(list.size()>0){
				 isexist				=	true;
			 }
			 
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		 return isexist;
	}
	public String search(SalesorgDivAssgmntTbl gl) {
		ArrayList list 					= 	new ArrayList();
		String listOfParams 		= 	"";
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select l.masterDivisionTbl.divisionId from SalesorgDivAssgmntTbl l where l.salesOrganizationTbl.salesOrganizationId="+gl.getSalesOrganizationTbl().getSalesOrganizationId()+"").list();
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
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return listOfParams;
	}
	public boolean checkRecordAvailabilityForSalesEntUpdate(Integer divisionId , Integer salesOrganizationId) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from SalesorgDivAssgmntTbl m where m.salesOrganizationTbl.salesOrganizationId != '"+salesOrganizationId+"'and m.masterDivisionTbl.divisionId='"+divisionId+"'").list(); 
			 if(list.size()>0){
				 isexist				=	true;
			 }
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		 return isexist;
	}
	public void deleteMastrToSeAssign(SalesorgDivAssgmntTbl seavo) {
		
		Session session 		= 	null;
		try{
			session 			= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry			=	session.createQuery("delete from SalesorgDivAssgmntTbl l where l.salesOrganizationTbl.salesOrganizationId ="+seavo.getSalesOrganizationTbl().getSalesOrganizationId()+" ");
			qry.executeUpdate();
			session.getTransaction().commit();		
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
	}
/**
	 * Govindaraju
	 * salesorg to Reference medium assignment methods
	 */
	public boolean checkRecordAvailabilityRef(Integer salesOrganizationId) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from SalesorgRefmediumAssgmntTbl m where m.salesOrganizationTbl.salesOrganizationId='"+salesOrganizationId+"'").list(); 
			 if(list.size()>0){
				 isexist				=	true;
			 }
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		 return isexist;
	}
	public boolean checkRecordAvailabilityRefMed(Integer referenceId) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from SalesorgRefmediumAssgmntTbl m where m.masterReferenceMediumTbl.referenceId='"+referenceId+"'").list(); 
			 if(list.size()>0){
				 isexist				=	true;
			 }
			
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		 return isexist;
	}
	public String search1(SalesorgRefmediumAssgmntTbl gl) {
		ArrayList list 					= 	new ArrayList();
		String listOfParams 		= 	"";
		 Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select l.masterReferenceMediumTbl.referenceId from SalesorgRefmediumAssgmntTbl l where l.salesOrganizationTbl.salesOrganizationId="+gl.getSalesOrganizationTbl().getSalesOrganizationId()+"").list();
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
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return listOfParams;
	}
	public boolean checkRecordAvailabilityForSalesREfUpdate(Integer referenceId , Integer salesOrganizationId) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from SalesorgRefmediumAssgmntTbl m where m.salesOrganizationTbl.salesOrganizationId != '"+salesOrganizationId+"'and m.masterReferenceMediumTbl.referenceId='"+referenceId+"'").list(); 
			 if(list.size()>0){
				 isexist				=	true;
			 }
			session.getTransaction().commit();  
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		 return isexist;
	}
	public void deleteMastrToSeRefAssign(SalesorgRefmediumAssgmntTbl seavo) {
		
		Session session 		= 	null;
		try{
			session 			= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry			=	session.createQuery("delete from SalesorgRefmediumAssgmntTbl l where l.salesOrganizationTbl.salesOrganizationId ="+seavo.getSalesOrganizationTbl().getSalesOrganizationId()+" ");
			qry.executeUpdate();
			session.getTransaction().commit();		
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
	}
	
	public EntityWithPageCount searchSO(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<SalesOrganizationTbl> screeningList = 	null;
		int size = 0;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{
			boolean firstClause 		= 	true;
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from SalesOrganizationTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (UPPER(e.salesOrganizationDesc) like '%"+searchString+"%') ");
				firstClause 		= 	false;
			}
			
			switch(sortColumn) {
	     		case 1:
				      queryBuf.append(" order by e.salesOrganizationCode "+sortDirection+"");
				      break;	
			   case 2:
					  queryBuf.append(" order by e.salesOrganizationDesc "+sortDirection+"");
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
			StringBuffer queryBuf1  = 	new StringBuffer("select count(e.salesOrganizationId) from SalesOrganizationTbl e ");
			Long listSize	=	(Long)session.createQuery(queryBuf1.toString()).uniqueResult();
			if(listSize!=null){
				size	=	listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<SalesOrganizationTbl>) qry.list();
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return new EntityWithPageCount(screeningList,size);
	}
}