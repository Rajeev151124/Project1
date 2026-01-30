
package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DocumentTransactionTbl;
import com.cgsl.neura.bean.MasterTransactionTypesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
/**
 * @author Anil Kumar.T
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","rawtypes"})

public class TransactionTypeDAO {
	Utility util		 				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(TransactionTypeDAO.class);
	/**
	 * To check Transaction type details with Transaction type code and description  
     * @param code object .
     * @return boolean.
     */
	public Boolean checkTransactionAvailability(MasterTransactionTypesTbl bean) {
		ArrayList list					      =  new ArrayList();
		boolean flag		 			      =  false;
		Session session 			          =	 HibernateUtil.getSessionFactory().openSession();
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String code				= 	bean.getTransactionTypeCode().toUpperCase();
			String description		= 	bean.getTransactionTypeDesc().toUpperCase();	
			StringBuffer qry		= new StringBuffer();
			if(bean.getTransactionTypeId()!= null){
                 qry.append(" select transactionTypeId from MasterTransactionTypesTbl e where ((UPPER(e.transactionTypeCode)='"+ code+"') or (UPPER(e.transactionTypeDesc)='"+description+"')) and e.transactionTypeId !="+bean.getTransactionTypeId()+" ");		
			}else{
			     qry.append("select transactionTypeId from MasterTransactionTypesTbl e where (UPPER(e.transactionTypeCode)='"+ code+"') or (UPPER(e.transactionTypeDesc)='"+description+"') ");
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
	 * To get Transaction type details with Transaction type id  
     * @param code object .
     * @return MasterTransactionTypesTbl.
     */
	public MasterTransactionTypesTbl getTransactionDetails(MasterTransactionTypesTbl vo){
		Session session 				= 	null;
		try {
			 session 					=	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();	
			 vo							=	(MasterTransactionTypesTbl)session.createQuery("from MasterTransactionTypesTbl m where m.transactionTypeId='"+vo.getTransactionTypeId()+"'").uniqueResult();
			session.getTransaction().commit();
		}
		catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
		return vo;
	}
	
	/**
	 * To get TransactionType details from Audit using department code
     * @param code String .
     * @return Object.
     */
	public Object[] getTransactiontypeDetailsAudit(String code) {
		
		ArrayList<MasterTransactionTypesTbl> li 	= null;
		Object[] bean 					= 	null;
		Session session 				= 	null;
		try {	
			session  					=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       			= 	"select d.transactionTypeCode,d.transactionTypeDesc,d.description from MasterTransactionTypesTbl d where d.transactionTypeCode='"+code+"'";
			Query query         		= 	session.createQuery(qry);
			query.uniqueResult();
			 li 						= 	(ArrayList)query.list();
			 Iterator it 				= 	li.iterator();			 
			 if(it.hasNext()) {
				 bean 					=	(Object[])it.next();	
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
	/*Transaction type and document type assignment*/
	/**
	 * To check DocumentTransactionTbl details with document,serviceEntity,location  
     * @param code object .
     * @return boolean.
     */
	public boolean checkAssignRecordAvailability(DocumentTransactionTbl bean ) {
		ArrayList list					=	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			list						=	(ArrayList)session.createQuery("from  DocumentTransactionTbl d where d.masterDocumentTypeTbl.documentTypeId='"+bean.getMasterDocumentTypeTbl().getDocumentTypeId()+"'and d.masterServiceEntityTbl.serviceEntityId='"+bean.getMasterServiceEntityTbl().getServiceEntityId()+"' and d.masterLocationTbl.locationId='"+bean.getMasterLocationTbl().getLocationId()+"'").list();
			if(list.size()>0){
				isexist					=	true;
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
	 * To check DocumentTransactionTbl details with transaction id  
     * @param code object .
     * @return boolean.
     */
	// check weather this transaction types is assigned prevously to any Document types
	public boolean checkTransactionPreviousAssignment(DocumentTransactionTbl bean ) {
		ArrayList list					=	null;
		Session session 				=	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();	
			 list						=	(ArrayList)session.createQuery("from  DocumentTransactionTbl d where  d.masterTransactionTypesTbl.transactionTypeId='"+bean.getMasterTransactionTypesTbl().getTransactionTypeId()+"'").list();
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
	/**
	 * To search DocumentTransactionTbl details with document,serviceEntity,location   
     * @param code object .
     * @return String.
     */
	public String searchAssign(DocumentTransactionTbl bean) {
	     ArrayList list 				= 	new ArrayList();
	     Session session 				= 	null;
		 String listOfParameters 		= 	"";
		try{	
		// code is for getting list of Parameters by giving test Id
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list						=	(ArrayList)session.createQuery("select d.masterTransactionTypesTbl.transactionTypeId from  DocumentTransactionTbl d where d.masterDocumentTypeTbl.documentTypeId='"+bean.getMasterDocumentTypeTbl().getDocumentTypeId()+"'and d.masterServiceEntityTbl.serviceEntityId='"+bean.getMasterServiceEntityTbl().getServiceEntityId()+"' and d.masterLocationTbl.locationId='"+bean.getMasterLocationTbl().getLocationId()+"'").list();
			if(list.size()>0){
			   for(int i=0;i<list.size();i++){
				   if(i==0)
				       listOfParameters = 	list.get(i).toString();
					else
				        listOfParameters= 	listOfParameters+","+list.get(i).toString();  
				   }
			   session.getTransaction().commit();  
			}	
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
	    	 if(session.isOpen()){
	    		 session.close();
	    	 }
	     }
			return listOfParameters;
	}
	/**
	 * To delete DocumentTransactionTbl details with document,serviceEntity,location   
     * @param code object .
     * @return String.
     */
	public void deleteAssignment(DocumentTransactionTbl bean){
		Session session 				= 	null;
		try{
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry					=	session.createQuery("delete from  DocumentTransactionTbl d where d.masterDocumentTypeTbl.documentTypeId='"+bean.getMasterDocumentTypeTbl().getDocumentTypeId()+"'and d.masterServiceEntityTbl.serviceEntityId='"+bean.getMasterServiceEntityTbl().getServiceEntityId()+"' and d.masterLocationTbl.locationId='"+bean.getMasterLocationTbl().getLocationId()+"'");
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
	 * To get transactiontype id from DocumentTransactionTbl details with document,serviceEntity,location   
     * @param code object .
     * @return list.
     */
	public ArrayList getDocTypetoTransTypeDetailsAudit(DocumentTransactionTbl vo) {
		ArrayList li = null;			
		Session session 				= 	null;
		try {
			session  					=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String qry       			= 	"select a.masterTransactionTypesTbl.transactionTypeId from DocumentTransactionTbl a where a.masterDocumentTypeTbl.documentTypeId ='"+vo.getMasterDocumentTypeTbl().getDocumentTypeId()+"' and a.masterServiceEntityTbl.serviceEntityId='"+vo.getMasterServiceEntityTbl().getServiceEntityId()+"' and a.masterLocationTbl.locationId='"+vo.getMasterLocationTbl().getLocationId()+"'";
			Query query                 =  session.createQuery(qry); 				
			 li 						= 	(ArrayList)query.list();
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
	
	public EntityWithPageCount search(Long pageNo, int pageSize, String searchString, int sortColumn, String sortDirection, String count) {

	    List<MasterTransactionTypesTbl> screeningList = null;
	    int size = 0;
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    try {
	        boolean firstClause = true;
	        boolean firstClause1 = true;
	        session.beginTransaction();
	        StringBuffer queryBuf = new StringBuffer("from MasterTransactionTypesTbl e ");
	        
	        queryBuf.append(" where e.generatedBy is not null ")
	                .append("and e.generatedTime is not null ")
	                .append("and e.generatedBy != 'NULL' "); 
	        
	        if (searchString != null && !searchString.equals("")) {
	            queryBuf.append(firstClause ? " and " : " or ");
	            queryBuf.append(" (UPPER(e.transactionTypeDesc) like '%" + searchString + "%') or (UPPER(e.transactionTypeCode) like '%" + searchString + "%')");
	            firstClause = false;
	        }
	        
	        switch (sortColumn) {
	            case 1:
	                queryBuf.append(" order by e.transactionTypeCode " + sortDirection);
	                break;
	            case 2:
	                queryBuf.append(" order by e.transactionTypeDesc " + sortDirection);
	                break;
	        }
	        
	        StringBuffer queryBuf1 = new StringBuffer("select count(e.transactionTypeId) from MasterTransactionTypesTbl e ");
	        queryBuf1.append(" where e.generatedBy is not null ")
	                 .append("and e.generatedTime is not null ")
	                 .append("and e.generatedBy != 'NULL' "); 

	        if (searchString != null && !searchString.equals("")) {
	            queryBuf1.append(firstClause1 ? " and " : " or ");
	            queryBuf1.append(" (UPPER(e.transactionTypeDesc) like '%" + searchString + "%') or (UPPER(e.transactionTypeCode) like '%" + searchString + "%')");
	            firstClause1 = false;
	        }

	        Long listSize = (Long) session.createQuery(queryBuf1.toString()).uniqueResult();
	        if (listSize != null) {
	            size = listSize.intValue();
	        }
	        String query = queryBuf.toString();
	        Query qry = session.createQuery(query).setMaxResults(pageSize); 
	        qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
	        screeningList = (List<MasterTransactionTypesTbl>) qry.list();
	        if (screeningList != null) {
	            screeningList.removeIf(item -> item == null);
	        }
	        session.getTransaction().commit();
	    } catch (Exception e) {
	        session.getTransaction().rollback();
	        log.error(e);
	    } finally {
	        if (session.isOpen()) {
	            session.close();
	        }
	    }
	    return new EntityWithPageCount(screeningList, size);
	}
}