package com.cgsl.neura.clinical;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.ClinicalRecordDashBoardVO;
import com.cgsl.neura.bean.ClinicalRecordInputVO;
import com.cgsl.neura.bean.DieticianWorklistTbl;
import com.cgsl.neura.bean.DocCrossReferralTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.ExternalReferralHeaderTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterFloorTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.MedicalAdmissionRecordTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.NurseIpInstructionTbl;
import com.cgsl.neura.bean.NursingCategoryAssgnTbl;
import com.cgsl.neura.bean.PatHistPresentIllnessTbl;
import com.cgsl.neura.bean.PatientBannerNotesTbl;
import com.cgsl.neura.bean.PatientCheifComplaintsTbl;
import com.cgsl.neura.bean.PatientClinicalRecordTbl;
import com.cgsl.neura.bean.PatientDiagnosisTbl;
import com.cgsl.neura.bean.PatientEcogTbl;
import com.cgsl.neura.bean.PatientFamilyHistoryTbl;
import com.cgsl.neura.bean.PatientGeneralExaminationTbl;
import com.cgsl.neura.bean.PatientImmunizationsTbl;
import com.cgsl.neura.bean.PatientMedicationHistoryTbl;
import com.cgsl.neura.bean.PatientMenstrualHistoryTbl;
import com.cgsl.neura.bean.PatientObstetricHistoryTbl;
import com.cgsl.neura.bean.PatientOccupationalHistoryTbl;
import com.cgsl.neura.bean.PatientPersonalHistoryTbl;
import com.cgsl.neura.bean.PatientPhysicianAdviceTbl;
import com.cgsl.neura.bean.PatientPrescribeDrugsTbl;
import com.cgsl.neura.bean.PatientProceduresTbl;
import com.cgsl.neura.bean.PatientReviewOfSystemsTbl;
import com.cgsl.neura.bean.PatientSocialHistoryTbl;
import com.cgsl.neura.bean.PatientSurgicalHistoryTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes","unchecked","unlikely-arg-type"})
public class ClinicalRecordDAO {
	org.apache.log4j.Logger log	=	Logger.getLogger(ClinicalRecordDAO.class);
	Utility util				=	Utility.getInstance();
	public int saveClinicalRecordHeader(PatientClinicalRecordTbl bean){
		return 0;
	}

	/**
	 * @param patId
	 * @param epiId
	 * @return
	 */
	public EpisodeDetailsTbl getEpisodeDetails(String patId, String epiId){
		EpisodeDetailsTbl ed	=	new EpisodeDetailsTbl();
		Session session  		=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			ed					=	(EpisodeDetailsTbl)session.createQuery("from EpisodeDetailsTbl e where patientDetailsTbl.patientId='"+patId+"' and episodeId='"+epiId+"'").uniqueResult();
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
		return ed;
	}
	
	/**
	 * @param patId
	 * @return
	 */
	public ArrayList<ClinicalRecordDashBoardVO> searchClinicalRecordsDetails(String patId) {
		
		ArrayList<ClinicalRecordDashBoardVO> list	=	new ArrayList<ClinicalRecordDashBoardVO>();
		SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
		Session session  				    =	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			List crList						= 	session.createQuery("from PatientClinicalRecordTbl e where patientDetailsTbl.patientId='"+patId+"'").list();
			Iterator crIt					=	crList.iterator();
			ClinicalRecordDashBoardVO crdVO	= 	null;
			PatientClinicalRecordTbl pc 	=   null; 
			PatientDiagnosisTbl pd			=   null;
			while(crIt.hasNext()) {
				crdVO		= 		new ClinicalRecordDashBoardVO();
				pc 			= 		(PatientClinicalRecordTbl)crIt.next();
				crdVO.setPatientId(pc.getPatientDetailsTbl().getPatientId());
				crdVO.setEpisodeId(pc.getEpisodeDetailsTbl().getEpisodeId());
				crdVO.setCrDate(sdf.format(pc.getGeneratedDate()));
				crdVO.setCrId(pc.getDcId());
				String provisionalDiagnosis	=	"";
				List pdList					= 	session.createQuery("from PatientDiagnosisTbl where processId='"+pc.getDcId()+"' and diagnosisType='Provisional'").list();
				Iterator pdIt				=	pdList.iterator();
				while(pdIt.hasNext()) {
					 pd	=	(PatientDiagnosisTbl)pdIt.next();
					if(provisionalDiagnosis.equals("")) {
						provisionalDiagnosis= 	pd.getDescription();
					} else {
						provisionalDiagnosis=	provisionalDiagnosis+", "+pd.getDescription();
					}
				}
				crdVO.setProvisionalDiagnosis(provisionalDiagnosis);
				String finalDiagnosis		=	"";
				List fdList					= 	session.createQuery("from PatientDiagnosisTbl where processId='"+pc.getDcId()+"' and diagnosisType='Final'").list();
				Iterator fdIt				=	fdList.iterator();
				while(fdIt.hasNext()) {
					pd	=	(PatientDiagnosisTbl)fdIt.next();
					if(finalDiagnosis.equals("")) {
						finalDiagnosis 		= 	pd.getDescription();
					} else {
						finalDiagnosis 		= 	finalDiagnosis+", "+pd.getDescription();
					}
				}
				crdVO.setFinalDiagnosis(finalDiagnosis);
				String services				=	"";
				crdVO.setServices(services);
				if(pc.getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("opd")) {
					String drugs			=	"";
					List drgList			= 	session.createQuery("from PatientPrescribeDrugsTbl where processId='"+pc.getDcId()+"'").list();
					Iterator drgIt			=	drgList.iterator();
					PatientPrescribeDrugsTbl ppd= null;
					while(drgIt.hasNext()) {
						ppd=	(PatientPrescribeDrugsTbl)drgIt.next();
						if(drugs.equals("")) {
							drugs 			= 	ppd.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						} else {
							drugs 			= 	drugs+", "+ppd.getMsMatServiceHeaderSpTbl().getMaterialDesc();
						}
					}
					crdVO.setDrugs(drugs);
				} else {
					String drugs			=	"";
					crdVO.setDrugs(drugs);
				}
				String risks				=	"";
				List riskList				= 	session.createQuery("from PatientFamilyHistoryTbl where dcId='"+pc.getDcId()+"'").list();
				Iterator riskIt				=	riskList.iterator();
				PatientFamilyHistoryTbl pf	=   null;
				while(riskIt.hasNext()) {
					pf		=	(PatientFamilyHistoryTbl)riskIt.next();
					if(risks.equals("")) {
						risks 				= 	pf.getMasterIcdCodesTbl().getIcdCodeLongDesc()+"("+pf.getRelation()+")";
					} else {
						risks 				= 	risks+", "+pf.getMasterIcdCodesTbl().getIcdCodeLongDesc()+"("+pf.getRelation()+")";
					}
				}
				crdVO.setRisks(risks);
				list.add(crdVO);
			}
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return list;
	}
	
	public ArrayList<PatientClinicalRecordTbl> searchClinicalRecord(){
		ArrayList<PatientClinicalRecordTbl> list=	new ArrayList<PatientClinicalRecordTbl>();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String qry			=	"from PatientClinicalRecordTbl e order by  e.dcId desc " ;
			list				=	(ArrayList<PatientClinicalRecordTbl>)session.createQuery(qry).list();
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
		return list;
	}
	
