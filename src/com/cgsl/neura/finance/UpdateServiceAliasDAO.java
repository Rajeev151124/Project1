package com.cgsl.neura.finance;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})
public class UpdateServiceAliasDAO {
	Utility util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(UpdateServiceAliasDAO.class);
	
	public EpisodeDetailsTbl selectEpisode(String patientId,String episodeId) {
		
		EpisodeDetailsTbl epd				=	new EpisodeDetailsTbl();
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			epd								=	(EpisodeDetailsTbl)session.createQuery(" from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId=:patId and e.episodeId=:epiId")
												.setParameter("patId", patientId)
												.setParameter("epiId", episodeId).uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return epd;
	}
	
	
	
	
	public ArrayList selectPayerType(String patientId,String episodeId,String cusSpcode) {
		
		ArrayList list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=(ArrayList)session.createQuery("select e.serviceRenderedId,e.serviceAlias,e.msMatServiceHeaderSpTbl.materialDesc,e.serviceCode,e.generatedDate,(select p.serviceAliasCode from PayerWiseServicesTbl p where p.msMatServiceHeaderSpTbl.materialServiceSpId=e.msMatServiceHeaderSpTbl.materialServiceSpId and p.msCustomerSpTbl.customerSpCode='"+cusSpcode+"'),(select p.serviceAliasName from PayerWiseServicesTbl p where p.msMatServiceHeaderSpTbl.materialServiceSpId=e.msMatServiceHeaderSpTbl.materialServiceSpId and p.msCustomerSpTbl.customerSpCode='"+cusSpcode+"') from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and  e.patientDetailsTbl.patientId='"+patientId+"'").list();
				session.getTransaction().commit();
		}catch(Exception e){
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public boolean updateServAlias(String  servicerenderedId, String servCode,String servAlias) {
		
		boolean isUpate = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Query qry = session.createQuery("update EpisodeServiceRenderedTbl e set e.serviceCode='"+servCode+"',e.serviceAlias='"+servAlias+"' where e.serviceRenderedId='"+servicerenderedId+"' ");
			qry.executeUpdate();
			session.getTransaction().commit();
			isUpate = true;
		}catch (Exception e) {	
			log.error(e);
			session.getTransaction().rollback();
			isUpate	=	false;
	    }finally{
			if(session.isOpen()){session.close();}
		}
		return isUpate;
	}

}
