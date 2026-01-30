package com.cgsl.neura.configuration;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import com.cgsl.neura.bean.DietitemAssignmentTbl;
import com.cgsl.neura.bean.MasterItemDietTbl;
import com.cgsl.neura.login.HibernateUtil;

@SuppressWarnings({"unchecked"})
public class DietItemsToGroupDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(DietItemsToGroupDAO.class);

	/**
	 * To Check diet Item Assignment 
	 * @param bean
	 * @return
	 */
	public ArrayList<MasterItemDietTbl> checkAvailable(MasterItemDietTbl bean) {
		
		ArrayList<MasterItemDietTbl> list 	= 	new ArrayList<MasterItemDietTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();	
			long itemDietId				= 	bean.getItemDietId();
			
			String qry			=	"";
			qry					=	"from MasterItemDietTbl e where e.masterDietGroupTbl.dietGrpId='"+bean.getMasterDietGroupTbl().getDietGrpId()+"' and e.itemDietId='"+itemDietId+"')";
			Query objqry 		= 	session.createQuery(qry);
			list 				=	(ArrayList<MasterItemDietTbl>) objqry.list();
			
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
	
	public String search(MasterItemDietTbl bean) {
		
		ArrayList<Object> list 	= 	new ArrayList<Object>();
		String listOfItems 	= 	"";
		Session session = null;
		try {	
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list				=	(ArrayList<Object>)session.createQuery("select l.masterItemDietTbl.itemDietId from DietitemAssignmentTbl l where l.masterDietGrpTbl.dietGrpId="+bean.getMasterDietGroupTbl().getDietGrpId()+"").list();
			if(list.size() > 0) {
			   for(int i=0;i<list.size();i++) {
				   if(i == 0) {
					   listOfItems	= 	list.get(i).toString();
				   } else {
					   listOfItems	= 	listOfItems+","+list.get(i).toString();  
				   }
			   }
			}	
			session.getTransaction().commit(); 
		} catch (Exception e) {
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return listOfItems;
	}
	
	public void deleteDietGrpOfItems(MasterItemDietTbl bean) {
		
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query objqry		=	session.createQuery("delete from MasterItemDietTbl l where l.masterDietGroupTbl.dietGrpId="+bean.getMasterDietGroupTbl().getDietGrpId()+" ");
			objqry.executeUpdate();
			session.getTransaction().commit();		
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	}
	//Added by Vittal
		public boolean checkAssignRecordAvailability(DietitemAssignmentTbl bean) {
			ArrayList list = null;
			Session session = null;
			boolean isexist = false;
			try {
				session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				list = (ArrayList) session.createQuery(
						"from  DietitemAssignmentTbl a where a.masterDietGrpTbl.dietGrpId="
								+ bean.getMasterDietGrpTbl().getDietGrpId() + " ").list();
				if (list.size() > 0)
					isexist = true;
				session.getTransaction().commit();
			} catch (Exception e) {
				session.getTransaction().rollback();
				log.error(e);
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return isexist;
		}
		
		public void delete(DietitemAssignmentTbl diat) {
			Session session = null;
			try {
				session = HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				session.createQuery(
						"delete from DietitemAssignmentTbl a where a.masterDietGrpTbl.dietGrpId='"
								+ diat.getMasterDietGrpTbl().getDietGrpId() + "'")
						.executeUpdate();
				session.getTransaction().commit();
			} catch (Exception e) {
				session.getTransaction().rollback();
				log.error(e);
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
		}
}