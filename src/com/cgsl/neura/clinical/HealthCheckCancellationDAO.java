package com.cgsl.neura.clinical;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

public class HealthCheckCancellationDAO {
 org.apache.log4j.Logger log			=	Logger.getLogger(HealthCheckCancellationDAO.class);
	   Utility util						    =	Utility.getInstance();
	   SimpleDateFormat sdf			        =	new SimpleDateFormat(util.getDateFormat());
	   
	   public ArrayList searchPatient(String term) {
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select  e.patientDetailsTbl.patientId," +
											   "e.patientDetailsTbl.firstName,e.patientDetailsTbl.middleName,e.patientDetailsTbl.lastName," +
						                       "e.episodeId" +
						                      " from  EpisodeDetailsTbl e " +
						                       "where (e.episodeType like '%hlck' and e.status='open') or (e.patientDetailsTbl.patientId like '%"+term+"%') or " +
						                       	"(e.episodeId like '%"+term+"%')  or " +
						                       	"(UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or " +
						                       	"(UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') group by e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.middleName,e.patientDetailsTbl.lastName,e.episodeId").setMaxResults(50).list();
				
				session.getTransaction().commit();
			}catch(Exception e){
				e.printStackTrace();
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				 if(session.isOpen()){session.close();}
			}
			return list;
		}
	  @SuppressWarnings("finally")
	public ArrayList healthcheckcancellation(String epId, String episodeId) {
			log.info("-----: healthcheckcancellation :-----");
			ArrayList orderList					=	null;
			Session session  				=	HibernateUtil.getSessionFactory().openSession();	
			try {
				log.info("===== In healthcheckcancellation dao=====");
				//log.info("---------health---------------------");					
				session.beginTransaction();
				orderList						=	(ArrayList)session.createQuery("FROM EpisodeServiceRenderedTbl es WHERE es.episodeDetailsTbl.episodeId='"+epId+"'  and es.deleteFlag=0  and es.serviceAvail= 1 and es.confirmedQty >= 1 and  es.msMatServiceHeaderSpTbl.mtposMara!='NORM' and es.episodeDetailsTbl.episodeType='hlck'").list();
				//log.info("------------health------orderList--------------"+orderList.size());
				session.getTransaction().commit();
			} catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
			         if(session.isOpen()){
				session.close();
			         }
			return orderList;
		}
	  
	  }
	public boolean cancelHealthCheckPackage(String episodeId, String packId,String remarks) {
		log.info("-----: cancelHealthCheckPackage Method :-----");
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query queryobj 					=	session.createQuery("update EpisodeServiceRenderedTbl l set l.deleteFlag='0', l.cancelledRemarks = '"+remarks+"'  where l.matServiceHeaderSpTblForBOM.materialServiceSpId = '"+packId+"'  and l.episodeDetailsTbl.episodeId='"+episodeId+"' ");
			int i 							=	queryobj.executeUpdate();
			log.info("----------i value-------------"+i);
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
}