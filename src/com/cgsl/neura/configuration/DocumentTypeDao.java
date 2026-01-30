/*
 * Created on Nov 11, 2008
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDocumentTypeTbl;
import com.cgsl.neura.login.HibernateUtil;

/**
 * @author Anil Kumar T
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked",	"rawtypes"})
public class DocumentTypeDao {
	/**
	 * check whether this document type is duplicate or not
     * @param code Object .
     * @return list.
     */
	org.apache.log4j.Logger log				=	Logger.getLogger(DocumentTypeDao.class);
	public int checkDetails(MasterDocumentTypeTbl dvo){
		int count=0;
		Session session = null;
		ArrayList list							=	new ArrayList();
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			if(dvo.getDocumentTypeId() != null && dvo.getDocumentTypeId()!=0){
				list								=	(ArrayList)session.createQuery("from MasterDocumentTypeTbl m where (UPPER(m.documentTypeDesc)='"+dvo.getDocumentTypeDesc()+"') and  m.documentTypeId !='"+dvo.getDocumentTypeId()+"'").list();
				count								=	list.size();
		    }else{
		    	list								=	(ArrayList)session.createQuery("from MasterDocumentTypeTbl m where (UPPER(m.documentTypeDesc)='"+dvo.getDocumentTypeDesc()+"') or  m.documentTypeCode ='"+dvo.getDocumentTypeCode()+"'").list();	
				count								=	list.size();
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
	    return count;
	}
	/**
	 * check whether this document type is previusly reverse document type to another document type
     * @param code Object .
     * @return Integer.
     */
	public int isitReversDocument(MasterDocumentTypeTbl dvo){
		int count=0;
		Session session 						= 	null;
		ArrayList list							=	new ArrayList();
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list								=	(ArrayList)session.createQuery("from MasterDocumentTypeTbl m where  m.masterDocumentTypeTbl.documentTypeId="+dvo.getMasterDocumentTypeTbl().getDocumentTypeId()+" and m.documentTypeId!="+dvo.getDocumentTypeId()+"").list();	
			count								=	list.size();	
			session.getTransaction().commit();
		}
		catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return count;
	}
	/**
	 * To get Bean Document Type details based on document iD
     * @param code Object .
     * @return Object.
     */
	public MasterDocumentTypeTbl searchDocumentTypeDetails(MasterDocumentTypeTbl bean){
		Session session 						=	null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean								=	(MasterDocumentTypeTbl)session.createQuery("from MasterDocumentTypeTbl m where m.documentTypeId='"+bean.getDocumentTypeId()+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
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
	 * To get Document Type details from Audit using document type code
     * @param code String .
     * @return Object.
     */
	public Object[] getDocumentTypeDetailsAudit(String code) {
		
		ArrayList<MasterDepartmentTbl> li 		= 	null;
		Object[] bean 							= 	null;
		Session session 						= 	null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();		
			session.beginTransaction();
			String qry       					= 	"select m.masterServiceEntityTbl.serviceEntityId,m.masterDocumentTypeTbl.documentTypeId,"+
													"m.masterLocationTbl.locationId,m.documentTypeCode,m.documentTypeDesc,m.isBlock"+
													" from MasterDocumentTypeTbl m where m.documentTypeCode='"+code+"'";
			Query query         				= 	session.createQuery(qry);
			query.uniqueResult();
			 li 								= 	(ArrayList)query.list();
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
}