	public ArrayList  getTableListbyCondition(String tableName, String sameTableColumnName ,String valueOfColumn) {
		
		ArrayList list=	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();		try{
			
			session.beginTransaction();
			String qry          = "from "+tableName+" e where e."+sameTableColumnName+" =  '"+valueOfColumn+" ' ";
			list				=	(ArrayList)session.createQuery(qry).list();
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
		return list;
	}
	
	public ClinicalRecordInputVO getConsultationDetails(String value){
		ArrayList list									=	null;
		ArrayList patientCheifComplantsList 			=	null;
		ArrayList PatientSurgicalHistoryTblList 		=	null;
		ArrayList PatientFamilyHistoryTblList 			=	null;
		ArrayList PatientOccupationalHistoryTblList 	=	null;  
		ArrayList PatientMenstrualHistoryTblList 		=	null;
		ArrayList PatientObstetricHistoryTbl 			=	null;
		ArrayList PatientChildBirthDetailsTbl 			=	null;
		ArrayList PatientGeneralExaminationTbl 			=	null;  
		ArrayList PatientReviewOfSystemsTbl 			=	null;   
		ArrayList <PatientDiagnosisTbl> PatientDiagnosisTbl 	=	null;
		ArrayList <PatientDiagnosisTbl> PatientDiagnosisTblF 	=	null;
		ArrayList<NurseIpInstructionTbl> NurseIpInstructionTbl 	=	null; 
		ArrayList<EpisodeServiceRenderedTbl> EpisodeServiceRenderedTbl	=	null;
		ArrayList PatientPrescribeDrugsTbl 				=	null; 
		ArrayList PatientPersonalHistoryTbl             =   null;
		ArrayList patientImageList			            =   null;
		ClinicalRecordInputVO inputvo 					=	new ClinicalRecordInputVO();
		 Session session  = null;
		try {
			 
			 list =   getTableListbyCondition("PatientClinicalRecordTbl","dcId" , value );
			 Iterator iterator = list.iterator();
			 PatientClinicalRecordTbl hvo = new PatientClinicalRecordTbl();
			 while(iterator.hasNext()){
				 hvo = (PatientClinicalRecordTbl) iterator.next();
				 inputvo.setPcr(hvo);
			 }
			 Byte b  =hvo.getIsChiefComplaints();
			 if(b!=null && b==1){
				 patientCheifComplantsList=getTableListbyCondition("PatientCheifComplaintsTbl","dcId",value );
				 inputvo.setChiefComList(patientCheifComplantsList);
			 	}
			 if(hvo.getIsPastMedicalSurgicalHistory()!=null &&hvo.getIsPastMedicalSurgicalHistory()==1){
				 PatientSurgicalHistoryTblList=getTableListbyCondition("PatientSurgicalHistoryTbl","processId",value );
				 inputvo.setMedicalHistoryList(PatientSurgicalHistoryTblList);
			 }
			 if(hvo.getIsFamilyHistory()!=null && hvo.getIsFamilyHistory()==1){
				 PatientFamilyHistoryTblList=getTableListbyCondition("PatientFamilyHistoryTbl","dcId",value );
				 inputvo.setFamilyHistoryList(PatientFamilyHistoryTblList);
			 }
			 if(hvo.getIsOccupationalHistory()!=null && hvo.getIsOccupationalHistory()==1){
				 PatientOccupationalHistoryTblList =getTableListbyCondition("PatientOccupationalHistoryTbl","dcId",value );
				 inputvo.setOccHistoryList(PatientOccupationalHistoryTblList);
			 }
			  Byte k = hvo.getIsMenstrualHistory();
			  if(k!=null && k==1){
				  PatientMenstrualHistoryTblList =getTableListbyCondition("PatientMenstrualHistoryTbl","dcId",value );
				  inputvo.setMenstrualHistoryList(PatientMenstrualHistoryTblList);
			  }
			  if(hvo.getIsPersonalHistory()!=null && hvo.getIsPersonalHistory()==1){
				  PatientPersonalHistoryTbl =getTableListbyCondition("PatientPersonalHistoryTbl" ,"dcId",value);
				  inputvo.setPersonalHistoryList(PatientPersonalHistoryTbl);
			  }
			 Byte m = hvo.getIsObstreticHistory();
			 if(m!=null && m==1){
			  PatientObstetricHistoryTbl = getTableListbyCondition("PatientObstetricHistoryTbl","dcId",value );
			  inputvo.setObstreticHistoryList(PatientObstetricHistoryTbl);
			 }
			 Byte l = hvo.getIsChildBirth();
			 if(l!=null && l==1){
				 PatientChildBirthDetailsTbl = getTableListbyCondition("PatientChildBirthDetailsTbl","dcId",value );
				 inputvo.setPreBirthList(PatientChildBirthDetailsTbl);
			 }
			 Byte n = hvo.getIsGeneralExaminations();
			 if(n!=null && n==1){
				 PatientGeneralExaminationTbl =getTableListbyCondition("PatientGeneralExaminationTbl","dcId",value );
				 inputvo.setGenExaList(PatientGeneralExaminationTbl);
			 }
			 Byte o = hvo.getIsReviewOfSystems();
			 if(o!=null && o==1){
				 PatientReviewOfSystemsTbl =getTableListbyCondition("PatientReviewOfSystemsTbl","dcId",value );
				 	inputvo.setRosList(PatientReviewOfSystemsTbl);
			 }
			 Byte u =hvo.getIsDiagonisis();
			 if(u!=null && u==1){
				 PatientDiagnosisTbl = (ArrayList<PatientDiagnosisTbl>) getprovisionalList("PatientDiagnosisTbl",value );
				 inputvo.setProDiagList(PatientDiagnosisTbl);
			 }
			 if(u!=null && u==1){
				 PatientDiagnosisTblF = (ArrayList<PatientDiagnosisTbl>) getFinalList("PatientDiagnosisTbl",value );
				 inputvo.setFinDiagList(PatientDiagnosisTblF);
			 }
			 Byte p = hvo.getIsIpInstructions();
			 if(p!=null && p==1){
				 NurseIpInstructionTbl =(ArrayList<NurseIpInstructionTbl>) getNurseIPInst("NurseIpInstructionTbl",value );
				 inputvo.setIpInstList(NurseIpInstructionTbl);
			 }
			 Byte y = hvo.getIsServices();
			 if(y!=null && y==1){
				 EpisodeServiceRenderedTbl =(ArrayList<EpisodeServiceRenderedTbl>) getServiceList("EpisodeServiceRenderedTbl",value );
				 inputvo.setServicesList(EpisodeServiceRenderedTbl);
			 }
			 Byte a = hvo.getIsDrugs();
			 if(a!=null && a==1){
				 if(inputvo.getPcr().getEpisodeDetailsTbl().getEpisodeType().equalsIgnoreCase("opd")) {
					 PatientPrescribeDrugsTbl =getTableListbyCondition("PatientPrescribeDrugsTbl","processId",value );
					 inputvo.setDrugsList(PatientPrescribeDrugsTbl);
				 } else {
					  session  				=	HibernateUtil.getSessionFactory().openSession();
					 session.beginTransaction();
					 ArrayList drgList				= 	(ArrayList)session.createQuery("from EpisodeServiceRenderedTbl where processId='"+inputvo.getPcr().getDcId()+"' and masterServiceMaterialGroupTbl.serviceMaterialGroupId = 1003").list();
					 inputvo.setDrugsList(drgList);
					 session.getTransaction().commit();
				 }
			 }
			 patientImageList =getTableListbyCondition("PatientClinicalImagesTbl","patientClinicalRecordTbl.dcId",value );
			 inputvo.setImageList(patientImageList);
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}	
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return inputvo;
	}
	
	public ArrayList<EpisodePayerPlanTbl> getCurrentPayerPlanID(String patientId, String episodeId){
		ArrayList<EpisodePayerPlanTbl> list =	new ArrayList<EpisodePayerPlanTbl>();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String qry			=	"from EpisodePayerPlanTbl e  where e.episodeDetailsTbl.episodeId='"+episodeId+"' and  e.patientDetailsTbl.patientId='"+patientId+"'" ;
			list				=	(ArrayList<EpisodePayerPlanTbl>)session.createQuery(qry).list();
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
		return list;
	}
	
	public ArrayList<NurseIpInstructionTbl>  getNurseIPInst(String tableName,String valueOfColumn) {
		
		ArrayList<NurseIpInstructionTbl> list=	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String qry          = "from NurseIpInstructionTbl e where e.processId = '"+valueOfColumn+"' group by e.masterCareTypeTbl.careId";
			list				=	(ArrayList<NurseIpInstructionTbl>)session.createQuery(qry).list();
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
		return list;
	}
	public ArrayList<EpisodeServiceRenderedTbl>  getServiceList(String tableName,String valueOfColumn) {
		
		ArrayList<EpisodeServiceRenderedTbl> list=	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String qry          = 	"from EpisodeServiceRenderedTbl e where e.processId = '"+valueOfColumn+"'";
			list				=	(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(qry).list();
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
		return list;
	}
	
	public ArrayList<PatientDiagnosisTbl>  getprovisionalList(String tableName,String valueOfColumn) {
		
		ArrayList<PatientDiagnosisTbl> list=	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String qry          = "from PatientDiagnosisTbl e where e.processId = '"+valueOfColumn+"' and e.diagnosisType='Provisional' group by e.masterIcdCodesDllTbl.icdCodeId ";
			list				=	(ArrayList<PatientDiagnosisTbl>)session.createQuery(qry).list();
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
		return list;
	}
	
	public ArrayList<PatientDiagnosisTbl>  getFinalList(String tableName,String valueOfColumn) {
		
		ArrayList<PatientDiagnosisTbl> list=	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			String qry          = "from PatientDiagnosisTbl e where e.processId = '"+valueOfColumn+"' and e.diagnosisType='Final' group by e.masterIcdCodesDllTbl.icdCodeId ";
			list				=	(ArrayList<PatientDiagnosisTbl>)session.createQuery(qry).list();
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
		return list;
	}
	
	public Object getAnyObject(String  tableName,String paid, String epid){
		Object		obj		=	null;
		List		list	=	null;
		Session		session  						=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			if(paid!=null && !paid.equals("") && epid!=null && !epid.equals("")){
				list	=	session.createQuery("from "+tableName+" b where b.episodeDetailsTbl.episodeId ='"+epid +"' and b.patientDetailsTbl.patientId='"+paid+"'").list();
			}
			if(list!=null && !list.equals("")){
				for (int i = 0; i < list.size(); i++) {
					obj	=	list.get(i);
				}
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
		return obj;
	}
	
	public ArrayList getObjectList(String  tableName,String paid, String epid){
		ArrayList list				=	null;
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
		try{			
			session.beginTransaction();
			if(paid!=null && !paid.equals("") && epid!=null && !epid.equals("")){
				list	=	(ArrayList)session.createQuery("from "+tableName+" b where b.episodeDetailsTbl.episodeId ='"+epid +"' and b.patientDetailsTbl.patientId='"+paid+"'").list();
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
		return list;
	}
	
	public boolean updateClinicalFlag(String patId,String epiId) {
		boolean flag 			= 	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();	
			String qry			=	"update EpisodeDetailsTbl set clinicalFlag=1 where patientDetailsTbl.patientId='"+patId+"' and episodeId='"+epiId+"'";
			Query objqry 		= 	session.createQuery(qry);
			objqry.executeUpdate();
			session.getTransaction().commit();
			flag 				= 	true;
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return flag;
	}
	
	public EntityWithPageCount searchRecord(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<PatientClinicalRecordTbl> screeningList = 	null;
		List<PatientClinicalRecordTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		boolean firstClause 		= 	true;	
		try{						
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PatientClinicalRecordTbl e ");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.generatedDate) like '%"+searchString+"%') or (UPPER(e.dcId) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}			
			switch(sortColumn) {
				case 0:
					queryBuf.append(" order by e.dcId "+sortDirection+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;	
				case 4:
					queryBuf.append(" order by e.generatedDate "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientClinicalRecordTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchDiagnosis(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<PatientDiagnosisTbl> screeningList = 	null;
		List<PatientDiagnosisTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			boolean firstClause 		= 	true;					
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.id,e.episodeDetailsTbl.episodeId,m.icdCodeShortDesc,m.icdCodeLongDesc,e.diagnosisType,e.masterIcdCodesDllTbl.icdCodeId,e.generatedBy,e.generatedDate from PatientDiagnosisTbl e left outer join e.masterIcdCodesDllTbl m");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}			
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" ( nvl(e.signOff,'0')='1' or e.captureFrom='ClinicalDashboard' ) ");
			firstClause 		= 	false;
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.masterIcdCodesDllTbl.icdCodeShortDesc) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.diagnosisType) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.masterIcdCodesDllTbl.icdCodeShortDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.diagnosisType "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientDiagnosisTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchNotes(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId,String episodeId,Date fromDate,Date toDate) {
		
		SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
		List<PatientBannerNotesTbl> screeningList 		= 	null;
		List<PatientBannerNotesTbl> screeningListSize 	= 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{								
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PatientBannerNotesTbl e ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			if(episodeId!=null && !episodeId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.episodeDetailsTbl.episodeId='"+episodeId+"'");
				firstClause 		= 	false;
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" (e.generatedDate between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.patientBannerNotesDesc) like '%"+searchString+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;	
				case 2:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.patientBannerNotesDesc"+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.empDetailsTbl.firstName "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientBannerNotesTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchProcedure(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<PatientProceduresTbl> screeningList = 	null;
		List<PatientProceduresTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{						
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PatientProceduresTbl e ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.masterCptCodeTbl.cptCodeId) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.userProfilesTbl.userName) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterCptCodeTbl.cptCodeId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientProceduresTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchGeneralInstruction(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<Object[]> screeningList = 	null;
		List<NurseIpInstructionTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		boolean firstClause 		= 	true;	
		try{							
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select Distinct(e.masterCareTypeTbl.careId),e.episodeDetailsTbl.episodeId,"
					+ "e.masterCareTypeTbl.careDesc,(select m.materialDesc from MsMatServiceHeaderSpTbl m where "
					+ "m.materialServiceSpId = e.msMatServiceHeaderSpTbl.materialServiceSpId),e.instructions,e.routeOfAdm,e.dosage,e.intervals,"
					+ "e.startDate,e.endDate,e.description, concat(e.userProfilesTbl.empDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat"
					+ "(e.userProfilesTbl.empDetailsTbl.firstName,concat(' ',e.userProfilesTbl.empDetailsTbl.lastName))))," +
					"e.generatedTime,e.masterCareTypeTbl.careId,e.isCareGiven, e.msMatServiceHeaderSpTbl.materialServiceSpId from NurseIpInstructionTbl e ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId = '"+patientId+"' and isDeleted='0' ");
				firstClause 		= 	false;
			}
			
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')   or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%')  or (UPPER(e.masterCareTypeTbl.careDesc) like '%"+searchString+"%') or (UPPER(e.instructions) like '%"+searchString+"%') or (UPPER(e.routeOfAdm) like '%"+searchString+"%') or (UPPER(e.dosage) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%') or (UPPER(e.userProfilesTbl.empDetailsTbl.firstName) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.masterCareTypeTbl.careDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.instructions "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.routeOfAdm "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.dosage "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.intervals "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.startDate "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.endDate "+sortDirection+"");
					break;
				case 9:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by e.generatedTime "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			
			Query qry = session.createQuery(query);
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchRefferals(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<DocCrossReferralTbl> screeningList = 	null;
		List<DocCrossReferralTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		boolean firstClause 		= 	true;
		try{						
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from DocCrossReferralTbl e ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.masterDepartmentTblByToSpeciality.departmentDesc) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTblByFrmSpeciality.departmentDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.empDetailsTblByToDoctor.firstName) like '%"+searchString+"%') or (UPPER(e.empDetailsTblByFromDoctor.firstName) like '%"+searchString+"%') or (UPPER(e.refNotes) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.masterDepartmentTblByFrmSpeciality.departmentDesc "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.empDetailsTblByFromDoctor.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterDepartmentTblByToSpeciality.departmentDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.empDetailsTblByToDoctor.firstName "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.refNotes "+sortDirection+"");
					break;	
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<DocCrossReferralTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	//Addad by spandana for external referral screen to get search data
	public EntityWithPageCount searchExternalRefferals(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<ExternalReferralHeaderTbl> screeningList = 	null;
		List<ExternalReferralHeaderTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		boolean firstClause 		= 	true;
		try{						
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from ExternalReferralHeaderTbl e ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.referralTo) like '%"+searchString+"%') or (UPPER(e.hospital) like '%"+searchString+"%') or (UPPER(e.referralReason) like '%"+searchString+"%') or (UPPER(e.cardNumber) like '%"+searchString+"%') or (UPPER(e.designation) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			if(sortColumn == 0) {
				queryBuf.append(" order by e.generatedTime desc");
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.referralTo "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.hospital "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.referralReason "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.cardNumber "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.designation "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by e.generatedBy "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by e.generatedTime "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<ExternalReferralHeaderTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
public EntityWithPageCount searchChiefComplaints(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<Object[]> screeningList = 	null;
		List<PatientCheifComplaintsTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;	
		try{								
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.episodeDetailsTbl.episodeId,m.chiefComplaintDesc,e.level2Duration,e.level2Value,e.level3Remarks,e.masterCheifComplaintsNewTbl.chiefComplaintId,e.generatedBy,e.generatedDate from PatientCheifComplaintsLevelTbl e left outer join e.masterCheifComplaintsNewTbl m ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" nvl(e.signOff,'0')='1' ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.masterCheifComplaintsNewTbl.chiefComplaintDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterCheifComplaintsNewTbl.chiefComplaintDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.level2Duration "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.level2Value "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.level3Remarks "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	
	public EntityWithPageCount searchGeneralExamination(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<Object[]> screeningList = 	null;
		List<PatientGeneralExaminationTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		boolean firstClause 		= 	true;
		try{						
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.episodeDetailsTbl.episodeId,e.masterGeneralExaminationTbl.generalExaminationDesc,e.description,e.masterGeneralExaminationTbl.generalExaminationId,e.generatedBy,e.generatedDate from PatientGeneralExaminationTbl e ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" nvl(e.signOff,'0')='1' ");
			firstClause 		= 	false;
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.masterGeneralExaminationTbl.generalExaminationDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterGeneralExaminationTbl.generalExaminationDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchReviewofSystems(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<Object[]> screeningList = 	null;
		List<PatientReviewOfSystemsTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{									
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.episodeDetailsTbl.episodeId,e.masterReviewSystemsTbl.reviewSystemsDesc,e.description,e.masterReviewSystemsTbl.reviewSystemsId,e.generatedBy,e.generatedDate from PatientReviewOfSystemsTbl e ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" nvl(e.signOff,'0')='1' ");
			firstClause 		= 	false;
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.masterReviewSystemsTbl.reviewSystemsDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterReviewSystemsTbl.reviewSystemsDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchMedicalAndSurgicalHistory(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<Object[]> screeningList = 	null;
		List<PatientSurgicalHistoryTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{				
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.episodeDetailsTbl.episodeId,m.pastMedicalSurgicalHistoryDesc,e.description,e.masterPastMedicalSurgicalHistoryTbl.pastMedicalSurgicalHistoryId,e.generatedBy,e.generatedDate from PatientSurgicalHistoryTbl e left outer join e.masterPastMedicalSurgicalHistoryTbl m  where  e.historyType='M' and nvl(e.signOff,'0')='1' ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientId+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and  ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
			
				case 3:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchSurgicalHistory(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<PatientSurgicalHistoryTbl> screeningList     = 	null;
		List<PatientSurgicalHistoryTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{							
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.episodeDetailsTbl.episodeId,m.pastMedicalSurgicalHistoryDesc,e.description,e.masterPastMedicalSurgicalHistoryTbl.pastMedicalSurgicalHistoryId,e.generatedBy,e.generatedDate from PatientSurgicalHistoryTbl e left outer join e.masterPastMedicalSurgicalHistoryTbl m  where  e.historyType='S' and nvl(e.signOff,'0')='1' ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientId+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and  ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				
				case 3:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientSurgicalHistoryTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	
	public EntityWithPageCount searchFamilyHistory(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<PatientFamilyHistoryTbl> screeningList     = 	null;
		List<PatientFamilyHistoryTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{									
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.episodeDetailsTbl.episodeId,m.icdCodeLongDesc,e.relation,e.description,e.masterIcdCodesTbl.icdCodeId,e.generatedBy,e.generatedDate from PatientFamilyHistoryTbl e left outer join e.masterIcdCodesTbl m ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" nvl(e.signOff,'0')='1' ");
			firstClause 		= 	false;
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.relation) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 3:
					queryBuf.append(" order by e.relation "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientFamilyHistoryTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchPersonalHistory(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<PatientPersonalHistoryTbl> screeningList = 	null;
		List<PatientPersonalHistoryTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;	
		try{						
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.episodeDetailsTbl.episodeId,m.personalHistoryDesc,e.description,e.masterPersonalHistoryTbl.personalHistoryId,e.generatedBy,e.generatedDate from PatientPersonalHistoryTbl e left outer join e.masterPersonalHistoryTbl m ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" nvl(e.signOff,'0')='1' ");
			firstClause 		= 	false;
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.months) like '%"+searchString+"%') or (UPPER(e.years) like '%"+searchString+"%') or (UPPER(e.quantity) like '%"+searchString+"%')  or (UPPER(e.dietType) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				
				case 3:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.years "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.months "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.quantity "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.dietType "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientPersonalHistoryTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchSocilHistory(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<PatientSocialHistoryTbl> screeningList = 	null;
		List<PatientSocialHistoryTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{									
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PatientSocialHistoryTbl e ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" nvl(e.signOff,'0')='1' ");
			firstClause 		= 	false;
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.description) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientSocialHistoryTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchMedicationHistory(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<PatientMedicationHistoryTbl> screeningList = 	null;
		List<PatientMedicationHistoryTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;	
		try{							
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.episodeDetailsTbl.episodeId,e.description,e.generatedBy,e.generatedDate from PatientMedicationHistoryTbl e ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" nvl(e.signOff,'0')='1' ");
			firstClause 		= 	false;
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%')  or (UPPER(e.description) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientMedicationHistoryTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchOccupationalHistory(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<PatientOccupationalHistoryTbl> screeningList = 	null;
		List<PatientOccupationalHistoryTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;	
		try{							
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.episodeDetailsTbl.episodeId,m.occupationalHistoryDesc,e.description,e.masterOccupationalHistoryTbl.occupationalHistoryId,e.generatedBy,e.generatedDate from PatientOccupationalHistoryTbl e left outer join e.masterOccupationalHistoryTbl m ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" nvl(e.signOff,'0')='1' ");
			firstClause 		= 	false;
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.masterOccupationalHistoryTbl.occupationalHistoryDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterOccupationalHistoryTbl.occupationalHistoryDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientOccupationalHistoryTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchIllnessHistory(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<PatHistPresentIllnessTbl> screeningList = 	null;
		List<PatHistPresentIllnessTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;	
		try{							
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.episodeDetailsTbl.episodeId,(select t.masterCheifComplaintsTbl.chiefComplaintDesc from PatHistPresentIllnessTbl t where t.patHistPresentIllnessId=e.patHistPresentIllnessId),e.description,e.generatedBy,e.generatedDate from PatHistPresentIllnessTbl e ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" nvl(e.signOff,'0')='1' ");
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 2:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 3:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatHistPresentIllnessTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchImmunizationHistory(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<PatientImmunizationsTbl> screeningList = 	null;
		List<PatientImmunizationsTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{						
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PatientImmunizationsTbl e ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" nvl(e.signOff,'0')='1' ");
			firstClause 		= 	false;
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.immunizationsDesc) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 2:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 3:
					queryBuf.append(" order by e.immunizationsDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientImmunizationsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchMenstrualHistory(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<PatientMenstrualHistoryTbl> screeningList = 	null;
		List<PatientMenstrualHistoryTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;	
		try{								
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PatientMenstrualHistoryTbl e ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" nvl(e.signOff,'0')='1' ");
			firstClause 		= 	false;
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.masterMenstrualHistoryTbl.menstrualHistoryDesc) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 2:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterMenstrualHistoryTbl.menstrualHistoryDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientMenstrualHistoryTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchObestitricHistory(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<PatientObstetricHistoryTbl> screeningList = 	null;
		List<PatientObstetricHistoryTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{								
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PatientObstetricHistoryTbl e ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append(" nvl(e.signOff,'0')='1' ");
			firstClause 		= 	false;
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.maritialStatus) like '%"+searchString+"%') or (UPPER(e.months) like '%"+searchString+"%') or (UPPER(e.years) like '%"+searchString+"%') or (UPPER(e.gravida) like '%"+searchString+"%') or (UPPER(e.parity) like '%"+searchString+"%') )");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 2:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientObstetricHistoryTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	
	public EntityWithPageCount searchPatServices(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String episodeId) {
		
		List<EpisodeServiceRenderedTbl> screeningList = 	null;
		List<EpisodeServiceRenderedTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{									
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeServiceRenderedTbl e where e.msMatServiceHeaderSpTbl.mtposMara in ('LEIS','ZER1','ERLA','ZLEI','ZERL','ZSUR') and e.msMatServiceHeaderSpTbl.materialServiceSpId not in ('BEDC000001') and e.msMatServiceHeaderSpTbl.materialServiceSpId !='DROP000021' and e.deleteFlag=1  and e.masterMaterialGroupSpTbl.materialGroupSpId!=19  and e.delete=0 and e.episodeDetailsTbl.episodeId='"+episodeId+"' "); //order by  e.generatedTime desc
			if(episodeId!=null && !episodeId.equals("")){
				queryBuf.append(" and e.episodeDetailsTbl.episodeId='"+episodeId+"'");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.orderId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%')  or (UPPER(e.empDetailsTblOnBehalfOrderBy.firstName) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.reasonForProcedures) like '%"+searchString+"%') or (UPPER(e.remarks) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.orderId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterMaterialGroupSpTbl.materialGroupSpDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.reasonForProcedures "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.remarks "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by  e.generatedTime desc"); //e.serviceRenderedId desc
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeServiceRenderedTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public EntityWithPageCount searchPatBloodBankServices(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<Object[]> screeningList = 	null;
		List<Object[]> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{									
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.episodeDetailsTbl.episodeId,e.masterMaterialGroupSpTbl.materialGroupSpDesc,e.msMatServiceHeaderSpTbl.materialDesc,e.quantity,e.requiredDate,e.requiredTime,e.remarks,e.generatedBy,e.generatedDate from EpisodeServiceRenderedTbl e where  e.deleteFlag='1' and e.masterMaterialGroupSpTbl.materialGroupSpId=19 ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append("and e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%')  or (UPPER(e.empDetailsTblOnBehalfOrderBy.firstName) like '%"+searchString+"%')  or (UPPER(e.remarks) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.masterMaterialGroupSpTbl.materialGroupSpDesc "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.quantity "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.remarks "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.serviceRenderedId desc");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public EntityWithPageCount searchPatIpdDrugs(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<EpisodeServiceRenderedTbl> screeningList = 	null;
		List<EpisodeServiceRenderedTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{									
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeServiceRenderedTbl e where e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.deleteFlag=1 ");
			//StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeServiceRenderedTbl e where e.msMatServiceHeaderSpTbl.mtposMara in ('LEIS','ZER1','ERLA','ZLEI','ZERL','ZSUR') and e.msMatServiceHeaderSpTbl.materialServiceSpId not in ('BEDC000001') and e.msMatServiceHeaderSpTbl.materialServiceSpId !='DROP000021' and e.deleteFlag=1  and e.masterMaterialGroupSpTbl.materialGroupSpId!=19  and e.delete=0 and e.patientDetailsTbl.patientId='"+patientId+"' order by  e.generatedTime desc ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append("and e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.orderId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.basicMaterialDesc) like '%"+searchString+"%') or (UPPER(e.remarks) like '%"+searchString+"%')  or (UPPER(e.generatedBy) like '%"+searchString+"%'))");//or (UPPER(e.msMatServiceHeaderSpTbl.msLaboratorySpTbl.laboratorySpDesc) like '%"+searchString+"%') Gopi removed.
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.orderId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.msLaboratorySpTbl.laboratorySpDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.basicMaterialDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.remarks "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeServiceRenderedTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public EntityWithPageCount searchPatOpdDrugs(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<PatientPrescribeDrugsTbl> screeningList = 	null;
		List<PatientPrescribeDrugsTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{								
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PatientPrescribeDrugsTbl e where e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.isDeleted=0   ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append("and e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.orderId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.basicMaterialDesc) like '%"+searchString+"%') or (UPPER(e.description) like '%"+searchString+"%')  or (UPPER(e.generatedBy) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+searchString+"%'))");//or (UPPER(e.msMatServiceHeaderSpTbl.msLaboratorySpTbl.laboratorySpDesc) like '%"+searchString+"%') Gopi Removed
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.orderId "+sortDirection+"");
					break;	
				case 3:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.msLaboratorySpTbl.laboratorySpDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.basicMaterialDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.description "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by  e.generatedTime desc"); 
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientPrescribeDrugsTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public EntityWithPageCount searchPatDiet(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<DieticianWorklistTbl> screeningList = 	null;
		List<DieticianWorklistTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{									
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from DieticianWorklistTbl e where e.generatedBy!='Auto System' ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.mealType) like '%"+searchString+"%') or (UPPER(e.masterDietTypeTbl.dietTypeDesc) like '%"+searchString+"%')  or (UPPER(e.generatedBy) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.mealType "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterDietTypeTbl.dietTypeDesc "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.dieticianWorklistId desc");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<DieticianWorklistTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public EntityWithPageCount searchPatPhysicianAdv(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<PatientPhysicianAdviceTbl> screeningList = 	null;
		List<PatientPhysicianAdviceTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{								
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.patientDetailsTbl.patientId,e.episodeDetailsTbl.episodeId,e.remarks,e.userProfilesTbl.userName,e.generatedDate,e.userProfilesTbl.empDetailsTbl.employeeId from PatientPhysicianAdviceTbl e where remarks is not null ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientId+"'");
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.remarks) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%')  or (UPPER(e.userProfilesTbl.userName) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortD+"");
					break;	
				case 2:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.remarks "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by e.patientPhysicianAdviceId desc");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientPhysicianAdviceTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public EntityWithPageCount searchPatMAR(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId,Date fromDate,Date toDate) {
		
		List<MedicalAdmissionRecordTbl> screeningList = 	null;
		List<MedicalAdmissionRecordTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{
			session.beginTransaction();
			SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());	
			StringBuffer queryBuf  		= 	new StringBuffer("from MedicalAdmissionRecordTbl e ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.episodeServiceRenderedTbl.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			if(fromDate != null && !fromDate.equals("") && toDate != null && !toDate.equals("")) {
				queryBuf.append(" and ("+util.getDateFunction()+"(e.generatedDate) between '"+sdf.format(fromDate)+"' and '"+sdf.format(toDate)+"')");
			}
			/*if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.narcoticsDrugs) like '%"+searchString+"%') or (UPPER(e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.basicMaterialDesc) like '%"+searchString+"%') or (UPPER(e.drugAction) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}*/
			if(searchString!=null && !searchString.equals("")){
			    queryBuf.append(firstClause ? " where " : " and ");
			    queryBuf.append(" ((UPPER(e.episodeServiceRenderedTbl.episodeDetailsTbl.episodeId) like '%"+searchString+"%') " +
			        "or (UPPER(e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') " +
			        "or (UPPER(e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.narcoticsDrugs) like '%"+searchString+"%') " +
			        "or (UPPER(e.episodeServiceRenderedTbl.msMatServiceHeaderSpTbl.basicMaterialDesc) like '%"+searchString+"%') " +
			        "or (UPPER(e.drugAction) like '%"+searchString+"%') " +
			        "or (UPPER(e.dilution) like '%"+searchString+"%') " +
			        "or (UPPER(e.remarks) like '%"+searchString+"%') " +
			        "or (UPPER(e.userProfilesTbl.userName) like '%"+searchString+"%'))");
			    firstClause = false;
			}
			queryBuf.append("order by e.generatedDate,e.episodeServiceRenderedTbl.serviceRenderedId");
			
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MedicalAdmissionRecordTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public ArrayList searchBedView(int floorId) {
		
		ArrayList mainList = new ArrayList();
		MasterBedTbl bed = null;
		MasterRateTypeTbl rateType = null;
		MasterFloorTbl floor = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			List nurActivityList = session.createQuery("select nursingStationId,nursingStationDesc from MasterNursingStationTbl where masterFloorTbl.floorId="+floorId+"").list();
			Iterator nurIt = nurActivityList.iterator();
			while(nurIt.hasNext()){
				MasterNursingStationTbl mNurse = new MasterNursingStationTbl();
				Object[] nursingObj = (Object[])nurIt.next();
				mNurse.setNursingStationId(Integer.valueOf(nursingObj[0].toString()));
				mNurse.setNursingStationDesc(nursingObj[1].toString());
				List catList=session.createQuery("select n.masterRateTypeTbl.rateTypeId,n.masterRateTypeTbl.rateTypeDesc,n.masterNursingStationTbl.masterFloorTbl.floorId,n.masterNursingStationTbl.masterFloorTbl.floorDesc,n.masterRateTypeTbl.rateTypeCode from NursingCategoryAssgnTbl n where n.masterNursingStationTbl.nursingStationId="+mNurse.getNursingStationId()+" ").list();
				Iterator catIt = catList.iterator();
				ArrayList finalList	= new ArrayList();
				while(catIt.hasNext()){
					NursingCategoryAssgnTbl nuCat = new NursingCategoryAssgnTbl();
					Object[] nurCatObj = (Object[])catIt.next();
					rateType = new MasterRateTypeTbl();
					rateType.setRateTypeId(Integer.valueOf(nurCatObj[0].toString()));
					rateType.setRateTypeDesc(nurCatObj[1].toString());
					rateType.setRateTypeCode(nurCatObj[4].toString());
					nuCat.setMasterRateTypeTbl(rateType);
					floor = new MasterFloorTbl();
					floor.setFloorId(Integer.valueOf(nurCatObj[2].toString()));
					floor.setFloorDesc(nurCatObj[3].toString());
					nuCat.setMasterFloorTbl(floor);
					List bedFList = new ArrayList();
					List bedList = session.createQuery("select bedId,bedName,currentStatus from MasterBedTbl where nursingCategoryTbl.masterRateTypeTbl.rateTypeId="+nuCat.getMasterRateTypeTbl().getRateTypeId()+" and nursingCategoryTbl.masterNursingStationTbl.nursingStationId="+mNurse.getNursingStationId()+"").list();
					Iterator bedIt = bedList.iterator();
					while(bedIt.hasNext()){
						bed  = new MasterBedTbl();
						Object[] bedObj = (Object[])bedIt.next();
						bed.setBedId(Integer.valueOf(bedObj[0].toString()));
						bed.setBedName(bedObj[1].toString());
						bed.setCurrentStatus(bedObj[2].toString());
					
						if(bed.getCurrentStatus().equalsIgnoreCase("B") || bed.getCurrentStatus().equalsIgnoreCase("O") || bed.getCurrentStatus().equalsIgnoreCase("MD")){
							BookBedTbl book = (BookBedTbl)session.createQuery("from BookBedTbl b where b.masterBedTbl.bedId='"+bed.getBedId()+"' and b.episodeDetailsTbl.status='open' and b.cancelFlag=0").setMaxResults(1).uniqueResult();
							if(book!=null && book.getPatientDetailsTbl()!=null){
								bed.setPat(book.getPatientDetailsTbl());
							}
							if(book!=null && book.getEpisodeDetailsTbl()!=null){
								bed.setEpisode(book.getEpisodeDetailsTbl());
							}
						}
						bedFList.add(bed);
					}
					ArrayList bedsList	=  	new ArrayList(bedFList);
					nuCat.setBed(bedsList);
					finalList.add(nuCat);
				}
				ArrayList nuCat = new ArrayList(finalList);
				mNurse.setNurseCat(nuCat);
				mainList.add(mNurse);
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			e.printStackTrace();
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return mainList;
	}
	
	/**
	 * @param bedID
	 * @return i
	 */
	public int updateBedStatus(int bedID,String status,Session currentSession) {
		
		int i = 0;
		if(currentSession!=null && currentSession.isOpen()){
			try {
				i = (int)currentSession.createQuery("update MasterBedTbl  b set b.currentStatus='"+status+"' where b.bedId="+bedID+"").executeUpdate();
			} 
			catch (Exception e) {
				currentSession.getTransaction().rollback();
				log.error(e);
			}
		}else{
			Session session = 	HibernateUtil.getSessionFactory().openSession();
			try {			
				session.beginTransaction();	
				i =	(int)session.createQuery("update MasterBedTbl  b set b.currentStatus='"+status+"' where b.bedId="+bedID+"").executeUpdate();
				session.getTransaction().commit();
			} 
			catch (Exception e) {
				e.printStackTrace();
				log.error(e);
			}
			finally {
				if (session.isOpen()) {
					session.close();
				}
			}
		}
		
		return i;
	}
	/**
	 * @param patientId,episodeId,rateTypeId
	 * @return i
	 */
	public int updateEpisodePayerPlan(String patId,String episodeId,int rateType,Session currentSession){  	
				
		int  i = 0;
		if(currentSession!=null && currentSession.isOpen()){
			try{
				i =	currentSession.createQuery("update EpisodePayerPlanTbl e set e.masterRateTypeTbl.rateTypeId='"+rateType+"' where e.patientDetailsTbl.patientId='"+patId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"'").executeUpdate(); 
			}catch(Exception e){
				currentSession.getTransaction().rollback();
				log.error(e);
			}
		}else{
			Session session  					=	HibernateUtil.getSessionFactory().openSession();
			try{						
				session.beginTransaction();
				i =	session.createQuery("update EpisodePayerPlanTbl e set e.masterRateTypeTbl.rateTypeId='"+rateType+"' where e.patientDetailsTbl.patientId='"+patId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"'").executeUpdate(); 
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
		}
		return i;
	}
	
	public EntityWithPageCount searchServicesForSFS(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String serviceCat) {
		
		List<MsMatServiceHeaderSpTbl> screeningList = 	null;
		List<MsMatServiceHeaderSpTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		boolean firstClause 		= 	true;	
		try{							
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from MsMatServiceHeaderSpTbl e where e.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and e.deleteFlag='0' ");
			firstClause					=	false;
			if(serviceCat!=null && !serviceCat.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				if(serviceCat.equalsIgnoreCase("Biochemistry")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1220 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI') ");
				}else if(serviceCat.equalsIgnoreCase("Immunohistochemistry")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1221 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}else if(serviceCat.equalsIgnoreCase("Histopathology")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1222 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}else if(serviceCat.equalsIgnoreCase("Hematology")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1223 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}else if(serviceCat.equalsIgnoreCase("Pathology")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1224 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}else if(serviceCat.equalsIgnoreCase("Toxicology")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1225 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}else if(serviceCat.equalsIgnoreCase("Microbiology")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1226 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}else if(serviceCat.equalsIgnoreCase("Infectious")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1227 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}
				else if(serviceCat.equalsIgnoreCase("Panel")){//Start of specimen
					queryBuf.append(" e.mtposMara='ZLEI'");
				}else if(serviceCat.equalsIgnoreCase("Stool")){
					queryBuf.append(" e.masterSpecimenSpTbl.specimenSpId='G5'");
				}else if(serviceCat.equalsIgnoreCase("Urine")){
					queryBuf.append(" e.masterSpecimenSpTbl.specimenSpId='A3'");
				}
				else if(serviceCat.equalsIgnoreCase("XRay")){//Start for radiology
					queryBuf.append(" e.masterDepartmentTbl.deptId=1025 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}else if(serviceCat.equalsIgnoreCase("Sonogram")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1024 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}else if(serviceCat.equalsIgnoreCase("CT")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1017 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}else if(serviceCat.equalsIgnoreCase("MRI")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1020 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}else if(serviceCat.equalsIgnoreCase("Nuclear")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1021 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}else if(serviceCat.equalsIgnoreCase("PET")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1022 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}else if(serviceCat.equalsIgnoreCase("MammoGraphy")){//to be changed
					queryBuf.append(" e.masterDepartmentTbl.deptId=1022 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}else if(serviceCat.equalsIgnoreCase("BMD")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1016 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}else if(serviceCat.equalsIgnoreCase("Other")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1182 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}
				else if(serviceCat.equalsIgnoreCase("cardVasc")){//New Added
					queryBuf.append(" e.masterDepartmentTbl.deptId=1182 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");//to be changed
				}
				else if(serviceCat.equalsIgnoreCase("Pulmonary")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1011 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}
				else if(serviceCat.equalsIgnoreCase("NeuroDiag")){//to be changed
					queryBuf.append(" e.masterDepartmentTbl.deptId=1182 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}
				else if(serviceCat.equalsIgnoreCase("Ortho")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1106 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}
				else if(serviceCat.equalsIgnoreCase("Neuro")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1276 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}
				else if(serviceCat.equalsIgnoreCase("Cardiac")){
					queryBuf.append(" e.masterDepartmentTbl.deptId=1104 and e.mtposMara in ('ZERL','LEIS','ERLA','ZER1','ZLEI')");
				}
				
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.materialDesc) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 2:
					queryBuf.append(" order by e.materialDesc "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MsMatServiceHeaderSpTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	public int updateDischargePrintFlag(String tableName,String columnName1,String value1,String columnName2,String value2){  	
		
		Session session  					=	HibernateUtil.getSessionFactory().openSession();	
		int  i              = 	0;    
		try{					
			session.beginTransaction();
			i							=	session.createQuery("update "+tableName+" e set e.isDischargePrint= 'Y' where e."+columnName1+" = '"+value1+"' and e."+columnName2+" = '"+value2+"'").executeUpdate(); 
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
		return i;
	}
	public int updateDischargePrintFlagToNull(String tableName,String columnName1,String value1,String columnName2,String value2){  	
		
		Session session  					=	HibernateUtil.getSessionFactory().openSession();	
		int  i              = 	0;    
		try{						
			session.beginTransaction();
			i							=	session.createQuery("update "+tableName+" e set e.isDischargePrint = 'N' where e."+columnName1+" = '"+value1+"' and e."+columnName2+" = '"+value2+"'").executeUpdate(); 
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
		return i;
	}
	
	public EntityWithPageCount searchAdmissionAdvice(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<Object[]> screeningList = 	null;
		List<Object[]> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try{							
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("select e.generatedDate,e.patientDetailsTbl.patientId," +
					"concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))," +
					"e.episodeDetailsTbl.episodeId,e.patientDetailsTbl.dob, e.patientDetailsTbl.masterGenderTbl.genderDesc, " +
					"(select p.turnAroundConsTbl.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc from PatientPhysicianAdviceTbl p where p.patientPhysicianAdviceId=e.patientPhysicianAdviceId)," +
					"(select concat(p.turnAroundConsTbl.empDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(p.turnAroundConsTbl.empDetailsTbl.firstName,concat(' ',p.turnAroundConsTbl.empDetailsTbl.lastName)))) from PatientPhysicianAdviceTbl p where p.patientPhysicianAdviceId=e.patientPhysicianAdviceId )," +
					"e.userProfilesTbl.userName,e.admissionAdvice,e.remarks ," +
					"(select p.turnAroundNurseTbl.episodeDetailsTbl.masterDepartmentTbl.departmentDesc from PatientPhysicianAdviceTbl p where p.patientPhysicianAdviceId=e.patientPhysicianAdviceId),"+
					"(select concat(p.turnAroundNurseTbl.episodeDetailsTbl.empDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(p.turnAroundNurseTbl.episodeDetailsTbl.empDetailsTbl.firstName,concat(' ',p.turnAroundNurseTbl.episodeDetailsTbl.empDetailsTbl.lastName)))) from PatientPhysicianAdviceTbl p where p.patientPhysicianAdviceId=e.patientPhysicianAdviceId )"+
					"from PatientPhysicianAdviceTbl e where e.isAdmissionAdvice=1 and e.generatedTime > (select max(p.generatedTime) from EpisodeDetailsTbl p where p.patientDetailsTbl.patientId=e.patientDetailsTbl.patientId )");
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.middleName) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc) like '%"+searchString+"%') or (UPPER(e.userProfilesTbl.userName) like '%"+searchString+"%') or (UPPER(e.remarks) like '%"+searchString+"%'))");
			}
			switch(sortColumn) {
				case 0:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.generatedTime "+sortD+"");
					break;
				case 1:
					queryBuf.append(" order by e.patientDetailsTbl.patientId "+sortDirection+"");
					break;
				case 2:
					queryBuf.append(" order by e.patientDetailsTbl.firstName "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.patientDetailsTbl.masterGenderTbl.genderDesc "+sortDirection+"");
					break;	
				case 6:
					queryBuf.append(" order by e.episodeDetailsTbl.empDetailsTbl.masterDepartmentTblByDeptId.departmentDesc "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.episodeDetailsTbl.empDetailsTbl.firstName "+sortDirection+"");
					break;
				case 8:
					queryBuf.append(" order by e.userProfilesTbl.userName "+sortDirection+"");
					break;	
				case 9:
					queryBuf.append(" order by e.admissionAdvice "+sortDirection+"");
					break;
				case 10:
					queryBuf.append(" order by p.turnAroundNurseTbl.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 11:
					queryBuf.append(" order by p.turnAroundNurseTbl.episodeDetailsTbl.empDetailsTbl.firstName "+sortDirection+"");
					break;
			}
			String query			=	queryBuf.toString();
			
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
finally {
			if (session.isOpen()) {
				session.close();
			}
		}
return new EntityWithPageCount(screeningList, screeningListSize.size());
}
	public Long getDischargeId(String patientId, String episodeId){
		Long dischargeHdrId = 0l;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select d.dischargeHeaderId from DischargeHeaderTbl d  where d.episodeDetailsTbl.episodeId='"+episodeId+"' and  d.patientDetailsTbl.patientId='"+patientId+"'" ;
			Long dischargeId = (Long)session.createQuery(qry).uniqueResult();
			if(dischargeId!=null && dischargeId>0){
				dischargeHdrId = dischargeId;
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
		return dischargeHdrId;
	}
	//Added by varshini for meal note
	public int getMealPlanId(String patientId, String episodeId){
		int mealPlanId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select m.mealPlanId from MealPlanTbl m  where m.episodeDetailsTbl.episodeId='"+episodeId+"' and  m.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer mealPlanId = (Integer)session.createQuery(qry).uniqueResult();
			if(mealPlanId!=null && mealPlanId>0){
				mealPlanId1 = mealPlanId;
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
		return mealPlanId1;
	}
	//Added by varshini for ryles tube feed note 
	public int getRylesTubeId(String patientId, String episodeId){
		int rylesTubeId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select r.rylesTubeId from RylesTubeTbl r  where r.episodeDetailsTbl.episodeId='"+episodeId+"' and  r.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer rylesTubeId = (Integer)session.createQuery(qry).uniqueResult();
			if(rylesTubeId!=null && rylesTubeId>0){
				rylesTubeId1 = rylesTubeId;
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
		return rylesTubeId1;
	}
	//added by varshini for physiotherapy
	public int getPhysiotherapyId(String patientId, String episodeId){
		int physiotherapy1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select p.physioId from PhysiotherapyTbl p  where p.episodeDetailsTbl.episodeId='"+episodeId+"' and  p.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer physiotherapy = (Integer)session.createQuery(qry).uniqueResult();
			if(physiotherapy!=null && physiotherapy>0){
				physiotherapy1 = physiotherapy;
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
		return physiotherapy1;
	}
	public boolean checkBedStatus(int bedId){
		
		boolean flag = false;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			String currentStatus = (String)session.createQuery("select currentStatus from MasterBedTbl where bedId='"+bedId+"' ").uniqueResult();
			if(currentStatus!=null && currentStatus.equalsIgnoreCase("A")){
				flag = true;
			}
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session!=null && session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	public EntityWithPageCount searchEcog(String patientId,String episodeId,Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count) {
		
		List<PatientEcogTbl> screeningList = 	null;
		List<PatientEcogTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();	
		try{
			boolean firstClause 		= 	true;					
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from PatientEcogTbl e");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}	
			if(episodeId!=null && !episodeId.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" e.episodeDetailsTbl.episodeId='"+episodeId+"'");
				firstClause 		= 	false;
			}	
			
			if(searchString!=null && !searchString.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.masterEcogTbl.ecogShortDesc) like '%"+searchString+"%') or (UPPER(e.masterEcogTbl.ecogLongDesc) like '%"+searchString+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%'))");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 2:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.masterEcogTbl.ecogShortDesc "+sortD+"");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<PatientEcogTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
	public Integer getOpFollowUpNoteId(String patientId, String episodeId,String tatId){
		
		Integer followUpNoteId = 0;
		Integer tatID = Integer.parseInt(tatId); 
		
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select d.opFollowupNoteId from OpFollowupNoteTbl d  where d.episodeDetailsTbl.episodeId='"+episodeId+"' and  d.patientDetailsTbl.patientId='"+patientId+"' and d.turnAroundConsTbl.tatId='"+tatID+"'" ;
			Long id = (Long)session.createQuery(qry).setMaxResults(1).uniqueResult();
			if(id!=null && id>0){
				followUpNoteId = id.intValue();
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
		return followUpNoteId;
	}
	public void updateDeleteFlagOfPreviousBed(String episodeId,Session currentSession) {
		
		if(currentSession!=null){
			try {
				currentSession.createQuery("update EpisodeServiceRenderedTbl set deleteFlag=0,confirmedQty=0,serviceAvail=0,cancelledByWhom='AutoCancellation',cancelledRemarks='Due to Bed Transfer' where episodeDetailsTbl.episodeId='"+episodeId+"' and msMatServiceHeaderSpTbl.materialServiceSpId in ('BEDC000001','FEES00055','INTV00001') and deleteFlag=1 and generatedDate='"+util.getCurrentServerDate()+"'").executeUpdate();
			} 
			catch (Exception e) {
				currentSession.getTransaction().rollback();
				log.error(e);
			}
		}else{
			currentSession = HibernateUtil.getSessionFactory().openSession();
			try {
				currentSession.beginTransaction();	
				currentSession.createQuery("update EpisodeServiceRenderedTbl set deleteFlag=0,confirmedQty=0,serviceAvail=0,cancelledByWhom='AutoCancellation',cancelledRemarks='Due to Bed Transfer' where episodeDetailsTbl.episodeId='"+episodeId+"' and msMatServiceHeaderSpTbl.materialServiceSpId in ('BEDC000001','FEES00055','INTV00001')  and deleteFlag=1 and generatedDate='"+util.getCurrentServerDate()+"'").executeUpdate();
				currentSession.getTransaction().commit();
			} 
			catch (Exception e) {
				currentSession.getTransaction().rollback();
				log.error(e);
			}finally{
				if(currentSession.isOpen()){
					currentSession.close();
				}
			}
		}
	}
	
	//new 
	public void updateDeleteFlagOfPreviousBed1(String episodeId,Session currentSession) {
		
		if(currentSession!=null){
			try {
				currentSession.createQuery("update EpisodeServiceRenderedTbl set deleteFlag=0,confirmedQty=0,serviceAvail=0,cancelledByWhom='AutoCancellation',cancelledRemarks='Due to Bed Transfer' where episodeDetailsTbl.episodeId='"+episodeId+"' and msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001' and deleteFlag=1 and generatedDate='"+util.getCurrentServerDate()+"'").executeUpdate();
			} 
			catch (Exception e) {
				currentSession.getTransaction().rollback();
				log.error(e);
			}
		}else{
			currentSession = HibernateUtil.getSessionFactory().openSession();
			try {
				currentSession.beginTransaction();	
				currentSession.createQuery("update EpisodeServiceRenderedTbl set deleteFlag=0,confirmedQty=0,serviceAvail=0,cancelledByWhom='AutoCancellation',cancelledRemarks='Due to Bed Transfer' where episodeDetailsTbl.episodeId='"+episodeId+"' and msMatServiceHeaderSpTbl.materialServiceSpId='BEDC000001'  and deleteFlag=1 and generatedDate='"+util.getCurrentServerDate()+"'").executeUpdate();
				currentSession.getTransaction().commit();
			} 
			catch (Exception e) {
				currentSession.getTransaction().rollback();
				log.error(e);
			}finally{
				if(currentSession.isOpen()){
					currentSession.close();
				}
			}
		}
	}
	
	//Added by srikar for Psychiatric Notes
	public int getHamiltonAnxietyId(String patientId, String episodeId){
		log.info("-----: getHamiltonAnxietyId Method :-----");
		int HamiltonAnxietyId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select h.hamiltonAnxietyId from HamiltonAnxietyTbl h where h.episodeDetailsTbl.episodeId='"+episodeId+"' and  h.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer HamiltonAnxietyId = (Integer)session.createQuery(qry).uniqueResult();
			if(HamiltonAnxietyId!=null && HamiltonAnxietyId>0){
				HamiltonAnxietyId1 = HamiltonAnxietyId;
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
		return HamiltonAnxietyId1;
	}
    //End here
	public int getZungDepressionId(String patientId, String episodeId){
		log.info("-----: getZungDepressionId Method :-----");
		int zungDepressionId1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select z.zungDepressionId from ZungDepressionTbl z where z.episodeDetailsTbl.episodeId='"+episodeId+"' and  z.patientDetailsTbl.patientId='"+patientId+"'" ;
			Integer zungDepressionId = (Integer)session.createQuery(qry).uniqueResult();
			if(zungDepressionId!=null && zungDepressionId>0){
				zungDepressionId1 = zungDepressionId;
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
		return zungDepressionId1;
	}
	
public EntityWithPageCount searchPatServicesfromOPtoIPtransfer(Long pageNo,int pageSize,String searchString,int sortColumn,String sortDirection,String count,String patientId) {
		
		List<EpisodeServiceRenderedTbl> screeningList = 	null;
		List<EpisodeServiceRenderedTbl> screeningListSize = 	null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean firstClause 		= 	true;
		try{									
			session.beginTransaction();
			StringBuffer queryBuf  		= 	new StringBuffer("from EpisodeServiceRenderedTbl e where e.msMatServiceHeaderSpTbl.mtposMara in ('LEIS','ZER1','ERLA','ZLEI','ZERL','ZSUR') and e.msMatServiceHeaderSpTbl.materialServiceSpId not in ('BEDC000001') and e.msMatServiceHeaderSpTbl.materialServiceSpId !='DROP000021' and e.deleteFlag=1  and e.masterMaterialGroupSpTbl.materialGroupSpId!=19  and e.delete=0 and e.patientDetailsTbl.patientId='"+patientId+"' ");
			if(patientId!=null && !patientId.equals("")){
				queryBuf.append(" and e.patientDetailsTbl.patientId='"+patientId+"'");
				firstClause 		= 	false;
			}
			if(searchString!=null && !searchString.equals("")){
				int deptid = 0;
				
				try{
					deptid = Integer.parseInt(searchString);
					
				}catch(Exception exception){
					System.out.println(exception.getMessage());
				}
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+searchString+"%') or (UPPER(e.orderId) like '%"+searchString+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+searchString+"%') or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+searchString+"%')  or (UPPER(e.empDetailsTblOnBehalfOrderBy.firstName) like '%"+searchString+"%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%"+searchString+"%') or (UPPER(e.reasonForProcedures) like '%"+searchString+"%') or (UPPER(e.remarks) like '%"+searchString+"%') or (UPPER(e.generatedBy) like '%"+searchString+"%') or (e.masterDepartmentTbl.deptId="+deptid+") )");
				firstClause 		= 	false;
			}
			switch(sortColumn) {
				case 1:
					String sortD=sortDirection.equals("asc") ? "desc" : "asc";
					queryBuf.append(" order by e.episodeDetailsTbl.episodeId "+sortD+"");
					break;
				case 2:
					queryBuf.append(" order by e.orderId "+sortDirection+"");
					break;
				case 3:
					queryBuf.append(" order by e.masterMaterialGroupSpTbl.materialGroupSpDesc "+sortDirection+"");
					break;
				case 4:
					queryBuf.append(" order by e.msMatServiceHeaderSpTbl.materialDesc "+sortDirection+"");
					break;
				case 5:
					queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc "+sortDirection+"");
					break;
				case 6:
					queryBuf.append(" order by e.reasonForProcedures "+sortDirection+"");
					break;
				case 7:
					queryBuf.append(" order by e.remarks "+sortDirection+"");
					break;
				default:
					queryBuf.append(" order by  e.generatedTime desc");
					break;
			}
			String query			=	queryBuf.toString();
			screeningListSize=session.createQuery(query).list();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<EpisodeServiceRenderedTbl>) qry.list();
			session.getTransaction().commit();
		} catch(Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, screeningListSize.size());
	}
	
// Added By Anilkumar 
	public int getCovidScreenId(String patientId, String episodeId){
		int physiotherapy1 = 0;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try{			
			session.beginTransaction();
			String qry			=	"select p.covidScreenId from CovidScreenTbl p  where p.episodeDetailsTbl.episodeId='"+episodeId+"' and  p.patientDetailsTbl.patientId='"+patientId+"' " ;
			Integer physiotherapy = (Integer)session.createQuery(qry).uniqueResult();
			if(physiotherapy!=null && physiotherapy>0){
				physiotherapy1 = physiotherapy;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		   if(session.isOpen()){
			   session.close();
		   }
		}
		return physiotherapy1;
	}
}