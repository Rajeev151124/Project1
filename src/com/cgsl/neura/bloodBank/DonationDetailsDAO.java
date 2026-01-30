package com.cgsl.neura.bloodBank;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

public class DonationDetailsDAO {
	Utility util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(DonationDetailsDAO.class);
	
	public boolean updateStatus(String status,String donationId ) {
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String hqlQuery 				= 	"update DonationDetailsTbl set status = '"+status+"' where donationId = '"+donationId+"'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
	}
	public boolean updateBloodGroup(int bloodGrpType,String donorId) {
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String hqlQuery 				= 	"update DonorRegTbl set masterBloodGroupTbl.bloodGroupId = '"+bloodGrpType+"' where donorId = '"+donorId+"'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
	}
	public boolean updateStatusInStockTbl(String donationId,String ackType,String discardReason ) {
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String hqlQuery 				= 	"update BbComponentSplittingTbl set status = '"+ackType+"',discardReason = '"+discardReason+"' where donationDetailsTbl.donationId = '"+donationId+"'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
	}
	
	public boolean updateStatusInStockTblForDiscard(String donationId,String ackType,String discardReason ) {
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			String hqlQuery 				= 	"update BbComponentSplittingTbl set status = '"+ackType+"',discardReason = '"+discardReason+"',quantity='0' where donationDetailsTbl.donationId = '"+donationId+"'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
	}

}
