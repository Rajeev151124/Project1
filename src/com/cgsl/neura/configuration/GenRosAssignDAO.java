package com.cgsl.neura.configuration;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.GeneralExamDeptAssgnTbl;
import com.cgsl.neura.bean.RosDeptAssgnTbl;
import com.cgsl.neura.login.HibernateUtil;

/**
 * @author Govindaraju V
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"rawtypes"})
public class GenRosAssignDAO {
	org.apache.log4j.Logger log  =	    Logger.getLogger(GenRosAssignDAO.class);
	/**
	 * To check test parameter details with test   
     * @param code object .
     * @return boolean.
     */
	public boolean checkAssignRecordAvailability(GeneralExamDeptAssgnTbl bean ) {
		
		ArrayList list					= 	null;
		Session session = null;
		boolean isexist					=	false;
		try {
			session = 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			list						=	(ArrayList)session.createQuery("from  GeneralExamDeptAssgnTbl a where a.masterDepartmentTbl.deptId='"+bean.getMasterDepartmentTbl().getDeptId()+"'").list();
			if(list.size()>0)
				isexist					=	true;
			session.beginTransaction().commit();  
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
	 * To get test parameter list by test id   
     * @param code object .
     * @return String.
     */
	public String searchGen(GeneralExamDeptAssgnTbl bean) {
		
		ArrayList list 					= 	null;
		Session session 				= 	null;
		String listOfParameters 		= 	"";
		try{
			session = 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list 						= 	(ArrayList)session.createQuery("select a.masterGeneralExaminationTbl.generalExaminationId from GeneralExamDeptAssgnTbl a where a.masterDepartmentTbl.deptId='"+bean.getMasterDepartmentTbl().getDeptId()+"'").list();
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
	
	/**
	 * To delete test parameter list by test id   
     * @param code object .
     * @return .
     */
	public void delete(GeneralExamDeptAssgnTbl bean){
		
		Session session 				= 	null;
		try{
			session = 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			session.createQuery("delete from GeneralExamDeptAssgnTbl a where a.masterDepartmentTbl.deptId='"+bean.getMasterDepartmentTbl().getDeptId()+"'").executeUpdate();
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
	 * To check test parameter details with test   
     * @param code object .
     * @return boolean.
     */
	public boolean checkAssignRecordAvailabilityRos(RosDeptAssgnTbl bean ) {
		
		ArrayList list					= 	null;
		Session session 				= 	null;
		boolean isexist					=	false;
		try {
			session = 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			list						=	(ArrayList)session.createQuery("from  RosDeptAssgnTbl a where a.masterDepartmentTbl.deptId='"+bean.getMasterDepartmentTbl().getDeptId()+"'").list();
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
	
	/**
	 * To get test parameter list by test id   
     * @param code object .
     * @return String.
     */
	public String searchRos(RosDeptAssgnTbl bean) {
		
		ArrayList list 					= 	null;
		Session session 				= 	null;
		String listOfParameters 		= 	"";
		try{
			session = 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list 						= 	(ArrayList)session.createQuery("select a.masterReviewSystemsTbl.reviewSystemsId from RosDeptAssgnTbl a where a.masterDepartmentTbl.deptId='"+bean.getMasterDepartmentTbl().getDeptId()+"'").list();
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
	
	/**
	 * To delete test parameter list by test id   
     * @param code object .
     * @return .
     */
	public void deleteRos(RosDeptAssgnTbl bean){
		
		Session session 				= 	null;
		try{
			session = 	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			session.createQuery("delete from RosDeptAssgnTbl a where a.masterDepartmentTbl.deptId='"+bean.getMasterDepartmentTbl().getDeptId()+"'").executeUpdate();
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