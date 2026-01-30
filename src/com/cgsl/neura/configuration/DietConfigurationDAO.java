package com.cgsl.neura.configuration;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterDietConfTbl;
import com.cgsl.neura.login.HibernateUtil;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class DietConfigurationDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(DietConfigurationDAO.class);

	/**
	 * To Check Diet Type 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterDietConfTbl> checkAvailable(MasterDietConfTbl bean) {
		
		ArrayList<MasterDietConfTbl> list 	= 	new ArrayList<MasterDietConfTbl>();
		Session session = null;
		try {
			session	=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			int dietType		= 	bean.getMasterDietTypeTbl().getDietTypeId();
			
			String qry			=	"";
			qry					=	"from MasterDietConfTbl e where e.masterDietTypeTbl.dietTypeId='"+dietType+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterDietConfTbl>) objqry.list();
			
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}
	
	/**
	 * To Display Diet Configuration
	 * @param dietConfId
	 * @return
	 */
	public ArrayList<MasterDietConfTbl> display(int dietConfId)	{
		
		Session session = null;
		ArrayList<MasterDietConfTbl> list 	=	new ArrayList<MasterDietConfTbl>();
		try {
			session	=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			String qry 			= 	"from MasterDietConfTbl e where e.dietConfId='"+dietConfId+"'";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterDietConfTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;	
	}

	public ArrayList search(MasterDietConfTbl bean) {
		
		Session session = null;
		ArrayList<MasterDietConfTbl> list 	=	new ArrayList<MasterDietConfTbl>();
		try {	
			session	=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			int dietTypeId		=	bean.getMasterDietTypeTbl().getDietTypeId();
			String qry 			= 	"from MasterDietConfTbl e where e.masterDietTypeTbl.dietTypeId="+dietTypeId+"";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterDietConfTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
}