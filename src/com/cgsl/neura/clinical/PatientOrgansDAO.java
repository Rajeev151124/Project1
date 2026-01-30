package com.cgsl.neura.clinical;

import java.util.ArrayList;

import org.apache.log4j.Logger;
import org.hibernate.Session;

import com.cgsl.neura.bean.OrganDiagCancerOutsideTbl;
import com.cgsl.neura.bean.OrganPatientChildBirthDtlsTbl;
import com.cgsl.neura.bean.OrganPatientGeneralExaminationTbl;
import com.cgsl.neura.bean.OrganPatientHistoryTakenTbl;
import com.cgsl.neura.bean.OrganPatientHistoryTbl;
import com.cgsl.neura.bean.OrganPatientLifestyleHistoryTbl;
import com.cgsl.neura.bean.OrganPatientMenstrualHistoryTbl;
import com.cgsl.neura.bean.OrganPatientObstetricHistoryTbl;
import com.cgsl.neura.bean.OrganPatientPastIllnessTbl;
import com.cgsl.neura.bean.OrganPresentingComplaintsTbl;
import com.cgsl.neura.bean.OrganTreatIndexCancerTbl;
import com.cgsl.neura.bean.PatientFinalDignosisTbl;
import com.cgsl.neura.login.HibernateUtilReports;
import com.cgsl.neura.utility.Utility;

