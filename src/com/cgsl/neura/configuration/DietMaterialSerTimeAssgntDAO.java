/*package com.cgsl.neura.configuration;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterDietItemTbl;
import com.cgsl.neura.login.HibernateUtil;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class DietMaterialSerTimeAssgntDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(DietMaterialSerTimeAssgntDAO.class);
	
	public String searchSerTimeToMat(MasterDietItemTbl assignBean) {	
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String listOfservice 	= 	"";
		try{	
			Session session 	= 	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select d.masterDietServiceTimeTbl.serviceTimeId from MasterDietItemTbl d where d.masterMaterialServiceHeaderTbl.materialServiceId="+assignBean.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()+"").list();
			if(list.size() > 0) {
			   for(int i=0;i<list.size();i++) {
				   if(i == 0) {
					   listOfservice	=	list.get(i).toString();
				   } else {
					   listOfservice 	= 	listOfservice+","+list.get(i).toString();  
				   }
			   }
			}	
			session.getTransaction().commit(); 
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return listOfservice;
	}

	*//**
	 * To delete the Assignment from table
	 * @param assignBean
	 *//*
	public boolean deleteSerToMat(MasterDietItemTbl assignBean) {
		
		boolean flag  	=	 false;
		int val			=	0;
		try {
			Session session 	= 	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();
			Query objqry		=	session.createQuery("delete from MasterDietItemTbl d where d.masterMaterialServiceHeaderTbl.materialServiceId="+assignBean.getMasterMaterialServiceHeaderTbl().getMaterialServiceId());
			val	 =	objqry.executeUpdate();
			if(val>0){
				flag = true;
			}
			session.getTransaction().commit();		
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}	
		return flag;
	}
	
	public boolean checkRecordAvailability(Integer id) {
		
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().getCurrentSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from MasterDietItemTbl m where m.masterMaterialServiceHeaderTbl.materialServiceId="+id).list(); 
			 if(list.size()>0){
				 isexist				=	true;
			 }
			session.getTransaction().commit();  
		 }catch(Exception e){
			 e.printStackTrace();
			 log.error(e);
		 }
		 return isexist;
	}
	
	public boolean checkRecordAvailabilityForSerTime(Integer ser_id) {
		
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().getCurrentSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from MasterDietItemTbl m where m.masterDietServiceTimeTbl.serviceTimeId="+ser_id).list(); 
			 if(list.size()>0){
				 isexist				=	true;
			 }
			session.getTransaction().commit();  
		 }catch(Exception e){
			 e.printStackTrace();
			 log.error(e);
		 }
		 return isexist;
	}
	
	public boolean checkRecordAvailabilityForSerTimeUpdate(Integer ser_id , Integer matId) {
		
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			 session 					= 	HibernateUtil.getSessionFactory().getCurrentSession();
			 session.beginTransaction();
			 list						=	(ArrayList)session.createQuery(" from MasterDietItemTbl m where m.masterMaterialServiceHeaderTbl.materialServiceId!= '"+matId+"' and m.masterDietServiceTimeTbl.serviceTimeId='"+ser_id+"'").list(); 
			 if(list.size()>0){
				 isexist				=	true;
			 }
			session.getTransaction().commit();  
		 }catch(Exception e){
			 e.printStackTrace();
			 log.error(e);
		 }
		 return isexist;
	}
	
	public void deleteDietItemAssign(MasterDietItemTbl seavo) {
		
		
		Session session 		= 	null;
		try{
			session 			= 	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();
			Query qry			=	session.createQuery("delete from MasterDietItemTbl m where m.masterMaterialServiceHeaderTbl.materialServiceId="+seavo.getMasterMaterialServiceHeaderTbl().getMaterialServiceId());
			qry.executeUpdate();
			session.getTransaction().commit();		
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}	
	}
	
}*/