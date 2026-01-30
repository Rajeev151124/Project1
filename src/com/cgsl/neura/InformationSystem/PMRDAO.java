package com.cgsl.neura.InformationSystem;

import java.util.ArrayList;
import java.util.Iterator;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AdmissionCheckListTbl;
import com.cgsl.neura.bean.AnesthesiaIntraOpTbl;
import com.cgsl.neura.bean.DietPlanTbl;
import com.cgsl.neura.bean.DietServicePlanMaterialTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IntraOpCheckListTbl;
import com.cgsl.neura.bean.MedicalDischargeDetailsTbl;
import com.cgsl.neura.bean.NurseIpInstructionTbl;
import com.cgsl.neura.bean.NursingIntraOpTbl;
import com.cgsl.neura.bean.NursingPostOpTbl;
import com.cgsl.neura.bean.NursingPreOpTbl;
import com.cgsl.neura.bean.OtPoaTbl;
import com.cgsl.neura.bean.OtShedulingTbl;
import com.cgsl.neura.bean.PacuDetailsTbl;
import com.cgsl.neura.bean.PatientCheifComplaintsTbl;
import com.cgsl.neura.bean.PatientClinicalRecordTbl;
import com.cgsl.neura.bean.PatientDiagnosisTbl;
import com.cgsl.neura.bean.PatientPrescribeDrugsTbl;
import com.cgsl.neura.bean.PatientReviewOfSystemsTbl;
import com.cgsl.neura.bean.PatientVitalsTbl;
import com.cgsl.neura.bean.PmrTbl;
import com.cgsl.neura.bean.SurgeonNotesTbl;
import com.cgsl.neura.login.HibernateUtil;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class PMRDAO {

	org.apache.log4j.Logger log				=	Logger.getLogger(PMRDAO.class);
	
	/*author Govind
	 * calling procedure pmr()
	 */
		
	public boolean callProcedurePMR() {
		boolean flag 						= 	false;
		Query query = 	null;
		Query query1 =	null;
		try {
			Session session					= 	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();
			query = (Query)session.getNamedQuery("callPmrProcedure");
			query.executeUpdate();
			if(query!=null && !query.equals("")){
				query1 = (Query)session.getNamedQuery("callDietProcedure");
				query1.executeUpdate();
				if(query1!=null && !query1.equals("")){
					flag	=	true;
				}
			}
			session.beginTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
			flag	=	false;
		}
		return flag;
	}
	
	public ArrayList<PmrTbl> searchPmr(String patient,String episode) {
		ArrayList<PmrTbl> list	=	new ArrayList<PmrTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("from PmrTbl p ");
			if(patient!=null && !patient.equals("")){
				queryBuf.append("  where p.patientDetailsTbl.patientId = '"+patient+"' ");
			}
			if(patient!=null && !patient.equals("") && episode != null && !episode.equals("")){ 
				queryBuf.append(" and p.episodeDetailsTbl.episodeId ='"+episode+"'");
			}
			String hqlQuery 	= 	queryBuf.toString();
		
			Query queryobj 		= 	session.createQuery(hqlQuery);			
			list 				=	(ArrayList<PmrTbl>)queryobj.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<EpisodeServiceRenderedTbl> searchEpisodeRendered(String episode) {
		ArrayList<EpisodeServiceRenderedTbl> list	=	new ArrayList<EpisodeServiceRenderedTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(episode!=null && !episode.equals("")){
				Query queryobj 		= 	session.createQuery("from EpisodeServiceRenderedTbl p where p.episodeDetailsTbl.episodeId ='"+episode+"'");			
				list 				=	(ArrayList<EpisodeServiceRenderedTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<PatientCheifComplaintsTbl> searchChiefComplaints(String clinicalid) {
		ArrayList<PatientCheifComplaintsTbl> list	=	new ArrayList<PatientCheifComplaintsTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(clinicalid!=null && !clinicalid.equals("")){
				Query queryobj 		= 	session.createQuery("from PatientCheifComplaintsTbl p where p.dcId='"+clinicalid+"'");			
				list 				=	(ArrayList<PatientCheifComplaintsTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<PatientReviewOfSystemsTbl> searchReviewSystems(String clinicalid) {
		ArrayList<PatientReviewOfSystemsTbl> list	=	new ArrayList<PatientReviewOfSystemsTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(clinicalid!=null && !clinicalid.equals("")){
				Query queryobj 		= 	session.createQuery("from PatientReviewOfSystemsTbl p where p.dcId='"+clinicalid+"' and p.captureFrom='ClinicalRecord'");			
				list 				=	(ArrayList<PatientReviewOfSystemsTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<PatientDiagnosisTbl> searchPreDiag(String clinicalid) {
		ArrayList<PatientDiagnosisTbl> list	=	new ArrayList<PatientDiagnosisTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(clinicalid!=null && !clinicalid.equals("")){
				Query queryobj 		= 	session.createQuery("from PatientDiagnosisTbl p where p.processId='"+clinicalid+"' and p.captureFrom='ClinicalRecord' and p.diagnosisType='Provisional'");			
				list 				=	(ArrayList<PatientDiagnosisTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<PatientDiagnosisTbl> searchFinalDiag(String clinicalid) {
		ArrayList<PatientDiagnosisTbl> list	=	new ArrayList<PatientDiagnosisTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(clinicalid!=null && !clinicalid.equals("")){
				Query queryobj 		= 	session.createQuery("from PatientDiagnosisTbl p where p.processId='"+clinicalid+"' and p.captureFrom='ClinicalRecord' and p.diagnosisType='Final'");			
				list 				=	(ArrayList<PatientDiagnosisTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	public ArrayList<NurseIpInstructionTbl> searchNurseIp(String clinicalid) {
		ArrayList<NurseIpInstructionTbl> list	=	new ArrayList<NurseIpInstructionTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(clinicalid!=null && !clinicalid.equals("")){
				Query queryobj 		= 	session.createQuery("from NurseIpInstructionTbl p where p.processId='"+clinicalid+"' and p.captureFrom='ClinicalRecord'");			
				list 				=	(ArrayList<NurseIpInstructionTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<PatientVitalsTbl> searchVitals(PatientClinicalRecordTbl clinical) {
		ArrayList<PatientVitalsTbl> list	=	new ArrayList<PatientVitalsTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(clinical!=null && !clinical.equals("")){
				Query queryobj 		= 	session.createQuery("from PatientVitalsTbl p where p.episodeDetailsTbl.episodeId ='"+clinical.getEpisodeDetailsTbl().getEpisodeId()+"' and p.patientDetailsTbl.patientId = '"+clinical.getPatientDetailsTbl().getPatientId()+"'");			
				list 				=	(ArrayList<PatientVitalsTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<PatientPrescribeDrugsTbl> searchPharmacy(String clinicalid) {
		ArrayList<PatientPrescribeDrugsTbl> list	=	new ArrayList<PatientPrescribeDrugsTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(clinicalid!=null && !clinicalid.equals("")){
				Query queryobj 		= 	session.createQuery("from PatientPrescribeDrugsTbl p where p.processId='"+clinicalid+"' and  p.captureFrom='ClinicalRecord'");				
				list 				=	(ArrayList<PatientPrescribeDrugsTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<DietPlanTbl> searchDietPlan(String dietID) {
		ArrayList<DietPlanTbl> list	=	new ArrayList<DietPlanTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(dietID!=null && !dietID.equals("")){
				Query queryobj 		= 	session.createQuery("from DietPlanTbl p where p.dietPlanId='"+dietID+"'");				
				list 				=	(ArrayList<DietPlanTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<DietServicePlanMaterialTbl> searchDietPlanSub(String dietID) {
		ArrayList<DietServicePlanMaterialTbl> list	=	new ArrayList<DietServicePlanMaterialTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(dietID!=null && !dietID.equals("")){
				Query queryobj 		= 	session.createQuery("from DietServicePlanMaterialTbl p where p.dietPlanTbl.dietPlanId='"+dietID+"'");				
				list 				=	(ArrayList<DietServicePlanMaterialTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<MedicalDischargeDetailsTbl> searchMedical(String medical) {
		ArrayList<MedicalDischargeDetailsTbl> list	=	new ArrayList<MedicalDischargeDetailsTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(medical!=null && !medical.equals("")){
				Query queryobj 		= 	session.createQuery("from MedicalDischargeDetailsTbl p where p.dischargeId='"+medical+"'");				
				list 				=	(ArrayList<MedicalDischargeDetailsTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<AdmissionCheckListTbl> searchADDCheckList(String addid) {
		ArrayList<AdmissionCheckListTbl> list	=	new ArrayList<AdmissionCheckListTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(addid!=null && !addid.equals("")){
				Query queryobj 		= 	session.createQuery("from AdmissionCheckListTbl p where p.admissionCheckListId='"+addid+"'");				
				list 				=	(ArrayList<AdmissionCheckListTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<AnesthesiaIntraOpTbl> searchAnesthesiaIntraOp(OtShedulingTbl otsc) {
		ArrayList<AnesthesiaIntraOpTbl> list	=	new ArrayList<AnesthesiaIntraOpTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(otsc!=null && !otsc.equals("")){
				Query queryobj 		= 	session.createQuery("from AnesthesiaIntraOpTbl p where p.patientDetailsTbl.patientId = '"+otsc.getPatientDetailsTbl().getPatientId()+"' and  p.episodeDetailsTbl.episodeId ='"+otsc.getEpisodeDetailsTbl().getEpisodeId()+"'");				
				list 				=	(ArrayList<AnesthesiaIntraOpTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<NursingIntraOpTbl> searchNursingIntraOp(OtShedulingTbl otsc) {
		ArrayList<NursingIntraOpTbl> list	=	new ArrayList<NursingIntraOpTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(otsc!=null && !otsc.equals("")){
				Query queryobj 		= 	session.createQuery("from NursingIntraOpTbl p where p.patientDetailsTbl.patientId = '"+otsc.getPatientDetailsTbl().getPatientId()+"' and  p.episodeDetailsTbl.episodeId ='"+otsc.getEpisodeDetailsTbl().getEpisodeId()+"'");				
				list 				=	(ArrayList<NursingIntraOpTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<OtPoaTbl> searchOtPoa(OtShedulingTbl otsc) {
		ArrayList<OtPoaTbl> list	=	new ArrayList<OtPoaTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(otsc!=null && !otsc.equals("")){
				Query queryobj 		= 	session.createQuery("from OtPoaTbl p where p.patientDetailsTbl.patientId = '"+otsc.getPatientDetailsTbl().getPatientId()+"' and  p.episodeDetailsTbl.episodeId ='"+otsc.getEpisodeDetailsTbl().getEpisodeId()+"'");				
				list 				=	(ArrayList<OtPoaTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<PacuDetailsTbl> searchOtPacu(OtShedulingTbl otsc) {
		ArrayList<PacuDetailsTbl> list	=	new ArrayList<PacuDetailsTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(otsc!=null && !otsc.equals("")){
				Query queryobj 		= 	session.createQuery("from PacuDetailsTbl p where p.patientDetailsTbl.patientId = '"+otsc.getPatientDetailsTbl().getPatientId()+"' and  p.episodeDetailsTbl.episodeId ='"+otsc.getEpisodeDetailsTbl().getEpisodeId()+"'");				
				list 				=	(ArrayList<PacuDetailsTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<NursingPostOpTbl> searchOtNrPostOp(OtShedulingTbl otsc) {
		ArrayList<NursingPostOpTbl> list	=	new ArrayList<NursingPostOpTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(otsc!=null && !otsc.equals("")){
				Query queryobj 		= 	session.createQuery("from NursingPostOpTbl p where p.patientDetailsTbl.patientId = '"+otsc.getPatientDetailsTbl().getPatientId()+"' and  p.episodeDetailsTbl.episodeId ='"+otsc.getEpisodeDetailsTbl().getEpisodeId()+"'");				
				list 				=	(ArrayList<NursingPostOpTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<NursingPreOpTbl> searchOtNrPreOp(OtShedulingTbl otsc) {
		ArrayList<NursingPreOpTbl> list	=	new ArrayList<NursingPreOpTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(otsc!=null && !otsc.equals("")){
				Query queryobj 		= 	session.createQuery("from NursingPreOpTbl p where p.patientDetailsTbl.patientId = '"+otsc.getPatientDetailsTbl().getPatientId()+"' and  p.episodeDetailsTbl.episodeId ='"+otsc.getEpisodeDetailsTbl().getEpisodeId()+"'");				
				list 				=	(ArrayList<NursingPreOpTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public ArrayList<IntraOpCheckListTbl> searchIntraOpCheckList(OtShedulingTbl otsc) {
		ArrayList<IntraOpCheckListTbl> list	=	new ArrayList<IntraOpCheckListTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(otsc!=null && !otsc.equals("")){
				Query queryobj 		= 	session.createQuery("from IntraOpCheckListTbl p where p.patientDetailsTbl.patientId = '"+otsc.getPatientDetailsTbl().getPatientId()+"' and  p.episodeDetailsTbl.episodeId ='"+otsc.getEpisodeDetailsTbl().getEpisodeId()+"'");				
				list 				=	(ArrayList<IntraOpCheckListTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	public ArrayList<SurgeonNotesTbl> searchSurgeonNotes(OtShedulingTbl otsc) {
		ArrayList<SurgeonNotesTbl> list	=	new ArrayList<SurgeonNotesTbl>();
		try{
			Session session  				=	HibernateUtil.getSessionFactory().getCurrentSession();			
			session.beginTransaction();
			if(otsc!=null && !otsc.equals("")){
				Query queryobj 		= 	session.createQuery("from SurgeonNotesTbl p where p.patientDetailsTbl.patientId = '"+otsc.getPatientDetailsTbl().getPatientId()+"' and  p.episodeDetailsTbl.episodeId ='"+otsc.getEpisodeDetailsTbl().getEpisodeId()+"'");				
				list 				=	(ArrayList<SurgeonNotesTbl>)queryobj.list();
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return list;
	}
	
	public String getIntraOPComplications(String otid) {
		String	complications	= 	"";
		try {
			Session session		=	HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();
			Query objqry 		= 	session.createQuery("Select masterIntraOpComplicationsTbl.intraOpComplicationsDesc from AnesthesiaIntraOpTbl where otPoaTbl.otId='"+otid+"'");
			Iterator it			=	objqry.iterate();
			while (it.hasNext()) {
				complications 	=	(String)it.next();
			}
			session.getTransaction().commit();
		} catch (Exception e) {	
			e.printStackTrace();
			log.error(e);
		}
		return complications;
	}
}