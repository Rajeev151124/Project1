package com.cgsl.neura.clinical;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.Stage3MaternalDetailsTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})

public class MaternityStageThreeDAO {
	Utility util = Utility.getInstance();
	org.apache.log4j.Logger log = 	Logger.getLogger(MaternityStageThreeDAO.class);
	public Stage3MaternalDetailsTbl fetchDetails(Stage3MaternalDetailsTbl bean) {
		
		Session session 			=	null;
		EpisodeDetailsTbl episode	=	new EpisodeDetailsTbl();
		session  					=	HibernateUtil.getSessionFactory().openSession();	
		try {				
			session.beginTransaction();
			episode =(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.status='open'").uniqueResult();
			if(episode!=null){
				if(episode.getPatientDetailsTbl()!=null && episode.getPatientDetailsTbl().getPatientId()!=null){
					bean.setPatientDetailsTbl(episode.getPatientDetailsTbl());
				}
				bean.setEpisodeDetailsTbl(episode);
			}
			session.getTransaction().commit();			
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}		
		return bean;
	}
	public boolean checkPatientStage2Completed(Stage3MaternalDetailsTbl bean){
	    
		boolean flag	=	false;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{					
			session.beginTransaction();
			ArrayList list 						=	(ArrayList)session.createQuery(" select s.patientDetailsTbl.patientId from Stage2HeaderTbl s,Stage2MaternalDetailsTbl sm,Stage2FoetusDetailsTbl sf  where s.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and s.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and sm.stage2HeaderTbl.stage2Id=sf.stage2HeaderTbl.stage2Id").list();
			if(list!=null && list.size()>0){
				flag= true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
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
	
	public boolean checkPatientStage3Completed(Stage3MaternalDetailsTbl bean){
	    
		boolean flag	=	false;
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try {						
			session.beginTransaction();
			ArrayList list 						=	(ArrayList)session.createQuery("from Stage3MaternalDetailsTbl s  where s.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and s.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
			if(list!=null && list.size()>0){
				flag= true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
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
