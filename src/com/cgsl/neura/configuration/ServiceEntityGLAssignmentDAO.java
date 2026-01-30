package com.cgsl.neura.configuration;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
@SuppressWarnings({"rawtypes"})
public class ServiceEntityGLAssignmentDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(ServicePackageRateDAO.class);
	public boolean checkRecordAvailability(Integer glId) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from MasterGeneralledgerSeAssignmentTbl m where m.masterGeneralLedgerTbl.glId='"+glId+"'").list(); 
			 if(list.size()>0){
				 isexist				=	true;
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
		 return isexist;
	}
	public boolean checkRecordAvailabilityForSerEnt(Integer ser_id) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from MasterGeneralledgerSeAssignmentTbl m where m.masterServiceEntityTbl.serviceEntityId='"+ser_id+"'").list(); 
			 if(list.size()>0){
				 isexist				=	true;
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
		 return isexist;
	}
	public boolean checkRecordAvailabilityForSerEntUpdate(Integer ser_id , Integer gl_id) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().openSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from MasterGeneralledgerSeAssignmentTbl m where m.masterGeneralLedgerTbl.glId != '"+gl_id+"'and m.masterServiceEntityTbl.serviceEntityId='"+ser_id+"'").list(); 
			 if(list.size()>0){
				 isexist				=	true;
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
		 return isexist;
	}
}