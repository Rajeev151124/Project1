
package com.cgsl.neura.clinical;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.Stage2HeaderTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})

public class MaternityStageTwoDAO {
	Utility util = Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(MaternityStageOneDAO.class);
	public Stage2HeaderTbl fetchDetails(Stage2HeaderTbl bean) {
		
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		EpisodeDetailsTbl episode	=	new EpisodeDetailsTbl();
		try{
			session.beginTransaction();
			episode =(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and e.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and e.status='open'").uniqueResult();
			if(episode!=null){
				if(episode.getPatientDetailsTbl()!=null){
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
	public boolean checkPatientStage2Completed(Stage2HeaderTbl bean) {
		
		boolean flag = false;
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		ArrayList list	   =  	new ArrayList(); 
		try{
						
			session.beginTransaction();
			list =(ArrayList)session.createQuery("from Stage2HeaderTbl s where s.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and s.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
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
	
	
	public boolean laborCheckListStage1Checking(Stage2HeaderTbl bean) {
		
		boolean flag 		=	 false;
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		String patientid	=	"";
		try{						
			session.beginTransaction();
			patientid =(String)session.createQuery("select l.patientDetailsTbl.patientId from LaborCheckListTbl l ,Stage1HeaderTbl s1 where l.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and l.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"' and l.patientDetailsTbl.patientId=s1.patientDetailsTbl.patientId").uniqueResult();
			if(patientid!=null && !patientid.equals("")){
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
