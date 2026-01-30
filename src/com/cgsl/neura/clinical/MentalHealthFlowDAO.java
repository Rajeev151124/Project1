package com.cgsl.neura.clinical;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

public class MentalHealthFlowDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(MentalHealthFlowDAO.class);
	Utility util=Utility.getInstance();


/**
 * @author rasheed.m
 * @param patientId
 * @param episodeId
 * @return adultSelfReportId1
 */
	public int getAdultSelfReportScale(String patientId, String episodeId){
		int adultSelfReportId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select y.adultSelfReportId from AdultSelfReportTbl y  where y.episodeDetailsTbl.episodeId='"+episodeId+"' and  y.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer adultSelfReportId = (Integer)session.createQuery(qry).uniqueResult();
			if(adultSelfReportId!=null && adultSelfReportId>0){
				adultSelfReportId1 = adultSelfReportId;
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
		return adultSelfReportId1;
	}
	/**
	 * @author rasheed.m
	 * @param patientId
	 * @param episodeId
	 * @return ageingSymptomsId1
	 */
	public int getAgeingMaleSymptoms(String patientId, String episodeId){
		int ageingSymptomsId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select a.ageingSymptomsId from AgeingMaleSymptomsQuestionnaireTbl a  where a.episodeDetailsTbl.episodeId='"+episodeId+"' and  a.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer ageingSymptomsId = (Integer)session.createQuery(qry).uniqueResult();
			if(ageingSymptomsId!=null && ageingSymptomsId>0){
				ageingSymptomsId1 = ageingSymptomsId;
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
		return ageingSymptomsId1;
	}
	/**
	 * @author rasheed.m
	 * @param patientId
	 * @param episodeId
	 * @return hamiltonDepressionId1
	 */
	public int getHamiltonDepression(String patientId, String episodeId){
		int hamiltonDepressionId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select a.hamiltonDepressionId from HamiltonDepressionRatingTbl a  where a.episodeDetailsTbl.episodeId='"+episodeId+"' and  a.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer hamiltonDepressionId = (Integer)session.createQuery(qry).uniqueResult();
			if(hamiltonDepressionId!=null && hamiltonDepressionId>0){
				hamiltonDepressionId1 = hamiltonDepressionId;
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
		return hamiltonDepressionId1;
	}
	/**
	 * @author rasheed.m
	 * @param patientId
	 * @param episodeId
	 * @return alcoholTestSelfId1
	 */
	public int getAlcoholSelf(String patientId, String episodeId){
		int alcoholTestSelfId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select a.alcoholTestSelfId from AlcoholTestSelfTbl a  where a.episodeDetailsTbl.episodeId='"+episodeId+"' and  a.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer alcoholTestSelfId = (Integer)session.createQuery(qry).uniqueResult();
			if(alcoholTestSelfId!=null && alcoholTestSelfId>0){
				alcoholTestSelfId1 = alcoholTestSelfId;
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
		return alcoholTestSelfId1;
	}
	/**
	 * @author rasheed.m
	 * @param patientId
	 * @param episodeId
	 * @return clinicalOpiateId1
	 */
	public int getClinicalOpiate(String patientId, String episodeId){
		int clinicalOpiateId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select c.clinicalOpiateId from ClinicalOpiateTbl c  where c.episodeDetailsTbl.episodeId='"+episodeId+"' and  c.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer clinicalOpiateId = (Integer)session.createQuery(qry).uniqueResult();
			if(clinicalOpiateId!=null && clinicalOpiateId>0){
				clinicalOpiateId1 = clinicalOpiateId;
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
		return clinicalOpiateId1;
	}
	/**
	 * @author rasheed.m
	 * @param patientId
	 * @param episodeId
	 * @return barnesId1
	 */
	public int getBarnessAkathisia(String patientId, String episodeId){
		int barnesId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select b.barnesId from BarnessAkathisiaTbl b  where b.episodeDetailsTbl.episodeId='"+episodeId+"' and  b.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer barnesId = (Integer)session.createQuery(qry).uniqueResult();
			if(barnesId!=null && barnesId>0){
				barnesId1 = barnesId;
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
		return barnesId1;
	}
	/**
	 * @author rasheed.m
	 * @param patientId
	 * @param episodeId
	 * @return clinicalId1
	 */
	public int getClinicalGlobal(String patientId, String episodeId){
		int clinicalId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select c.clinicalId from ClinicalGlobalImpressionTbl c  where c.episodeDetailsTbl.episodeId='"+episodeId+"' and  c.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer clinicalId = (Integer)session.createQuery(qry).uniqueResult();
			if(clinicalId!=null && clinicalId>0){
				clinicalId1 = clinicalId;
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
		return clinicalId1;
	}
	/**
	 * @author rasheed.m
	 * @param patientId
	 * @param episodeId
	 * @return liebowitzSocialId1
	 */
	public int getLiebowitzSocial(String patientId, String episodeId){
		int liebowitzSocialId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select l.liebowitzSocialId from LiebowitzSocialPhobiaTbl l where l.episodeDetailsTbl.episodeId='"+episodeId+"' and  l.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer liebowitzSocialId = (Integer)session.createQuery(qry).uniqueResult();
			if(liebowitzSocialId!=null && liebowitzSocialId>0){
				liebowitzSocialId1 = liebowitzSocialId;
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
		return liebowitzSocialId1;
	}
	/**
	 * @author rasheed.m
	 * @param patientId
	 * @param episodeId
	 * @return miniMentalId1
	 */
	public int getFolsteinMiniMental(String patientId, String episodeId){
		int miniMentalId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select f.miniMentalId from FolsteinMiniMentalTbl f  where f.episodeDetailsTbl.episodeId='"+episodeId+"' and  f.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer miniMentalId = (Integer)session.createQuery(qry).uniqueResult();
			if(miniMentalId!=null && miniMentalId>0){
				miniMentalId1 = miniMentalId;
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
		return miniMentalId1;
	}
     
	public int getYoungMania(String patientId, String episodeId){
		int youngManiaId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select y.youngManiaId from YoungManiaRatingScaleTbl y  where y.episodeDetailsTbl.episodeId='"+episodeId+"' and  y.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer youngManiaId = (Integer)session.createQuery(qry).uniqueResult();
			if(youngManiaId!=null && youngManiaId>0){
				youngManiaId1 = youngManiaId;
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
		return youngManiaId1;
	}
	public int getMantgoAsberg(String patientId, String episodeId){
		int mantgomeryId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select m.mantgomeryId from MantgomeryAsbergDepressionRatingTbl m  where m.episodeDetailsTbl.episodeId='"+episodeId+"' and  m.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer mantgomeryId = (Integer)session.createQuery(qry).uniqueResult();
			if(mantgomeryId!=null && mantgomeryId>0){
				mantgomeryId1 = mantgomeryId;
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
		return mantgomeryId1;
	}
	public int getBriefpsychiatric(String patientId, String episodeId){
		int briefPsychiatricId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select b.briefPsychiatricId from BriefPyschiarticTbl b where b.episodeDetailsTbl.episodeId='"+episodeId+"' and  b.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer briefPsychiatricId = (Integer)session.createQuery(qry).uniqueResult();
			if(briefPsychiatricId!=null && briefPsychiatricId>0){
				briefPsychiatricId1 = briefPsychiatricId;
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
		return briefPsychiatricId1;
	}
	
	public int getYaleBrown(String patientId, String episodeId){
		int yaleBrownId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select y.yaleBrownId from YaleBrownObsessionCompulsiveTbl y  where y.episodeDetailsTbl.episodeId='"+episodeId+"' and  y.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer yaleBrownId = (Integer)session.createQuery(qry).uniqueResult();
			if(yaleBrownId!=null && yaleBrownId>0){
				yaleBrownId1 = yaleBrownId;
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
		return yaleBrownId1;
	}
	public int getCognitiveFab(String patientId, String episodeId){
		int cognitiveId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select c.cognitiveId from CognitiveFabAtBedsideTbl c  where c.episodeDetailsTbl.episodeId='"+episodeId+"' and  c.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer cognitiveId = (Integer)session.createQuery(qry).uniqueResult();
			if(cognitiveId!=null && cognitiveId>0){
				cognitiveId1 = cognitiveId;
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
		return cognitiveId1;
	}
	public int getsimpsonAngus(String patientId, String episodeId){
		int simpsonId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select s.simpsonId from SimpsonAngusExtraPyramidalTbl s  where s.episodeDetailsTbl.episodeId='"+episodeId+"' and  s.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer simpsonId = (Integer)session.createQuery(qry).uniqueResult();
			if(simpsonId!=null && simpsonId>0){
				simpsonId1 = simpsonId;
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
		return simpsonId1;
	}
	public int getBehavioralApp(String patientId, String episodeId){
		int behavioralId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select b.behavioralId from BehavioralApproachSystemTbl b where b.episodeDetailsTbl.episodeId='"+episodeId+"' and  b.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer behavioralId = (Integer)session.createQuery(qry).uniqueResult();
			if(behavioralId!=null && behavioralId>0){
				behavioralId1 = behavioralId;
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
		return behavioralId1;
	}
	public int getAbnormalMovement(String patientId, String episodeId){
		int abnormalId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select a.abnormalId from AbnormalInvoluntaryMovementTbl a  where a.episodeDetailsTbl.episodeId='"+episodeId+"' and  a.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer abnormalId = (Integer)session.createQuery(qry).uniqueResult();
			if(abnormalId!=null && abnormalId>0){
				abnormalId1 = abnormalId;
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
		return abnormalId1;
	}
	public int getMontrealCognitive(String patientId, String episodeId){
		int montrealId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select m.montrealId from MontrealCognitiveAssessmentTbl m  where m.episodeDetailsTbl.episodeId='"+episodeId+"' and  m.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer montrealId = (Integer)session.createQuery(qry).uniqueResult();
			if(montrealId!=null && montrealId>0){
				montrealId1 = montrealId;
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
		return montrealId1;
	}
	public int getInternational(String patientId, String episodeId){
		int demantiaId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select i.demantiaId from InternationalHivDementiaTbl i  where i.episodeDetailsTbl.episodeId='"+episodeId+"' and  i.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer demantiaId = (Integer)session.createQuery(qry).uniqueResult();
			if(demantiaId!=null && demantiaId>0){
				demantiaId1 = demantiaId;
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
		return demantiaId1;
	}
}