public class PatientOrgansDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(PatientOrgansDBAction.class);
	Utility	util				=	new Utility();

	@SuppressWarnings("unchecked")
	public ArrayList<OrganPatientHistoryTakenTbl> getOrgHisBeanList(String patientId, String episodeId){
		log.info("------------getOrgHisBeanList------------");
		ArrayList<OrganPatientHistoryTakenTbl> list = new ArrayList<OrganPatientHistoryTakenTbl>();
		Session session 					=	HibernateUtilReports.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from OrganPatientHistoryTakenTbl o where o.patientDetailsTbl.patientId='"+patientId+"' and o.episodeDetailsTbl.episodeId='"+episodeId+"' ";
			list = (ArrayList<OrganPatientHistoryTakenTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
		
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<OrganPresentingComplaintsTbl> getOrgPreComBeanList(String patientId, String episodeId){
		log.info("------------getOrgPreComBeanList------------");
		ArrayList<OrganPresentingComplaintsTbl> list = new ArrayList<OrganPresentingComplaintsTbl>();
		Session session 					=	HibernateUtilReports.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from OrganPresentingComplaintsTbl o where o.patientDetailsTbl.patientId='"+patientId+"' and o.episodeDetailsTbl.episodeId='"+episodeId+"' ";
			list = (ArrayList<OrganPresentingComplaintsTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
		
	}	
	
	@SuppressWarnings("unchecked")
	public ArrayList<OrganDiagCancerOutsideTbl> getOrgDiaCanBeanList(String patientId, String episodeId){
		log.info("------------getOrgDiaCanBeanList------------");
		ArrayList<OrganDiagCancerOutsideTbl> list = new ArrayList<OrganDiagCancerOutsideTbl>();
		Session session 					=	HibernateUtilReports.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from OrganDiagCancerOutsideTbl o where o.patientDetailsTbl.patientId='"+patientId+"' and o.episodeDetailsTbl.episodeId='"+episodeId+"' ";
			list = (ArrayList<OrganDiagCancerOutsideTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
		
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<OrganTreatIndexCancerTbl> getOrgTreatIndBeanList(String patientId, String episodeId){
		log.info("------------getOrgTreatIndBeanList------------");
		ArrayList<OrganTreatIndexCancerTbl> list = new ArrayList<OrganTreatIndexCancerTbl>();
		Session session 					=	HibernateUtilReports.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from OrganTreatIndexCancerTbl o where o.patientDetailsTbl.patientId='"+patientId+"' and o.episodeDetailsTbl.episodeId='"+episodeId+"' ";
			list = (ArrayList<OrganTreatIndexCancerTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
		
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<OrganPatientHistoryTbl> getOrgPatHisBeanList(String patientId, String episodeId){
		log.info("------------getOrgPatHisBeanList------------");
		ArrayList<OrganPatientHistoryTbl> list = new ArrayList<OrganPatientHistoryTbl>();
		Session session 					=	HibernateUtilReports.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from OrganPatientHistoryTbl o where o.patientDetailsTbl.patientId='"+patientId+"' and o.episodeDetailsTbl.episodeId='"+episodeId+"' ";
			list = (ArrayList<OrganPatientHistoryTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
		
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<OrganPatientPastIllnessTbl> getOrgPatPastillBeanList(String patientId, String episodeId){
		log.info("------------getOrgPatPastillBeanList------------");
		ArrayList<OrganPatientPastIllnessTbl> list = new ArrayList<OrganPatientPastIllnessTbl>();
		Session session 					=	HibernateUtilReports.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from OrganPatientPastIllnessTbl o where o.patientDetailsTbl.patientId='"+patientId+"' and o.episodeDetailsTbl.episodeId='"+episodeId+"' ";
			list = (ArrayList<OrganPatientPastIllnessTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
		
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<OrganPatientLifestyleHistoryTbl> getLifeStyleList(String patientId, String episodeId){
		log.info("------------getLifeStyleList------------");
		ArrayList<OrganPatientLifestyleHistoryTbl> list = new ArrayList<OrganPatientLifestyleHistoryTbl>();
		Session session 					=	HibernateUtilReports.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from OrganPatientLifestyleHistoryTbl o where o.patientDetailsTbl.patientId='"+patientId+"' and o.episodeDetailsTbl.episodeId='"+episodeId+"' ";
			list = (ArrayList<OrganPatientLifestyleHistoryTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
		
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<OrganPatientMenstrualHistoryTbl> getPmhList(String patientId, String episodeId){
		log.info("------------getPmhList------------");
		ArrayList<OrganPatientMenstrualHistoryTbl> list = new ArrayList<OrganPatientMenstrualHistoryTbl>();
		Session session 					=	HibernateUtilReports.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from OrganPatientMenstrualHistoryTbl o where o.patientDetailsTbl.patientId='"+patientId+"' and o.episodeDetailsTbl.episodeId='"+episodeId+"' ";
			list = (ArrayList<OrganPatientMenstrualHistoryTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
		
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<OrganPatientObstetricHistoryTbl> getPobList(String patientId, String episodeId){
		log.info("------------getPobList------------");
		ArrayList<OrganPatientObstetricHistoryTbl> list = new ArrayList<OrganPatientObstetricHistoryTbl>();
		Session session 					=	HibernateUtilReports.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from OrganPatientObstetricHistoryTbl o where o.patientDetailsTbl.patientId='"+patientId+"' and o.episodeDetailsTbl.episodeId='"+episodeId+"' ";
			list = (ArrayList<OrganPatientObstetricHistoryTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
		
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<OrganPatientGeneralExaminationTbl> getGenExaminationList(String patientId, String episodeId){
		log.info("------------getGenExaminationList------------");
		ArrayList<OrganPatientGeneralExaminationTbl> list = new ArrayList<OrganPatientGeneralExaminationTbl>();
		Session session 					=	HibernateUtilReports.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from OrganPatientGeneralExaminationTbl o where o.patientDetailsTbl.patientId='"+patientId+"' and o.episodeDetailsTbl.episodeId='"+episodeId+"' ";
			list = (ArrayList<OrganPatientGeneralExaminationTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
		
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<OrganPatientChildBirthDtlsTbl> getPatBirthList(String patientId, String episodeId){
		log.info("------------getGenExaminationList------------");
		ArrayList<OrganPatientChildBirthDtlsTbl> list = new ArrayList<OrganPatientChildBirthDtlsTbl>();
		Session session 					=	HibernateUtilReports.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from OrganPatientChildBirthDtlsTbl o where o.patientDetailsTbl.patientId='"+patientId+"' and o.episodeDetailsTbl.episodeId='"+episodeId+"' ";
			list = (ArrayList<OrganPatientChildBirthDtlsTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		return list;
		
	}
	@SuppressWarnings("unchecked")
	public ArrayList<OrganPresentingComplaintsTbl> getPreComBeanListForPrint(int initialAssesmentId,String patientId){
		log.info("------------getPreComBeanListForPrint------------");
		ArrayList<OrganPresentingComplaintsTbl> list = new ArrayList<OrganPresentingComplaintsTbl>();
		Session session 					=	HibernateUtilReports.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			String query = "from OrganPresentingComplaintsTbl o where o.patientInitialAssesmentTbl.patientAssessmentId='"+initialAssesmentId+"' and o.patientDetailsTbl.patientId='"+patientId+"' ";
			list = (ArrayList<OrganPresentingComplaintsTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}
		
		return list;
	}

	public  Integer getpatientAssessmentId(String patientId) {
		Integer patientAssessmentId = null;
		Session session 	= 	HibernateUtilReports.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			patientAssessmentId = (Integer)session.createQuery("select patientAssessmentId from PatientInitialAssesmentTbl r where r.patientDetailsTbl.patientId='"+patientId+"' and patientAssessmentId in (select max(patientAssessmentId) from PatientInitialAssesmentTbl e where e.patientDetailsTbl.patientId='"+patientId+"') " ).setMaxResults(1).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){
				 session.clear();session.close();
				 }
		}
		return patientAssessmentId;
	}


		public  Integer getpatientJointId(String patientId) {
			Integer patientJointId = null;
			Session session 	= 	HibernateUtilReports.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				patientJointId = (Integer)session.createQuery("select patientJointId from PatientJointClinicTbl r where r.patientDetailsTbl.patientId='"+patientId+"' and patientJointId in (select max(patientJointId) from PatientJointClinicTbl e where e.patientDetailsTbl.patientId='"+patientId+"') " ).setMaxResults(1).uniqueResult();
				session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally{
				 if(session.isOpen()){
					 session.clear();session.close();
					 }
			}
			return patientJointId;
		}
	
public PatientFinalDignosisTbl selectPatFinIcdBean(String patientId){
		
		log.info("----------PatientFinalDignosisTbl--------");
		PatientFinalDignosisTbl	bean			=	null;
		Session session		=	null;
		try{
			session			=	HibernateUtilReports.getSessionFactory().openSession();
			session.beginTransaction();
			bean		=	(PatientFinalDignosisTbl)session.createQuery("from PatientFinalDignosisTbl p  where patientDetailsTbl.patientId='"+patientId+"' ").setMaxResults(1).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){
				 session.clear();session.close();
				 }
		}
		return bean;
	}
}
