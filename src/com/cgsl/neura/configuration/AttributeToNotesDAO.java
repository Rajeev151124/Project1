package com.cgsl.neura.configuration;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.AssignAttributeToNotesTbl;
import com.cgsl.neura.login.HibernateUtil;
@SuppressWarnings({"rawtypes"})
public class AttributeToNotesDAO {
	
	org.apache.log4j.Logger log	=	Logger.getLogger(AttributeToNotesDAO.class);
	
	public boolean checkAssignRecordAvailability(AssignAttributeToNotesTbl bean ) {
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			list						=	(ArrayList)session.createQuery("from  AssignAttributeToNotesTbl a where a.masterAttributeTbl.assignId="+bean.getMasterAttributeTbl().getAttrId()+" ").list();
			if(list.size()>0)
				isexist					=	true;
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
	public String search(AssignAttributeToNotesTbl bean) {
		ArrayList list 					= 	null;
		Session session 				= 	null;
		String listOfParameters 		= 	"";
		try{
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list 						= 	(ArrayList)session.createQuery("select a.masterTemplateTbl.templateId from AssignAttributeToNotesTbl a where a.masterAttributeTbl.attrId='"+bean.getMasterAttributeTbl().getAttrId()+"'").list();
			if(list.size()>0){
				for(int i=0;i<list.size();i++){
					if(i==0)
						listOfParameters = list.get(i).toString();
					else
						listOfParameters = listOfParameters+","+list.get(i).toString();  
				}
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
			return listOfParameters;
	}
	
	public void delete(AssignAttributeToNotesTbl bean){
		Session session 				= 	null;
		try{
			session 					= 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			session.createQuery("delete from AssignAttributeToNotesTbl a where a.masterAttributeTbl.attrId='"+bean.getMasterAttributeTbl().getAttrId()+"'").executeUpdate();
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
}
