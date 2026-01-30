
package com.cgsl.neura.clinical;
import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MaternityStagesSearchVO;
import com.cgsl.neura.bean.Stage1HeaderTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})

public class MaternityStageOneDAO {
	Utility util = Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(MaternityStageOneDAO.class);
	public Stage1HeaderTbl fetchDetails(Stage1HeaderTbl bean) {		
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
	public boolean checkPatientStageCompleted(Stage1HeaderTbl bean) {
		boolean flag = false;
		Session session    = 	null;
		ArrayList list	   =  	new ArrayList(); 
		session  		   =	HibernateUtil.getSessionFactory().openSession();
		try{
			
			session.beginTransaction();
			list =(ArrayList)session.createQuery("from Stage1HeaderTbl s where s.patientDetailsTbl.patientId='"+bean.getPatientDetailsTbl().getPatientId()+"' and s.episodeDetailsTbl.episodeId='"+bean.getEpisodeDetailsTbl().getEpisodeId()+"'").list();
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
	public MaternityStagesSearchVO searchStages(MaternityStagesSearchVO vo) {
		String stage1	=	"";
		String stage2	=	"";
		String stage3	=	"";
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try{
									
			session.beginTransaction();
			stage1 =(String)session.createQuery("select stage1Id from  Stage1HeaderTbl s where s.patientDetailsTbl.patientId='"+vo.getPatientID()+"' and s.episodeDetailsTbl.episodeId='"+vo.getEpisodeID()+"'").uniqueResult();
			stage2 =(String)session.createQuery("select stage2Id from  Stage2HeaderTbl s where s.patientDetailsTbl.patientId='"+vo.getPatientID()+"' and s.episodeDetailsTbl.episodeId='"+vo.getEpisodeID()+"'").uniqueResult();
			stage3 =(String)session.createQuery("select stage3Id from  Stage3MaternalDetailsTbl s where s.patientDetailsTbl.patientId='"+vo.getPatientID()+"' and s.episodeDetailsTbl.episodeId='"+vo.getEpisodeID()+"'").uniqueResult();
			if(stage1!=null){
				vo.setStage1ID(stage1);
			}
			if(stage2!=null){
				vo.setStage2ID(stage2);
			}
			if(stage3!=null){
				vo.setStage3ID(stage3);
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
		return vo;
	}
	
	
}
