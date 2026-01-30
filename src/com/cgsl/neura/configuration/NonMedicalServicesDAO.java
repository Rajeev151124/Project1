package com.cgsl.neura.configuration;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.NonMedicalServicesTbl;
import com.cgsl.neura.bean.ServicesRestrictionTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

public class NonMedicalServicesDAO {
	org.apache.log4j.Logger log				=	Logger.getLogger(NonMedicalServicesDAO.class);
	Utility util 							= 	Utility.getInstance();
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public ArrayList getPayerServicesList(String payerName) {
		Session session 					= 	null;
		ArrayList list1             		=   null;
		ArrayList list                      =   new ArrayList();
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String hql   					=	" from NonMedicalServicesTbl n where n.msCustomerSpTbl.customerSpCode in ('"+payerName+"') and n.isDelete=0 ";
			list							=	(ArrayList)session.createQuery(hql).list();
			session.getTransaction().commit();	
		}catch (Exception e) {
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	public ArrayList getServicesRestrictionList(String payerName) {
		Session session 					= 	null;
		ArrayList list1             		=   null;
		ArrayList list                      =   new ArrayList();
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String hql   					=	" from ServicesRestrictionTbl s where s.msCustomerSpTbl.customerSpCode in ('"+payerName+"') and s.isDelete=0 ";
			list							=	(ArrayList)session.createQuery(hql).list();
			session.getTransaction().commit();	
		}catch (Exception e) {
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	//isRecordInMedicalServices
	public NonMedicalServicesTbl isRecordInMedicalServices(String matId,String customerCode,String customerGroup){
		Session session      =	null;
		NonMedicalServicesTbl medical    =	null;
		try{
			session  				=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();	 
			StringBuffer query	=	new StringBuffer("from NonMedicalServicesTbl n where n.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and n.msCustomerSpTbl.customerSpCode='"+customerCode+"' and n.customerGroup='"+customerGroup+"' ");
			medical	=	(NonMedicalServicesTbl)session.createQuery(query.toString()).setMaxResults(1).uniqueResult();
		 }catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return medical;	
	}
	
	public ServicesRestrictionTbl isRecordInServiceRestriction(String matId,String customerCode,String customerGroup){
		Session session      =	null;
		ServicesRestrictionTbl restriction    =	null;
		try{
			session  				=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();	 
			StringBuffer query	=	new StringBuffer("from ServicesRestrictionTbl s where s.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and s.msCustomerSpTbl.customerSpCode='"+customerCode+"' and s.customerGroup='"+customerGroup+"' ");
			restriction=(ServicesRestrictionTbl)session.createQuery(query.toString()).setMaxResults(1).uniqueResult();
		 }catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return restriction;	
	}
}
