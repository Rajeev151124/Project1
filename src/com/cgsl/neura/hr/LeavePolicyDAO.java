package com.cgsl.neura.hr;


import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.hrBean.MasterLeavePolicyTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})
public class LeavePolicyDAO {

	org.apache.log4j.Logger log		=	Logger.getLogger(LeavePolicyDAO.class);
	Utility 	util				=	Utility.getInstance();
	
	public boolean checkRecordAvailabilityWithBoth(String empType,String position){
		
		
		boolean flag=true;  
		ArrayList list=new ArrayList();
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  
			  session.beginTransaction();
			 
			  String qry		=	"from MasterLeavePolicyTbl e where e.masterHrEmpTypeTbl.empHrId='"+empType+"' and e.masterPositionTbl.positionId='"+position+"'";
			  list				=	(ArrayList)session.createQuery(qry).list();
			  
			  if(list!=null && list.size()>0){
		  		  flag=false;
		  	  }
			  session.getTransaction().commit();
		  }catch (Exception e){
			  flag=false;
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return flag;
	}
	
	public boolean checkRecordAvailabilityWithSingle(String empType){
		
		
		boolean flag=true;  
		ArrayList list=new ArrayList();
		 Session session = 	HibernateUtil.getSessionFactory().openSession();
		  try{
			  			
			  session.beginTransaction();
			  String qry		=	"from MasterLeavePolicyTbl e where e.masterHrEmpTypeTbl.empHrId='"+empType+"' and e.masterPositionTbl.positionId is null";
		  	  
		  	  
			  list				=	(ArrayList)session.createQuery(qry).list();
			  
			  if(list!=null && list.size()>0){
		  		  flag=false;
		  	  }
			  session.getTransaction().commit();
		  }catch (Exception e){
			  flag=false;
			  log.error(e);
			  session.getTransaction().rollback();
		  }finally{
				if(session.isOpen()){
					session.close();
				}
			}
		  return flag;
	}
	
	
	
	
	public MasterLeavePolicyTbl getRecordForBoth(String empType,String position)	{
		
		
		MasterLeavePolicyTbl obj 	= null;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			
			 session.beginTransaction();
			  String qry		=	"from MasterLeavePolicyTbl e where e.masterHrEmpTypeTbl.empHrId='"+empType+"' and e.masterPositionTbl.positionId='"+position+"'";
		  	  
		  	 obj = (MasterLeavePolicyTbl)session.createQuery(qry).uniqueResult();
		  	 session.getTransaction().commit();
	 }catch(Exception e) {
		util.printStackTraceMessage(e);
		session.getTransaction().rollback();
		log.error(e);
     }finally{
		if(session.isOpen()){
			session.close();
		}
     }
		return obj;	
	}
	
	
	public MasterLeavePolicyTbl getRecordForEmpType(String empType)	{
		
		
		MasterLeavePolicyTbl obj 	= null;
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			
			 session.beginTransaction();			 
			 String qry		=	"from MasterLeavePolicyTbl e where e.masterHrEmpTypeTbl.empHrId='"+empType+"' and e.masterPositionTbl.positionId is null";
		  	  
		  	  obj = (MasterLeavePolicyTbl)session.createQuery(qry).uniqueResult();
     		  session.getTransaction().commit();
		}catch(Exception e) {
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
			if(session.isOpen()){
				session.close();
			}
	     }
			
			return obj;	
		}
		
}
