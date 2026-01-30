package com.cgsl.neura.clinical;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.Session;

import com.cgsl.neura.bean.DiagnosisIcdCodesTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.FollowupNoteTbl;
import com.cgsl.neura.bean.JointPatientCancerStagingTbl;
import com.cgsl.neura.bean.JointPatientInvestigationTreatmentReviewTbl;
import com.cgsl.neura.bean.JointPatientPlanOfCareTbl;
import com.cgsl.neura.bean.JointPatientPriorTreatmentTbl;
import com.cgsl.neura.bean.JointPatientTreatmentSummaryTbl;
import com.cgsl.neura.bean.MasterEcogTbl;
import com.cgsl.neura.bean.MasterHeadNeckSiteTbl;
import com.cgsl.neura.bean.MasterHeadNeckSubsiteTbl;
import com.cgsl.neura.bean.MasterOrganTbl;
import com.cgsl.neura.bean.MasterPersonalHistoryTbl;
import com.cgsl.neura.bean.OpReviewNoteTbl;
import com.cgsl.neura.bean.OrganDiagCancerOutsideTbl;
import com.cgsl.neura.bean.OrganDifferntialDiagnosisTbl;
import com.cgsl.neura.bean.OrganLeftNippleDischargeTbl;
import com.cgsl.neura.bean.OrganPatAbdomenSpeciExamTbl;
import com.cgsl.neura.bean.OrganPatBoneSoftExamTbl;
import com.cgsl.neura.bean.OrganPatContraceptionHistoryTbl;
import com.cgsl.neura.bean.OrganPatHrtHistoryTbl;
import com.cgsl.neura.bean.OrganPatMenstrualHistoryTbl;
import com.cgsl.neura.bean.OrganPatObstetricHistoryTbl;
import com.cgsl.neura.bean.OrganPatientAbdomenExternalTbl;
import com.cgsl.neura.bean.OrganPatientAbdominalExamTbl;
import com.cgsl.neura.bean.OrganPatientCoMorbidTbl;
import com.cgsl.neura.bean.OrganPatientGeneralExaminationTbl;
import com.cgsl.neura.bean.OrganPatientGenitalExamTbl;
import com.cgsl.neura.bean.OrganPatientHeadNeckExamTbl;
import com.cgsl.neura.bean.OrganPatientHistoryTbl;
import com.cgsl.neura.bean.OrganPatientLeftBreRegiNodesTbl;
import com.cgsl.neura.bean.OrganPatientLeftBreastLumpTbl;
import com.cgsl.neura.bean.OrganPatientLeftBreastTbl;
import com.cgsl.neura.bean.OrganPatientLifestyleHistoryTbl;
import com.cgsl.neura.bean.OrganPatientMensturalStatusTbl;
import com.cgsl.neura.bean.OrganPatientMetastasisTbl;
import com.cgsl.neura.bean.OrganPatientNeurologyTbl;
import com.cgsl.neura.bean.OrganPatientPastHistoryTbl;
import com.cgsl.neura.bean.OrganPatientRectalBimanualExamTbl;
import com.cgsl.neura.bean.OrganPatientRectalSpeciExamTbl;
import com.cgsl.neura.bean.OrganPatientRectalUrologyExamTbl;
import com.cgsl.neura.bean.OrganPatientRegionalLymphodalExamTbl;
import com.cgsl.neura.bean.OrganPatientRightBreRegiNodesTbl;
import com.cgsl.neura.bean.OrganPatientRightBreastLumpTbl;
import com.cgsl.neura.bean.OrganPatientRightBreastTbl;
import com.cgsl.neura.bean.OrganPatientSystemicExaminationTbl;
import com.cgsl.neura.bean.OrganPatientThoracicExamTbl;
import com.cgsl.neura.bean.OrganPatientVaginalUrologyExamTbl;
import com.cgsl.neura.bean.OrganPresentingComplaintsTbl;
import com.cgsl.neura.bean.OrganRightNippleDischargeTbl;
import com.cgsl.neura.bean.OrganTreatIndexCancerTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientFinalDignosisTbl;
import com.cgsl.neura.bean.PatientInitialAssesmentTbl;
import com.cgsl.neura.bean.PatientJointClinicTbl;
import com.cgsl.neura.bean.PatientOrgansTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonIOException;

@SuppressWarnings({"unchecked"})
public class PatientOrgansDBAction extends DispatchAction {
	
	PatientOrgansDAO dao     	=   new PatientOrgansDAO();
	Utility	util				=	new Utility();
	//UtilityDAO utilDao 			= new UtilityDAO();
	org.apache.log4j.Logger log	=	Logger.getLogger(PatientOrgansDBAction.class);
	DateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
	DateFormat timeFormatter	=	new SimpleDateFormat("HH:mm:ss");
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdfdate	=	new SimpleDateFormat("dd/MM/yyyy");
	LabRadiologyXmlCreator labRad	=	new LabRadiologyXmlCreator();

	
	public ActionForward savePatientOrgans(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try {
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
				PatientDetailsTbl patBean		=	null;
				String patientid = "";
				OrganPresentingComplaintsTbl orgPreComBean	=	null;
				OrganDiagCancerOutsideTbl orgDiaCanBean	=	null; 
				OrganTreatIndexCancerTbl	orgTreatIndBean	=	null;
				OrganPatientCoMorbidTbl	orgComorbidBean	=	null;
				
				UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy						=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				long serverTime 					=	System.currentTimeMillis(); 
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				
				int presentingComplaints =0;
				int pastHistory =10;
				int diagnosisCancerOutSide =0;
				int treatmentCancerOutSide =0;
				int familyHistory =10;
				int comorbidConditions =10;
				int lifestylHabits =10;
				int menstrualHistory =0;
				int generalExamination =0;
				String obstreticHistoryVal	=	"";
				String menstrualHistoryVal	=	"";
				if(request.getParameterValues("menstrualHistory")!=null && !request.getParameterValues("menstrualHistory").equals("")){
					String menstrualValues[] 									=	request.getParameterValues("menstrualHistory");
					if(menstrualValues.length>0){
						for(int j=0;j<menstrualValues.length;j++){
							if(j<menstrualValues.length){
								menstrualHistoryVal	=	menstrualHistoryVal.concat(menstrualValues[j]).concat(",");
							}
						}  
					}
				}
				if(request.getParameterValues("obstreticHistory")!=null && !request.getParameterValues("obstreticHistory").equals("")){
					String obstreticValues[] 									=	request.getParameterValues("obstreticHistory");
					if(obstreticValues.length>0){
						for(int j=0;j<obstreticValues.length;j++){
							if(j<obstreticValues.length){
								obstreticHistoryVal	=	obstreticHistoryVal.concat(obstreticValues[j]).concat(",");
							}
						}  
					}
				}
				PatientInitialAssesmentTbl patIniTbl = new PatientInitialAssesmentTbl();
				if(request.getParameter("patId")!=null && !request.getParameter("patId").equals("")){
					patBean	=	new PatientDetailsTbl();
					patBean.setPatientId(request.getParameter("patId"));
					patientid = request.getParameter("patId");
				}
				if(request.getParameter("patientCheck")!=null && !request.getParameter("patientCheck").equals("")){
					patIniTbl.setHistoryFrom("0");
				}
				if(request.getParameter("otherCheck")!=null && !request.getParameter("otherCheck").equals("")){
					patIniTbl.setHistoryFrom("1");
					if(request.getParameter("otherVal")!=null && !request.getParameter("otherVal").equals("")){
						patIniTbl.setHistoryRemarks(request.getParameter("otherVal"));
					}
				}
				if(request.getParameter("reasonCheck")!=null && !request.getParameter("reasonCheck").equals("")){
					patIniTbl.setHistoryFrom("2");
					if(request.getParameter("reasonVal")!=null && !request.getParameter("reasonVal").equals("")){
						patIniTbl.setHistoryRemarks(request.getParameter("reasonVal"));
					}
				}
				if(request.getParameter("neghis")!=null && !request.getParameter("neghis").equals("")){
					patIniTbl.setNegHistory(request.getParameter("neghis"));
				}
				if(request.getParameter("hopi")!=null && !request.getParameter("hopi").equals("")){
					patIniTbl.setHisOfPresentIllnes(request.getParameter("hopi"));
				}
				if(request.getParameter("icdcodeid")!=null && !request.getParameter("icdcodeid").equals("")){
					PatientFinalDignosisTbl patFinDiagIcdsTbl = dao.selectPatFinIcdBean(patientid);
					if(patFinDiagIcdsTbl!=null && !patFinDiagIcdsTbl.equals("")){
						if(request.getParameter("icdcodeid")!=null && !request.getParameter("icdcodeid").equals("")){
							DiagnosisIcdCodesTbl diagIcdTbl = new DiagnosisIcdCodesTbl();
							diagIcdTbl.setIcdcodeid(Integer.parseInt(request.getParameter("icdcodeid")));
							patFinDiagIcdsTbl.setDiagnosisIcdCodesTbl(diagIcdTbl);
						
							if(request.getParameter("tnm")!=null && !request.getParameter("tnm").equals("")){
								patFinDiagIcdsTbl.setTnmstage(request.getParameter("tnm"));
							}
							patFinDiagIcdsTbl.setPatientDetailsTbl(patBean);
							patFinDiagIcdsTbl.setGeneratedTime(resultdate);
							patFinDiagIcdsTbl.setGeneratedBy(genBy);
							util.update(patFinDiagIcdsTbl);
						}
					}
					else{
						PatientFinalDignosisTbl patFinDiagIcdTbl = new PatientFinalDignosisTbl();
						if(request.getParameter("icdcodeid")!=null && !request.getParameter("icdcodeid").equals("")){
							DiagnosisIcdCodesTbl diagIcdTbl = new DiagnosisIcdCodesTbl();
							diagIcdTbl.setIcdcodeid(Integer.parseInt(request.getParameter("icdcodeid")));
							patFinDiagIcdTbl.setDiagnosisIcdCodesTbl(diagIcdTbl);
							if(request.getParameter("tnm")!=null && !request.getParameter("tnm").equals("")){
							patFinDiagIcdTbl.setTnmstage(request.getParameter("tnm"));
						}
						patFinDiagIcdTbl.setPatientDetailsTbl(patBean);
						patFinDiagIcdTbl.setGeneratedTime(resultdate);
						patFinDiagIcdTbl.setGeneratedBy(genBy);
						util.save(patFinDiagIcdTbl);
						}
					}
					}
					if(request.getParameter("hisOfDrugAlrgYes")!=null && !request.getParameter("hisOfDrugAlrgYes").equals("")){
						patIniTbl.setHisOfDrugAlrg(1);
						if(request.getParameter("hisOfDrugAlrgRemarks")!=null && !request.getParameter("hisOfDrugAlrgRemarks").equals("")){
							patIniTbl.setHisOfDrugAlrgRemarks(request.getParameter("hisOfDrugAlrgRemarks"));
						}
					}else if(request.getParameter("hisOfDrugAlrgNo")!=null && !request.getParameter("hisOfDrugAlrgNo").equals("")){
						patIniTbl.setHisOfDrugAlrg(0);
					}
					if(request.getParameter("planOfCare")!=null && !request.getParameter("planOfCare").equals("")){
						patIniTbl.setPlanOfCare(request.getParameter("planOfCare"));
					}
				patIniTbl.setGeneratedBy(genBy);
				patIniTbl.setGeneratedTime(resultdate);
				patIniTbl.setPatientDetailsTbl(patBean);
				patIniTbl.setEmpDetailsTbl(user.getEmpDetailsTbl());
				if(request.getParameter("obstreticHistory")!=null && !request.getParameter("obstreticHistory").equals("") && request.getParameter("obstreticHistory").equals("Others") ){
					if(request.getParameter("remarks1")!=null && !request.getParameter("remarks1").equals("")){
						patIniTbl.setObstetrichistoryremarks(request.getParameter("remarks1"));
					}
				}
				if(menstrualHistoryVal!=null && !menstrualHistoryVal.equals("") && menstrualHistoryVal.contains("1008") ){
					if(request.getParameter("msdescription1")!=null && !request.getParameter("msdescription1").equals("")){
						patIniTbl.setMenstrualhistoryremarks(request.getParameter("msdescription1"));
					}
				}
				
				util.save(patIniTbl);
				
				OrganPatientPastHistoryTbl patPast = new OrganPatientPastHistoryTbl();
				
				if(request.getParameter("pasthis")!=null && !request.getParameter("pasthis").equals("")){
					
					pastHistory =1;
					patPast.setPatientDetailsTbl(patBean);
					patPast.setPatientInitialAssesmentTbl(patIniTbl);
					if(request.getParameter("surgpasttext")!=null && !request.getParameter("surgpasttext").equals("")){
						patPast.setHisSurgeryPast(request.getParameter("surgpasttext"));
					}
					if(request.getParameter("majorsurgpasttext")!=null && !request.getParameter("majorsurgpasttext").equals("")){
						patPast.setHisMajorIllPast(request.getParameter("majorsurgpasttext"));
					}
					if(request.getParameter("complaintspast")!=null && !request.getParameter("complaintspast").equals("")){
						patPast.setHisSimilarComplaintsPast(request.getParameter("complaintspast"));
					}
					if(request.getParameter("pastotherstext")!=null && !request.getParameter("pastotherstext").equals("")){
						patPast.setHisOthersComplaintsPast(request.getParameter("pastotherstext"));
					}
				   util.save(patPast);
				}
				else if(request.getParameter("pasthisno")!=null && !request.getParameter("pasthisno").equals("")){
					pastHistory =0;
				}
				//PRESENTING COMPLAINTS:
				if(request.getParameter("preComp")!=null && !request.getParameter("preComp").equals("")){
					if(request.getParameter("prCmpltsTblLength")!=null && !request.getParameter("prCmpltsTblLength").equals("")){
						presentingComplaints = 1;
						int prCmpltsTblLength=Integer.parseInt(request.getParameter("prCmpltsTblLength"));
						for(int i=1;i<=prCmpltsTblLength;i++){
							orgPreComBean	=	new OrganPresentingComplaintsTbl();
							if(patBean!=null){
								orgPreComBean.setPatientDetailsTbl(patBean);
							}
							orgPreComBean.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("precomplaint"+i)!=null && !request.getParameter("precomplaint"+i).equals("")){
								orgPreComBean.setComplaint(request.getParameter("precomplaint"+i));
							}
							if(request.getParameter("preCmpltsLaterality"+i)!=null && !request.getParameter("preCmpltsLaterality"+i).equals("")){
								orgPreComBean.setLaterality(request.getParameter("preCmpltsLaterality"+i));
							}
							if(request.getParameter("preCmpltsDuration"+i)!=null && !request.getParameter("preCmpltsDuration"+i).equals("")){
								orgPreComBean.setDuration(Integer.parseInt(request.getParameter("preCmpltsDuration"+i)));
							}
							if(request.getParameter("preCmpltsDurationUom"+i)!=null && !request.getParameter("preCmpltsDurationUom"+i).equals("")){
								orgPreComBean.setDurationUom(request.getParameter("preCmpltsDurationUom"+i));
							}
							orgPreComBean.setGeneratedBy(genBy);
							orgPreComBean.setGeneratedDate(resultdate);
							orgPreComBean.setGeneratedTime(resultdate);
							util.save(orgPreComBean);
						}
					}
				}
			
				if(request.getParameter("diaCheck")!=null && !request.getParameter("diaCheck").equals("")){
					if(request.getParameter("diagnosisCancerTblLength")!=null && !request.getParameter("diagnosisCancerTblLength").equals("")){
						diagnosisCancerOutSide =1;
						int diagnosisCancerTblLength=Integer.parseInt(request.getParameter("diagnosisCancerTblLength"));
						for(int i=1;i<=diagnosisCancerTblLength;i++){
							orgDiaCanBean	=	new	OrganDiagCancerOutsideTbl(); 
							if(patBean!=null){
								orgDiaCanBean.setPatientDetailsTbl(patBean);
							}
							orgDiaCanBean.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("diagCanInvestigation"+i)!=null && !request.getParameter("diagCanInvestigation"+i).equals("")){
								orgDiaCanBean.setInvestigation(request.getParameter("diagCanInvestigation"+i));
							}
							if(request.getParameter("diagCanDate"+i)!=null && !request.getParameter("diagCanDate"+i).equals("")){
								orgDiaCanBean.setDiagcancerdate(sdf.parse(request.getParameter("diagCanDate"+i)));
							}
							if(request.getParameter("diagCanImpression"+i)!=null && !request.getParameter("diagCanImpression"+i).equals("")){
								orgDiaCanBean.setImpression(request.getParameter("diagCanImpression"+i));
							}
							if(request.getParameter("diagCanHosOrLab"+i)!=null && !request.getParameter("diagCanHosOrLab"+i).equals("")){
								orgDiaCanBean.setHospitalLaboratory(request.getParameter("diagCanHosOrLab"+i));
							}
							if(request.getParameter("diagCanDescription"+i)!=null && !request.getParameter("diagCanDescription"+i).equals("")){
								orgDiaCanBean.setDescription(request.getParameter("diagCanDescription"+i));
							}
							orgDiaCanBean.setGeneratedBy(genBy);
							orgDiaCanBean.setGeneratedDate(resultdate);
							orgDiaCanBean.setGeneratedTime(resultdate);
							util.save(orgDiaCanBean);
						}
					}
				}
			
				if(request.getParameter("treatCheck")!=null && !request.getParameter("treatCheck").equals("")){
					if(request.getParameter("treatCheckTblLength")!=null && !request.getParameter("treatCheckTblLength").equals("")){
						treatmentCancerOutSide = 1;
						int treatCheckTblLength=Integer.parseInt(request.getParameter("treatCheckTblLength"));
						for(int i=1;i<=treatCheckTblLength;i++){
							orgTreatIndBean	=	new OrganTreatIndexCancerTbl();
							if(patBean!=null){
								orgTreatIndBean.setPatientDetailsTbl(patBean);
							}
							orgTreatIndBean.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("treatmentType"+i)!=null && !request.getParameter("treatmentType"+i).equals("")){
								orgTreatIndBean.setSurgery(request.getParameter("treatmentType"+i));
							}
							if(request.getParameter("treatmentDesc"+i)!=null && !request.getParameter("treatmentDesc"+i).equals("")){
								orgTreatIndBean.setSurgerydesc(request.getParameter("treatmentDesc"+i));
							}
							orgTreatIndBean.setGeneratedBy(genBy);
							orgTreatIndBean.setGeneratedDate(resultdate);
							orgTreatIndBean.setGeneratedTime(resultdate);
							util.save(orgTreatIndBean);
						}
					}
				}
			
				OrganPatientHistoryTbl organPatHisTbl = null;
				if(request.getParameter("famHisCheckno")!=null && !request.getParameter("famHisCheckno").equals("")){
					familyHistory	=	Integer.parseInt(request.getParameter("famHisCheckno"));
				}
				if(request.getParameter("famHisCheck")!=null && !request.getParameter("famHisCheck").equals("")){
					familyHistory	=	Integer.parseInt(request.getParameter("famHisCheck"));
					if(request.getParameter("famHisCheckTblLength")!=null && !request.getParameter("famHisCheckTblLength").equals("")){
						
						int patFamLength=Integer.parseInt(request.getParameter("famHisCheckTblLength"));
						for(int i=1;i<=patFamLength;i++){
							organPatHisTbl	=	new OrganPatientHistoryTbl();
							if(patBean!=null){
								organPatHisTbl.setPatientDetailsTbl(patBean);
							}
							organPatHisTbl.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("relationship"+i)!=null && !request.getParameter("relationship"+i).equals("")){
								organPatHisTbl.setRelationship(request.getParameter("relationship"+i));
							}
							if(request.getParameter("famHisDisease"+i)!=null && !request.getParameter("famHisDisease"+i).equals("")){
								organPatHisTbl.setDisease(request.getParameter("famHisDisease"+i));
							}
							if(request.getParameter("cancerSite"+i)!=null && !request.getParameter("cancerSite"+i).equals("")){
								organPatHisTbl.setCancerSite(request.getParameter("cancerSite"+i));
							}
							if(request.getParameter("famHisAge"+i)!=null && !request.getParameter("famHisAge"+i).equals("")){
								organPatHisTbl.setAgeAtOnsetOfDisease(Integer.parseInt(request.getParameter("famHisAge"+i)));
							}
							if(request.getParameter("famDuration"+i)!=null && !request.getParameter("famDuration"+i).equals("")){
								organPatHisTbl.setDuration(Integer.parseInt(request.getParameter("famDuration"+i)));
							}
							if(request.getParameter("famDuratonUom"+i)!=null && !request.getParameter("famDuratonUom"+i).equals("")){
								organPatHisTbl.setDurationUom(request.getParameter("famDuratonUom"+i));
							}
							if(request.getParameter("famStatus"+i)!=null && !request.getParameter("famStatus"+i).equals("")){
								organPatHisTbl.setStatus(request.getParameter("famStatus"+i));
							}
							if(request.getParameter("caseNo"+i)!=null && !request.getParameter("caseNo"+i).equals("")){
								organPatHisTbl.setCaseNoIfRegAtTmh(request.getParameter("caseNo"+i));
							}
							organPatHisTbl.setGeneratedBy(genBy);
							organPatHisTbl.setGeneratedDate(resultdate);
							organPatHisTbl.setGeneratedTime(resultdate);
							util.save(organPatHisTbl);
						}
					}
				}
				PatientOrgansTbl patOrgTbl = new PatientOrgansTbl();
				
				if(request.getParameter("lhCheckNo")!=null && !request.getParameter("lhCheckNo").equals("")){
					lifestylHabits =Integer.parseInt(request.getParameter("lhCheckNo"));
				}
				OrganPatientLifestyleHistoryTbl  pph 		=	null;
				MasterPersonalHistoryTbl  mph 		=	null;
				if(request.getParameter("lhCheck")!=null && !request.getParameter("lhCheck").equals("")){
					lifestylHabits	=	Integer.parseInt(request.getParameter("lhCheck"));
					patOrgTbl.setLifeStyleTbl(Integer.parseInt(request.getParameter("lhCheck")));
					if(request.getParameter("personaltablelength")!=null && !request.getParameter("personaltablelength").equals("")){
						int patFamLength=Integer.parseInt(request.getParameter("personaltablelength"));
						for(int i=1;i<=patFamLength;i++){
							log.info("------------:  start method in saving  Personal History ---------------");
							pph = new OrganPatientLifestyleHistoryTbl();
							pph.setPatientDetailsTbl(patBean);
							pph.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("hpersonalHistorys"+i)!=null && !request.getParameter("hpersonalHistorys"+i).equals("")){
								mph	=	new MasterPersonalHistoryTbl();
								mph.setPersonalHistoryId(Integer.parseInt(request.getParameter("hpersonalHistorys"+i)));
							}
							pph.setMasterPersonalHistoryTbl(mph);
							if(request.getParameter("pdescription"+i)!=null && !request.getParameter("pdescription"+i).equals("")){
								pph.setDescription(request.getParameter("pdescription"+i));
							}
							pph.setGeneratedDate(resultdate);
							pph.setGeneratedBy(genBy);
							util.save(pph);
						}
					}
				}	
				if(request.getParameter("lhCheckNo")!=null && !request.getParameter("lhCheckNo").equals("")){
					patOrgTbl.setLifeStyleTbl(Integer.parseInt(request.getParameter("lhCheckNo")));
				}
				
				if(menstrualHistoryVal!=null && !menstrualHistoryVal.equals("") && menstrualHistoryVal.contains("1001") && request.getParameter("menstrualHistoryStatus")!=null && !request.getParameter("menstrualHistoryStatus").equals("")){
					OrganPatMenstrualHistoryTbl orgPatMensTbl = new OrganPatMenstrualHistoryTbl();
					orgPatMensTbl.setMenstrualstatus(request.getParameter("menstrualHistoryStatus"));
					if(request.getParameter("lmpDate")!=null && !request.getParameter("lmpDate").equals("")){
						orgPatMensTbl.setLumpdate(sdf.parse(request.getParameter("lmpDate")));
					}
					if(request.getParameter("ageAtMenarche")!=null && !request.getParameter("ageAtMenarche").equals("")){
						orgPatMensTbl.setAgeatmenarche(Integer.parseInt(request.getParameter("ageAtMenarche")));
					}
					if(request.getParameter("ageAtMenopause")!=null && !request.getParameter("ageAtMenopause").equals("")){
						orgPatMensTbl.setAgeAtMenoPause(Integer.parseInt(request.getParameter("ageAtMenopause")));
					}
					orgPatMensTbl.setPatientDetailsTbl(patBean);
					orgPatMensTbl.setPatientInitialAssesmentTbl(patIniTbl);
					orgPatMensTbl.setGeneratedBy(genBy);
					orgPatMensTbl.setGeneratedTime(resultdate);
					util.save(orgPatMensTbl);
				}
				if(menstrualHistoryVal!=null && !menstrualHistoryVal.equals("") && menstrualHistoryVal.contains("1002") && request.getParameter("contraceptionMethod")!=null && !request.getParameter("contraceptionMethod").equals("")){
					OrganPatContraceptionHistoryTbl orgPatConcepTbl = new OrganPatContraceptionHistoryTbl();
					orgPatConcepTbl.setMenstrualstatus(request.getParameter("contraceptionMethod"));
					if(request.getParameter("contraceptionAge")!=null && !request.getParameter("contraceptionAge").equals("")){
						String Age	=	request.getParameter("contraceptionAge");
						if(request.getParameter("contraceptionMM")!=null && !request.getParameter("contraceptionMM").equals("")){
							Age	=	Age.concat(request.getParameter("contraceptionMM"));
						}
						orgPatConcepTbl.setAgeatmenarche(Integer.parseInt(request.getParameter("contraceptionAge")));
					}
					if(request.getParameter("contraceptionMM")!=null && !request.getParameter("contraceptionMM").equals("")){
						orgPatConcepTbl.setDurationUom(request.getParameter("contraceptionMM"));
					}
					if(request.getParameter("contraceptionDesc")!=null && !request.getParameter("contraceptionDesc").equals("")){
						orgPatConcepTbl.setContraceptionDesc(request.getParameter("contraceptionDesc"));
					}
					orgPatConcepTbl.setPatientDetailsTbl(patBean);
					orgPatConcepTbl.setPatientInitialAssesmentTbl(patIniTbl);
					orgPatConcepTbl.setGeneratedBy(genBy);
					orgPatConcepTbl.setGeneratedTime(resultdate);
					util.save(orgPatConcepTbl);
				}
				if(request.getParameter("tblHrtTablelength")!=null && !request.getParameter("tblHrtTablelength").equals("")){
					int hrtTblLength=Integer.parseInt(request.getParameter("tblHrtTablelength"));
					for(int i=1;i<=hrtTblLength;i++){
						
						OrganPatHrtHistoryTbl orgHrtTbl = new OrganPatHrtHistoryTbl();
						if(request.getParameter("hormone"+i)!=null && !request.getParameter("hormone"+i).equals("")){
							orgHrtTbl.setHormone(request.getParameter("hormone"+i));
						}
						if(request.getParameter("hrtfromDate"+i)!=null && !request.getParameter("hrtfromDate"+i).equals("")){
							SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
							String inputText = (request.getParameter("hrtfromDate"+i));
							Date date = sdf4.parse(inputText);
							orgHrtTbl.setFrom(date);
						}
						if(request.getParameter("hrttoDate"+i)!=null && !request.getParameter("hrttoDate"+i).equals("")){
							SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
							String inputText = (request.getParameter("hrttoDate"+i));;
							Date date = sdf4.parse(inputText);
							orgHrtTbl.setTo(date);
						}
						if(request.getParameter("hrtrouteOfAdmin"+i)!=null && !request.getParameter("hrtrouteOfAdmin"+i).equals("")){
							orgHrtTbl.setRouteofadmin(request.getParameter("hrtrouteOfAdmin"+i));
						}
						if(request.getParameter("hrtindexCancer"+i)!=null && !request.getParameter("hrtindexCancer"+i).equals("")){
							orgHrtTbl.setForindexcancer(request.getParameter("hrtindexCancer"+i));
						}
						orgHrtTbl.setPatientDetailsTbl(patBean);
						orgHrtTbl.setPatientInitialAssesmentTbl(patIniTbl);
						orgHrtTbl.setGeneratedBy(genBy);
						orgHrtTbl.setGeneratedTime(resultdate);
						util.save(orgHrtTbl);
					}
				}
				
				OrganPatObstetricHistoryTbl orgObsTbl = new OrganPatObstetricHistoryTbl();
				
				if(obstreticHistoryVal!=null && !obstreticHistoryVal.equals("") && obstreticHistoryVal.contains("Obstetric History Details") ){
					if(request.getParameter("gravida")!=null && !request.getParameter("gravida").equals("")){
					orgObsTbl.setGravida(request.getParameter("gravida"));
					}
					if(request.getParameter("para")!=null && !request.getParameter("para").equals("")){
						orgObsTbl.setPara(request.getParameter("para"));
					}
					if(request.getParameter("abortions")!=null && !request.getParameter("abortions").equals("")){
						orgObsTbl.setAbortions(Integer.parseInt(request.getParameter("abortions")));
					}
					if(request.getParameter("children")!=null && !request.getParameter("children").equals("")){
						orgObsTbl.setChildren(Integer.parseInt(request.getParameter("children")));
					}
					if(request.getParameter("pregnant")!=null && !request.getParameter("pregnant").equals("")){
						orgObsTbl.setPregnant(request.getParameter("pregnant"));
					}
					if(request.getParameter("Lactating")!=null && !request.getParameter("Lactating").equals("")){
						orgObsTbl.setLactating(request.getParameter("Lactating"));
					}
					if(request.getParameter("ageatfirst")!=null && !request.getParameter("ageatfirst").equals("")){
						orgObsTbl.setAgeatfirstdelivery(Integer.parseInt(request.getParameter("ageatfirst")));
					}
					if(request.getParameter("ageatlast")!=null && !request.getParameter("ageatlast").equals("")){
						orgObsTbl.setAgeatlastdelivery(Integer.parseInt(request.getParameter("ageatlast")));
					}
					if(request.getParameter("breastfeeding")!=null && !request.getParameter("breastfeeding").equals("")){
						orgObsTbl.setBreastfeeding(request.getParameter("breastfeeding"));
					}
					if(request.getParameter("durationobstetric")!=null && !request.getParameter("durationobstetric").equals("")){
						orgObsTbl.setDuration(Integer.parseInt(request.getParameter("durationobstetric")));
					}
					if(request.getParameter("durationobstetricMM")!=null && !request.getParameter("durationobstetricMM").equals("")){
						orgObsTbl.setDurationUom(request.getParameter("durationobstetricMM"));
					}
					if(request.getParameter("molarpregnancy")!=null && !request.getParameter("molarpregnancy").equals("")){
						orgObsTbl.setMolarpregnancy(request.getParameter("molarpregnancy"));
					}
					orgObsTbl.setPatientDetailsTbl(patBean);
					orgObsTbl.setPatientInitialAssesmentTbl(patIniTbl);
					orgObsTbl.setGeneratedBy(genBy);
					orgObsTbl.setGeneratedTime(resultdate);
					util.save(orgObsTbl);
				}
			
				if(request.getParameter("coMorCheckNo")!=null && !request.getParameter("coMorCheckNo").equals("")){
					comorbidConditions =Integer.parseInt(request.getParameter("coMorCheckNo"));
				}
				if(request.getParameter("coMorCheck")!=null && !request.getParameter("coMorCheck").equals("")){
					if(request.getParameter("coMorCheckTblLength")!=null && !request.getParameter("coMorCheckTblLength").equals("")){
						comorbidConditions =1;
						int coMorCheckTblLength=Integer.parseInt(request.getParameter("coMorCheckTblLength"));
						for(int i=1;i<=coMorCheckTblLength;i++){
							orgComorbidBean	=	new OrganPatientCoMorbidTbl();
							if(patBean!=null){
								orgComorbidBean.setPatientDetailsTbl(patBean);
							}
							orgComorbidBean.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("comorbidConditionInCon"+i)!=null && !request.getParameter("comorbidConditionInCon"+i).equals("")){
								orgComorbidBean.setCondition(request.getParameter("comorbidConditionInCon"+i));
							}
							if(request.getParameter("comorbidAgeInCon"+i)!=null && !request.getParameter("comorbidAgeInCon"+i).equals("")){
								orgComorbidBean.setAgeOnsetDisease(Integer.parseInt(request.getParameter("comorbidAgeInCon"+i)));
							}
							if(request.getParameter("cormorbidDurationInCon"+i)!=null && !request.getParameter("cormorbidDurationInCon"+i).equals("")){
								orgComorbidBean.setDuration(Integer.parseInt(request.getParameter("cormorbidDurationInCon"+i)));
							}
							if(request.getParameter("cormorbidDurationUomInCon"+i)!=null && !request.getParameter("cormorbidDurationUomInCon"+i).equals("")){
								orgComorbidBean.setDurationUom(request.getParameter("cormorbidDurationUomInCon"+i));
							}
							if(request.getParameter("cormorbidDetailsInCon"+i)!=null && !request.getParameter("cormorbidDetailsInCon"+i).equals("")){
								orgComorbidBean.setDetailsTreatement(request.getParameter("cormorbidDetailsInCon"+i));
							}
							orgComorbidBean.setGeneratedBy(genBy);
							orgComorbidBean.setGeneratedTime(resultdate);
							util.save(orgComorbidBean);
						}
					}
				}
				if(request.getParameter("genExaCheck")!=null && !request.getParameter("genExaCheck").equals("")){
					generalExamination =1;

					OrganPatientGeneralExaminationTbl bean		=	new OrganPatientGeneralExaminationTbl();
					String fromHour	=	"";
					String fromMin	=	"";
					bean.setPatientInitialAssesmentTbl(patIniTbl);
					bean.setPatientDetailsTbl(patBean);
					if(request.getParameter("generalCondition")!=null && !request.getParameter("generalCondition").equals("")){
						bean.setGeneralcondition(request.getParameter("generalCondition"));
					}
					if(request.getParameter("date")!=null && !request.getParameter("date").equalsIgnoreCase("")){
						Date converteddate=util.convertStringToDateFormat(request.getParameter("date"));
						bean.setVitalDate(converteddate);
					}else {
						bean.setVitalDate(null);
					}
					
					if(request.getParameter("hh")!= null && request.getParameter("hh")!= "") {
						log.info("formHours           : "+request.getParameter("hh"));
						fromHour 					= 	request.getParameter("hh");
						bean.setVitalTime(fromHour);
						if (request.getParameter("mm") != null && request.getParameter("mm")!= "") {
							fromMin 					=	request.getParameter("mm");
							bean.setVitalTime(fromHour.concat(":").concat(fromMin));
							log.info("from min             : "+fromMin);
						} else {
							fromMin 					=	"0";
						}
					} 
					if(request.getParameter("heartRate")!=null && !request.getParameter("heartRate").equalsIgnoreCase("")){
						bean.setHeartRate(request.getParameter("heartRate"));
					}else{
						bean.setHeartRate(null);
					}
					
					if(request.getParameter("temperatureFrom")!=null && !request.getParameter("temperatureFrom").equalsIgnoreCase("")){
						bean.setTemperatureFrom(request.getParameter("temperatureFrom"));
					}else{
						bean.setTemperatureFrom(null);
					}
					
					if(request.getParameter("heightFeet")!=null && !request.getParameter("heightFeet").equalsIgnoreCase("")){
						bean.setHeightFeet(Double.parseDouble(request.getParameter("heightFeet")));
					}else{
						bean.setHeightFeet(null);
					}
					
					if(request.getParameter("heightInches")!=null && !request.getParameter("heightInches").equalsIgnoreCase("")){
						bean.setHeightInches(Double.parseDouble(request.getParameter("heightInches")));
					}else{
						bean.setHeightInches(null);
					}
					
					if(request.getParameter("weightPounds")!=null && !request.getParameter("weightPounds").equalsIgnoreCase("")){
						bean.setWeightPounds(Double.parseDouble(request.getParameter("weightPounds")));
					}else{
						bean.setWeightPounds(null);
					}
					
					if(request.getParameter("temperatureF")!=null && !request.getParameter("temperatureF").equalsIgnoreCase("")){
						bean.setTemperature(Double.parseDouble(request.getParameter("temperatureF")));
					}else{
						bean.setTemperature(null);
					}
					
					if(request.getParameter("respiration")!=null && !request.getParameter("respiration").equalsIgnoreCase("")){
						bean. setRespiratoryRate(request.getParameter("respiration"));
					}else{
						bean. setRespiratoryRate(null);
					}
					
					if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equalsIgnoreCase("")){
						bean.setSpo(Double.parseDouble(request.getParameter("spo2")));
					}else {
						bean.setSpo(null);
					}
					
					if(request.getParameter("height")!=null && !request.getParameter("height").equals("")){
						bean.setHeight(Double.parseDouble((request.getParameter("height"))));
					}
					if(request.getParameter("weight")!=null && !request.getParameter("weight").equals("")){
						bean.setWeight(Double.parseDouble(request.getParameter("weight")));
					}
					
					if(request.getParameter("bmi")!=null && !request.getParameter("bmi").equals("")){
						bean.setBmi(Double.parseDouble(request.getParameter("bmi")));
					}
					
					if(request.getParameter("painScore")!=null && !request.getParameter("painScore").equalsIgnoreCase("")){
						bean.setPainScore(request.getParameter("painScore"));
					}else{
						bean.setPainScore(null);
					}
					
					if(request.getParameter("bloodPressureSBP")!=null && !request.getParameter("bloodPressureSBP").equalsIgnoreCase("")){
						bean. setBpSbp(Double.parseDouble(request.getParameter("bloodPressureSBP")));
					}else{
						bean. setBpSbp(null);
					}
					
					if(request.getParameter("bloodPressureDBP")!=null && !request.getParameter("bloodPressureDBP").equalsIgnoreCase("")){
						bean.setBpDbp(Double.parseDouble(request.getParameter("bloodPressureDBP")));
					}else{
						bean.setBpDbp(null);
					}
					
					if(request.getParameter("comments")!=null && !request.getParameter("comments").equalsIgnoreCase("")){
						bean.setComments(request.getParameter("comments"));
					}else{
						bean.setComments(null);
					}
					
					if(request.getParameter("pallor")!=null && !request.getParameter("pallor").equals("")){
						bean.setPallor(request.getParameter("pallor"));
					}else{
						bean.setPallor(null);
					}
					
					if(request.getParameter("icterus")!=null && !request.getParameter("icterus").equals("")){
						bean.setIcterus(request.getParameter("icterus"));
					}else{
						bean.setIcterus(null);
					}
					
					if(request.getParameter("cyanosis")!=null && !request.getParameter("cyanosis").equals("")){
						bean.setCyanosis(request.getParameter("cyanosis"));
					}else{
						bean.setCyanosis(null);
					}

					if(request.getParameter("clubbing")!=null && !request.getParameter("clubbing").equals("")){
						bean.setClubbing(request.getParameter("clubbing"));
					}else{
						bean.setClubbing(null);
					}
					
					if(request.getParameter("oedema")!=null && !request.getParameter("oedema").equals("")){
						bean.setOedema(request.getParameter("oedema"));
					}else{
						bean.setOedema(null);
					}
					
					if(request.getParameter("obesity")!=null && !request.getParameter("obesity").equals("")){
						bean.setObesity(request.getParameter("obesity"));
					}else{
						bean.setObesity(null);
					}
					
					if(request.getParameter("purpura")!=null && !request.getParameter("purpura").equals("")){
						bean.setPurpura(request.getParameter("purpura"));
					}else{
						bean.setPurpura(null);
					}
					
					if(request.getParameter("nutrition")!=null && !request.getParameter("nutrition").equals("")){
						bean.setNutrition(request.getParameter("nutrition"));
					}else{
						bean.setNutrition(null);
					}

					if(request.getParameter("hydration")!=null && !request.getParameter("hydration").equals("")){
						bean.setHydration(request.getParameter("hydration"));
					}else{
						bean.setHydration(null);
					}
					
					if(request.getParameter("ecogId")!=null && !request.getParameter("ecogId").equals("")){
						MasterEcogTbl ecog = new MasterEcogTbl();
						ecog.setEcogId(Long.parseLong(request.getParameter("ecogId")));
						bean.setMasterEcogTbl(ecog);
					}else{
					}
					bean.setGeneratedBy(genBy);
					bean.setGeneratedDate(resultdate);
					bean.setGeneratedTime(resultdate);
					util.save(bean);
				}
				
				
				
				int abdominalExamTbl=0;
				int headneckExamTbl = 0;
				int neurologicalExamTbl =0;
			
				patOrgTbl.setPatientDetailsTbl(patBean);
				patOrgTbl.setPatientInitialAssesmentTbl(patIniTbl);
				
				if(request.getParameter("bonesoft")!=null && !request.getParameter("bonesoft").equals("")){
					int regrows = 0;
					patOrgTbl.setBonesOfTbl(Integer.parseInt(request.getParameter("bonesoft")));
					if(request.getParameter("boneSoftTblLength")!=null && !request.getParameter("boneSoftTblLength").equals("")){
						regrows	=	Integer.parseInt(request.getParameter("boneSoftTblLength"));
					
					}
					OrganPatBoneSoftExamTbl	orgBonesoft	=	null;
					for(int i=1;i<=regrows;i++){
						log.info("------------:  start  boneSoftTblLength ---------------");
						orgBonesoft = new OrganPatBoneSoftExamTbl();
						orgBonesoft.setPatientDetailsTbl(patBean);
						orgBonesoft.setPatientInitialAssesmentTbl(patIniTbl);
						if(request.getParameter("bonesoftSite"+i)!=null && !request.getParameter("bonesoftSite"+i).equals("")){
							orgBonesoft.setSite(request.getParameter("bonesoftSite"+i));
						}
						if(request.getParameter("bonesoftLaterality"+i)!=null && !request.getParameter("bonesoftLaterality"+i).equals("")){
							orgBonesoft.setLaterality(request.getParameter("bonesoftLaterality"+i));
						}
						if(request.getParameter("bonesoftSize"+i)!=null && !request.getParameter("bonesoftSize"+i).equals("")){
							orgBonesoft.setSize(request.getParameter("bonesoftSize"+i));
						}
						if(request.getParameter("bonesoftTypeofgrowth"+i)!=null && !request.getParameter("bonesoftTypeofgrowth"+i).equals("")){
							orgBonesoft.setTypeOfGrowth(request.getParameter("bonesoftTypeofgrowth"+i));
						}
						if(request.getParameter("bonesoftConsistency"+i)!=null && !request.getParameter("bonesoftConsistency"+i).equals("")){
							orgBonesoft.setConsistency(request.getParameter("bonesoftConsistency"+i));
						}
						if(request.getParameter("bonesoftMargins"+i)!=null && !request.getParameter("bonesoftMargins"+i).equals("")){
							orgBonesoft.setMargins(request.getParameter("bonesoftMargins"+i));
						}
						if(request.getParameter("boneskin"+i)!=null && !request.getParameter("boneskin"+i).equals("")){
							orgBonesoft.setSkin(request.getParameter("boneskin"+i));
						}
						if(request.getParameter("bonesoftVasularityoflimb"+i)!=null && !request.getParameter("bonesoftVasularityoflimb"+i).equals("")){
							orgBonesoft.setVascularity(request.getParameter("bonesoftVasularityoflimb"+i));
						}
						if(request.getParameter("bonesoftNeurasurgicaloflimb"+i)!=null && !request.getParameter("bonesoftNeurasurgicaloflimb"+i).equals("")){
							orgBonesoft.setNeurodeficiet(request.getParameter("bonesoftNeurasurgicaloflimb"+i));
						}
						if(request.getParameter("bonemobility"+i)!=null && !request.getParameter("bonemobility"+i).equals("")){
							orgBonesoft.setMobility(request.getParameter("bonemobility"+i));
						}
						if(request.getParameter("bonesoftJointinvolve"+i)!=null && !request.getParameter("bonesoftJointinvolve"+i).equals("")){
							orgBonesoft.setJoint(request.getParameter("bonesoftJointinvolve"+i));
						}
						if(request.getParameter("bonesoftFractures"+i)!=null && !request.getParameter("bonesoftFractures"+i).equals("")){
							orgBonesoft.setFracture(request.getParameter("bonesoftFractures"+i));
						}
						orgBonesoft.setGeneratedBy(genBy);
						orgBonesoft.setGeneratedTime(resultdate);
						util.save(orgBonesoft);
						
					}
				}
				
				if(request.getParameter("bonesoftAbsent")!=null && !request.getParameter("bonesoftAbsent").equals("")){
					patOrgTbl.setBonesOfTbl(Integer.parseInt(request.getParameter("bonesoftAbsent")));
				}
				if(request.getParameter("bonesoftmornormal")!=null && !request.getParameter("bonesoftmornormal").equals("")){
					patOrgTbl.setBonesOfTbl(Integer.parseInt(request.getParameter("bonesoftmornormal")));
				}
				
				OrganPatientLeftBreastTbl orgLeftTbl = null;
				if(request.getParameter("organleftbreast")!=null && !request.getParameter("organleftbreast").equals("")){
					orgLeftTbl = new OrganPatientLeftBreastTbl();
					orgLeftTbl.setPatientDetailsTbl(patBean);
					orgLeftTbl.setPatientInitialAssesmentTbl(patIniTbl);
					patOrgTbl.setLeftBreastTbl(Integer.parseInt(request.getParameter("organleftbreast")));
					Integer leftnormal = 0;
					if(request.getParameter("leftbreastnormal")!=null && !request.getParameter("leftbreastnormal").equals("")){
						orgLeftTbl.setNormal(Integer.parseInt(request.getParameter("leftbreastnormal")));
						leftnormal = 0;
					}
					if(request.getParameter("leftbreastabnormal")!=null && !request.getParameter("leftbreastabnormal").equals("")){
						orgLeftTbl.setNormal(Integer.parseInt(request.getParameter("leftbreastabnormal")));
						leftnormal =1;
					}
					if(leftnormal==1){
					if(request.getParameter("leftbreastlump")!=null && !request.getParameter("leftbreastlump").equals("")){
						orgLeftTbl.setLump(Integer.parseInt(request.getParameter("leftbreastlump")));
						OrganPatientLeftBreastLumpTbl orgLeftLumpTbl = null;
					
						int regrows = 0;
						if(request.getParameter("lumpLeftBreastTblLength")!=null && !request.getParameter("lumpLeftBreastTblLength").equals("")){
							regrows	=	Integer.parseInt(request.getParameter("lumpLeftBreastTblLength"));
						}
						for(int i=1;i<=regrows;i++){
							log.info("------------:  start    method in saving Obstretic History  ---------------");
							orgLeftLumpTbl = new OrganPatientLeftBreastLumpTbl();
							orgLeftLumpTbl.setPatientDetailsTbl(patBean);
							orgLeftLumpTbl.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("leftlumpsize"+i)!=null && !request.getParameter("leftlumpsize"+i).equals("")){
								orgLeftLumpTbl.setLumpSize(request.getParameter("leftlumpsize"+i));
							}
							if(request.getParameter("leftlumpquadrant"+i)!=null && !request.getParameter("leftlumpquadrant"+i).equals("")){
								orgLeftLumpTbl.setLumpQuadrant(request.getParameter("leftlumpquadrant"+i));
							}
							if(request.getParameter("leftlumpconsistency"+i)!=null && !request.getParameter("leftlumpconsistency"+i).equals("")){
								orgLeftLumpTbl.setLumpConsistency(request.getParameter("leftlumpconsistency"+i));
							}
							if(request.getParameter("leftlumpmobility"+i)!=null && !request.getParameter("leftlumpmobility"+i).equals("")){
								orgLeftLumpTbl.setLumpMobility(request.getParameter("leftlumpmobility"+i));
							}
							if(request.getParameter("leftlumpskin"+i)!=null && !request.getParameter("leftlumpskin"+i).equals("")){
								orgLeftLumpTbl.setLumpSkin(request.getParameter("leftlumpskin"+i));
							}
							if(request.getParameter("leftlumpnipplecomplex"+i)!=null && !request.getParameter("leftlumpnipplecomplex"+i).equals("")){
								orgLeftLumpTbl.setLumpNippleAreolarComplex(request.getParameter("leftlumpnipplecomplex"+i));
							}
							if(request.getParameter("leftlumpremarks"+i)!=null && !request.getParameter("leftlumpremarks"+i).equals("")){
								orgLeftLumpTbl.setLumpRemarks(request.getParameter("leftlumpremarks"+i));
							}
							orgLeftLumpTbl.setGeneratedBy(genBy);
							orgLeftLumpTbl.setGeneratedTime(resultdate);
							util.save(orgLeftLumpTbl);
						
						}
					}
					if(request.getParameter("leftbreastnipple")!=null && !request.getParameter("leftbreastnipple").equals("")){
						OrganLeftNippleDischargeTbl orgLftNipTbl = new OrganLeftNippleDischargeTbl();
						orgLftNipTbl.setPatientDetailsTbl(patBean);
						orgLftNipTbl.setPatientInitialAssesmentTbl(patIniTbl);
						orgLeftTbl.setNippleDischarge(Integer.parseInt(request.getParameter("leftbreastnipple")));
						
						if(request.getParameter("leftbreastserous")!=null && !request.getParameter("leftbreastserous").equals("")){
							orgLftNipTbl.setSerous(Integer.parseInt(request.getParameter("leftbreastserous")));
						}
						if(request.getParameter("leftbreastgrumous")!=null && !request.getParameter("leftbreastgrumous").equals("")){
							orgLftNipTbl.setGrumous(Integer.parseInt(request.getParameter("leftbreastgrumous")));
						}
						if(request.getParameter("leftbreastbloodstaned")!=null && !request.getParameter("leftbreastbloodstaned").equals("")){
							orgLftNipTbl.setBloodStained(Integer.parseInt(request.getParameter("leftbreastbloodstaned")));
						}
						if(request.getParameter("leftbreastsingle")!=null && !request.getParameter("leftbreastsingle").equals("")){
							orgLftNipTbl.setSingle(Integer.parseInt(request.getParameter("leftbreastsingle")));
						}
						if(request.getParameter("leftbreastmultiple")!=null && !request.getParameter("leftbreastmultiple").equals("")){
							orgLftNipTbl.setMultiple(Integer.parseInt(request.getParameter("leftbreastmultiple")));
						}
						if(request.getParameter("leftbreastsingletextremarks")!=null && !request.getParameter("leftbreastsingletextremarks").equals("")){
							orgLftNipTbl.setSingleRemarks(request.getParameter("leftbreastsingletextremarks"));
						}
						if(request.getParameter("leftbreastmultipletextremarks")!=null && !request.getParameter("leftbreastmultipletextremarks").equals("")){
							orgLftNipTbl.setMultipleRemarks(request.getParameter("leftbreastmultipletextremarks"));
						}
						orgLftNipTbl.setGeneratedTime(resultdate);
						orgLftNipTbl.setGeneratedBy(genBy);
						util.save(orgLftNipTbl);
					}
					if(request.getParameter("leftbreastpain")!=null && !request.getParameter("leftbreastpain").equals("")){
						orgLeftTbl.setPain(Integer.parseInt(request.getParameter("leftbreastpain")));
						if(request.getParameter("leftbreastcyclical")!=null && !request.getParameter("leftbreastcyclical").equals("")){
							orgLeftTbl.setCyclical(Integer.parseInt(request.getParameter("leftbreastcyclical")));
						}
						if(request.getParameter("leftbreastnoncyclical")!=null && !request.getParameter("leftbreastnoncyclical").equals("")){
							orgLeftTbl.setCyclical(Integer.parseInt(request.getParameter("leftbreastnoncyclical")));
							if(request.getParameter("leftbreastduration")!=null && !request.getParameter("leftbreastduration").equals("")){
								orgLeftTbl.setNcDuration(request.getParameter("leftbreastduration"));
							}
							if(request.getParameter("leftbreastuom")!=null && !request.getParameter("leftbreastuom").equals("")){
								orgLeftTbl.setNcUom(request.getParameter("leftbreastuom"));
							}
							if(request.getParameter("leftbreastpainremarks")!=null && !request.getParameter("leftbreastpainremarks").equals("")){
								orgLeftTbl.setNcRemarks(request.getParameter("leftbreastpainremarks"));
							}
						}
					}
				}
					if(request.getParameter("leftbreastnodesNo")!=null && !request.getParameter("leftbreastnodesNo").equals("")){
						orgLeftTbl.setRegionalNodes(Integer.parseInt(request.getParameter("leftbreastnodesNo")));
					}
					if(request.getParameter("leftbreastnodesyes")!=null && !request.getParameter("leftbreastnodesyes").equals("")){
						orgLeftTbl.setRegionalNodes(Integer.parseInt(request.getParameter("leftbreastnodesyes")));
						OrganPatientLeftBreRegiNodesTbl orgPatLeftAxilaTbl = new OrganPatientLeftBreRegiNodesTbl();
						orgPatLeftAxilaTbl.setPatientDetailsTbl(patBean);
						orgPatLeftAxilaTbl.setPatientInitialAssesmentTbl(patIniTbl);
						if(request.getParameter("leftbreastaxila")!=null && !request.getParameter("leftbreastaxila").equals("")){
							orgPatLeftAxilaTbl.setAxilla(Integer.parseInt(request.getParameter("leftbreastaxila")));
							if(request.getParameter("leftbreastaxilasize")!=null && !request.getParameter("leftbreastaxilasize").equals("")){
								orgPatLeftAxilaTbl.setAxillaSize(request.getParameter("leftbreastaxilasize"));
							}
							if(request.getParameter("leftbreastaxilamaltredno")!=null && !request.getParameter("leftbreastaxilamaltredno").equals("")){
								orgPatLeftAxilaTbl.setAxillaMatted(Integer.parseInt(request.getParameter("leftbreastaxilamaltredno")));
							}
							if(request.getParameter("leftbreastaxilamaltredyes")!=null && !request.getParameter("leftbreastaxilamaltredyes").equals("")){
								orgPatLeftAxilaTbl.setAxillaMatted(Integer.parseInt(request.getParameter("leftbreastaxilamaltredyes")));
							}
							if(request.getParameter("leftbreastaxilamobileyes")!=null && !request.getParameter("leftbreastaxilamobileyes").equals("")){
								orgPatLeftAxilaTbl.setAxillaMobile(Integer.parseInt(request.getParameter("leftbreastaxilamobileyes")));
							}
							if(request.getParameter("leftbreastaxilamobileno")!=null && !request.getParameter("leftbreastaxilamobileno").equals("")){
								orgPatLeftAxilaTbl.setAxillaMobile(Integer.parseInt(request.getParameter("leftbreastaxilamobileno")));
							}
							if(request.getParameter("leftbreastaxilaremarks")!=null && !request.getParameter("leftbreastaxilaremarks").equals("")){
								orgPatLeftAxilaTbl.setAxillaRemarks(request.getParameter("leftbreastaxilaremarks"));
							}
						}
						if(request.getParameter("leftbreastsupramicular")!=null && !request.getParameter("leftbreastsupramicular").equals("")){
							orgPatLeftAxilaTbl.setSupraClavicular(Integer.parseInt(request.getParameter("leftbreastsupramicular")));
							if(request.getParameter("leftbreastsuprasize")!=null && !request.getParameter("leftbreastsuprasize").equals("")){
								orgPatLeftAxilaTbl.setSupraClavicularSize(request.getParameter("leftbreastsuprasize"));
							}
							if(request.getParameter("leftbreastsupraremarks")!=null && !request.getParameter("leftbreastsupraremarks").equals("")){
								orgPatLeftAxilaTbl.setSupraClavicularRemarks(request.getParameter("leftbreastsupraremarks"));
							}
						}
						if(request.getParameter("leftbreastcervical")!=null && !request.getParameter("leftbreastcervical").equals("")){
							orgPatLeftAxilaTbl.setCervical(Integer.parseInt(request.getParameter("leftbreastcervical")));
							if(request.getParameter("leftbreastcervicalsize")!=null && !request.getParameter("leftbreastcervicalsize").equals("")){
								orgPatLeftAxilaTbl.setCervicalSize(request.getParameter("leftbreastcervicalsize"));
							}
							if(request.getParameter("leftbreastcervicalremarks")!=null && !request.getParameter("leftbreastcervicalremarks").equals("")){
								orgPatLeftAxilaTbl.setCervicalRemarks(request.getParameter("leftbreastcervicalremarks"));
							}
						}
						if(request.getParameter("leftbreastmammay")!=null && !request.getParameter("leftbreastmammay").equals("")){
							orgPatLeftAxilaTbl.setInternalMammary(Integer.parseInt(request.getParameter("leftbreastmammay")));
							if(request.getParameter("leftbreastmammayremarks")!=null && !request.getParameter("leftbreastmammayremarks").equals("")){
								orgPatLeftAxilaTbl.setInternalMammaryRemarks(request.getParameter("leftbreastmammayremarks"));
							}
						}
						if(request.getParameter("leftbreastothers")!=null && !request.getParameter("leftbreastothers").equals("")){
							orgPatLeftAxilaTbl.setOthers(Integer.parseInt(request.getParameter("leftbreastothers")));
							if(request.getParameter("leftbreastregothremarks")!=null && !request.getParameter("leftbreastregothremarks").equals("")){
								orgPatLeftAxilaTbl.setOthersRemarks(request.getParameter("leftbreastregothremarks"));
							}
						}
						orgPatLeftAxilaTbl.setGeneratedBy(genBy);
						orgPatLeftAxilaTbl.setGeneratedTime(resultdate);
						util.save(orgPatLeftAxilaTbl);
					}
					util.save(orgLeftTbl);
					
				}
				
				OrganPatientRightBreastTbl orgRightTbl = null;
				if(request.getParameter("organrightbreast")!=null && !request.getParameter("organrightbreast").equals("")){
					orgRightTbl = new OrganPatientRightBreastTbl();
					orgRightTbl.setPatientDetailsTbl(patBean);
					patOrgTbl.setRightBreastTbl(Integer.parseInt(request.getParameter("organrightbreast")));
					orgRightTbl.setPatientInitialAssesmentTbl(patIniTbl);
					Integer rightnormal =0;
					if(request.getParameter("rightbreastnormal")!=null && !request.getParameter("rightbreastnormal").equals("")){
						orgRightTbl.setNormal(Integer.parseInt(request.getParameter("rightbreastnormal")));
						rightnormal =0;
					}
					if(request.getParameter("rightbreastabnormal")!=null && !request.getParameter("rightbreastabnormal").equals("")){
						orgRightTbl.setNormal(Integer.parseInt(request.getParameter("rightbreastabnormal")));
						rightnormal =1;
					}
					if(rightnormal==1){
						if(request.getParameter("rightbreastnipple")!=null && !request.getParameter("rightbreastnipple").equals("")){
							orgRightTbl.setNippleDischarge(Integer.parseInt(request.getParameter("rightbreastnipple")));
						}
						if(request.getParameter("rightbreastpain")!=null && !request.getParameter("rightbreastpain").equals("")){
							orgRightTbl.setPain(Integer.parseInt(request.getParameter("rightbreastpain")));
						}
					if(request.getParameter("rightbreastLump")!=null && !request.getParameter("rightbreastLump").equals("")){
						orgRightTbl.setLump(Integer.parseInt(request.getParameter("rightbreastLump")));
						OrganPatientRightBreastLumpTbl orgRightLumpTbl = null;
					
						int regrows = 0;
						if(request.getParameter("lumpRightBreastTblLength")!=null && !request.getParameter("lumpRightBreastTblLength").equals("")){
							regrows	=	Integer.parseInt(request.getParameter("lumpRightBreastTblLength"));
						}
						for(int i=1;i<=regrows;i++){
							log.info("------------:  start    method in saving Obstretic History  ---------------");
							orgRightLumpTbl = new OrganPatientRightBreastLumpTbl();
							orgRightLumpTbl.setPatientDetailsTbl(patBean);
							orgRightLumpTbl.setPatientInitialAssesmentTbl(patIniTbl);
							
							if(request.getParameter("lumpRightSize"+i)!=null && !request.getParameter("lumpRightSize"+i).equals("")){
								orgRightLumpTbl.setLumpSize(request.getParameter("lumpRightSize"+i));
							}
							if(request.getParameter("lumpRightQuadrant"+i)!=null && !request.getParameter("lumpRightQuadrant"+i).equals("")){
								orgRightLumpTbl.setLumpQuadrant(request.getParameter("lumpRightQuadrant"+i));
							}
							if(request.getParameter("lumpRightConsistency"+i)!=null && !request.getParameter("lumpRightConsistency"+i).equals("")){
								orgRightLumpTbl.setLumpConsistency(request.getParameter("lumpRightConsistency"+i));
							}
							if(request.getParameter("lumpRightMobility"+i)!=null && !request.getParameter("lumpRightMobility"+i).equals("")){
								orgRightLumpTbl.setLumpMobility(request.getParameter("lumpRightMobility"+i));
							}
							if(request.getParameter("lumpRightSkin"+i)!=null && !request.getParameter("lumpRightSkin"+i).equals("")){
								orgRightLumpTbl.setLumpSkin(request.getParameter("lumpRightSkin"+i));
							}
							if(request.getParameter("lumpRightNipplecomplex"+i)!=null && !request.getParameter("lumpRightNipplecomplex"+i).equals("")){
								orgRightLumpTbl.setLumpNippleAreolarComplex(request.getParameter("lumpRightNipplecomplex"+i));
							}
							if(request.getParameter("lumpRightRemarks"+i)!=null && !request.getParameter("lumpRightRemarks"+i).equals("")){
								orgRightLumpTbl.setLumpRemarks(request.getParameter("lumpRightRemarks"+i));
							}
							orgRightLumpTbl.setGeneratedBy(genBy);
							orgRightLumpTbl.setGeneratedTime(resultdate);
							util.save(orgRightLumpTbl);
							
						}
					}
				}
					if(request.getParameter("rightbreastnipple")!=null && !request.getParameter("rightbreastnipple").equals("")){
						OrganRightNippleDischargeTbl orgRhtNipTbl = new OrganRightNippleDischargeTbl();
						orgRhtNipTbl.setPatientDetailsTbl(patBean);
						orgRhtNipTbl.setPatientInitialAssesmentTbl(patIniTbl);
						
						if(request.getParameter("rightbreastserous")!=null && !request.getParameter("rightbreastserous").equals("")){
							orgRhtNipTbl.setSerous(Integer.parseInt(request.getParameter("rightbreastserous")));
						}
						if(request.getParameter("rightbreastgrumous")!=null && !request.getParameter("rightbreastgrumous").equals("")){
							orgRhtNipTbl.setGrumous(Integer.parseInt(request.getParameter("rightbreastgrumous")));
						}
						if(request.getParameter("rightbreastbloodstaned")!=null && !request.getParameter("rightbreastbloodstaned").equals("")){
							orgRhtNipTbl.setBloodStained(Integer.parseInt(request.getParameter("rightbreastbloodstaned")));
						}
						if(request.getParameter("rightbreastsingle")!=null && !request.getParameter("rightbreastsingle").equals("")){
							orgRhtNipTbl.setSingle(Integer.parseInt(request.getParameter("rightbreastsingle")));
						}
						if(request.getParameter("rightbreastmultiple")!=null && !request.getParameter("rightbreastmultiple").equals("")){
							orgRhtNipTbl.setMultiple(Integer.parseInt(request.getParameter("rightbreastmultiple")));
						}
						if(request.getParameter("rightbreastsingletextremarks")!=null && !request.getParameter("rightbreastsingletextremarks").equals("")){
							orgRhtNipTbl.setSingleRemarks(request.getParameter("rightbreastsingletextremarks"));
						}
						if(request.getParameter("rightbreastmultipletextremarks")!=null && !request.getParameter("rightbreastmultipletextremarks").equals("")){
							orgRhtNipTbl.setMultipleRemarks(request.getParameter("rightbreastmultipletextremarks"));
						}
						orgRhtNipTbl.setGeneratedTime(resultdate);
						orgRhtNipTbl.setGeneratedBy(genBy);
						util.save(orgRhtNipTbl);
					}
					if(request.getParameter("rightbreastpain")!=null && !request.getParameter("rightbreastpain").equals("")){
						orgRightTbl.setPain(Integer.parseInt(request.getParameter("rightbreastpain")));
						if(request.getParameter("rightbreastcyclical")!=null && !request.getParameter("rightbreastcyclical").equals("")){
							orgRightTbl.setCyclical(Integer.parseInt(request.getParameter("rightbreastcyclical")));
						}
						if(request.getParameter("rightbreastnoncyclical")!=null && !request.getParameter("rightbreastnoncyclical").equals("")){
							orgRightTbl.setCyclical(Integer.parseInt(request.getParameter("rightbreastnoncyclical")));
							if(request.getParameter("rightbreastduration")!=null && !request.getParameter("rightbreastduration").equals("")){
								orgRightTbl.setNcDuration(request.getParameter("rightbreastduration"));
							}
							if(request.getParameter("rightbreastuom")!=null && !request.getParameter("rightbreastuom").equals("")){
								orgRightTbl.setNcUom(request.getParameter("rightbreastuom"));
							}
							if(request.getParameter("rightbreastpainremarks")!=null && !request.getParameter("rightbreastpainremarks").equals("")){
								orgRightTbl.setNcRemarks(request.getParameter("rightbreastpainremarks"));
							}
						}
					}
					if(request.getParameter("rightbreastnodesNo")!=null && !request.getParameter("rightbreastnodesNo").equals("")){
						orgRightTbl.setRegionalNodes(Integer.parseInt(request.getParameter("rightbreastnodesNo")));
					}
					if(request.getParameter("rightbreastnodesyes")!=null && !request.getParameter("rightbreastnodesyes").equals("")){
						orgRightTbl.setRegionalNodes(Integer.parseInt(request.getParameter("rightbreastnodesyes")));
						OrganPatientRightBreRegiNodesTbl orgPatRightAxilaTbl = new OrganPatientRightBreRegiNodesTbl();
						orgPatRightAxilaTbl.setPatientDetailsTbl(patBean);
						orgPatRightAxilaTbl.setPatientInitialAssesmentTbl(patIniTbl);
						if(request.getParameter("rightbreastaxila")!=null && !request.getParameter("rightbreastaxila").equals("")){
							orgPatRightAxilaTbl.setAxilla(Integer.parseInt(request.getParameter("rightbreastaxila")));
							if(request.getParameter("rightbreastaxilasize")!=null && !request.getParameter("rightbreastaxilasize").equals("")){
								orgPatRightAxilaTbl.setAxillaSize(request.getParameter("rightbreastaxilasize"));
							}
							if(request.getParameter("rightbreastaxilamaltredno")!=null && !request.getParameter("rightbreastaxilamaltredno").equals("")){
								orgPatRightAxilaTbl.setAxillaMatted(Integer.parseInt(request.getParameter("rightbreastaxilamaltredno")));
							}
							if(request.getParameter("rightbreastaxilamaltredyes")!=null && !request.getParameter("rightbreastaxilamaltredyes").equals("")){
								orgPatRightAxilaTbl.setAxillaMatted(Integer.parseInt(request.getParameter("rightbreastaxilamaltredyes")));
							}
							if(request.getParameter("rightbreastaxilamobileyes")!=null && !request.getParameter("rightbreastaxilamobileyes").equals("")){
								orgPatRightAxilaTbl.setAxillaMobile(Integer.parseInt(request.getParameter("rightbreastaxilamobileyes")));
							}
							if(request.getParameter("rightbreastaxilamobileno")!=null && !request.getParameter("rightbreastaxilamobileno").equals("")){
								orgPatRightAxilaTbl.setAxillaMobile(Integer.parseInt(request.getParameter("rightbreastaxilamobileno")));
							}
							if(request.getParameter("rightbreastaxillaremarks")!=null && !request.getParameter("rightbreastaxillaremarks").equals("")){
								orgPatRightAxilaTbl.setAxillaRemarks(request.getParameter("rightbreastaxillaremarks"));
							}
						}
						if(request.getParameter("rightbreastsupramicular")!=null && !request.getParameter("rightbreastsupramicular").equals("")){
							orgPatRightAxilaTbl.setSupraClavicular(Integer.parseInt(request.getParameter("rightbreastsupramicular")));
							if(request.getParameter("rightbreastsuprasize")!=null && !request.getParameter("rightbreastsuprasize").equals("")){
								orgPatRightAxilaTbl.setSupraClavicularSize(request.getParameter("rightbreastsuprasize"));
							}
							if(request.getParameter("rightbreastsupraremarks")!=null && !request.getParameter("rightbreastsupraremarks").equals("")){
								orgPatRightAxilaTbl.setSupraClavicularRemarks(request.getParameter("rightbreastsupraremarks"));
							}
						}
						if(request.getParameter("rightbreastcervical")!=null && !request.getParameter("rightbreastcervical").equals("")){
							orgPatRightAxilaTbl.setCervical(Integer.parseInt(request.getParameter("rightbreastcervical")));
							if(request.getParameter("rightbreastcervicalsize")!=null && !request.getParameter("rightbreastcervicalsize").equals("")){
								orgPatRightAxilaTbl.setCervicalSize(request.getParameter("rightbreastcervicalsize"));
							}
							if(request.getParameter("rightbreastcervicalremarks")!=null && !request.getParameter("rightbreastcervicalremarks").equals("")){
								orgPatRightAxilaTbl.setCervicalRemarks(request.getParameter("rightbreastcervicalremarks"));
							}
						}
						if(request.getParameter("rightbreastmammay")!=null && !request.getParameter("rightbreastmammay").equals("")){
							orgPatRightAxilaTbl.setInternalMammary(Integer.parseInt(request.getParameter("rightbreastmammay")));
							if(request.getParameter("rightbreastmammayremarks")!=null && !request.getParameter("rightbreastmammayremarks").equals("")){
								orgPatRightAxilaTbl.setInternalMammaryRemarks(request.getParameter("rightbreastmammayremarks"));
							}
						}
						if(request.getParameter("rightbreastregothers")!=null && !request.getParameter("rightbreastregothers").equals("")){
							orgPatRightAxilaTbl.setOthers(Integer.parseInt(request.getParameter("rightbreastregothers")));
							if(request.getParameter("rightbreastregotherstext")!=null && !request.getParameter("rightbreastregotherstext").equals("")){
								orgPatRightAxilaTbl.setOthersRemarks(request.getParameter("rightbreastregotherstext"));
							}
						}
						orgPatRightAxilaTbl.setGeneratedBy(genBy);
						orgPatRightAxilaTbl.setGeneratedTime(resultdate);
						util.save(orgPatRightAxilaTbl);
					}
					util.save(orgRightTbl);
					
				}
				OrganPatAbdomenSpeciExamTbl   orgPatAbdTbl = null;
				
				if(request.getParameter("gastrotumor")!=null && !request.getParameter("gastrotumor").equals("")){
				
				int regrows = 0;
				patOrgTbl.setPerAbdomenSpecificExamTbl(Integer.parseInt(request.getParameter("gastrotumor")));
				if(request.getParameter("gastroTumorTblLength")!=null && !request.getParameter("gastroTumorTblLength").equals("")){
					regrows	=	Integer.parseInt(request.getParameter("gastroTumorTblLength"));
				}
				for(int i=1;i<=regrows;i++){
					log.info("------------:  start    method in saving Obstretic History  ---------------");
					orgPatAbdTbl = new OrganPatAbdomenSpeciExamTbl();
					orgPatAbdTbl.setPatientDetailsTbl(patBean);
					orgPatAbdTbl.setPatientInitialAssesmentTbl(patIniTbl);
					if(request.getParameter("gastroPerAbdosite"+i)!=null && !request.getParameter("gastroPerAbdosite"+i).equals("")){
						orgPatAbdTbl.setLumpQuadrant(request.getParameter("gastroPerAbdosite"+i));
					}
					if(request.getParameter("gastroPerabdomensize"+i)!=null && !request.getParameter("gastroPerabdomensize"+i).equals("")){
						orgPatAbdTbl.setSize(request.getParameter("gastroPerabdomensize"+i));
					}
					if(request.getParameter("gastroPerAbdtypeofgrowth"+i)!=null && !request.getParameter("gastroPerAbdtypeofgrowth"+i).equals("")){
						orgPatAbdTbl.setNatureOfLump(request.getParameter("gastroPerAbdtypeofgrowth"+i));
					}
					if(request.getParameter("gastroPerAbdconsistency"+i)!=null && !request.getParameter("gastroPerAbdconsistency"+i).equals("")){
						orgPatAbdTbl.setConsistency(request.getParameter("gastroPerAbdconsistency"+i));
					}
					if(request.getParameter("gastroPerAbdtenderness"+i)!=null && !request.getParameter("gastroPerAbdtenderness"+i).equals("")){
						orgPatAbdTbl.setTenderness(request.getParameter("gastroPerAbdtenderness"+i));
					}
					if(request.getParameter("gastroPerAbdmobility"+i)!=null && !request.getParameter("gastroPerAbdmobility"+i).equals("")){
						orgPatAbdTbl.setMobility(request.getParameter("gastroPerAbdmobility"+i));
					}
					if(request.getParameter("gastroPerAbdothers"+i)!=null && !request.getParameter("gastroPerAbdothers"+i).equals("")){
						orgPatAbdTbl.setOthers(request.getParameter("gastroPerAbdothers"+i));
					}
					orgPatAbdTbl.setGeneratedBy(genBy);
					orgPatAbdTbl.setGeneratedTime(resultdate);
					util.save(orgPatAbdTbl);
					
				}
			}
				if(request.getParameter("gastrotumorAbsent")!=null && !request.getParameter("gastrotumorAbsent").equals("")){
					patOrgTbl.setPerAbdomenSpecificExamTbl(Integer.parseInt(request.getParameter("gastrotumorAbsent")));
				}
				if(request.getParameter("gastrotumornormal")!=null && !request.getParameter("gastrotumornormal").equals("")){
					patOrgTbl.setPerAbdomenSpecificExamTbl(Integer.parseInt(request.getParameter("gastrotumornormal")));
				}
				
				OrganPatientRectalSpeciExamTbl   orgPatRecTbl = null;
				
				if(request.getParameter("perrectal")!=null && !request.getParameter("perrectal").equals("")){
				int regrows1 = 0;
				
				patOrgTbl.setPerRectalSpecificExamTbl(Integer.parseInt(request.getParameter("perrectal")));
				if(request.getParameter("perRectalTblLength")!=null && !request.getParameter("perRectalTblLength").equals("")){
					regrows1	=	Integer.parseInt(request.getParameter("perRectalTblLength"));
				}
				for(int i=1;i<=regrows1;i++){
					log.info("------------:  start    method in saving Obstretic History  ---------------");
					orgPatRecTbl = new OrganPatientRectalSpeciExamTbl();
					orgPatRecTbl.setPatientDetailsTbl(patBean);
					orgPatRecTbl.setPatientInitialAssesmentTbl(patIniTbl);
					if(request.getParameter("gastroRectypeofgrowth"+i)!=null && !request.getParameter("gastroRectypeofgrowth"+i).equals("")){
						orgPatRecTbl.setTypeOfGrowth(request.getParameter("gastroRectypeofgrowth"+i));
					}
					if(request.getParameter("gastroRecDistancefromanalverge"+i)!=null && !request.getParameter("gastroRecDistancefromanalverge"+i).equals("")){
						orgPatRecTbl.setDistanceFromAnalVerge(request.getParameter("gastroRecDistancefromanalverge"+i));
					}
					if(request.getParameter("gastroRecExtentofgrowth"+i)!=null && !request.getParameter("gastroRecExtentofgrowth"+i).equals("")){
						orgPatRecTbl.setExtentOfGrowth(request.getParameter("gastroRecExtentofgrowth"+i));
					}
					if(request.getParameter("gastroRecmobility"+i)!=null && !request.getParameter("gastroRecmobility"+i).equals("")){
						orgPatRecTbl.setMobility(request.getParameter("gastroRecmobility"+i));
					}
					if(request.getParameter("gastroRecAnaltone"+i)!=null && !request.getParameter("gastroRecAnaltone"+i).equals("")){
						orgPatRecTbl.setAnalTone(request.getParameter("gastroRecAnaltone"+i));
					}
					if(request.getParameter("gastroRecOthers"+i)!=null && !request.getParameter("gastroRecOthers"+i).equals("")){
						orgPatRecTbl.setOthers(request.getParameter("gastroPerAbdothers"+i));
					}
					orgPatRecTbl.setGeneratedBy(genBy);
					orgPatRecTbl.setGeneratedTime(resultdate);
					if(request.getParameterValues("gastroRecInvolvement"+i)!=null && !request.getParameterValues("gastroRecInvolvement"+i).equals("")){
						String values[] 									=	request.getParameterValues("gastroRecInvolvement"+i);
						String val	=	"";
						if(values.length>0){
							for(int j=0;j<values.length;j++){
								if(j<values.length){
									val	=	val.concat(values[j]).concat(",");
								}
							}  
						}
						String val1="";
						if (val.endsWith(",")) {
							val1 = val.substring(0, val.length() - 1) + " ";
						}else{
						val1=val;	
						}
						orgPatRecTbl.setInvolvement(val1);
					}
					util.save(orgPatRecTbl);
					
				}
			}
				if(request.getParameter("perrectalAbsent")!=null && !request.getParameter("perrectalAbsent").equals("")){
					patOrgTbl.setPerRectalSpecificExamTbl(Integer.parseInt(request.getParameter("perrectalAbsent")));
				}
				
				
				OrganPatientRectalUrologyExamTbl  orgPatRecUroloSpecTbl = null;
				if(request.getParameter("genitoperrectal")!=null && !request.getParameter("genitoperrectal").equals("")){
		
				int regrows2 = 0;
				patOrgTbl.setPerRectalExamTbl(Integer.parseInt(request.getParameter("genitoperrectal")));
				if(request.getParameter("genitoPerRectalTblLength")!=null && !request.getParameter("genitoPerRectalTblLength").equals("")){
					regrows2	=	Integer.parseInt(request.getParameter("genitoPerRectalTblLength"));
				}
				for(int i=1;i<=regrows2;i++){
					log.info("------------:  start    method in saving Obstretic History  ---------------");
					orgPatRecUroloSpecTbl = new OrganPatientRectalUrologyExamTbl();
					orgPatRecUroloSpecTbl.setPatientDetailsTbl(patBean);
					orgPatRecUroloSpecTbl.setPatientInitialAssesmentTbl(patIniTbl);
					if(request.getParameter("genitoPerRecfindings"+i)!=null && !request.getParameter("genitoPerRecfindings"+i).equals("")){
						orgPatRecUroloSpecTbl.setFindings(request.getParameter("genitoPerRecfindings"+i));
					}
					orgPatRecUroloSpecTbl.setGeneratedBy(genBy);
					orgPatRecUroloSpecTbl.setGeneratedTime(resultdate);
					util.save(orgPatRecUroloSpecTbl);
					
				}
			}	
				
				if(request.getParameter("genitoPerrectalAbsent")!=null && !request.getParameter("genitoPerrectalAbsent").equals("")){
					patOrgTbl.setPerRectalExamTbl(Integer.parseInt(request.getParameter("genitoPerrectalAbsent")));
				}	
				if(request.getParameter("gastrotumornormal")!=null && !request.getParameter("gastrotumornormal").equals("")){
					patOrgTbl.setPerRectalExamTbl(Integer.parseInt(request.getParameter("gastrotumornormal")));
				}
				OrganPatientVaginalUrologyExamTbl  orgPatVagiUroloSpecTbl = null;
				
				if(request.getParameter("genitovaginal")!=null && !request.getParameter("genitovaginal").equals("")){
			
				int regrows3 = 0;
				patOrgTbl.setPerVaginalExamTbl(Integer.parseInt(request.getParameter("genitovaginal")));
				if(request.getParameter("genitoVaginalTblLength")!=null && !request.getParameter("genitoVaginalTblLength").equals("")){
					regrows3	=	Integer.parseInt(request.getParameter("genitoVaginalTblLength"));
				}
				for(int i=1;i<=regrows3;i++){
					log.info("------------:  start   genitoVaginalTblLength  ---------------");
					orgPatVagiUroloSpecTbl = new OrganPatientVaginalUrologyExamTbl();
					orgPatVagiUroloSpecTbl.setPatientDetailsTbl(patBean);
					orgPatVagiUroloSpecTbl.setPatientInitialAssesmentTbl(patIniTbl);
					if(request.getParameter("genitoVagfindings"+i)!=null && !request.getParameter("genitoVagfindings"+i).equals("")){
						orgPatVagiUroloSpecTbl.setFindings(request.getParameter("genitoVagfindings"+i));
					}
					orgPatVagiUroloSpecTbl.setGeneratedBy(genBy);
					orgPatVagiUroloSpecTbl.setGeneratedTime(resultdate);
					util.save(orgPatVagiUroloSpecTbl);
					
				}
				}
				if(request.getParameter("genitovaginalAbsent")!=null && !request.getParameter("genitovaginalAbsent").equals("")){
					patOrgTbl.setPerVaginalExamTbl(Integer.parseInt(request.getParameter("genitovaginalAbsent")));
				}
				if(request.getParameter("gastrotumornormal")!=null && !request.getParameter("gastrotumornormal").equals("")){
					patOrgTbl.setPerVaginalExamTbl(Integer.parseInt(request.getParameter("gastrotumornormal")));
				}
				if(request.getParameter("organ")!=null && !request.getParameter("organ").equals("")){
					String organ = request.getParameter("organ");
					if(organ.equals("1008")){
						OrganPatientAbdominalExamTbl orgPatientAbdExamTbl = new OrganPatientAbdominalExamTbl();
						orgPatientAbdExamTbl.setPatientDetailsTbl(patBean);
						orgPatientAbdExamTbl.setPatientInitialAssesmentTbl(patIniTbl);
						abdominalExamTbl=1;
						patOrgTbl.setAbdominalExamTbl(abdominalExamTbl);
						if(request.getParameter("hepatomegaly")!=null && !request.getParameter("hepatomegaly").equals("")){
							orgPatientAbdExamTbl.setHepatomegaly(1);
							if(request.getParameter("luchemiassize")!=null && !request.getParameter("luchemiassize").equals("")){
								orgPatientAbdExamTbl.setHepatomegalySize(request.getParameter("luchemiassize"));
							}
							if(request.getParameter("luchemiassizeTblcomments")!=null && !request.getParameter("luchemiassizeTblcomments").equals("")){
								orgPatientAbdExamTbl.setHepatomegalyRemarks(request.getParameter("luchemiassizeTblcomments"));
							}
						}
						if(request.getParameter("hepatomegalyAbsent")!=null && !request.getParameter("hepatomegalyAbsent").equals("")){
							orgPatientAbdExamTbl.setHepatomegaly(0);
						}
						if(request.getParameter("splemomegaly")!=null && !request.getParameter("splemomegaly").equals("")){
							orgPatientAbdExamTbl.setSplenomegaly(1);
							if(request.getParameter("splemomegalysize")!=null && !request.getParameter("splemomegalysize").equals("")){
								orgPatientAbdExamTbl.setSplenomegalySize(request.getParameter("splemomegalysize"));
							}
							if(request.getParameter("splemomegalySizeTblcomments")!=null && !request.getParameter("splemomegalySizeTblcomments").equals("")){
								orgPatientAbdExamTbl.setSplenomegalyRemarks(request.getParameter("splemomegalySizeTblcomments"));
							}
						}
						if(request.getParameter("splemomegalyAbsent")!=null && !request.getParameter("splemomegalyAbsent").equals("")){
							orgPatientAbdExamTbl.setSplenomegaly(0);
						}
						if(request.getParameter("ascites")!=null && !request.getParameter("ascites").equals("")){
							orgPatientAbdExamTbl.setAscites(1);
						}
						if(request.getParameter("ascitesAbsent")!=null && !request.getParameter("ascitesAbsent").equals("")){
							orgPatientAbdExamTbl.setAscites(0);
						}
						orgPatientAbdExamTbl.setGeneratedBy(genBy);
						orgPatientAbdExamTbl.setGeneratedTime(resultdate);
						util.save(orgPatientAbdExamTbl);
						
					}
				}
				OrganPatientHeadNeckExamTbl orgPatHeadExamTbl = null;
				
				if(request.getParameter("headNeck")!=null && !request.getParameter("headNeck").equals("")){
			
				int regrows4 = 0;
				headneckExamTbl=1;
				if(request.getParameter("headNeckTblLength")!=null && !request.getParameter("headNeckTblLength").equals("")){
					regrows4	=	Integer.parseInt(request.getParameter("headNeckTblLength"));
					patOrgTbl.setHeadneckExamTbl(headneckExamTbl);
				}
				for(int i=1;i<=regrows4;i++){
					log.info("------------:  start   OrganPatientHeadNeckExamTbl  ---------------");
					orgPatHeadExamTbl = new OrganPatientHeadNeckExamTbl();
					orgPatHeadExamTbl.setPatientDetailsTbl(patBean);
					orgPatHeadExamTbl.setPatientInitialAssesmentTbl(patIniTbl);
					if(request.getParameter("mainSite"+i)!=null && !request.getParameter("mainSite"+i).equals("")){
						MasterHeadNeckSiteTbl hsite = new MasterHeadNeckSiteTbl();
						hsite.setHeadneckId(Integer.parseInt(request.getParameter("mainSite"+i)));
						orgPatHeadExamTbl.setHeadNeckSiteTbl(hsite);
					}
					if(request.getParameter("subSite"+i)!=null && !request.getParameter("subSite"+i).equals("")){
						MasterHeadNeckSubsiteTbl hsunsite = new MasterHeadNeckSubsiteTbl();
						hsunsite.setHeadneckSubId(Integer.parseInt(request.getParameter("subSite"+i)));
						orgPatHeadExamTbl.setHeadNeckSubsiteTbl(hsunsite);
					}
					if(request.getParameter("headnecklaterility"+i)!=null && !request.getParameter("headnecklaterility"+i).equals("")){
						orgPatHeadExamTbl.setLaterily(request.getParameter("headnecklaterility"+i));
					}
					if(request.getParameter("headnecksizeincm"+i)!=null && !request.getParameter("headnecksizeincm"+i).equals("")){
						orgPatHeadExamTbl.setHeadNeckSize(request.getParameter("headnecksizeincm"+i));
					}
					if(request.getParameter("headnecktypeofgrowth"+i)!=null && !request.getParameter("headnecktypeofgrowth"+i).equals("")){
						orgPatHeadExamTbl.setTypeOfGrowth(request.getParameter("headnecktypeofgrowth"+i));
					}
					if(request.getParameter("headneckconsistency"+i)!=null && !request.getParameter("headneckconsistency"+i).equals("")){
						orgPatHeadExamTbl.setConsistency(request.getParameter("headneckconsistency"+i));
					}
					if(request.getParameter("headneckmucosa"+i)!=null && !request.getParameter("headneckmucosa"+i).equals("")){
						orgPatHeadExamTbl.setExtentOfGrowthMucosa(Integer.parseInt(request.getParameter("headneckmucosa"+i)));
					}
					if(request.getParameter("headnecksofttissue"+i)!=null && !request.getParameter("headnecksofttissue"+i).equals("")){
						orgPatHeadExamTbl.setExtentOfGrowthSoftTissue(Integer.parseInt(request.getParameter("headnecksofttissue"+i)));
					}
					if(request.getParameter("headneckbone"+i)!=null && !request.getParameter("headneckbone"+i).equals("")){
						orgPatHeadExamTbl.setExtentOfGrowthBone(Integer.parseInt(request.getParameter("headneckbone"+i)));
					}
					if(request.getParameter("headneckskin"+i)!=null && !request.getParameter("headneckskin"+i).equals("")){
						orgPatHeadExamTbl.setExtentOfGrowthSkin(Integer.parseInt(request.getParameter("headneckskin"+i)));
					}
					if(request.getParameter("headneckmuscle"+i)!=null && !request.getParameter("headneckmuscle"+i).equals("")){
						orgPatHeadExamTbl.setExtentOfGrowthMuscle(Integer.parseInt(request.getParameter("headneckmuscle"+i)));
					}
					orgPatHeadExamTbl.setGeneratedBy(genBy);
					orgPatHeadExamTbl.setGeneratedTime(resultdate);
					util.save(orgPatHeadExamTbl);
					
				}
			}
				if(request.getParameter("headNeckAbsent")!=null && !request.getParameter("headNeckAbsent").equals("")){
					patOrgTbl.setHeadneckExamTbl(Integer.parseInt(request.getParameter("headNeckAbsent")));
				}
				if(request.getParameter("headNeckNormal")!=null && !request.getParameter("headNeckNormal").equals("")){
					patOrgTbl.setHeadneckExamTbl(Integer.parseInt(request.getParameter("headNeckNormal")));
				}
				if(request.getParameter("organ")!=null && !request.getParameter("organ").equals("")){
					String organ = request.getParameter("organ");
					if(organ.equals("1009")){
						OrganPatientNeurologyTbl orgPatNeuTbl = new OrganPatientNeurologyTbl();
						orgPatNeuTbl.setPatientDetailsTbl(patBean);
						neurologicalExamTbl =1;
						patOrgTbl.setNeurologicalExamTbl(neurologicalExamTbl);
						orgPatNeuTbl.setPatientInitialAssesmentTbl(patIniTbl);		
						if(request.getParameter("cgs")!=null && !request.getParameter("cgs").equals("")){
							orgPatNeuTbl.setgCS(request.getParameter("cgs"));
						}			
						if(request.getParameter("cranialnervous")!=null && !request.getParameter("cranialnervous").equals("")){
							orgPatNeuTbl.setCranialNervesExamination(request.getParameter("cranialnervous"));
						}			
						if(request.getParameter("cranialnervous")!=null && !request.getParameter("cranialnervous").equals("")){
							orgPatNeuTbl.setCranialNervesExamination(request.getParameter("cranialnervous"));
						}
						if(request.getParameter("cranialnervousupperlimbs")!=null && !request.getParameter("cranialnervousupperlimbs").equals("")){
							orgPatNeuTbl.setUpperLimbs(request.getParameter("cranialnervousupperlimbs"));
						}
						if(request.getParameter("cranialnervouslowerlimbs")!=null && !request.getParameter("cranialnervouslowerlimbs").equals("")){
							orgPatNeuTbl.setLowerLimbs(request.getParameter("cranialnervouslowerlimbs"));
						}
						if(request.getParameter("biceps")!=null && !request.getParameter("biceps").equals("")){
							orgPatNeuTbl.setBiceps(request.getParameter("biceps"));
						}
						if(request.getParameter("triceps")!=null && !request.getParameter("triceps").equals("")){
							orgPatNeuTbl.setTriceps(request.getParameter("triceps"));
						}
						if(request.getParameter("kneejoin")!=null && !request.getParameter("kneejoin").equals("")){
							orgPatNeuTbl.setKneeJoint(request.getParameter("kneejoin"));
						}
						if(request.getParameter("anclejoin")!=null && !request.getParameter("anclejoin").equals("")){
							orgPatNeuTbl.setAnkleJoint(request.getParameter("anclejoin"));
						}
						if(request.getParameter("plantr")!=null && !request.getParameter("plantr").equals("")){
							orgPatNeuTbl.setPlantar(request.getParameter("plantr"));
						}
						if(request.getParameter("sensorstext")!=null && !request.getParameter("sensorstext").equals("")){
							orgPatNeuTbl.setSensoryExamination(request.getParameter("sensorstext"));
						}
						if(request.getParameter("cerebellartext")!=null && !request.getParameter("cerebellartext").equals("")){
							orgPatNeuTbl.setCerebellarExamination(request.getParameter("cerebellartext"));
						}
						orgPatNeuTbl.setGeneratedBy(genBy);
						orgPatNeuTbl.setGeneratedTime(resultdate);
						util.save(orgPatNeuTbl);
					}
				}
				OrganPatientRegionalLymphodalExamTbl   orgPatRegTbl = null;
				if(request.getParameter("regLymphodal")!=null && !request.getParameter("regLymphodal").equals("")){
			
				int regrows5 = 0;
				patOrgTbl.setRegionalLymphosalTbl(Integer.parseInt(request.getParameter("regLymphodal")));
				if(request.getParameter("regLymphodalTblLength")!=null && !request.getParameter("regLymphodalTblLength").equals("")){
					regrows5	=	Integer.parseInt(request.getParameter("regLymphodalTblLength"));
					
				}
				for(int i=1;i<=regrows5;i++){
					log.info("------------:  start    regLymphodalTblLength  ---------------");
					orgPatRegTbl = new OrganPatientRegionalLymphodalExamTbl();
					orgPatRegTbl.setPatientDetailsTbl(patBean);
					orgPatRegTbl.setPatientInitialAssesmentTbl(patIniTbl);
					if(request.getParameter("regLymNodegroup"+i)!=null && !request.getParameter("regLymNodegroup"+i).equals("")){
						orgPatRegTbl.setNodeGroup(request.getParameter("regLymNodegroup"+i));
					}
					if(request.getParameter("regLymLaterality"+i)!=null && !request.getParameter("regLymLaterality"+i).equals("")){
						orgPatRegTbl.setLaterality(request.getParameter("regLymLaterality"+i));
					}
					if(request.getParameter("regLympNoofnodes"+i)!=null && !request.getParameter("regLympNoofnodes"+i).equals("")){
						orgPatRegTbl.setNumberOfNodes(request.getParameter("regLympNoofnodes"+i));
					}
					if(request.getParameter("regLymSizeoflargestnode"+i)!=null && !request.getParameter("regLymSizeoflargestnode"+i).equals("")){
						orgPatRegTbl.setSizeOfNode(request.getParameter("regLymSizeoflargestnode"+i));
					}
					if(request.getParameter("regLympMobility"+i)!=null && !request.getParameter("regLympMobility"+i).equals("")){
						orgPatRegTbl.setMobility(request.getParameter("regLympMobility"+i));
					}
					if(request.getParameter("regLymConsistency"+i)!=null && !request.getParameter("regLymConsistency"+i).equals("")){
						orgPatRegTbl.setConsistency(request.getParameter("regLymConsistency"+i));
					}
					if(request.getParameterValues("regLympNodallevel"+i)!=null && !request.getParameterValues("regLympNodallevel"+i).equals("")){
						String values[] 									=	request.getParameterValues("regLympNodallevel"+i);
						String val	=	"";
						if(values.length>0){
							for(int j=0;j<values.length;j++){
								if(j<values.length){
									val	=	val.concat(values[j]).concat(",");
									}
							}  
						}
						String val1="";
						if (val.endsWith(",")) {
							val1 = val.substring(0, val.length() - 1) + " ";
						}else{
							val1=val;	
						}
						orgPatRegTbl.setNodalLevel(val1);
					}
					if(request.getParameter("regLymSkin"+i)!=null && !request.getParameter("regLymSkin"+i).equals("")){
						orgPatRegTbl.setSkin(request.getParameter("regLymSkin"+i));
					}
					orgPatRegTbl.setGeneratedBy(genBy);
					orgPatRegTbl.setGeneratedTime(resultdate);
					util.save(orgPatRegTbl);
					
				}
				}
				if(request.getParameter("regLymphodalAbsent")!=null && !request.getParameter("regLymphodalAbsent").equals("")){
					patOrgTbl.setRegionalLymphosalTbl(Integer.parseInt(request.getParameter("regLymphodalAbsent")));
				}
				if(request.getParameter("regLymphodalNormal")!=null && !request.getParameter("regLymphodalNormal").equals("")){
					patOrgTbl.setRegionalLymphosalTbl(Integer.parseInt(request.getParameter("regLymphodalNormal")));
				}
				OrganPatientSystemicExaminationTbl   orgPatSysExaTbl = null;
				if(request.getParameter("systemicExa")!=null && !request.getParameter("systemicExa").equals("")){
					
					patOrgTbl.setSystemicExamTbl(Integer.parseInt(request.getParameter("systemicExa")));
					int regrows6 = 0;
				if(request.getParameter("systemicExaTblLength")!=null && !request.getParameter("systemicExaTblLength").equals("")){
					regrows6	=	Integer.parseInt(request.getParameter("systemicExaTblLength"));
					
				}
				for(int i=1;i<=regrows6;i++){
					log.info("------------:  start    metastasisTblLength  ---------------");
					orgPatSysExaTbl = new OrganPatientSystemicExaminationTbl();
					orgPatSysExaTbl.setPatientDetailsTbl(patBean);
					orgPatSysExaTbl.setPatientInitialAssesmentTbl(patIniTbl);
					if(request.getParameter("cardioVascularSystem"+i)!=null && !request.getParameter("cardioVascularSystem"+i).equals("")){
						orgPatSysExaTbl.setCardioVascularSystem(request.getParameter("cardioVascularSystem"+i));
					}
					if(request.getParameter("respiratorySystem"+i)!=null && !request.getParameter("respiratorySystem"+i).equals("")){
						orgPatSysExaTbl.setRespiratorySystem(request.getParameter("respiratorySystem"+i));
					}
					if(request.getParameter("centralNervousSystem"+i)!=null && !request.getParameter("centralNervousSystem"+i).equals("")){
						orgPatSysExaTbl.setCentralNervousSystem(request.getParameter("centralNervousSystem"+i));
					}
					if(request.getParameter("abdominalExamination"+i)!=null && !request.getParameter("abdominalExamination"+i).equals("")){
						orgPatSysExaTbl.setAbdominalExamination(request.getParameter("abdominalExamination"+i));
					}
					orgPatSysExaTbl.setGeneratedBy(genBy);
					orgPatSysExaTbl.setGeneratedTime(resultdate);
					util.save(orgPatSysExaTbl);
					
				}
				}	
				if(request.getParameter("systemicExaAbsent")!=null && !request.getParameter("systemicExaAbsent").equals("")){
					patOrgTbl.setSystemicExamTbl(Integer.parseInt(request.getParameter("systemicExaAbsent")));
				}
				OrganPatientAbdomenExternalTbl orgPatAbdExtTbl = null;
				if(request.getParameter("genito")!=null && !request.getParameter("genito").equals("")){
				
				int regrows7 = 0;
				patOrgTbl.setPerAbdomenExterGentaliaExamTbl(Integer.parseInt(request.getParameter("genito")));
				if(request.getParameter("genitoTblLength")!=null && !request.getParameter("genitoTblLength").equals("")){
					regrows7	=	Integer.parseInt(request.getParameter("genitoTblLength"));
				
				}
				for(int i=1;i<=regrows7;i++){
					log.info("------------:  start    genitoTblLength  ---------------");
					orgPatAbdExtTbl = new OrganPatientAbdomenExternalTbl();
					orgPatAbdExtTbl.setPatientDetailsTbl(patBean);
					orgPatAbdExtTbl.setPatientInitialAssesmentTbl(patIniTbl);
					if(request.getParameter("genitoPerAbdExtsite"+i)!=null && !request.getParameter("genitoPerAbdExtsite"+i).equals("")){
						orgPatAbdExtTbl.setSite(request.getParameter("genitoPerAbdExtsite"+i));
					}
					if(request.getParameter("genitoPerAbdExtLaterality"+i)!=null && !request.getParameter("genitoPerAbdExtLaterality"+i).equals("")){
						orgPatAbdExtTbl.setLaterality(request.getParameter("genitoPerAbdExtLaterality"+i));
					}
					if(request.getParameter("genitoPerAbdExtSize"+i)!=null && !request.getParameter("genitoPerAbdExtSize"+i).equals("")){
						orgPatAbdExtTbl.setAbdomenSize(request.getParameter("genitoPerAbdExtSize"+i));
					}
					if(request.getParameter("genitoPerAbdextTypeofgrowth"+i)!=null && !request.getParameter("genitoPerAbdextTypeofgrowth"+i).equals("")){
						orgPatAbdExtTbl.setTypeOfGrowth(request.getParameter("genitoPerAbdextTypeofgrowth"+i));
					}
					if(request.getParameter("genitoPerAbdExtconsistency"+i)!=null && !request.getParameter("genitoPerAbdExtconsistency"+i).equals("")){
						orgPatAbdExtTbl.setConsistency(request.getParameter("genitoPerAbdExtconsistency"+i));
					}
					if(request.getParameter("genitoPerAbdExttenderness"+i)!=null && !request.getParameter("genitoPerAbdExttenderness"+i).equals("")){
						orgPatAbdExtTbl.setTenderness(request.getParameter("genitoPerAbdExttenderness"+i));
					}
					if(request.getParameter("genitoPerAbdExtMobility"+i)!=null && !request.getParameter("genitoPerAbdExtMobility"+i).equals("")){
						orgPatAbdExtTbl.setMobility(request.getParameter("genitoPerAbdExtMobility"+i));
					}
					if(request.getParameter("genitoPerAbdExtOthers"+i)!=null && !request.getParameter("genitoPerAbdExtOthers"+i).equals("")){
						orgPatAbdExtTbl.setOthers(request.getParameter("genitoPerAbdExtOthers"+i));
					}
					orgPatAbdExtTbl.setGeneratedBy(genBy);
					orgPatAbdExtTbl.setGeneratedTime(resultdate);
					util.save(orgPatAbdExtTbl);
					
				}
			}
				if(request.getParameter("genitoExtAbsent")!=null && !request.getParameter("genitoExtAbsent").equals("")){
					patOrgTbl.setPerAbdomenExterGentaliaExamTbl(Integer.parseInt(request.getParameter("genitoExtAbsent")));
				}
				if(request.getParameter("genitoExtNormal")!=null && !request.getParameter("genitoExtNormal").equals("")){
					patOrgTbl.setPerAbdomenExterGentaliaExamTbl(Integer.parseInt(request.getParameter("genitoExtNormal")));
				}
				OrganPatientThoracicExamTbl orgPatThoTbl = null;
				if(request.getParameter("thoracic")!=null && !request.getParameter("thoracic").equals("")){
				
				int regrows8 = 0;
				patOrgTbl.setThoracicExamTbl(Integer.parseInt(request.getParameter("thoracic")));
				if(request.getParameter("thoracicTblLength")!=null && !request.getParameter("thoracicTblLength").equals("")){
					regrows8	=	Integer.parseInt(request.getParameter("thoracicTblLength"));
					
				}
				for(int i=1;i<=regrows8;i++){
					log.info("------------:  start    thoracicTblLength  ---------------");
					orgPatThoTbl = new OrganPatientThoracicExamTbl();
					orgPatThoTbl.setPatientDetailsTbl(patBean);
					orgPatThoTbl.setPatientInitialAssesmentTbl(patIniTbl);
					if(request.getParameter("thoracicsite"+i)!=null && !request.getParameter("thoracicsite"+i).equals("")){
						orgPatThoTbl.setThoracicExamSite(request.getParameter("thoracicsite"+i));
					}
					if(request.getParameter("thoraciclaterality"+i)!=null && !request.getParameter("thoraciclaterality"+i).equals("")){
						orgPatThoTbl.setLaterality(request.getParameter("thoraciclaterality"+i));
					}
					if(request.getParameter("thoracicsize"+i)!=null && !request.getParameter("thoracicsize"+i).equals("")){
						orgPatThoTbl.setSize(request.getParameter("thoracicsize"+i));
					}
					if(request.getParameter("thoracictypeofgrowth"+i)!=null && !request.getParameter("thoracictypeofgrowth"+i).equals("")){
						orgPatThoTbl.setLesion(request.getParameter("thoracictypeofgrowth"+i));
					}
					if(request.getParameter("thoracicextentofgrowth"+i)!=null && !request.getParameter("thoracicextentofgrowth"+i).equals("")){
						orgPatThoTbl.setExtentOfLesion(request.getParameter("thoracicextentofgrowth"+i));
					}
					if(request.getParameter("thoracicconsistency"+i)!=null && !request.getParameter("thoracicconsistency"+i).equals("")){
						orgPatThoTbl.setConsistency(request.getParameter("thoracicconsistency"+i));
					}
					if(request.getParameter("thoracicsvco"+i)!=null && !request.getParameter("thoracicsvco"+i).equals("")){
						orgPatThoTbl.setSvco(request.getParameter("thoracicsvco"+i));
					}
					if(request.getParameter("thoracicplural"+i)!=null && !request.getParameter("thoracicplural"+i).equals("")){
						orgPatThoTbl.setPleuralEffusion(request.getParameter("thoracicplural"+i));
					}
					if(request.getParameter("thoracicpericardial"+i)!=null && !request.getParameter("thoracicpericardial"+i).equals("")){
						orgPatThoTbl.setPericardialEffusion(request.getParameter("thoracicpericardial"+i));
					}
					if(request.getParameter("thoracicotherssites"+i)!=null && !request.getParameter("thoracicotherssites"+i).equals("")){
						orgPatThoTbl.setOthersSites(request.getParameter("thoracicotherssites"+i));
					}
					orgPatThoTbl.setGeneratedBy(genBy);
					orgPatThoTbl.setGeneratedTime(resultdate);
					util.save(orgPatThoTbl);
					
				}
			}
				
				if(request.getParameter("thoracicAbsent")!=null && !request.getParameter("thoracicAbsent").equals("")){
					patOrgTbl.setThoracicExamTbl(Integer.parseInt(request.getParameter("thoracicAbsent")));
				}	
				if(request.getParameter("thoracicNormal")!=null && !request.getParameter("thoracicNormal").equals("")){
					patOrgTbl.setThoracicExamTbl(Integer.parseInt(request.getParameter("thoracicNormal")));
				}	
				
				
				OrganPatientGenitalExamTbl orgPatGenTbl = null;
				if(request.getParameter("genitalGayne")!=null && !request.getParameter("genitalGayne").equals("")){
			
				int regrows9 = 0;
				patOrgTbl.setGenitalExamTbl(Integer.parseInt(request.getParameter("genitalGayne")));
				if(request.getParameter("genitalGayneocologyTblLength")!=null && !request.getParameter("genitalGayneocologyTblLength").equals("")){
					regrows9	=	Integer.parseInt(request.getParameter("genitalGayneocologyTblLength"));
				}
				for(int i=1;i<=regrows9;i++){
					log.info("------------:  start    thoracicTblLength  ---------------");
					orgPatGenTbl = new OrganPatientGenitalExamTbl();
					orgPatGenTbl.setPatientDetailsTbl(patBean);
					orgPatGenTbl.setPatientInitialAssesmentTbl(patIniTbl);
					if(request.getParameter("genitalvulva"+i)!=null && !request.getParameter("genitalvulva"+i).equals("")){
						orgPatGenTbl.setVulva(request.getParameter("genitalvulva"+i));
					}
					if(request.getParameter("genitalpervaginal"+i)!=null && !request.getParameter("genitalpervaginal"+i).equals("")){
						orgPatGenTbl.setPervaginal(request.getParameter("genitalpervaginal"+i));
					}
					if(request.getParameter("genitalperspeculam"+i)!=null && !request.getParameter("genitalperspeculam"+i).equals("")){
						orgPatGenTbl.setPerspeculam(request.getParameter("genitalperspeculam"+i));
					}
					if(request.getParameter("genitalgrowth"+i)!=null && !request.getParameter("genitalgrowth"+i).equals("")){
						orgPatGenTbl.setGrowth(request.getParameter("genitalgrowth"+i));
					}
					
					if(request.getParameter("genitalothers"+i)!=null && !request.getParameter("genitalothers"+i).equals("")){
						orgPatGenTbl.setOthers(request.getParameter("genitalothers"+i));
					}
					orgPatGenTbl.setGeneratedBy(genBy);
					orgPatGenTbl.setGeneratedTime(resultdate);
					if(request.getParameterValues("genitalfornices"+i)!=null && !request.getParameterValues("genitalfornices"+i).equals("")){
						String values[] 									=	request.getParameterValues("genitalfornices"+i);
						String val	=	"";
						if(values.length>0){
							for(int j=0;j<values.length;j++){
								if(j<values.length){
									val	=	val.concat(values[j]).concat(",");
								}
							}  
						}
						String val1="";
						if (val.endsWith(",")) {
							val1 = val.substring(0, val.length() - 1) + " ";
						}else{
						val1=val;	
						}
						orgPatGenTbl.setFornices(val1);
					}
					
					if(request.getParameterValues("genitalvaginalinvolve"+i)!=null && !request.getParameterValues("genitalvaginalinvolve"+i).equals("")){
						String values1[] 									=	request.getParameterValues("genitalvaginalinvolve"+i);
						String val2	=	"";
						if(values1.length>0){
							for(int j=0;j<values1.length;j++){
								if(j<values1.length){
									val2	=	val2.concat(values1[j]).concat(",");
								}
							}  
						}
						String val3="";
						if (val2.endsWith(",")) {
							val3 = val2.substring(0, val2.length() - 1) + " ";
						}else{
						val3=val2;	
						}
						orgPatGenTbl.setVaginalInvolvement(val3);
					}
					util.save(orgPatGenTbl);
					
					
				}
			}
				
				OrganPatientRectalBimanualExamTbl orgParPerBimTbl = new OrganPatientRectalBimanualExamTbl();
				boolean bimanual = true;
				if(request.getParameter("leftpara")!=null && !request.getParameter("leftpara").equals("")){
					orgParPerBimTbl.setLeftSide(request.getParameter("leftpara"));
					if(request.getParameter("rightpara")!=null && !request.getParameter("rightpara").equals("")){
						orgParPerBimTbl.setRightSide(request.getParameter("rightpara"));
					}
					if(request.getParameter("leftpara")!=null && !request.getParameter("leftpara").equals("")){
						orgParPerBimTbl.setLeftSide(request.getParameter("leftpara"));
					}
					if(request.getParameter("rectovaginal")!=null && !request.getParameter("rectovaginal").equals("")){
						orgParPerBimTbl.setRectoVaginalSeptum(request.getParameter("rectovaginal"));
					}
					if(request.getParameter("figostage")!=null && !request.getParameter("figostage").equals("")){
						orgParPerBimTbl.setFigoStage(request.getParameter("figostage"));
					}
					orgParPerBimTbl.setPatientDetailsTbl(patBean);
					orgParPerBimTbl.setPatientInitialAssesmentTbl(patIniTbl);
					orgParPerBimTbl.setGeneratedBy(genBy);
					orgParPerBimTbl.setGeneratedTime(resultdate);
					util.save(orgParPerBimTbl);
					bimanual = false;
				} if(bimanual){
					if(request.getParameter("rightpara")!=null && !request.getParameter("rightpara").equals("")){
						if(request.getParameter("leftpara")!=null && !request.getParameter("leftpara").equals("")){
							orgParPerBimTbl.setLeftSide(request.getParameter("leftpara"));
						}
						if(request.getParameter("rightpara")!=null && !request.getParameter("rightpara").equals("")){
							orgParPerBimTbl.setRightSide(request.getParameter("rightpara"));
						}
						if(request.getParameter("rectovaginal")!=null && !request.getParameter("rectovaginal").equals("")){
							orgParPerBimTbl.setRectoVaginalSeptum(request.getParameter("rectovaginal"));
						}
						if(request.getParameter("figostage")!=null && !request.getParameter("figostage").equals("")){
							orgParPerBimTbl.setFigoStage(request.getParameter("figostage"));
						}
						orgParPerBimTbl.setPatientDetailsTbl(patBean);
						orgParPerBimTbl.setPatientInitialAssesmentTbl(patIniTbl);
						orgParPerBimTbl.setGeneratedBy(genBy);
						orgParPerBimTbl.setGeneratedTime(resultdate);
						util.save(orgParPerBimTbl);
						bimanual = false;
					}
				} if(bimanual){
					if(request.getParameter("rectovaginal")!=null && !request.getParameter("rectovaginal").equals("")){
						orgParPerBimTbl.setRectoVaginalSeptum(request.getParameter("rectovaginal"));
						if(request.getParameter("rightpara")!=null && !request.getParameter("rightpara").equals("")){
							orgParPerBimTbl.setRightSide(request.getParameter("rightpara"));
						}
						if(request.getParameter("leftpara")!=null && !request.getParameter("leftpara").equals("")){
							orgParPerBimTbl.setLeftSide(request.getParameter("leftpara"));
						}
						if(request.getParameter("rectovaginal")!=null && !request.getParameter("rectovaginal").equals("")){
							orgParPerBimTbl.setRectoVaginalSeptum(request.getParameter("rectovaginal"));
						}
						if(request.getParameter("figostage")!=null && !request.getParameter("figostage").equals("")){
							orgParPerBimTbl.setFigoStage(request.getParameter("figostage"));
						}
						orgParPerBimTbl.setPatientDetailsTbl(patBean);
						orgParPerBimTbl.setPatientInitialAssesmentTbl(patIniTbl);
						orgParPerBimTbl.setGeneratedBy(genBy);
						orgParPerBimTbl.setGeneratedTime(resultdate);
						util.save(orgParPerBimTbl);
						bimanual = false;
					}
				}if(bimanual){
					if(request.getParameter("figostage")!=null && !request.getParameter("figostage").equals("")){
						orgParPerBimTbl.setFigoStage(request.getParameter("figostage"));
						if(request.getParameter("rightpara")!=null && !request.getParameter("rightpara").equals("")){
							orgParPerBimTbl.setRightSide(request.getParameter("rightpara"));
						}
						if(request.getParameter("leftpara")!=null && !request.getParameter("leftpara").equals("")){
							orgParPerBimTbl.setLeftSide(request.getParameter("leftpara"));
						}
						if(request.getParameter("rectovaginal")!=null && !request.getParameter("rectovaginal").equals("")){
							orgParPerBimTbl.setRectoVaginalSeptum(request.getParameter("rectovaginal"));
						}
						if(request.getParameter("figostage")!=null && !request.getParameter("figostage").equals("")){
							orgParPerBimTbl.setFigoStage(request.getParameter("figostage"));
						}
						orgParPerBimTbl.setPatientDetailsTbl(patBean);
						orgParPerBimTbl.setPatientInitialAssesmentTbl(patIniTbl);
						orgParPerBimTbl.setGeneratedBy(genBy);
						orgParPerBimTbl.setGeneratedTime(resultdate);
						util.save(orgParPerBimTbl);
						bimanual = false;
					}
				}
				if(request.getParameter("genitalGynaecologyAbsent")!=null && !request.getParameter("genitalGynaecologyAbsent").equals("")){
					patOrgTbl.setGenitalExamTbl(Integer.parseInt(request.getParameter("genitalGynaecologyAbsent")));
				}
				OrganPatientMensturalStatusTbl orgMensTbl = new OrganPatientMensturalStatusTbl();
				
				if(request.getParameter("mensstatus")!=null && !request.getParameter("mensstatus").equals("")){
					orgMensTbl.setStatus(request.getParameter("mensstatus"));
					if(request.getParameter("remarksForMensstatus")!=null && !request.getParameter("remarksForMensstatus").equals("")){
						orgMensTbl.setMensremarks(request.getParameter("remarksForMensstatus"));
					}
					orgMensTbl.setPatientDetailsTbl(patBean);
					orgMensTbl.setPatientInitialAssesmentTbl(patIniTbl);
					orgMensTbl.setGeneratedBy(genBy);
					orgMensTbl.setGeneratedTime(resultdate);
					util.save(orgMensTbl);
				}
				
				if(request.getParameter("differentialDiagnosis")!=null && !request.getParameter("differentialDiagnosis").equals("")){
					
					int regrows = 0;
					if(request.getParameter("differentialDiagnosisTblLength")!=null && !request.getParameter("differentialDiagnosisTblLength").equals("")){
						regrows	=	Integer.parseInt(request.getParameter("differentialDiagnosisTblLength"));
					}
					OrganDifferntialDiagnosisTbl	defbl	=	null;
					
					
					for(int i=1;i<=regrows;i++){
						log.info("------------:  start    method in saving Obstretic History  ---------------");
						defbl = new OrganDifferntialDiagnosisTbl();
						defbl.setPatientDetailsTbl(patBean);
						if(request.getParameter("diffdiagnosis"+i)!=null && !request.getParameter("diffdiagnosis"+i).equals("")){
							defbl.setDignosis(request.getParameter("diffdiagnosis"+i));
						}
						if(request.getParameter("difflaterality"+i)!=null && !request.getParameter("difflaterality"+i).equals("")){
							defbl.setLaterality(request.getParameter("difflaterality"+i));
						}
						defbl.setPatientInitialAssesmentTbl(patIniTbl);
						defbl.setGeneratedBy(genBy);
						defbl.setGeneratedDate(resultdate);
						defbl.setGeneratedTime(resultdate);
						util.save(defbl);
					}
				}
				
				
				
				Integer organId =0;
				MasterOrganTbl matOrg = null;
				if(request.getParameter("organ")!=null && !request.getParameter("organ").equals("")){
					organId = Integer.parseInt(request.getParameter("organ"));
					matOrg = new MasterOrganTbl();
					matOrg.setOrganId(organId);
				}
				if(matOrg!=null){
					patOrgTbl.setMasterOrganTbl(matOrg);
				}
				patOrgTbl.setGeneratedBy(genBy);
				patOrgTbl.setGeneratedTime(resultdate);
				
				if(request.getParameter("bonesoftcomments")!=null && !request.getParameter("bonesoftcomments").equals("")){
					patOrgTbl.setBonesOfRemarks(request.getParameter("bonesoftcomments"));
				}
				if(request.getParameter("leftbreastcomments")!=null && !request.getParameter("leftbreastcomments").equals("")){
					patOrgTbl.setLeftBreastRemarks(request.getParameter("leftbreastcomments"));
				}

				if(request.getParameter("rightbreastcomments")!=null && !request.getParameter("rightbreastcomments").equals("")){
					patOrgTbl.setRightBreastRemarks(request.getParameter("rightbreastcomments"));
				}
				if(request.getParameter("perabdominspecificcomments")!=null && !request.getParameter("perabdominspecificcomments").equals("")){
					patOrgTbl.setPerAbdomenSpecificExamRemarks(request.getParameter("perabdominspecificcomments"));
				}
				if(request.getParameter("perabdominspecificcomments")!=null && !request.getParameter("perabdominspecificcomments").equals("")){
					patOrgTbl.setPerAbdomenSpecificExamRemarks(request.getParameter("perabdominspecificcomments"));
				}
				if(request.getParameter("perabdominspecificcomments")!=null && !request.getParameter("perabdominspecificcomments").equals("")){
					patOrgTbl.setPerAbdomenSpecificExamRemarks(request.getParameter("perabdominspecificcomments"));
				}
				if(request.getParameter("perrectalspecificcomments")!=null && !request.getParameter("perrectalspecificcomments").equals("")){
					patOrgTbl.setPerRectalSpecificExamRemarks(request.getParameter("perrectalspecificcomments"));
				}
				if(request.getParameter("perrectalspecificcomments")!=null && !request.getParameter("perrectalspecificcomments").equals("")){
					patOrgTbl.setPerRectalSpecificExamRemarks(request.getParameter("perrectalspecificcomments"));
				}
				if(request.getParameter("organgenitoperrectalcomments")!=null && !request.getParameter("organgenitoperrectalcomments").equals("")){
					patOrgTbl.setPerRectalExamRemarks(request.getParameter("organgenitoperrectalcomments"));
				}
				if(request.getParameter("organgenitoperrectalcomments")!=null && !request.getParameter("organgenitoperrectalcomments").equals("")){
					patOrgTbl.setPerRectalExamRemarks(request.getParameter("organgenitoperrectalcomments"));
				}
				if(request.getParameter("organgenitoperrectalcomments")!=null && !request.getParameter("organgenitoperrectalcomments").equals("")){
					patOrgTbl.setPerRectalExamRemarks(request.getParameter("organgenitoperrectalcomments"));
				}
				if(request.getParameter("pervaginalcomments")!=null && !request.getParameter("pervaginalcomments").equals("")){
					patOrgTbl.setPerVaginalExamRemarks(request.getParameter("pervaginalcomments"));
				}
				if(request.getParameter("pervaginalcomments")!=null && !request.getParameter("pervaginalcomments").equals("")){
					patOrgTbl.setPerVaginalExamRemarks(request.getParameter("pervaginalcomments"));
				}
				if(request.getParameter("pervaginalcomments")!=null && !request.getParameter("pervaginalcomments").equals("")){
					patOrgTbl.setPerVaginalExamRemarks(request.getParameter("pervaginalcomments"));
				}
				if(request.getParameter("luchemiastcomments")!=null && !request.getParameter("luchemiastcomments").equals("")){
						patOrgTbl.setAbdominalExamRemarks(request.getParameter("luchemiastcomments"));
					}
				if(request.getParameter("headneckcomments")!=null && !request.getParameter("headneckcomments").equals("")){
					patOrgTbl.setHeadneckExamRemarks(request.getParameter("headneckcomments"));
				}
				if(request.getParameter("headneckcomments")!=null && !request.getParameter("headneckcomments").equals("")){
					patOrgTbl.setHeadneckExamRemarks(request.getParameter("headneckcomments"));
				}
				if(request.getParameter("headneckcomments")!=null && !request.getParameter("headneckcomments").equals("")){
					patOrgTbl.setHeadneckExamRemarks(request.getParameter("headneckcomments"));
				}
				if(request.getParameter("neurologicalcomments")!=null && !request.getParameter("neurologicalcomments").equals("")){
						patOrgTbl.setNeurologicalExamRemarks(request.getParameter("neurologicalcomments"));
					}
				if(request.getParameter("regionallycomments")!=null && !request.getParameter("regionallycomments").equals("")){
					patOrgTbl.setRegionalLymphosalRemarks(request.getParameter("regionallycomments"));
				}
				if(request.getParameter("regionallycomments")!=null && !request.getParameter("regionallycomments").equals("")){
					patOrgTbl.setRegionalLymphosalRemarks(request.getParameter("regionallycomments"));
				}
				if(request.getParameter("systemicExaComments")!=null && !request.getParameter("systemicExaComments").equals("")){
					patOrgTbl.setSystemicExamTblRemarks(request.getParameter("systemicExaComments"));
				}
				if(request.getParameter("systemicExaComments")!=null && !request.getParameter("systemicExaComments").equals("")){
					patOrgTbl.setSystemicExamTblRemarks(request.getParameter("systemicExaComments"));
				}
				if(request.getParameter("perabdominextcomments")!=null && !request.getParameter("perabdominextcomments").equals("")){
					patOrgTbl.setPerAbdomenExterGentaliaExamRemarks(request.getParameter("perabdominextcomments"));
				}
				if(request.getParameter("perabdominextcomments")!=null && !request.getParameter("perabdominextcomments").equals("")){
					patOrgTbl.setPerAbdomenExterGentaliaExamRemarks(request.getParameter("perabdominextcomments"));
				}
				if(request.getParameter("perabdominextcomments")!=null && !request.getParameter("perabdominextcomments").equals("")){
					patOrgTbl.setPerAbdomenExterGentaliaExamRemarks(request.getParameter("perabdominextcomments"));
				}
				if(request.getParameter("thoraciccomments")!=null && !request.getParameter("thoraciccomments").equals("")){
					patOrgTbl.setThoracicExamRemarks(request.getParameter("thoraciccomments"));
				}
				if(request.getParameter("thoraciccomments")!=null && !request.getParameter("thoraciccomments").equals("")){
					patOrgTbl.setThoracicExamRemarks(request.getParameter("thoraciccomments"));
				}
				if(request.getParameter("gynaecologycomments")!=null && !request.getParameter("gynaecologycomments").equals("")){
					patOrgTbl.setGenitalExamTblRemarks(request.getParameter("gynaecologycomments"));
				}
				if(request.getParameter("gynaecologycomments")!=null && !request.getParameter("gynaecologycomments").equals("")){
					patOrgTbl.setGenitalExamTblRemarks(request.getParameter("gynaecologycomments"));
				}
				
				util.save(patOrgTbl);
				
				patIniTbl.setPresentingComplaints(presentingComplaints);
				patIniTbl.setPastHistory(pastHistory);
				patIniTbl.setDiagnosisCancerOutSide(diagnosisCancerOutSide);
				patIniTbl.setTreatmentCancerOutSide(treatmentCancerOutSide );
				patIniTbl.setFamilyHistory(familyHistory);
				patIniTbl.setComorbidConditions(comorbidConditions);
				patIniTbl.setLifestylHabits(lifestylHabits);
				patIniTbl.setMenstrualHistory(menstrualHistory);
				patIniTbl.setGeneralExamination(generalExamination);
				if(organId!=0){
					patIniTbl.setMasterOrganTbl(matOrg);
				}
				util.update(patIniTbl);
				request.setAttribute("status", "Patient Organs Details Saved Successfully");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("success");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		response.setHeader("Cache-Control", "no-cache"); 
		return mapping.findForward("success");
	}
	
	
	public ActionForward savePatientJointClinic(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-------: savePatientJointClinic:---------");
		try {
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session				=	request.getSession(false);
				PatientDetailsTbl patBean		=	null;
				UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy						=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null){
					genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				long serverTime 					=	System.currentTimeMillis();
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				if(request.getParameter("patId")!=null && !request.getParameter("patId").equals("")){
					patBean	=	new PatientDetailsTbl();
					patBean.setPatientId(request.getParameter("patId"));
				}
				
				PatientJointClinicTbl jointTbl = new PatientJointClinicTbl();
				jointTbl.setPatientDetailsTbl(patBean);
				jointTbl.setGeneratedBy(genBy);
				jointTbl.setGeneratedTime(resultdate);
				util.save(jointTbl);
				
				int investigationTreatmentReview =0;
				int  cancerStaging = 0;		
				int  priorTreatment = 0;	
				int  planOfCare = 1;	
				int  treatmentSummary = 1;	
				
				
				JointPatientInvestigationTreatmentReviewTbl   jointTreatTbl = null;
				
				int treatrows = 0;
				
				if(request.getParameter("invesTreatTblLength")!=null && !request.getParameter("invesTreatTblLength").equals("")){
					treatrows	=	Integer.parseInt(request.getParameter("invesTreatTblLength"));
					
				}
				for(int i=1;i<=treatrows;i++){
					investigationTreatmentReview = 1;
					log.info("------------:  JointPatientInvestigationTreatmentReviewTbl ---------------");
					jointTreatTbl = new JointPatientInvestigationTreatmentReviewTbl();
					jointTreatTbl.setPatientDetailsTbl(patBean);
					if(request.getParameter("investigation"+i)!=null && !request.getParameter("investigation"+i).equals("")){
						jointTreatTbl.setInvestigation(request.getParameter("investigation"+i));
					}
					if(request.getParameter("reportdate"+i)!=null && !request.getParameter("reportdate"+i).equals("")){
						SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
						String inputText = (request.getParameter("reportdate"+i));;
						Date date = sdf4.parse(inputText);
						jointTreatTbl.setReportDate(date);
					}
					if(request.getParameter("impression"+i)!=null && !request.getParameter("impression"+i).equals("")){
						jointTreatTbl.setImpressionSignificantFindings(request.getParameter("impression"+i));
					}
					jointTreatTbl.setGeneratedBy(genBy);
					jointTreatTbl.setGeneratedTime(resultdate);
					jointTreatTbl.setPatientJointClinicTbl(jointTbl);
					boolean saveflag	=	false;
					saveflag=util.save(jointTreatTbl);
					if(saveflag){
						request.setAttribute("status","Jointclinic Note saved Successfully");
					}else{
						request.setAttribute("status","Failure in Saving Jointclinic Note");
					}
				}
				JointPatientCancerStagingTbl jointCancerTbl = null;
				
				if(request.getParameter("canceryes")!=null && !request.getParameter("canceryes").equals("")){
					jointCancerTbl = new JointPatientCancerStagingTbl();
					
					cancerStaging = 1;		 
					jointCancerTbl.setPatientDetailsTbl(patBean);
					jointCancerTbl.setPatientJointClinicTbl(jointTbl);
					if(request.getParameter("clinclstaging")!=null && !request.getParameter("clinclstaging").equals("")){
						jointCancerTbl.setClinicalStaging(Integer.parseInt(request.getParameter("clinclstaging")));
						if(request.getParameter("ct")!=null && !request.getParameter("ct").equals("")){
							jointCancerTbl.setCt(request.getParameter("ct"));
						}
						if(request.getParameter("cn")!=null && !request.getParameter("cn").equals("")){
							jointCancerTbl.setCn(request.getParameter("cn"));
						}
						if(request.getParameter("cm")!=null && !request.getParameter("cm").equals("")){
							jointCancerTbl.setCm(request.getParameter("cm"));
						}
					}
					else{
						jointCancerTbl.setClinicalStaging(0);
					}
					if(request.getParameter("poststaging")!=null && !request.getParameter("poststaging").equals("")){
						jointCancerTbl.setPostTreatmentStaging(Integer.parseInt(request.getParameter("poststaging")));
					if(request.getParameter("yt")!=null && !request.getParameter("yt").equals("")){
						jointCancerTbl.setYt(request.getParameter("yt"));
					}
					if(request.getParameter("yn")!=null && !request.getParameter("yn").equals("")){
						jointCancerTbl.setYn(request.getParameter("yn"));
					}
					if(request.getParameter("ym")!=null && !request.getParameter("ym").equals("")){
						jointCancerTbl.setYm(request.getParameter("ym"));
					}
					}
					else{
						jointCancerTbl.setPostTreatmentStaging(0);
					}
					if(request.getParameter("pathstaging")!=null && !request.getParameter("pathstaging").equals("")){
						jointCancerTbl.setPathologyStaging(Integer.parseInt(request.getParameter("pathstaging")));
					if(request.getParameter("pt")!=null && !request.getParameter("pt").equals("")){
						jointCancerTbl.setPt(request.getParameter("pt"));
					}
					if(request.getParameter("pn")!=null && !request.getParameter("pn").equals("")){
						jointCancerTbl.setPn(request.getParameter("pn"));
					}
					if(request.getParameter("pm")!=null && !request.getParameter("pm").equals("")){
						jointCancerTbl.setPm(request.getParameter("pm"));
					}
					if(request.getParameter("ypt")!=null && !request.getParameter("ypt").equals("")){
						jointCancerTbl.setYpt(request.getParameter("ypt"));
					}
					if(request.getParameter("ypn")!=null && !request.getParameter("ypn").equals("")){
						jointCancerTbl.setYpn(request.getParameter("ypn"));
					}
					if(request.getParameter("ypm")!=null && !request.getParameter("ypm").equals("")){
						jointCancerTbl.setYpm(request.getParameter("ypm"));
					}
					}else{
						jointCancerTbl.setPathologyStaging(0);
					}
					jointCancerTbl.setGeneratedTime(resultdate);
					boolean saveflag	=	false;
					saveflag=util.save(jointCancerTbl);
					if(saveflag){
						request.setAttribute("status","Jointclinic Note saved Successfully");
					}else{
						request.setAttribute("status","Failure in Saving Jointclinic Note");
					}
				
				}
				
				int priorrows = 0;
				
				JointPatientPriorTreatmentTbl jointPriorTbl =null;
				if(request.getParameter("priorTreatTblLength")!=null && !request.getParameter("priorTreatTblLength").equals("")){
					priorrows	=	Integer.parseInt(request.getParameter("priorTreatTblLength"));
					
				}
				for(int i=1;i<=priorrows;i++){
					priorTreatment = 1;	
					
					log.info("------------:  priorTreatTblLength ---------------");
					jointPriorTbl = new JointPatientPriorTreatmentTbl();
					jointPriorTbl.setPatientDetailsTbl(patBean);
					jointPriorTbl.setPatientJointClinicTbl(jointTbl);
					if(request.getParameter("priormodality"+i)!=null && !request.getParameter("priormodality"+i).equals("")){
						jointPriorTbl.setTreatmentModality(request.getParameter("priormodality"+i));
					}
					if(request.getParameter("priordate"+i)!=null && !request.getParameter("priordate"+i).equals("")){
						SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
						String inputText = (request.getParameter("priordate"+i));
						Date date = sdf4.parse(inputText);
						jointPriorTbl.setTreatmentDate(date);
					}
					if(request.getParameter("priortreatmentdetails"+i)!=null && !request.getParameter("priortreatmentdetails"+i).equals("")){
						jointPriorTbl.setTreatmentDetails(request.getParameter("priortreatmentdetails"+i));
					}
					jointPriorTbl.setGeneratedBy(genBy);
					jointPriorTbl.setGeneratedTime(resultdate);
					boolean saveflag	=	false;
					saveflag=util.save(jointPriorTbl);
					if(saveflag){
						request.setAttribute("status","Jointclinic Note saved Successfully");
					}else{
						request.setAttribute("status","Failure in Saving Jointclinic Note");
					}
				}
				
				JointPatientPlanOfCareTbl jointPlanTbl = new JointPatientPlanOfCareTbl();
				if(request.getParameter("jointplanofcare")!=null && !request.getParameter("jointplanofcare").equals("")){
					jointPlanTbl.setPlanOfCare(request.getParameter("jointplanofcare"));
				}
				if(request.getParameter("plancaretext")!=null && !request.getParameter("plancaretext").equals("")){
					jointPlanTbl.setRemarks(request.getParameter("plancaretext"));
				}
				if(request.getParameter("newtreatplan")!=null && !request.getParameter("newtreatplan").equals("")){
					jointPlanTbl.setNewTreatmentPlan(Integer.parseInt(request.getParameter("newtreatplan")));
					if(request.getParameter("newtreatplantext")!=null && !request.getParameter("newtreatplantext").equals("")){
						jointPlanTbl.setNewTreatmentPlanReason(request.getParameter("newtreatplantext"));
					}
				}
				else{
					jointPlanTbl.setNewTreatmentPlan(0);
				}
				if(request.getParameter("modiftreat")!=null && !request.getParameter("modiftreat").equals("")){
					jointPlanTbl.setModificationOfExisting(Integer.parseInt(request.getParameter("modiftreat")));
					if(request.getParameter("modiftreattext")!=null && !request.getParameter("modiftreattext").equals("")){
						jointPlanTbl.setModificationofExistingReason(request.getParameter("modiftreattext"));
					}
				}else{
					jointPlanTbl.setModificationOfExisting(0);
				}
				if(request.getParameter("contitreat")!=null && !request.getParameter("contitreat").equals("")){
					jointPlanTbl.setContinueExistingTreatment(Integer.parseInt(request.getParameter("contitreat")));
					if(request.getParameter("contitreattext")!=null && !request.getParameter("contitreattext").equals("")){
						jointPlanTbl.setContinueExistingTreatmentReason(request.getParameter("contitreattext"));
					}
				}else{
					jointPlanTbl.setContinueExistingTreatment(0);
				}
				if(request.getParameter("treatstop")!=null && !request.getParameter("treatstop").equals("")){
					jointPlanTbl.setTreatmentTobeStopped(Integer.parseInt(request.getParameter("treatstop")));
					if(request.getParameter("treatstoptext")!=null && !request.getParameter("treatstoptext").equals("")){
						jointPlanTbl.setTreatmentTobeStoppedReason(request.getParameter("treatstoptext"));
					}
				}else{
					jointPlanTbl.setTreatmentTobeStopped(0);
				}
				if(request.getParameter("notreat")!=null && !request.getParameter("notreat").equals("")){
					jointPlanTbl.setNoTreatment(Integer.parseInt(request.getParameter("notreat")));
					if(request.getParameter("notreattext")!=null && !request.getParameter("notreattext").equals("")){
						jointPlanTbl.setNoTreatmentReason(request.getParameter("notreattext"));
					}
				}else{
					jointPlanTbl.setNoTreatment(0);
				}
				
				if(request.getParameter("notreatcomp")!=null && !request.getParameter("notreatcomp").equals("")){
					jointPlanTbl.setTreatmentCompleted(Integer.parseInt(request.getParameter("notreatcomp")));
					if(request.getParameter("notreatcomptext")!=null && !request.getParameter("notreatcomptext").equals("")){
						jointPlanTbl.setTreatmentCompletedReason(request.getParameter("notreatcomptext"));
					}
				}else{
					jointPlanTbl.setTreatmentCompleted(0);
				}
				if(request.getParameter("radicalcurative")!=null && !request.getParameter("radicalcurative").equals("")){
					jointPlanTbl.setRadicalCurative(Integer.parseInt(request.getParameter("radicalcurative")));
					if(request.getParameter("radicalcurativetext")!=null && !request.getParameter("radicalcurativetext").equals("")){
						jointPlanTbl.setRadicalCurativeReason(request.getParameter("radicalcurativetext"));
					}
				}else{
					jointPlanTbl.setRadicalCurative(0);
				}
				if(request.getParameter("palliasympto")!=null && !request.getParameter("palliasympto").equals("")){
					jointPlanTbl.setPalliativeSymptomatic(Integer.parseInt(request.getParameter("palliasympto")));
					if(request.getParameter("palliasymptotext")!=null && !request.getParameter("palliasymptotext").equals("")){
						jointPlanTbl.setPalliativeSymptomaticReason(request.getParameter("palliasymptotext"));
					}
				}else{
					jointPlanTbl.setPalliativeSymptomatic(0);
				}
				jointPlanTbl.setGeneratedTime(resultdate);
				jointPlanTbl.setPatientDetailsTbl(patBean);
				jointPlanTbl.setPatientJointClinicTbl(jointTbl);
				boolean saveflag	=	false;
				saveflag=util.save(jointPlanTbl);
				if(saveflag){
					request.setAttribute("status","Jointclinic Note saved Successfully");
				}else{
					request.setAttribute("status","Failure in Saving Jointclinic Note");
				}
		
				
				JointPatientTreatmentSummaryTbl jointTreatSumTbl = new JointPatientTreatmentSummaryTbl();
				if(request.getParameter("chemotherapytype")!=null && !request.getParameter("chemotherapytype").equals("")){
					jointTreatSumTbl.setChemotherapy(request.getParameter("chemotherapytype"));
				}
				if(request.getParameter("Chemotherapyname")!=null && !request.getParameter("Chemotherapyname").equals("")){
					jointTreatSumTbl.setChemotherapyRemarks(request.getParameter("Chemotherapyname"));
				}
				if(request.getParameter("surgeryname")!=null && !request.getParameter("surgeryname").equals("")){
					jointTreatSumTbl.setSurgeryRemarks(request.getParameter("surgeryname"));
				}
				if(request.getParameter("radiotherapytype")!=null && !request.getParameter("radiotherapytype").equals("")){
					jointTreatSumTbl.setRadiotherapy(request.getParameter("radiotherapytype"));
				}
				if(request.getParameter("Radiotherapyname")!=null && !request.getParameter("Radiotherapyname").equals("")){
					jointTreatSumTbl.setRadiotherapyRemarks(request.getParameter("Radiotherapyname"));
				}
				if(request.getParameter("additionaltype")!=null && !request.getParameter("additionaltype").equals("")){
					jointTreatSumTbl.setAdditional(request.getParameter("additionaltype"));
				}
				if(request.getParameter("additionalext")!=null && !request.getParameter("additionalext").equals("")){
					jointTreatSumTbl.setAdditionalRemarks(request.getParameter("additionalext"));
				}
				if(request.getParameter("treatdetails")!=null && !request.getParameter("treatdetails").equals("")){
					jointTreatSumTbl.setTreatmentDetails(request.getParameter("treatdetails"));
				}
				if(request.getParameter("datecomp")!=null && !request.getParameter("datecomp").equals("")){
					SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
					String inputText = (request.getParameter("datecomp"));;
					Date date = sdf4.parse(inputText);
					jointTreatSumTbl.setDateOfCompletion(date);
				}
				if(request.getParameter("tumor")!=null && !request.getParameter("tumor").equals("")){
					jointTreatSumTbl.setTumor(request.getParameter("tumor"));
				}
				jointTreatSumTbl.setGeneratedTime(resultdate);
				jointTreatSumTbl.setPatientDetailsTbl(patBean);
				jointTreatSumTbl.setPatientJointClinicTbl(jointTbl);
				boolean saveflag1	=	false;
				saveflag1=util.save(jointTreatSumTbl);
				if(saveflag1){
					request.setAttribute("status","Jointclinic Note saved Successfully");
				}else{
					request.setAttribute("status","Failure in Saving Jointclinic Note");
				}
				
				
				jointTbl.setInvestigationTreatmentReview(investigationTreatmentReview);
				jointTbl.setCancerStaging(cancerStaging);
				jointTbl.setPriorTreatment(priorTreatment);
				jointTbl.setPlanOfCare(planOfCare);
				jointTbl.setTreatmentSummary(treatmentSummary);
				util.update(jointTbl);
				
				
				
			}
				else{
					request.setAttribute("status","resubmit");
					return mapping.findForward("success1");
				}
			
				}catch (Exception e) {
				log.error(e);
				}
				response.setHeader("Cache-Control", "no-cache"); 
				return mapping.findForward("success1");
		}
		
	
	public ActionForward getPatientOrganData(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("---: getPatientOrganData method :---");
		try{
			String patId			=	"";
			String patAssessmentId	=	"";
			int patientAssessmentId	=	0;
			PatientInitialAssesmentTbl patinitialBean	=	null;
			ArrayList<OrganPresentingComplaintsTbl>	presComplaintsList	=	null;
			ArrayList<OrganPatientPastHistoryTbl>	pastHistoryList	=	null;
			ArrayList<OrganDiagCancerOutsideTbl>	diaCancerList	=	null;
			ArrayList<OrganTreatIndexCancerTbl>	treatmentCancerList	=	null;
			ArrayList<OrganPatientHistoryTbl>	familyHistoryList	=	null;	
			ArrayList<OrganPatientCoMorbidTbl>	coMorbidList		=	null;	
			ArrayList<OrganPatMenstrualHistoryTbl>	menstrualHistoryList		=	null;	
			ArrayList<OrganPatContraceptionHistoryTbl>	contraceptionalExaList	=	null;	
			ArrayList<OrganPatHrtHistoryTbl>	hrtHistoryList					=	null;	
			ArrayList<OrganPatObstetricHistoryTbl>	obstetricHisList			=	null;	
			ArrayList<OrganPatientGeneralExaminationTbl>	patGenitalExaList	=	null;	
			ArrayList<OrganPatientLifestyleHistoryTbl>	patLifeStyleList	=	null;	
			ArrayList<OrganDifferntialDiagnosisTbl>	patDiffDiagList	=	null;	
			
			PatientOrgansTbl	organSpecificationObject						=	null;
			ArrayList<OrganPatBoneSoftExamTbl>	boneSoftList					=	null;
			ArrayList<OrganPatientRegionalLymphodalExamTbl>	reginalLymphodList	=	null;
			ArrayList<OrganPatientMetastasisTbl>	metaStasisList				=	null;
			ArrayList<OrganPatientSystemicExaminationTbl>	systemicExaList		=	null;
			
			
			ArrayList<OrganPatientLeftBreastLumpTbl>	leftBreastLumpTblList	=	null;		
			ArrayList<OrganPatientLeftBreRegiNodesTbl>	leftBrstRegNodesList	=	null;		
			ArrayList<OrganLeftNippleDischargeTbl>	leftNippleList	=	null;		
			
			ArrayList<OrganPatientRightBreastLumpTbl>	rightBreastLumpTblList	=	null;		
			ArrayList<OrganPatientRightBreRegiNodesTbl>	rightBrstRegNodesList	=	null;		
			ArrayList<OrganRightNippleDischargeTbl>	rightNippleList	=	null;		
			
			ArrayList<OrganPatAbdomenSpeciExamTbl>	perAbdominalSpeExaList	=	null;		
			ArrayList<OrganPatientRectalSpeciExamTbl>	perRectalSpeExaList	=	null;					
			ArrayList<OrganPatientAbdomenExternalTbl>	abdominalExtList	=	null;		
			ArrayList<OrganPatientRectalUrologyExamTbl>	rectalUrologyExaList	=	null;	
			ArrayList<OrganPatientVaginalUrologyExamTbl>	veginalUrologyList	=	null;			
			ArrayList<OrganPatientAbdominalExamTbl>	abdominalExaList	=	null;					
			ArrayList<OrganPatientHeadNeckExamTbl>	headNeckExaList	=	null;				
			ArrayList<OrganPatientNeurologyTbl>	neurologicalExaList	=	null;				
			ArrayList<OrganPatientThoracicExamTbl>	thoracicExaList		=	null;			
			ArrayList<OrganPatientGenitalExamTbl>	genitalExaList		=	null;			
			ArrayList<OrganPatientRectalBimanualExamTbl>	rectalBimanualExaList		=	null;	
			
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patId			=	request.getParameter("patientId");
				if(request.getParameter("patientAssessmentId")!=null && !request.getParameter("patientAssessmentId").equals("")){
					patAssessmentId	=	request.getParameter("patientAssessmentId");
					patinitialBean	=	(PatientInitialAssesmentTbl)util.getObjectWithTwoConditions("PatientInitialAssesmentTbl", "patientAssessmentId", patAssessmentId, "patientDetailsTbl.patientId", patId);
					patientAssessmentId	=	patinitialBean.getPatientAssessmentId();
					if(patinitialBean!=null && patinitialBean.getNegHistory()!=null){
						request.setAttribute("negativeHistory", patinitialBean.getNegHistory());
					}
					if(patinitialBean!=null && patinitialBean.getHisOfPresentIllnes()!=null){
						request.setAttribute("presentillness", patinitialBean.getHisOfPresentIllnes());
					}
				}
				if(patinitialBean!=null && patinitialBean.getPresentingComplaints()!=null){
					presComplaintsList	=	util.tableDetailsForPatientOrgan("OrganPresentingComplaintsTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(presComplaintsList.size()>0){
						request.setAttribute("presComplaintsList",presComplaintsList);
					}
					pastHistoryList	=	util.tableDetailsForPatientOrgan("OrganPatientPastHistoryTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(pastHistoryList.size()>0){
						request.setAttribute("pastHistoryList",pastHistoryList);
					}
					diaCancerList	=	util.tableDetailsForPatientOrgan("OrganDiagCancerOutsideTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(diaCancerList.size()>0){
						request.setAttribute("diaCancerList",diaCancerList);
					}
					treatmentCancerList	=	util.tableDetailsForPatientOrgan("OrganTreatIndexCancerTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(treatmentCancerList.size()>0){
						request.setAttribute("treatmentCancerList",treatmentCancerList);
					}
					familyHistoryList	=	util.tableDetailsForPatientOrgan("OrganPatientHistoryTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(familyHistoryList.size()>0){
						request.setAttribute("familyHistoryList",familyHistoryList);
					}
					coMorbidList	=	util.tableDetailsForPatientOrgan("OrganPatientCoMorbidTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(coMorbidList.size()>0){
						request.setAttribute("coMorbidList",coMorbidList);
					}
					menstrualHistoryList	=	util.tableDetailsForPatientOrgan("OrganPatMenstrualHistoryTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(menstrualHistoryList.size()>0){
						request.setAttribute("menstrualHistoryList",menstrualHistoryList);
					}
					contraceptionalExaList	=	util.tableDetailsForPatientOrgan("OrganPatContraceptionHistoryTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(contraceptionalExaList.size()>0){
						request.setAttribute("contraceptionalExaList",contraceptionalExaList);
					}
					hrtHistoryList	=	util.tableDetailsForPatientOrgan("OrganPatHrtHistoryTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(hrtHistoryList.size()>0){
						request.setAttribute("hrtHistoryList",hrtHistoryList);
					}
					obstetricHisList	=	util.tableDetailsForPatientOrgan("OrganPatObstetricHistoryTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(obstetricHisList.size()>0){
						request.setAttribute("obstetricHisList",obstetricHisList);
					}
					patGenitalExaList	=	util.tableDetailsForPatientOrgan("OrganPatientGeneralExaminationTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(patGenitalExaList.size()>0){
						request.setAttribute("patGenitalExaList",patGenitalExaList);
					}
					patLifeStyleList	=	util.tableDetailsForPatientOrgan("OrganPatientLifestyleHistoryTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(patLifeStyleList.size()>0){
						request.setAttribute("patLifeStyleList",patLifeStyleList);
					}
					
					organSpecificationObject	=	(PatientOrgansTbl)util.getObjectWithTwoConditions("PatientOrgansTbl", "patientInitialAssesmentTbl.patientAssessmentId", patAssessmentId, "patientDetailsTbl.patientId", patId);
					if(organSpecificationObject!=null){
						String organDesc	=	"";
						if(organSpecificationObject.getMasterOrganTbl()!=null && !organSpecificationObject.getMasterOrganTbl().equals("")){
							organDesc	=	organSpecificationObject.getMasterOrganTbl().getOrganDesc();
						}
						
						
						if(organSpecificationObject.getLeftBreastRemarks()!=null && !organSpecificationObject.getLeftBreastRemarks().equals("")){
							request.setAttribute("leftBreastRemarks", organSpecificationObject.getLeftBreastRemarks());
						}
						OrganPatientLeftBreastTbl  patLeftbreastTbl		=	(OrganPatientLeftBreastTbl)util.getObjectWithTwoConditions("OrganPatientLeftBreastTbl", "patientDetailsTbl.patientId", patId,"", "");
						if(patLeftbreastTbl!=null && !patLeftbreastTbl.equals("")){
							request.setAttribute("patLeftbreastTbl",patLeftbreastTbl);
						}
						
						
						leftBreastLumpTblList	=	util.tableDetailsForPatientOrgan("OrganPatientLeftBreastLumpTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(leftBreastLumpTblList.size()>0){
							request.setAttribute("leftBreastLumpTblList",leftBreastLumpTblList);
						}
						leftNippleList	=	util.tableDetailsForPatientOrgan("OrganLeftNippleDischargeTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(leftNippleList.size()>0){
							request.setAttribute("leftNippleList",leftNippleList);
						}
						
						leftBrstRegNodesList	=	util.tableDetailsForPatientOrgan("OrganPatientLeftBreRegiNodesTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(leftBrstRegNodesList.size()>0){
							request.setAttribute("leftBrstRegNodesList",leftBrstRegNodesList);
						}
						
						
						if(organSpecificationObject.getRightBreastRemarks()!=null && !organSpecificationObject.getRightBreastRemarks().equals("")){
							request.setAttribute("rightBreastRemarks", organSpecificationObject.getRightBreastRemarks());
						}
						OrganPatientRightBreastTbl  patRightbreastTbl		=	(OrganPatientRightBreastTbl)util.getObjectWithTwoConditions("OrganPatientRightBreastTbl", "patientDetailsTbl.patientId", patId,"", "");
						if(patRightbreastTbl!=null && !patRightbreastTbl.equals("")){
							request.setAttribute("patRightbreastTbl",patRightbreastTbl);
						}
						rightBreastLumpTblList	=	util.tableDetailsForPatientOrgan("OrganPatientRightBreastLumpTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(rightBreastLumpTblList.size()>0){
							request.setAttribute("rightBreastLumpTblList",rightBreastLumpTblList);
						}
						rightBrstRegNodesList	=	util.tableDetailsForPatientOrgan("OrganPatientRightBreRegiNodesTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(rightBrstRegNodesList.size()>0){
							request.setAttribute("rightBrstRegNodesList",rightBrstRegNodesList);
						}
						rightNippleList	=	util.tableDetailsForPatientOrgan("OrganRightNippleDischargeTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(rightNippleList.size()>0){
							request.setAttribute("rightNippleList",rightNippleList);
						}
						patDiffDiagList	=	util.tableDetailsForPatientOrgan("OrganDifferntialDiagnosisTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(patDiffDiagList.size()>0){
							request.setAttribute("patDiffDiagList",patDiffDiagList);
						}
						
						int bonesOfSoft		=	0;
						if(organSpecificationObject.getBonesOfTbl()!=null && !organSpecificationObject.getBonesOfTbl().equals("")){
							bonesOfSoft		=	organSpecificationObject.getBonesOfTbl();
						}
						if(bonesOfSoft==1){
							boneSoftList	=	util.tableDetailsForPatientOrgan("OrganPatBoneSoftExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(boneSoftList.size()>0){
								request.setAttribute("boneSoftList",boneSoftList);
								if(organSpecificationObject.getBonesOfRemarks()!=null && !organSpecificationObject.getBonesOfRemarks().equals("")){
									request.setAttribute("bonesOfRemarks", organSpecificationObject.getBonesOfRemarks());
								}
							}
						}else{
							if(organSpecificationObject.getBonesOfRemarks()!=null && !organSpecificationObject.getBonesOfRemarks().equals("")){
								request.setAttribute("bonesOfRemarks", organSpecificationObject.getBonesOfRemarks());
							}
						}
						int reginalLymphod	=	0;
						if(organSpecificationObject.getRegionalLymphosalTbl()!=null && !organSpecificationObject.getRegionalLymphosalTbl().equals("")){
							reginalLymphod	=	organSpecificationObject.getRegionalLymphosalTbl();
						}
						if(reginalLymphod==1){
							reginalLymphodList	=	util.tableDetailsForPatientOrgan("OrganPatientRegionalLymphodalExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(reginalLymphodList.size()>0){
								request.setAttribute("reginalLymphodList",reginalLymphodList);
								if(organSpecificationObject.getRegionalLymphosalRemarks()!=null && !organSpecificationObject.getRegionalLymphosalRemarks().equals("")){
									request.setAttribute("reginalLymphodRemarks", organSpecificationObject.getRegionalLymphosalRemarks());
								}
							}
						}else{
							if(organSpecificationObject.getRegionalLymphosalRemarks()!=null && !organSpecificationObject.getRegionalLymphosalRemarks().equals("")){
								request.setAttribute("reginalLymphodRemarks", organSpecificationObject.getRegionalLymphosalRemarks());
							}
						}
						int metaStasis		=	0;
						if(organSpecificationObject.getMetasisTbl()!=null && !organSpecificationObject.getMetasisTbl().equals("")){
							metaStasis		=	organSpecificationObject.getMetasisTbl();
						}
						if(metaStasis==1){
							metaStasisList	=	util.tableDetailsForPatientOrgan("OrganPatientMetastasisTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(metaStasisList.size()>0){
								request.setAttribute("metaStasisList",metaStasisList);
								if(organSpecificationObject.getMetasisRemarks()!=null && !organSpecificationObject.getMetasisRemarks().equals("")){
									request.setAttribute("metaStasisRemarks", organSpecificationObject.getMetasisRemarks());
								}
							}
						}else{
							if(organSpecificationObject.getMetasisRemarks()!=null && !organSpecificationObject.getMetasisRemarks().equals("")){
								request.setAttribute("metaStasisRemarks", organSpecificationObject.getMetasisRemarks());
							}
						}
						int systemicExa		=	0;
						if(organSpecificationObject.getSystemicExamTbl()!=null && !organSpecificationObject.getSystemicExamTbl().equals("")){
							systemicExa		=	organSpecificationObject.getSystemicExamTbl();
						}
						if(systemicExa==1){
							systemicExaList	=	util.tableDetailsForPatientOrgan("OrganPatientSystemicExaminationTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(systemicExaList.size()>0){
								request.setAttribute("systemicExaList",systemicExaList);
								if(organSpecificationObject.getSystemicExamTblRemarks()!=null && !organSpecificationObject.getSystemicExamTblRemarks().equals("")){
									request.setAttribute("systemicExaRemarks", organSpecificationObject.getSystemicExamTblRemarks());
								}
							}
						}else{
							if(organSpecificationObject.getSystemicExamTblRemarks()!=null && !organSpecificationObject.getSystemicExamTblRemarks().equals("")){
								request.setAttribute("systemicExaRemarks", organSpecificationObject.getSystemicExamTblRemarks());
							}
						}
						int perAbdominal	=	0;
						if(organSpecificationObject.getPerAbdomenSpecificExamTbl()!=null && !organSpecificationObject.getPerAbdomenSpecificExamTbl().equals("")){
							perAbdominal	=	organSpecificationObject.getPerAbdomenSpecificExamTbl();
						}
						if(perAbdominal==1){
							perAbdominalSpeExaList	=	util.tableDetailsForPatientOrgan("OrganPatAbdomenSpeciExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(perAbdominalSpeExaList.size()>0){
								request.setAttribute("perAbdominalSpeExaList",perAbdominalSpeExaList);
								if(organSpecificationObject.getPerAbdomenSpecificExamRemarks()!=null && !organSpecificationObject.getPerAbdomenSpecificExamRemarks().equals("")){
									request.setAttribute("perAbdominalSpeExaRemarks", organSpecificationObject.getPerAbdomenSpecificExamRemarks());
								}
							}
						}else{
							if(organSpecificationObject.getPerAbdomenSpecificExamRemarks()!=null && !organSpecificationObject.getPerAbdomenSpecificExamRemarks().equals("")){
								request.setAttribute("perAbdominalSpeExaRemarks", organSpecificationObject.getPerAbdomenSpecificExamRemarks());
							}
						}
						int perRectal		=	0;
						if(organSpecificationObject.getPerRectalSpecificExamTbl()!=null && !organSpecificationObject.getPerRectalSpecificExamTbl().equals("")){
							perRectal		=	organSpecificationObject.getPerRectalSpecificExamTbl();
						}
						if(perRectal==1){
							perRectalSpeExaList	=	util.tableDetailsForPatientOrgan("OrganPatientRectalSpeciExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(perRectalSpeExaList.size()>0){
								request.setAttribute("perRectalSpeExaList",perRectalSpeExaList);
								if(organSpecificationObject.getPerRectalSpecificExamRemarks()!=null && !organSpecificationObject.getPerRectalSpecificExamRemarks().equals("")){
									request.setAttribute("perRectalSpeExaRemarks", organSpecificationObject.getPerRectalSpecificExamRemarks());
								}
							}
						}else{
							if(organSpecificationObject.getPerRectalSpecificExamRemarks()!=null && !organSpecificationObject.getPerRectalSpecificExamRemarks().equals("")){
								request.setAttribute("perRectalSpeExaRemarks", organSpecificationObject.getPerRectalSpecificExamRemarks());
							}
						}
						int genitalExam	=	0;
						if(organSpecificationObject.getGenitalExamTbl()!=null && !organSpecificationObject.getGenitalExamTbl().equals("")){
							genitalExam	=	organSpecificationObject.getGenitalExamTbl();
						}
						if(genitalExam==1){
							genitalExaList	=	util.tableDetailsForPatientOrgan("OrganPatientGenitalExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(genitalExaList.size()>0){
								request.setAttribute("genitalExaList",genitalExaList);
								if(organSpecificationObject.getGenitalExamTblRemarks()!=null && !organSpecificationObject.getGenitalExamTblRemarks().equals("")){
									request.setAttribute("genitalExamRemarks", organSpecificationObject.getGenitalExamTblRemarks());
								}
							}
						}else{
							if(organSpecificationObject.getGenitalExamTblRemarks()!=null && !organSpecificationObject.getGenitalExamTblRemarks().equals("")){
								request.setAttribute("genitalExamRemarks", organSpecificationObject.getGenitalExamTblRemarks());
							}
						}
							rectalBimanualExaList	=	util.tableDetailsForPatientOrgan("OrganPatientRectalBimanualExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(rectalBimanualExaList.size()>0){
								request.setAttribute("rectalBimanualExaList",rectalBimanualExaList);
							}
						int perAbdominalExraGen	=	0;
						if(organSpecificationObject.getPerAbdomenExterGentaliaExamTbl()!=null && !organSpecificationObject.getPerAbdomenExterGentaliaExamTbl().equals("")){
							perAbdominalExraGen	=	organSpecificationObject.getPerAbdomenExterGentaliaExamTbl();
						}
						if(perAbdominalExraGen==1){
							abdominalExtList	=	util.tableDetailsForPatientOrgan("OrganPatientAbdomenExternalTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(abdominalExtList.size()>0){
								request.setAttribute("abdominalExtList",abdominalExtList);
								if(organSpecificationObject.getPerAbdomenExterGentaliaExamRemarks()!=null && !organSpecificationObject.getPerAbdomenExterGentaliaExamRemarks().equals("")){
									request.setAttribute("perAbdominalExraGenRemarks", organSpecificationObject.getPerAbdomenExterGentaliaExamRemarks());
								}
							}
						}else{
							if(organSpecificationObject.getPerAbdomenExterGentaliaExamRemarks()!=null && !organSpecificationObject.getPerAbdomenExterGentaliaExamRemarks().equals("")){
								request.setAttribute("perAbdominalExraGenRemarks", organSpecificationObject.getPerAbdomenExterGentaliaExamRemarks());
							}
						}
						int perRectalExraGen	=	0;
						if(organSpecificationObject.getPerRectalExamTbl()!=null && !organSpecificationObject.getPerRectalExamTbl().equals("")){
							perRectalExraGen	=	organSpecificationObject.getPerRectalExamTbl();
						}
						if(perRectalExraGen==1){
							rectalUrologyExaList	=	util.tableDetailsForPatientOrgan("OrganPatientRectalUrologyExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(rectalUrologyExaList.size()>0){
								request.setAttribute("rectalUrologyExaList",rectalUrologyExaList);
								if(organSpecificationObject.getPerRectalExamRemarks()!=null && !organSpecificationObject.getPerRectalExamRemarks().equals("")){
									request.setAttribute("perRectalExamRemarks", organSpecificationObject.getPerRectalExamRemarks());
								}
							}
						}else{
							if(organSpecificationObject.getPerRectalExamRemarks()!=null && !organSpecificationObject.getPerRectalExamRemarks().equals("")){
								request.setAttribute("perRectalExamRemarks", organSpecificationObject.getPerRectalExamRemarks());
							}
						}
						int perVeginalExraGen	=	0;
						if(organSpecificationObject.getPerVaginalExamTbl()!=null && !organSpecificationObject.getPerVaginalExamTbl().equals("")){
							perVeginalExraGen	=	organSpecificationObject.getPerVaginalExamTbl();
						}
						if(perVeginalExraGen==1){
							veginalUrologyList	=	util.tableDetailsForPatientOrgan("OrganPatientVaginalUrologyExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(veginalUrologyList.size()>0){
								request.setAttribute("veginalUrologyList",veginalUrologyList);
								if(organSpecificationObject.getPerVaginalExamRemarks()!=null && !organSpecificationObject.getPerVaginalExamRemarks().equals("")){
									request.setAttribute("perVaginalExamRemarks", organSpecificationObject.getPerVaginalExamRemarks());
								}
							}
						}else{
							if(organSpecificationObject.getPerVaginalExamRemarks()!=null && !organSpecificationObject.getPerVaginalExamRemarks().equals("")){
								request.setAttribute("perVaginalExamRemarks", organSpecificationObject.getPerVaginalExamRemarks());
							}
						}
						int abdominalExa	=	0;
						if(organSpecificationObject.getAbdominalExamTbl()!=null && !organSpecificationObject.getAbdominalExamTbl().equals("")){
							abdominalExa	=	organSpecificationObject.getAbdominalExamTbl();
						}
						if(abdominalExa==1){
							abdominalExaList	=	util.tableDetailsForPatientOrgan("OrganPatientAbdominalExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(abdominalExaList.size()>0){
								request.setAttribute("abdominalExaList",abdominalExaList);
								if(organSpecificationObject.getAbdominalExamRemarks()!=null && !organSpecificationObject.getAbdominalExamRemarks().equals("")){
									request.setAttribute("abdominalExamRemarks", organSpecificationObject.getAbdominalExamRemarks());
								}
							}
						}else{
							if(organSpecificationObject.getAbdominalExamRemarks()!=null && !organSpecificationObject.getAbdominalExamRemarks().equals("")){
								request.setAttribute("abdominalExamRemarks", organSpecificationObject.getAbdominalExamRemarks());
							}
						}
						
						int headNeckExa	=	0;
						if(organSpecificationObject.getHeadneckExamTbl()!=null && !organSpecificationObject.getHeadneckExamTbl().equals("")){
							headNeckExa	=	organSpecificationObject.getHeadneckExamTbl();
						}
						if(headNeckExa==1){
							headNeckExaList	=	util.tableDetailsForPatientOrgan("OrganPatientHeadNeckExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(headNeckExaList.size()>0){
								request.setAttribute("headNeckExaList",headNeckExaList);
								if(organSpecificationObject.getHeadneckExamRemarks()!=null && !organSpecificationObject.getHeadneckExamRemarks().equals("")){
									request.setAttribute("headNeckExamRemarks", organSpecificationObject.getHeadneckExamRemarks());
								}
							}
						}else{
							if(organSpecificationObject.getHeadneckExamRemarks()!=null && !organSpecificationObject.getHeadneckExamRemarks().equals("")){
								request.setAttribute("headNeckExamRemarks", organSpecificationObject.getHeadneckExamRemarks());
							}
						}
						int neurologicalExa	=	0;
						if(organSpecificationObject.getNeurologicalExamTbl()!=null && !organSpecificationObject.getNeurologicalExamTbl().equals("")){
							neurologicalExa	=	organSpecificationObject.getNeurologicalExamTbl();
						}
						if(neurologicalExa==1){
							neurologicalExaList	=	util.tableDetailsForPatientOrgan("OrganPatientNeurologyTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(neurologicalExaList.size()>0){
								request.setAttribute("neurologicalExaList",neurologicalExaList);
								if(organSpecificationObject.getNeurologicalExamRemarks()!=null && !organSpecificationObject.getNeurologicalExamRemarks().equals("")){
									request.setAttribute("neurologicalExaRemarks", organSpecificationObject.getNeurologicalExamRemarks());
								}
							}
						}else{
							if(organSpecificationObject.getNeurologicalExamRemarks()!=null && !organSpecificationObject.getNeurologicalExamRemarks().equals("")){
								request.setAttribute("neurologicalExaRemarks", organSpecificationObject.getNeurologicalExamRemarks());
							}
						}
						int thoracicExa	=	0;
						if(organSpecificationObject.getThoracicExamTbl()!=null && !organSpecificationObject.getThoracicExamTbl().equals("")){
							thoracicExa	=	organSpecificationObject.getThoracicExamTbl();
						}
						if(thoracicExa==1){
							thoracicExaList	=	util.tableDetailsForPatientOrgan("OrganPatientThoracicExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(thoracicExaList.size()>0){
								request.setAttribute("thoracicExaList",thoracicExaList);
								if(organSpecificationObject.getThoracicExamRemarks()!=null && !organSpecificationObject.getThoracicExamRemarks().equals("")){
									request.setAttribute("thoracicExamRemarks", organSpecificationObject.getThoracicExamRemarks());
								}
							}
						}else{
							if(organSpecificationObject.getThoracicExamRemarks()!=null && !organSpecificationObject.getThoracicExamRemarks().equals("")){
								request.setAttribute("thoracicExamRemarks", organSpecificationObject.getThoracicExamRemarks());
							}
						}
						PatientFinalDignosisTbl patFinDiagTbl		=	(PatientFinalDignosisTbl)util.getObjectWithTwoConditions("PatientFinalDignosisTbl", "patientDetailsTbl.patientId", patId,"", "");
						if(patFinDiagTbl!=null && !patFinDiagTbl.equals("")){
							request.setAttribute("patFinDiagTbl",patFinDiagTbl);
						}
						OrganPatientMensturalStatusTbl patMensTbl		=	(OrganPatientMensturalStatusTbl)util.getObjectWithTwoConditions("OrganPatientMensturalStatusTbl", "patientDetailsTbl.patientId", patId,"", "");
						if(patMensTbl!=null && !patMensTbl.equals("")){
							request.setAttribute("patMensTbl",patMensTbl);
						}
						request.setAttribute("organDesc",organDesc);
						request.setAttribute("organSpecificationObject",organSpecificationObject);
					}
				}
			}
			if(patinitialBean!=null){
				request.setAttribute("patInitialBean",patinitialBean);
			}
			return mapping.findForward("patOrganDisplayForm");
		}catch (JsonIOException e) {
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("patOrganDisplayForm");
		}
	}
	
	public ActionForward fetch1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----------:fetch:----------"+LoginUserInfo.getUserInfo(request));
		try{  
			String patId = "";
			String epi = "";
			String patientJointId	=	"";
			int patientJointtId	=	0;
			String payrCategory = "";
			
			PatientJointClinicTbl patjointBean	=	null;
			ArrayList<JointPatientCancerStagingTbl>	cancerStagingList	=	null;
			ArrayList<JointPatientInvestigationTreatmentReviewTbl>	treatmentReviewList	=	null;
			ArrayList<JointPatientPlanOfCareTbl>	planOfCareList	=	null;
			ArrayList<JointPatientPriorTreatmentTbl>	priorTreatmentList	=	null;
			ArrayList<JointPatientTreatmentSummaryTbl>	treatmentSummaryList	=	null;	
			
			
			if(request.getParameter("patientId")!=null)
			{
				patId=request.getParameter("patientId");
			}
			if(request.getParameter("episodeId")!=null)
			{
				epi=request.getParameter("episodeId");
			}
			if(request.getParameter("payrCategory")!=null)
			{
				payrCategory=request.getParameter("payrCategory");
			}
			EpisodeDetailsTbl bean		=	(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", epi,"", "");
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patId			=	request.getParameter("patientId");
				
				Integer patientJointId1					=		dao.getpatientJointId(patId);
				
				if(patientJointId1!=null && !patientJointId1.equals("")){
					patientJointId	=	patientJointId1.toString();
					patjointBean	=	(PatientJointClinicTbl)util.getObjectWithTwoConditions("PatientJointClinicTbl", "patientJointId", patientJointId, "patientDetailsTbl.patientId", patId);
					patientJointtId	=	patjointBean.getPatientJointId();
					
				}
				if(patjointBean!=null){
					request.setAttribute("patjointBean",patjointBean);
				}
				
				if(patjointBean!=null && patjointBean.getInvestigationTreatmentReview()!=null){
					treatmentReviewList	=	util.tableDetailsForPatientOrgan("JointPatientInvestigationTreatmentReviewTbl", "patientJointClinicTbl.patientJointId", patientJointtId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(treatmentReviewList.size()>0){
						request.setAttribute("treatmentReviewList",treatmentReviewList);
					}
					cancerStagingList	=	util.tableDetailsForPatientOrgan("JointPatientCancerStagingTbl", "patientJointClinicTbl.patientJointId", patientJointtId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(cancerStagingList.size()>0){
						request.setAttribute("cancerStagingList",cancerStagingList);
					}
					planOfCareList	=	util.tableDetailsForPatientOrgan("JointPatientPlanOfCareTbl", "patientJointClinicTbl.patientJointId", patientJointtId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(planOfCareList.size()>0){
						request.setAttribute("planOfCareList",planOfCareList);
					}
					priorTreatmentList	=	util.tableDetailsForPatientOrgan("JointPatientPriorTreatmentTbl", "patientJointClinicTbl.patientJointId", patientJointtId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(priorTreatmentList.size()>0){
						request.setAttribute("priorTreatmentList",priorTreatmentList);
					}
					treatmentSummaryList	=	util.tableDetailsForPatientOrgan("JointPatientTreatmentSummaryTbl", "patientJointClinicTbl.patientJointId", patientJointtId, "patientDetailsTbl.patientId", patId, "", "", "");
					if(treatmentSummaryList.size()>0){
						request.setAttribute("treatmentSummaryList",treatmentSummaryList);
					}
				}
			request.setAttribute("patientId1", patId);
			request.setAttribute("episodeId1", epi);
			request.setAttribute("epibean",bean);
			request.setAttribute("payrCategory",payrCategory);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("successForJoint");
	}
	

	public ActionForward getPatientJointClinicData(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		log.info("---: getPatientOrganData method :---");
		try{
			String patId			=	"";
			String patJointClinicId	=	"";
			int patientJointClinicId	=	0;
			
			PatientJointClinicTbl jointClinicBean	=	null;		
			ArrayList<JointPatientCancerStagingTbl>	cancerStagingList	=	null;
			ArrayList<JointPatientInvestigationTreatmentReviewTbl>	treatmentReviewList	=	null;
			ArrayList<JointPatientPlanOfCareTbl>	planOfCareList	=	null;
			ArrayList<JointPatientPriorTreatmentTbl>	priorTreatmentList	=	null;
			ArrayList<JointPatientTreatmentSummaryTbl>	treatmentSummaryList	=	null;	
			
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patId			=	request.getParameter("patientId");
				if(request.getParameter("patientJointClinicId")!=null && !request.getParameter("patientJointClinicId").equals("")){
					patJointClinicId	=	request.getParameter("patientJointClinicId");
					jointClinicBean	=	(PatientJointClinicTbl)util.getObjectWithTwoConditions("PatientJointClinicTbl", "patientJointId", patJointClinicId, "patientDetailsTbl.patientId", patId);
					patientJointClinicId	=	jointClinicBean.getPatientJointId();
					
				}
				if(jointClinicBean!=null){
					int cancerStagingFlag	=	0;
					if(jointClinicBean.getCancerStaging()!=null && !jointClinicBean.getCancerStaging().equals("")){
						cancerStagingFlag	=	jointClinicBean.getCancerStaging();
					}
					if(cancerStagingFlag==1){
						cancerStagingList	=	util.tableDetailsForPatientOrgan("JointPatientCancerStagingTbl", "patientJointClinicTbl.patientJointId", patientJointClinicId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(cancerStagingList.size()>0){
							request.setAttribute("cancerStagingList",cancerStagingList);
						}
					}
					int investigationTreatmentReviewFlag   =   0;
					if(jointClinicBean.getInvestigationTreatmentReview()!=null && !jointClinicBean.getInvestigationTreatmentReview().equals("")){
						investigationTreatmentReviewFlag	=	jointClinicBean.getInvestigationTreatmentReview();
					}
					if(investigationTreatmentReviewFlag==1){
						treatmentReviewList	=	util.tableDetailsForPatientOrgan("JointPatientInvestigationTreatmentReviewTbl", "patientJointClinicTbl.patientJointId", patientJointClinicId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(treatmentReviewList.size()>0){
							request.setAttribute("treatmentReviewList",treatmentReviewList);
						}
					}
					int planOfCareFlag   =  0;
					if(jointClinicBean.getPlanOfCare()!=null && !jointClinicBean.getPlanOfCare().equals("")){
						planOfCareFlag	=	jointClinicBean.getPlanOfCare();
					}
					if(planOfCareFlag==1){
						planOfCareList	=	util.tableDetailsForPatientOrgan("JointPatientPlanOfCareTbl", "patientJointClinicTbl.patientJointId", patientJointClinicId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(planOfCareList.size()>0){
							request.setAttribute("planOfCareList",planOfCareList);
						}
					}
					int priorTreatmentFlag  =  0;
					if(jointClinicBean.getPriorTreatment()!=null && !jointClinicBean.getPriorTreatment().equals("")){
						priorTreatmentFlag	=	jointClinicBean.getPriorTreatment();
					}
					if(priorTreatmentFlag==1){
						priorTreatmentList	=	util.tableDetailsForPatientOrgan("JointPatientPriorTreatmentTbl", "patientJointClinicTbl.patientJointId", patientJointClinicId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(priorTreatmentList.size()>0){
							request.setAttribute("priorTreatmentList",priorTreatmentList);
						}
					}
					int treatmentSummaryFlag  =  0;
					if(jointClinicBean.getTreatmentSummary()!=null && !jointClinicBean.getTreatmentSummary().equals("")){
						treatmentSummaryFlag	=	jointClinicBean.getTreatmentSummary();
					}
					if(treatmentSummaryFlag==1){
						treatmentSummaryList	=	util.tableDetailsForPatientOrgan("JointPatientTreatmentSummaryTbl", "patientJointClinicTbl.patientJointId", patientJointClinicId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(treatmentSummaryList.size()>0){
							request.setAttribute("treatmentSummaryList",treatmentSummaryList);
						}					
					}
				}
				
			}
			if(jointClinicBean!=null){
				request.setAttribute("jointClinicBean",jointClinicBean);
			}
			return mapping.findForward("jointClinicDisplayForm");
		}catch (JsonIOException e) {
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("jointClinicDisplayForm");
		}
	}
	
		public ActionForward getOpReviewNoteData(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			log.info("---: getOpReviewNoteData method :---");
			try{
				String patId			=	"";
				String opReviewId		=	"";
				OpReviewNoteTbl OpReviewBean	=	null;		
				
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patId			=	request.getParameter("patientId");
					if(request.getParameter("patientOpReviewId")!=null && !request.getParameter("patientOpReviewId").equals("")){
						opReviewId	=	request.getParameter("patientOpReviewId");
						OpReviewBean	=	(OpReviewNoteTbl)util.getObjectWithTwoConditions("OpReviewNoteTbl", "opReviewId", opReviewId, "patientDetailsTbl.patientId", patId);
					}
					if(OpReviewBean!=null){
						request.setAttribute("OpReviewBean",OpReviewBean);
					}
				}
				return mapping.findForward("opReviewNoteDisplayForm");
			}catch (JsonIOException e) {
				e.printStackTrace();
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("opReviewNoteDisplayForm");
			}
		}
		public ActionForward getFollowNoteData(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			log.info("---: getFollowNoteData method :---");
			try{
				String patId				=	"";
				String followupNoteId		=	"";
				FollowupNoteTbl followUpNoteBean	=	null;		
				
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patId			=	request.getParameter("patientId");
					if(request.getParameter("patientfollowUpNoteId")!=null && !request.getParameter("patientfollowUpNoteId").equals("")){
						followupNoteId	=	request.getParameter("patientfollowUpNoteId");
						followUpNoteBean	=	(FollowupNoteTbl)util.getObjectWithTwoConditions("FollowupNoteTbl", "followupNoteId", followupNoteId, "patientDetailsTbl.patientId", patId);
					}
					if(followUpNoteBean!=null){
						request.setAttribute("followUpNoteBean",followUpNoteBean);
					}
				}
				return mapping.findForward("followUpNoteDisplayForm");
			}catch (JsonIOException e) {
				e.printStackTrace();
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("followUpNoteDisplayForm");
			}
		}
	
		public ActionForward fetch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			log.info("---: getPatientOrganData method :---");
			try{
				String patId			=	"";
				String epi              =   "";
				String patAssessmentId	=	"";
				int patientAssessmentId	=	0;
				String payrCategory = "";
				PatientInitialAssesmentTbl patinitialBean	=	null;
				ArrayList<OrganPresentingComplaintsTbl>	presComplaintsList	=	null;
				ArrayList<OrganPatientPastHistoryTbl>	pastHistoryList	=	null;
				ArrayList<OrganDiagCancerOutsideTbl>	diaCancerList	=	null;
				ArrayList<OrganTreatIndexCancerTbl>	treatmentCancerList	=	null;
				ArrayList<OrganPatientHistoryTbl>	familyHistoryList	=	null;	
				ArrayList<OrganPatientCoMorbidTbl>	coMorbidList		=	null;	
				ArrayList<OrganPatientLifestyleHistoryTbl>	lifeStyleList	=	null;
				ArrayList<OrganPatMenstrualHistoryTbl>	menstrualHistoryList		=	null;	
				ArrayList<OrganPatContraceptionHistoryTbl>	contraceptionalExaList	=	null;	
				ArrayList<OrganPatHrtHistoryTbl>	hrtHistoryList					=	null;	
				ArrayList<OrganPatObstetricHistoryTbl>	obstetricHisList			=	null;	
				ArrayList<OrganPatientGeneralExaminationTbl>	patGenitalExaList	=	null;	
				ArrayList<OrganDifferntialDiagnosisTbl>	patDiffList	=	null;
				
				PatientOrgansTbl	organSpecificationObject						=	null;
				ArrayList<OrganPatBoneSoftExamTbl>	boneSoftList					=	null;
				ArrayList<OrganPatientRegionalLymphodalExamTbl>	reginalLymphodList	=	null;
				ArrayList<OrganPatientMetastasisTbl>	metaStasisList				=	null;
				ArrayList<OrganPatientSystemicExaminationTbl>	systemicExaList		=	null;
				
				ArrayList<OrganPatientLeftBreastTbl>	leftBreastTblList			=	null;		
				ArrayList<OrganPatientLeftBreastLumpTbl>	leftBreastLumpTblList	=	null;		
				ArrayList<OrganPatientLeftBreRegiNodesTbl>	leftBrstRegNodesList	=	null;		
				ArrayList<OrganLeftNippleDischargeTbl>	leftNippleList	=	null;		

				ArrayList<OrganPatientRightBreastTbl>	rightBreastTblList			=	null;		
				ArrayList<OrganPatientRightBreastLumpTbl>	rightBreastLumpTblList	=	null;	
				ArrayList<OrganPatientRightBreRegiNodesTbl>	rightBrstRegNodesList	=	null;	
				ArrayList<OrganRightNippleDischargeTbl>	rightNippleList	=	null;		
				
				
				ArrayList<OrganPatAbdomenSpeciExamTbl>	perAbdominalSpeExaList	=	null;		
				ArrayList<OrganPatientRectalSpeciExamTbl>	perRectalSpeExaList	=	null;				
				ArrayList<OrganPatientAbdomenExternalTbl>	abdominalExtList	=	null;		
				ArrayList<OrganPatientRectalUrologyExamTbl>	rectalUrologyExaList	=	null;	
				ArrayList<OrganPatientVaginalUrologyExamTbl>	veginalUrologyList	=	null;		
				ArrayList<OrganPatientAbdominalExamTbl>	abdominalExaList	=	null;					
				ArrayList<OrganPatientHeadNeckExamTbl>	headNeckExaList	=	null;				
				ArrayList<OrganPatientNeurologyTbl>	neurologicalExaList	=	null;						
				ArrayList<OrganPatientThoracicExamTbl>	thoracicExaList		=	null;			
				ArrayList<OrganPatientGenitalExamTbl>	genitalExaList		=	null;			
				ArrayList<OrganPatientRectalBimanualExamTbl>	rectalBimanualExaList		=	null;	
				
				if(request.getParameter("episodeId")!=null)
				{
					epi=request.getParameter("episodeId");
				}
				EpisodeDetailsTbl bean		=	(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", epi,"", "");			
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patId			=	request.getParameter("patientId");
					
					Integer patientAssessmentId1					=		dao.getpatientAssessmentId(patId);
					
					if(patientAssessmentId1!=null && !patientAssessmentId1.equals("")){
						patAssessmentId	=	patientAssessmentId1.toString();
						patinitialBean	=	(PatientInitialAssesmentTbl)util.getObjectWithTwoConditions("PatientInitialAssesmentTbl", "patientAssessmentId", patAssessmentId, "patientDetailsTbl.patientId", patId);
						patientAssessmentId	=	patinitialBean.getPatientAssessmentId();
						if(patinitialBean!=null && patinitialBean.getNegHistory()!=null){
							request.setAttribute("negativeHistory", patinitialBean.getNegHistory());
						}
					}
					if(patinitialBean!=null && patinitialBean.getPresentingComplaints()!=null){
						presComplaintsList	=	util.tableDetailsForPatientOrgan("OrganPresentingComplaintsTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(presComplaintsList.size()>0){
							request.setAttribute("presComplaintsList",presComplaintsList);
						}
						pastHistoryList	=	util.tableDetailsForPatientOrgan("OrganPatientPastHistoryTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(pastHistoryList.size()>0){
							request.setAttribute("pastHistoryList",pastHistoryList);
						}
						diaCancerList	=	util.tableDetailsForPatientOrgan("OrganDiagCancerOutsideTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(diaCancerList.size()>0){
							request.setAttribute("diaCancerList",diaCancerList);
						}
						treatmentCancerList	=	util.tableDetailsForPatientOrgan("OrganTreatIndexCancerTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(treatmentCancerList.size()>0){
							request.setAttribute("treatmentCancerList",treatmentCancerList);
						}
						familyHistoryList	=	util.tableDetailsForPatientOrgan("OrganPatientHistoryTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(familyHistoryList.size()>0){
							request.setAttribute("familyHistoryList",familyHistoryList);
						}
						coMorbidList	=	util.tableDetailsForPatientOrgan("OrganPatientCoMorbidTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(coMorbidList.size()>0){
							request.setAttribute("coMorbidList",coMorbidList);
						}
						lifeStyleList	=	util.tableDetailsForPatientOrgan("OrganPatientLifestyleHistoryTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(lifeStyleList.size()>0){
							request.setAttribute("lifeStyleList",lifeStyleList);
						}
						menstrualHistoryList	=	util.tableDetailsForPatientOrgan("OrganPatMenstrualHistoryTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(menstrualHistoryList.size()>0){
							request.setAttribute("menstrualHistoryList",menstrualHistoryList);
						}
						contraceptionalExaList	=	util.tableDetailsForPatientOrgan("OrganPatContraceptionHistoryTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(contraceptionalExaList.size()>0){
							request.setAttribute("contraceptionalExaList",contraceptionalExaList);
						}
						hrtHistoryList	=	util.tableDetailsForPatientOrgan("OrganPatHrtHistoryTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(hrtHistoryList.size()>0){
							request.setAttribute("hrtHistoryList",hrtHistoryList);
						}
						obstetricHisList	=	util.tableDetailsForPatientOrgan("OrganPatObstetricHistoryTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(obstetricHisList.size()>0){
							request.setAttribute("obstetricHisList",obstetricHisList);
						}
						patGenitalExaList	=	util.tableDetailsForPatientOrgan("OrganPatientGeneralExaminationTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(patGenitalExaList.size()>0){
							request.setAttribute("patGenitalExaList",patGenitalExaList);
						}
						patDiffList	=	util.tableDetailsForPatientOrgan("OrganDifferntialDiagnosisTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
						if(patDiffList.size()>0){
							request.setAttribute("patDiffList",patDiffList);
						}
						organSpecificationObject	=	(PatientOrgansTbl)util.getObjectWithTwoConditions("PatientOrgansTbl", "patientInitialAssesmentTbl.patientAssessmentId", patAssessmentId, "patientDetailsTbl.patientId", patId);
						if(organSpecificationObject!=null){
							String organDesc	=	"";
							if(organSpecificationObject.getMasterOrganTbl()!=null && !organSpecificationObject.getMasterOrganTbl().equals("")){
								organDesc = organSpecificationObject.getMasterOrganTbl().getOrganDesc();
							}
							int leftBreast		=	0;
							if(organSpecificationObject.getLeftBreastTbl()!=null && !organSpecificationObject.getLeftBreastTbl().equals("")){
								leftBreast		=	organSpecificationObject.getLeftBreastTbl();
							}
							if(leftBreast==1){
								leftBreastTblList	=	util.tableDetailsForPatientOrgan("OrganPatientLeftBreastTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(leftBreastTblList.size()>0){
									request.setAttribute("leftBreastTblList",leftBreastTblList);
								}
							}
							if(organSpecificationObject.getLeftBreastRemarks()!=null && !organSpecificationObject.getLeftBreastRemarks().equals("")){
								request.setAttribute("leftBreastRemarks", organSpecificationObject.getLeftBreastRemarks());
							}
							
							leftBreastLumpTblList	=	util.tableDetailsForPatientOrgan("OrganPatientLeftBreastLumpTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(leftBreastLumpTblList.size()>0){
								request.setAttribute("leftBreastLumpTblList",leftBreastLumpTblList);
							}
							leftBrstRegNodesList	=	util.tableDetailsForPatientOrgan("OrganPatientLeftBreRegiNodesTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(leftBrstRegNodesList.size()>0){
								request.setAttribute("leftBrstRegNodesList",leftBrstRegNodesList);
							}
							leftNippleList	=	util.tableDetailsForPatientOrgan("OrganLeftNippleDischargeTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(leftNippleList.size()>0){
								request.setAttribute("leftNippleList",leftNippleList);
							}
							
							int rightBreast		=	0;
							if(organSpecificationObject.getRightBreastTbl()!=null && !organSpecificationObject.getRightBreastTbl().equals("")){
								rightBreast		=	organSpecificationObject.getRightBreastTbl();
							}
							if(rightBreast==1){
								rightBreastTblList	=	util.tableDetailsForPatientOrgan("OrganPatientRightBreastTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(rightBreastTblList.size()>0){
									request.setAttribute("rightBreastTblList",rightBreastTblList);
								}
							}
							if(organSpecificationObject.getRightBreastRemarks()!=null && !organSpecificationObject.getRightBreastRemarks().equals("")){
								request.setAttribute("rightBreastRemarks", organSpecificationObject.getRightBreastRemarks());
							}
							rightBreastLumpTblList	=	util.tableDetailsForPatientOrgan("OrganPatientRightBreastLumpTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(rightBreastLumpTblList.size()>0){
								request.setAttribute("rightBreastLumpTblList",rightBreastLumpTblList);
							}
							rightBrstRegNodesList	=	util.tableDetailsForPatientOrgan("OrganPatientRightBreRegiNodesTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(rightBrstRegNodesList.size()>0){
								request.setAttribute("rightBrstRegNodesList",rightBrstRegNodesList);
							}
							rightNippleList	=	util.tableDetailsForPatientOrgan("OrganRightNippleDischargeTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
							if(rightNippleList.size()>0){
								request.setAttribute("rightNippleList",rightNippleList);
							}
							
							int bonesOfSoft		=	0;
							if(organSpecificationObject.getBonesOfTbl()!=null && !organSpecificationObject.getBonesOfTbl().equals("")){
								bonesOfSoft		=	organSpecificationObject.getBonesOfTbl();
							}
							if(bonesOfSoft==1){
								boneSoftList	=	util.tableDetailsForPatientOrgan("OrganPatBoneSoftExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(boneSoftList.size()>0){
									request.setAttribute("boneSoftList",boneSoftList);
								}
							}
							if(organSpecificationObject.getBonesOfRemarks()!=null && !organSpecificationObject.getBonesOfRemarks().equals("")){
								request.setAttribute("bonesOfRemarks", organSpecificationObject.getBonesOfRemarks());
							}
							
							int reginalLymphod	=	0;
							if(organSpecificationObject.getRegionalLymphosalTbl()!=null && !organSpecificationObject.getRegionalLymphosalTbl().equals("")){
								reginalLymphod	=	organSpecificationObject.getRegionalLymphosalTbl();
							}
							if(reginalLymphod==1){
								reginalLymphodList	=	util.tableDetailsForPatientOrgan("OrganPatientRegionalLymphodalExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(reginalLymphodList.size()>0){
									request.setAttribute("reginalLymphodList",reginalLymphodList);
								}
							}
							if(organSpecificationObject.getRegionalLymphosalRemarks()!=null && !organSpecificationObject.getRegionalLymphosalRemarks().equals("")){
								request.setAttribute("reginalLymphodRemarks", organSpecificationObject.getRegionalLymphosalRemarks());
							}
							
							int metaStasis		=	0;
							if(organSpecificationObject.getMetasisTbl()!=null && !organSpecificationObject.getMetasisTbl().equals("")){
								metaStasis		=	organSpecificationObject.getMetasisTbl();
							}
							if(metaStasis==1){
								metaStasisList	=	util.tableDetailsForPatientOrgan("OrganPatientMetastasisTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(metaStasisList.size()>0){
									request.setAttribute("metaStasisList",metaStasisList);
								}
							}
							if(organSpecificationObject.getMetasisRemarks()!=null && !organSpecificationObject.getMetasisRemarks().equals("")){
								request.setAttribute("metaStasisRemarks", organSpecificationObject.getMetasisRemarks());
							}
							
							int systemicExa		=	0;
							if(organSpecificationObject.getSystemicExamTbl()!=null && !organSpecificationObject.getSystemicExamTbl().equals("")){
								systemicExa		=	organSpecificationObject.getSystemicExamTbl();
							}
							if(systemicExa==1){
								systemicExaList	=	util.tableDetailsForPatientOrgan("OrganPatientSystemicExaminationTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(systemicExaList.size()>0){
									request.setAttribute("systemicExaList",systemicExaList);
									if(organSpecificationObject.getSystemicExamTblRemarks()!=null && !organSpecificationObject.getSystemicExamTblRemarks().equals("")){
										request.setAttribute("systemicExaRemarks", organSpecificationObject.getSystemicExamTblRemarks());
									}
								}
							}else{
								if(organSpecificationObject.getSystemicExamTblRemarks()!=null && !organSpecificationObject.getSystemicExamTblRemarks().equals("")){
									request.setAttribute("systemicExaRemarks", organSpecificationObject.getSystemicExamTblRemarks());
								}
							}
						
							int perAbdominal	=	0;
							if(organSpecificationObject.getPerAbdomenSpecificExamTbl()!=null && !organSpecificationObject.getPerAbdomenSpecificExamTbl().equals("")){
								perAbdominal	=	organSpecificationObject.getPerAbdomenSpecificExamTbl();
							}
							if(perAbdominal==1){
								perAbdominalSpeExaList	=	util.tableDetailsForPatientOrgan("OrganPatAbdomenSpeciExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(perAbdominalSpeExaList.size()>0){
									request.setAttribute("perAbdominalSpeExaList",perAbdominalSpeExaList);
								}
							}
							if(organSpecificationObject.getPerAbdomenSpecificExamRemarks()!=null && !organSpecificationObject.getPerAbdomenSpecificExamRemarks().equals("")){
								request.setAttribute("perAbdominalSpeExaRemarks", organSpecificationObject.getPerAbdomenSpecificExamRemarks());
							}
							
							int perRectal		=	0;
							if(organSpecificationObject.getPerRectalSpecificExamTbl()!=null && !organSpecificationObject.getPerRectalSpecificExamTbl().equals("")){
								perRectal		=	organSpecificationObject.getPerRectalSpecificExamTbl();
							}
							if(perRectal==1){
								perRectalSpeExaList	=	util.tableDetailsForPatientOrgan("OrganPatientRectalSpeciExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(perRectalSpeExaList.size()>0){
									request.setAttribute("perRectalSpeExaList",perRectalSpeExaList);
								}
							}
							if(organSpecificationObject.getPerRectalSpecificExamRemarks()!=null && !organSpecificationObject.getPerRectalSpecificExamRemarks().equals("")){
								request.setAttribute("perRectalSpeExaRemarks", organSpecificationObject.getPerRectalSpecificExamRemarks());
							}
						
							int genitalExam	=	0;
							if(organSpecificationObject.getGenitalExamTbl()!=null && !organSpecificationObject.getGenitalExamTbl().equals("")){
								genitalExam	=	organSpecificationObject.getGenitalExamTbl();
							}
							if(genitalExam==1){
								genitalExaList	=	util.tableDetailsForPatientOrgan("OrganPatientGenitalExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(genitalExaList.size()>0){
									request.setAttribute("genitalExaList",genitalExaList);
								}
							}
							if(organSpecificationObject.getGenitalExamTblRemarks()!=null && !organSpecificationObject.getGenitalExamTblRemarks().equals("")){
								request.setAttribute("genitalExamRemarks", organSpecificationObject.getGenitalExamTblRemarks());
							}
							
								rectalBimanualExaList	=	util.tableDetailsForPatientOrgan("OrganPatientRectalBimanualExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(rectalBimanualExaList.size()>0){
									request.setAttribute("rectalBimanualExaList",rectalBimanualExaList);
								}
							
							int perAbdominalExraGen	=	0;
							if(organSpecificationObject.getPerAbdomenExterGentaliaExamTbl()!=null && !organSpecificationObject.getPerAbdomenExterGentaliaExamTbl().equals("")){
								perAbdominalExraGen	=	organSpecificationObject.getPerAbdomenExterGentaliaExamTbl();
							}
							if(perAbdominalExraGen==1){
								abdominalExtList	=	util.tableDetailsForPatientOrgan("OrganPatientAbdomenExternalTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(abdominalExtList.size()>0){
									request.setAttribute("abdominalExtList",abdominalExtList);
								}
							}
							if(organSpecificationObject.getPerAbdomenExterGentaliaExamRemarks()!=null && !organSpecificationObject.getPerAbdomenExterGentaliaExamRemarks().equals("")){
								request.setAttribute("perAbdominalExraGenRemarks", organSpecificationObject.getPerAbdomenExterGentaliaExamRemarks());
							}
						
							int perRectalExraGen	=	0;
							if(organSpecificationObject.getPerRectalExamTbl()!=null && !organSpecificationObject.getPerRectalExamTbl().equals("")){
								perRectalExraGen	=	organSpecificationObject.getPerRectalExamTbl();
							}
							if(perRectalExraGen==1){
								rectalUrologyExaList	=	util.tableDetailsForPatientOrgan("OrganPatientRectalUrologyExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(rectalUrologyExaList.size()>0){
									request.setAttribute("rectalUrologyExaList",rectalUrologyExaList);
								}
							}
							if(organSpecificationObject.getPerRectalExamRemarks()!=null && !organSpecificationObject.getPerRectalExamRemarks().equals("")){
								request.setAttribute("perRectalExamRemarks", organSpecificationObject.getPerRectalExamRemarks());
							}
							
							int perVeginalExraGen	=	0;
							if(organSpecificationObject.getPerVaginalExamTbl()!=null && !organSpecificationObject.getPerVaginalExamTbl().equals("")){
								perVeginalExraGen	=	organSpecificationObject.getPerVaginalExamTbl();
							}
							if(perVeginalExraGen==1){
								veginalUrologyList	=	util.tableDetailsForPatientOrgan("OrganPatientVaginalUrologyExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(veginalUrologyList.size()>0){
									request.setAttribute("veginalUrologyList",veginalUrologyList);
								}
							}
							if(organSpecificationObject.getPerVaginalExamRemarks()!=null && !organSpecificationObject.getPerVaginalExamRemarks().equals("")){
								request.setAttribute("perVaginalExamRemarks", organSpecificationObject.getPerVaginalExamRemarks());
							}
						
							int abdominalExa	=	0;
							if(organSpecificationObject.getAbdominalExamTbl()!=null && !organSpecificationObject.getAbdominalExamTbl().equals("")){
								abdominalExa	=	organSpecificationObject.getAbdominalExamTbl();
							}
							if(abdominalExa==1){
								abdominalExaList	=	util.tableDetailsForPatientOrgan("OrganPatientAbdominalExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(abdominalExaList.size()>0){
									request.setAttribute("abdominalExaList",abdominalExaList);
								}
							}
							if(organSpecificationObject.getAbdominalExamRemarks()!=null && !organSpecificationObject.getAbdominalExamRemarks().equals("")){
								request.setAttribute("abdominalExamRemarks", organSpecificationObject.getAbdominalExamRemarks());
							}
							
							int headNeckExa	=	0;
							if(organSpecificationObject.getHeadneckExamTbl()!=null && !organSpecificationObject.getHeadneckExamTbl().equals("")){
								headNeckExa	=	organSpecificationObject.getHeadneckExamTbl();
							}
							if(headNeckExa==1){
								headNeckExaList	=	util.tableDetailsForPatientOrgan("OrganPatientHeadNeckExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(headNeckExaList.size()>0){
									request.setAttribute("headNeckExaList",headNeckExaList);
								}
							}
							if(organSpecificationObject.getHeadneckExamRemarks()!=null && !organSpecificationObject.getHeadneckExamRemarks().equals("")){
								request.setAttribute("headNeckExamRemarks", organSpecificationObject.getHeadneckExamRemarks());
							}
							
							int neurologicalExa	=	0;
							if(organSpecificationObject.getNeurologicalExamTbl()!=null && !organSpecificationObject.getNeurologicalExamTbl().equals("")){
								neurologicalExa	=	organSpecificationObject.getNeurologicalExamTbl();
							}
							if(neurologicalExa==1){
								neurologicalExaList	=	util.tableDetailsForPatientOrgan("OrganPatientNeurologyTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(neurologicalExaList.size()>0){
									request.setAttribute("neurologicalExaList",neurologicalExaList);
								}
							}
							if(organSpecificationObject.getNeurologicalExamRemarks()!=null && !organSpecificationObject.getNeurologicalExamRemarks().equals("")){
								request.setAttribute("neurologicalExaRemarks", organSpecificationObject.getNeurologicalExamRemarks());
							}
							
							int thoracicExa	=	0;
							if(organSpecificationObject.getThoracicExamTbl()!=null && !organSpecificationObject.getThoracicExamTbl().equals("")){
								thoracicExa	=	organSpecificationObject.getThoracicExamTbl();
							}
							if(thoracicExa==1){
								thoracicExaList	=	util.tableDetailsForPatientOrgan("OrganPatientThoracicExamTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId, "patientDetailsTbl.patientId", patId, "", "", "");
								if(thoracicExaList.size()>0){
									request.setAttribute("thoracicExaList",thoracicExaList);
								}
							}
							if(organSpecificationObject.getThoracicExamRemarks()!=null && !organSpecificationObject.getThoracicExamRemarks().equals("")){
								request.setAttribute("thoracicExamRemarks", organSpecificationObject.getThoracicExamRemarks());
							}
							OrganPatientMensturalStatusTbl patMensTbl		=	(OrganPatientMensturalStatusTbl)util.getObjectWithTwoConditions("OrganPatientMensturalStatusTbl", "patientDetailsTbl.patientId", patId,"", "");
							if(patMensTbl!=null && !patMensTbl.equals("")){
								request.setAttribute("patMensTbl",patMensTbl);
							}
							
							request.setAttribute("organDesc",organDesc);
						}
					}
					
					
					PatientFinalDignosisTbl patFinDiagTbl		=	(PatientFinalDignosisTbl)util.getObjectWithTwoConditions("PatientFinalDignosisTbl", "patientDetailsTbl.patientId", patId,"", "");
					if(patFinDiagTbl!=null && !patFinDiagTbl.equals("")){
						request.setAttribute("patFinDiagTbl",patFinDiagTbl);
					}
					OrganPatientMensturalStatusTbl patMensTbl		=	(OrganPatientMensturalStatusTbl)util.getObjectWithTwoConditions("OrganPatientMensturalStatusTbl", "patientDetailsTbl.patientId", patId,"", "");
					if(patMensTbl!=null && !patMensTbl.equals("")){
						request.setAttribute("patMensTbl",patMensTbl);
					}
				}
				if(organSpecificationObject!=null){
					request.setAttribute("organSpecificationObject",organSpecificationObject);
				}
				if(patinitialBean!=null){
					request.setAttribute("patInitialBean",patinitialBean);
				}
				request.setAttribute("patientId1", patId);
				request.setAttribute("episodeId1", epi);
				if(bean!=null){
				request.setAttribute("epibean",bean);
				}if(request.getParameter("payrCategory")!=null)
				{
					payrCategory=request.getParameter("payrCategory");
				}
	            request.setAttribute("payrCategory",payrCategory);
				return mapping.findForward("success");
			}catch (JsonIOException e) {
				e.printStackTrace();
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("success");
			}
		}
		
		
		
		@SuppressWarnings("null")
		public ActionForward updatePatientOrgans(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			log.info("-------: updatePatientOrgans:---------");
			
			try {
				TokenProcessor tp					=	TokenProcessor.getInstance();
				if(tp.isTokenValid(request,true)) {
					HttpSession session				=	request.getSession(false);
					SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
					PatientDetailsTbl patBean		=	null;
					String patientid = "";
					OrganPresentingComplaintsTbl orgPreComBean	=	null;
					OrganDiagCancerOutsideTbl orgDiaCanBean	=	null; 
					OrganTreatIndexCancerTbl	orgTreatIndBean	=	null;
					OrganPatientCoMorbidTbl	orgComorbidBean	=	null;
					OrganPatientLifestyleHistoryTbl orgLifeStyleIndBean  =null;
					
					UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy						=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null){
						genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					long serverTime 					=	System.currentTimeMillis(); 
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					int presentingComplaints =0;
					int pastHistory =10;
					int diagnosisCancerOutSide =0;
					int treatmentCancerOutSide =0;
					int familyHistory =10;
					int comorbidConditions =10;
					int lifestylHabits =10;
					int menstrualHistory =0;
					int generalExamination =0;
					String obstreticHistoryVal	=	"";
					String menstrualHistoryVal	=	"";
					if(request.getParameterValues("menstrualHistory")!=null && !request.getParameterValues("menstrualHistory").equals("")){
						String menstrualValues[] 									=	request.getParameterValues("menstrualHistory");
						if(menstrualValues.length>0){
							for(int j=0;j<menstrualValues.length;j++){
								if(j<menstrualValues.length){
									menstrualHistoryVal	=	menstrualHistoryVal.concat(menstrualValues[j]).concat(",");
								}
							}  
						}
					}
					if(request.getParameterValues("obstreticHistory")!=null && !request.getParameterValues("obstreticHistory").equals("")){
						String obstreticValues[] 									=	request.getParameterValues("obstreticHistory");
						if(obstreticValues.length>0){
							for(int j=0;j<obstreticValues.length;j++){
								if(j<obstreticValues.length){
									obstreticHistoryVal	=	obstreticHistoryVal.concat(obstreticValues[j]).concat(",");
								}
							}  
						}
					}
					if(request.getParameter("patId")!=null && !request.getParameter("patId").equals("")){
						patBean	=	new PatientDetailsTbl();
						patBean.setPatientId(request.getParameter("patId"));
						patientid = request.getParameter("patId");
					}
					PatientInitialAssesmentTbl patIniTbl = null;;
					String patientAssessmentId = "";
					if(request.getParameter("patientAssessmentId")!=null && !request.getParameter("patientAssessmentId").equals("")){
						patientAssessmentId = request.getParameter("patientAssessmentId");
						patIniTbl	=(PatientInitialAssesmentTbl)util.getObjectWithTwoConditions("PatientInitialAssesmentTbl", "patientAssessmentId", patientAssessmentId,"", "");
					}
					if(patIniTbl!=null && !patIniTbl.equals("")){
						if(request.getParameter("patientCheck")!=null && !request.getParameter("patientCheck").equals("")){
							patIniTbl.setHistoryFrom("0");
						}
						if(request.getParameter("otherCheck")!=null && !request.getParameter("otherCheck").equals("")){
							patIniTbl.setHistoryFrom("1");
							if(request.getParameter("otherVal")!=null && !request.getParameter("otherVal").equals("")){
								patIniTbl.setHistoryRemarks(request.getParameter("otherVal"));
							}
						}
						if(request.getParameter("reasonCheck")!=null && !request.getParameter("reasonCheck").equals("")){
							patIniTbl.setHistoryFrom("2");
							if(request.getParameter("reasonVal")!=null && !request.getParameter("reasonVal").equals("")){
								patIniTbl.setHistoryRemarks(request.getParameter("reasonVal"));
							}
						}
						if(request.getParameter("neghis")!=null && !request.getParameter("neghis").equals("")){
							patIniTbl.setNegHistory(request.getParameter("neghis"));
						}
						if(request.getParameter("hopi")!=null && !request.getParameter("hopi").equals("")){
							patIniTbl.setHisOfPresentIllnes(request.getParameter("hopi"));
						}
						if(obstreticHistoryVal!=null && !obstreticHistoryVal.equals("") && obstreticHistoryVal.contains("Others") ){
							if(request.getParameter("remarks1")!=null && !request.getParameter("remarks1").equals("")){
								patIniTbl.setObstetrichistoryremarks(request.getParameter("remarks1"));
							}
						}
						if(menstrualHistoryVal!=null && !menstrualHistoryVal.equals("") && menstrualHistoryVal.contains("1008") ){
							if(request.getParameter("msdescription1")!=null && !request.getParameter("msdescription1").equals("")){
								patIniTbl.setMenstrualhistoryremarks(request.getParameter("msdescription1"));
							}
						}
						if(request.getParameter("hisOfDrugAlrgYes")!=null && !request.getParameter("hisOfDrugAlrgYes").equals("")){
							patIniTbl.setHisOfDrugAlrg(1);
							if(request.getParameter("hisOfDrugAlrgRemarks")!=null && !request.getParameter("hisOfDrugAlrgRemarks").equals("")){
								patIniTbl.setHisOfDrugAlrgRemarks(request.getParameter("hisOfDrugAlrgRemarks"));
							}
						}else if(request.getParameter("hisOfDrugAlrgNo")!=null && !request.getParameter("hisOfDrugAlrgNo").equals("")){
							patIniTbl.setHisOfDrugAlrg(0);
						}
						if(request.getParameter("planOfCare")!=null && !request.getParameter("planOfCare").equals("")){
							patIniTbl.setPlanOfCare(request.getParameter("planOfCare"));
						}
						util.update(patIniTbl);
					}
					OrganPatientPastHistoryTbl patPast = null;;
					if(request.getParameter("pasthis")!=null && !request.getParameter("pasthis").equals("")){
						pastHistory =1;
						String organPatientPastHistoryId = "";
						if(request.getParameter("organPatientPastHistoryId")!=null && !request.getParameter("organPatientPastHistoryId").equals("")){
							organPatientPastHistoryId = request.getParameter("organPatientPastHistoryId");
							patPast	=	(OrganPatientPastHistoryTbl)util.getObjectWithTwoConditions("OrganPatientPastHistoryTbl", "organPatientPastHistoryId", organPatientPastHistoryId,"", "");
							if(patPast!=null && !patPast.equals("")){
								if(request.getParameter("surgpasttext")!=null && !request.getParameter("surgpasttext").equals("")){
									patPast.setHisSurgeryPast(request.getParameter("surgpasttext"));
								}
								if(request.getParameter("majorsurgpasttext")!=null && !request.getParameter("majorsurgpasttext").equals("")){
									patPast.setHisMajorIllPast(request.getParameter("majorsurgpasttext"));
								}
								if(request.getParameter("complaintspast")!=null && !request.getParameter("complaintspast").equals("")){
									patPast.setHisSimilarComplaintsPast(request.getParameter("complaintspast"));
								}
								if(request.getParameter("pastotherstext")!=null && !request.getParameter("pastotherstext").equals("")){
									patPast.setHisOthersComplaintsPast(request.getParameter("pastotherstext"));
								}
							   util.update(patPast);
							}
							}
							else{
								patPast  = new OrganPatientPastHistoryTbl();
								patPast.setPatientDetailsTbl(patBean);
								patPast.setPatientInitialAssesmentTbl(patIniTbl);
								if(request.getParameter("surgpasttext")!=null && !request.getParameter("surgpasttext").equals("")){
									patPast.setHisSurgeryPast(request.getParameter("surgpasttext"));
								}
								if(request.getParameter("majorsurgpasttext")!=null && !request.getParameter("majorsurgpasttext").equals("")){
									patPast.setHisMajorIllPast(request.getParameter("majorsurgpasttext"));
								}
								if(request.getParameter("complaintspast")!=null && !request.getParameter("complaintspast").equals("")){
									patPast.setHisSimilarComplaintsPast(request.getParameter("complaintspast"));
								}
								if(request.getParameter("pastotherstext")!=null && !request.getParameter("pastotherstext").equals("")){
									patPast.setHisOthersComplaintsPast(request.getParameter("pastotherstext"));
								}
							   util.save(patPast);
							}
					}
					else if(request.getParameter("pasthisno")!=null && !request.getParameter("pasthisno").equals("")){
						pastHistory =0;
					}
					
					if(request.getParameter("preComp")!=null && !request.getParameter("preComp").equals("")){
						if(request.getParameter("prCmpltsTblLength")!=null && !request.getParameter("prCmpltsTblLength").equals("")){
							presentingComplaints = 1;
							int prCmpltsTblLength=Integer.parseInt(request.getParameter("prCmpltsTblLength"));
							for(int i=1;i<=prCmpltsTblLength;i++){
								String organPreId="";
								if(request.getParameter("organPreId"+i)!=null && !request.getParameter("organPreId"+i).equals("")){
									organPreId = request.getParameter("organPreId"+i);
									orgPreComBean	=	(OrganPresentingComplaintsTbl)util.getObjectWithTwoConditions("OrganPresentingComplaintsTbl", "organPreId", organPreId,"", "");
									if(orgPreComBean!=null && !orgPreComBean.equals("")){
										if(request.getParameter("precomplaint"+i)!=null && !request.getParameter("precomplaint"+i).equals("")){
											orgPreComBean.setComplaint(request.getParameter("precomplaint"+i));
										}
										if(request.getParameter("preCmpltsLaterality"+i)!=null && !request.getParameter("preCmpltsLaterality"+i).equals("")){
											orgPreComBean.setLaterality(request.getParameter("preCmpltsLaterality"+i));
										}
										if(request.getParameter("preCmpltsDuration"+i)!=null && !request.getParameter("preCmpltsDuration"+i).equals("")){
											orgPreComBean.setDuration(Integer.parseInt(request.getParameter("preCmpltsDuration"+i)));
										}
										if(request.getParameter("preCmpltsDurationUom"+i)!=null && !request.getParameter("preCmpltsDurationUom"+i).equals("")){
											orgPreComBean.setDurationUom(request.getParameter("preCmpltsDurationUom"+i));
										}
										orgPreComBean.setGeneratedBy(genBy);
										orgPreComBean.setGeneratedDate(resultdate);
										orgPreComBean.setGeneratedTime(resultdate);
										util.update(orgPreComBean);
									}
								}
								else{
									orgPreComBean	=	new OrganPresentingComplaintsTbl();
									if(patBean!=null){
										orgPreComBean.setPatientDetailsTbl(patBean);
									}
									orgPreComBean.setPatientInitialAssesmentTbl(patIniTbl);
									if(request.getParameter("precomplaint"+i)!=null && !request.getParameter("precomplaint"+i).equals("")){
										orgPreComBean.setComplaint(request.getParameter("precomplaint"+i));
									}
									if(request.getParameter("preCmpltsLaterality"+i)!=null && !request.getParameter("preCmpltsLaterality"+i).equals("")){
										orgPreComBean.setLaterality(request.getParameter("preCmpltsLaterality"+i));
									}
									if(request.getParameter("preCmpltsDuration"+i)!=null && !request.getParameter("preCmpltsDuration"+i).equals("")){
										orgPreComBean.setDuration(Integer.parseInt(request.getParameter("preCmpltsDuration"+i)));
									}
									if(request.getParameter("preCmpltsDurationUom"+i)!=null && !request.getParameter("preCmpltsDurationUom"+i).equals("")){
										orgPreComBean.setDurationUom(request.getParameter("preCmpltsDurationUom"+i));
									}
									orgPreComBean.setGeneratedBy(genBy);
									orgPreComBean.setGeneratedDate(resultdate);
									orgPreComBean.setGeneratedTime(resultdate);
									util.save(orgPreComBean);
								}
								
							}
						}
					}
					
					if(request.getParameter("diaCheck")!=null && !request.getParameter("diaCheck").equals("")){
						if(request.getParameter("diagnosisCancerTblLength")!=null && !request.getParameter("diagnosisCancerTblLength").equals("")){
							diagnosisCancerOutSide =1;
							int diagnosisCancerTblLength=Integer.parseInt(request.getParameter("diagnosisCancerTblLength"));
							for(int i=1;i<=diagnosisCancerTblLength;i++){
								
								String organdiaId = "";
								if(request.getParameter("organdiaId"+i)!=null && !request.getParameter("organdiaId"+i).equals("")){
									organdiaId = request.getParameter("organdiaId"+i);
									orgDiaCanBean	=	(OrganDiagCancerOutsideTbl)util.getObjectWithTwoConditions("OrganDiagCancerOutsideTbl", "organdiaId", organdiaId,"", "");
									if(orgDiaCanBean!=null && !orgDiaCanBean.equals("")){
										if(request.getParameter("diagCanInvestigation"+i)!=null && !request.getParameter("diagCanInvestigation"+i).equals("")){
											orgDiaCanBean.setInvestigation(request.getParameter("diagCanInvestigation"+i));
										}
										if(request.getParameter("diagCanDate"+i)!=null && !request.getParameter("diagCanDate"+i).equals("")){
											orgDiaCanBean.setDiagcancerdate(sdf.parse(request.getParameter("diagCanDate"+i)));
										}
										if(request.getParameter("diagCanImpression"+i)!=null && !request.getParameter("diagCanImpression"+i).equals("")){
											orgDiaCanBean.setImpression(request.getParameter("diagCanImpression"+i));
										}
										if(request.getParameter("diagCanHosOrLab"+i)!=null && !request.getParameter("diagCanHosOrLab"+i).equals("")){
											orgDiaCanBean.setHospitalLaboratory(request.getParameter("diagCanHosOrLab"+i));
										}
										if(request.getParameter("diagCanDescription"+i)!=null && !request.getParameter("diagCanDescription"+i).equals("")){
											orgDiaCanBean.setDescription(request.getParameter("diagCanDescription"+i));
										}
										orgDiaCanBean.setGeneratedBy(genBy);
										orgDiaCanBean.setGeneratedDate(resultdate);
										orgDiaCanBean.setGeneratedTime(resultdate);
										util.update(orgDiaCanBean);
									}
								}
								else{
									orgDiaCanBean	=	new	OrganDiagCancerOutsideTbl(); 
									if(patBean!=null){
										orgDiaCanBean.setPatientDetailsTbl(patBean);
									}
									orgDiaCanBean.setPatientInitialAssesmentTbl(patIniTbl);
									if(request.getParameter("diagCanInvestigation"+i)!=null && !request.getParameter("diagCanInvestigation"+i).equals("")){
										orgDiaCanBean.setInvestigation(request.getParameter("diagCanInvestigation"+i));
									}
									if(request.getParameter("diagCanDate"+i)!=null && !request.getParameter("diagCanDate"+i).equals("")){
										orgDiaCanBean.setDiagcancerdate(sdf.parse(request.getParameter("diagCanDate"+i)));
									}
									if(request.getParameter("diagCanImpression"+i)!=null && !request.getParameter("diagCanImpression"+i).equals("")){
										orgDiaCanBean.setImpression(request.getParameter("diagCanImpression"+i));
									}
									if(request.getParameter("diagCanHosOrLab"+i)!=null && !request.getParameter("diagCanHosOrLab"+i).equals("")){
										orgDiaCanBean.setHospitalLaboratory(request.getParameter("diagCanHosOrLab"+i));
									}
									if(request.getParameter("diagCanDescription"+i)!=null && !request.getParameter("diagCanDescription"+i).equals("")){
										orgDiaCanBean.setDescription(request.getParameter("diagCanDescription"+i));
									}
									orgDiaCanBean.setGeneratedBy(genBy);
									orgDiaCanBean.setGeneratedDate(resultdate);
									orgDiaCanBean.setGeneratedTime(resultdate);
									util.save(orgDiaCanBean);
								}
								
							}
						}
					}
					if(request.getParameter("treatCheck")!=null && !request.getParameter("treatCheck").equals("")){
						if(request.getParameter("treatCheckTblLength")!=null && !request.getParameter("treatCheckTblLength").equals("")){
							treatmentCancerOutSide = 1;
							int treatCheckTblLength=Integer.parseInt(request.getParameter("treatCheckTblLength"));
							for(int i=1;i<=treatCheckTblLength;i++){
								String organTreatId = "";
								if(request.getParameter("organTreatId"+i)!=null && !request.getParameter("organTreatId"+i).equals("")){
									organTreatId = request.getParameter("organTreatId"+i);
									orgTreatIndBean	=	(OrganTreatIndexCancerTbl)util.getObjectWithTwoConditions("OrganTreatIndexCancerTbl", "organTreatId", organTreatId,"", "");
									if(orgTreatIndBean!=null && !orgTreatIndBean.equals("")){
										if(request.getParameter("treatmentType"+i)!=null && !request.getParameter("treatmentType"+i).equals("")){
											orgTreatIndBean.setSurgery(request.getParameter("treatmentType"+i));
										}
										if(request.getParameter("treatmentDesc"+i)!=null && !request.getParameter("treatmentDesc"+i).equals("")){
											orgTreatIndBean.setSurgerydesc(request.getParameter("treatmentDesc"+i));
										}
										orgTreatIndBean.setGeneratedBy(genBy);
										orgTreatIndBean.setGeneratedDate(resultdate);
										orgTreatIndBean.setGeneratedTime(resultdate);
										util.update(orgTreatIndBean);
									}
								}else{
									orgTreatIndBean	=	new OrganTreatIndexCancerTbl();
									if(patBean!=null){
										orgTreatIndBean.setPatientDetailsTbl(patBean);
									}
									orgTreatIndBean.setPatientInitialAssesmentTbl(patIniTbl);
									if(request.getParameter("treatmentType"+i)!=null && !request.getParameter("treatmentType"+i).equals("")){
										orgTreatIndBean.setSurgery(request.getParameter("treatmentType"+i));
									}
									if(request.getParameter("treatmentDesc"+i)!=null && !request.getParameter("treatmentDesc"+i).equals("")){
										orgTreatIndBean.setSurgerydesc(request.getParameter("treatmentDesc"+i));
									}
									orgTreatIndBean.setGeneratedBy(genBy);
									orgTreatIndBean.setGeneratedDate(resultdate);
									orgTreatIndBean.setGeneratedTime(resultdate);
									util.save(orgTreatIndBean);
								}
							}
						}
					}
					OrganPatientHistoryTbl organPatHisTbl = null;
					if(request.getParameter("famHisCheckno")!=null && !request.getParameter("famHisCheckno").equals("")){
						familyHistory	=	Integer.parseInt(request.getParameter("famHisCheckno"));
					}
					if(request.getParameter("famHisCheck")!=null && !request.getParameter("famHisCheck").equals("")){
						familyHistory	=	Integer.parseInt(request.getParameter("famHisCheck"));
						if(request.getParameter("famHisCheckTblLength")!=null && !request.getParameter("famHisCheckTblLength").equals("")){
							int patFamLength=Integer.parseInt(request.getParameter("famHisCheckTblLength"));
							for(int i=1;i<=patFamLength;i++){
								
								String organPatHisId = "";
								if(request.getParameter("organPatHisId"+i)!=null && !request.getParameter("organPatHisId"+i).equals("")){
									organPatHisId = request.getParameter("organPatHisId"+i);
									organPatHisTbl	=	(OrganPatientHistoryTbl)util.getObjectWithTwoConditions("OrganPatientHistoryTbl", "organPatHisId", organPatHisId,"", "");
									if(organPatHisTbl!=null && !organPatHisTbl.equals("")){
										if(request.getParameter("relationship"+i)!=null && !request.getParameter("relationship"+i).equals("")){
											organPatHisTbl.setRelationship(request.getParameter("relationship"+i));
										}
										if(request.getParameter("famHisDisease"+i)!=null && !request.getParameter("famHisDisease"+i).equals("")){
											organPatHisTbl.setDisease(request.getParameter("famHisDisease"+i));
										}
										if(request.getParameter("cancerSite"+i)!=null && !request.getParameter("cancerSite"+i).equals("")){
											organPatHisTbl.setCancerSite(request.getParameter("cancerSite"+i));
										}
										if(request.getParameter("famHisAge"+i)!=null && !request.getParameter("famHisAge"+i).equals("")){
											organPatHisTbl.setAgeAtOnsetOfDisease(Integer.parseInt(request.getParameter("famHisAge"+i)));
										}
										if(request.getParameter("famDuration"+i)!=null && !request.getParameter("famDuration"+i).equals("")){
											organPatHisTbl.setDuration(Integer.parseInt(request.getParameter("famDuration"+i)));
										}
										if(request.getParameter("famDuratonUom"+i)!=null && !request.getParameter("famDuratonUom"+i).equals("")){
											organPatHisTbl.setDurationUom(request.getParameter("famDuratonUom"+i));
										}
										if(request.getParameter("famStatus"+i)!=null && !request.getParameter("famStatus"+i).equals("")){
											organPatHisTbl.setStatus(request.getParameter("famStatus"+i));
										}
										if(request.getParameter("caseNo"+i)!=null && !request.getParameter("caseNo"+i).equals("")){
											organPatHisTbl.setCaseNoIfRegAtTmh(request.getParameter("caseNo"+i));
										}
										organPatHisTbl.setGeneratedBy(genBy);
										organPatHisTbl.setGeneratedDate(resultdate);
										organPatHisTbl.setGeneratedTime(resultdate);
										util.update(organPatHisTbl);
									}
									
								}
								else{
									organPatHisTbl	=	new OrganPatientHistoryTbl();
									if(patBean!=null){
										organPatHisTbl.setPatientDetailsTbl(patBean);
									}
									organPatHisTbl.setPatientInitialAssesmentTbl(patIniTbl);
									if(request.getParameter("relationship"+i)!=null && !request.getParameter("relationship"+i).equals("")){
										organPatHisTbl.setRelationship(request.getParameter("relationship"+i));
									}
									if(request.getParameter("famHisDisease"+i)!=null && !request.getParameter("famHisDisease"+i).equals("")){
										organPatHisTbl.setDisease(request.getParameter("famHisDisease"+i));
									}
									if(request.getParameter("cancerSite"+i)!=null && !request.getParameter("cancerSite"+i).equals("")){
										organPatHisTbl.setCancerSite(request.getParameter("cancerSite"+i));
									}
									if(request.getParameter("famHisAge"+i)!=null && !request.getParameter("famHisAge"+i).equals("")){
										organPatHisTbl.setAgeAtOnsetOfDisease(Integer.parseInt(request.getParameter("famHisAge"+i)));
									}
									if(request.getParameter("famDuration"+i)!=null && !request.getParameter("famDuration"+i).equals("")){
										organPatHisTbl.setDuration(Integer.parseInt(request.getParameter("famDuration"+i)));
									}
									if(request.getParameter("famDuratonUom"+i)!=null && !request.getParameter("famDuratonUom"+i).equals("")){
										organPatHisTbl.setDurationUom(request.getParameter("famDuratonUom"+i));
									}
									if(request.getParameter("famStatus"+i)!=null && !request.getParameter("famStatus"+i).equals("")){
										organPatHisTbl.setStatus(request.getParameter("famStatus"+i));
									}
									if(request.getParameter("caseNo"+i)!=null && !request.getParameter("caseNo"+i).equals("")){
										organPatHisTbl.setCaseNoIfRegAtTmh(request.getParameter("caseNo"+i));
									}
									organPatHisTbl.setGeneratedBy(genBy);
									organPatHisTbl.setGeneratedDate(resultdate);
									organPatHisTbl.setGeneratedTime(resultdate);
									util.save(organPatHisTbl);
								}
								
							}
						}
					}
					if(menstrualHistoryVal!=null && !menstrualHistoryVal.equals("") && menstrualHistoryVal.contains("1001") && request.getParameter("menstrualHistoryStatus")!=null && !request.getParameter("menstrualHistoryStatus").equals("")){
						OrganPatMenstrualHistoryTbl orgPatMensTbl = new OrganPatMenstrualHistoryTbl();
						if(request.getParameter("menstrualId")!=null && !request.getParameter("menstrualId").equals("")){
							String menstrualId = request.getParameter("menstrualId");
							orgPatMensTbl	=	(OrganPatMenstrualHistoryTbl)util.getObjectWithTwoConditions("OrganPatMenstrualHistoryTbl", "patmenstrualhistoryid", menstrualId,"", "");
							if(orgPatMensTbl!=null && !orgPatMensTbl.equals("")){
								orgPatMensTbl.setMenstrualstatus(request.getParameter("menstrualHistoryStatus"));
								if(request.getParameter("lmpDate")!=null && !request.getParameter("lmpDate").equals("")){
									orgPatMensTbl.setLumpdate(sdf.parse(request.getParameter("lmpDate")));
								}
								if(request.getParameter("ageAtMenarche")!=null && !request.getParameter("ageAtMenarche").equals("")){
									orgPatMensTbl.setAgeatmenarche(Integer.parseInt(request.getParameter("ageAtMenarche")));
								}
								if(request.getParameter("ageAtMenopause")!=null && !request.getParameter("ageAtMenopause").equals("")){
									orgPatMensTbl.setAgeAtMenoPause(Integer.parseInt(request.getParameter("ageAtMenopause")));
								}
								orgPatMensTbl.setPatientDetailsTbl(patBean);
								orgPatMensTbl.setPatientInitialAssesmentTbl(patIniTbl);
								orgPatMensTbl.setGeneratedBy(genBy);
								orgPatMensTbl.setGeneratedTime(resultdate);
								util.update(orgPatMensTbl);
							}
						}
						else{
							orgPatMensTbl.setMenstrualstatus(request.getParameter("menstrualHistoryStatus"));
							if(request.getParameter("lmpDate")!=null && !request.getParameter("lmpDate").equals("")){
								orgPatMensTbl.setLumpdate(sdf.parse(request.getParameter("lmpDate")));
							}
							if(request.getParameter("ageAtMenarche")!=null && !request.getParameter("ageAtMenarche").equals("")){
								orgPatMensTbl.setAgeatmenarche(Integer.parseInt(request.getParameter("ageAtMenarche")));
							}
							if(request.getParameter("ageAtMenopause")!=null && !request.getParameter("ageAtMenopause").equals("")){
								orgPatMensTbl.setAgeAtMenoPause(Integer.parseInt(request.getParameter("ageAtMenopause")));
							}
							orgPatMensTbl.setPatientDetailsTbl(patBean);
							orgPatMensTbl.setPatientInitialAssesmentTbl(patIniTbl);
							orgPatMensTbl.setGeneratedBy(genBy);
							orgPatMensTbl.setGeneratedTime(resultdate);
							util.save(orgPatMensTbl);
						}
					}
					if(menstrualHistoryVal!=null && !menstrualHistoryVal.equals("") && menstrualHistoryVal.contains("1002") && request.getParameter("contraceptionMethod")!=null && !request.getParameter("contraceptionMethod").equals("")){
						OrganPatContraceptionHistoryTbl orgPatConcepTbl = new OrganPatContraceptionHistoryTbl();
						if(request.getParameter("contraceptionId")!=null && !request.getParameter("contraceptionId").equals("")){
							String contraceptionId  = request.getParameter("contraceptionId");
							orgPatConcepTbl	=	(OrganPatContraceptionHistoryTbl)util.getObjectWithTwoConditions("OrganPatContraceptionHistoryTbl", "patientcontraceptionhistoryid", contraceptionId,"", "");
							if(orgPatConcepTbl!=null && !orgPatConcepTbl.equals("")){
								orgPatConcepTbl.setMenstrualstatus(request.getParameter("contraceptionMethod"));
								if(request.getParameter("contraceptionAge")!=null && !request.getParameter("contraceptionAge").equals("")){
									String Age	=	request.getParameter("contraceptionAge");
									if(request.getParameter("contraceptionMM")!=null && !request.getParameter("contraceptionMM").equals("")){
										Age	=	Age.concat(request.getParameter("contraceptionMM"));
									}
									orgPatConcepTbl.setAgeatmenarche(Integer.parseInt(request.getParameter("contraceptionAge")));
								}
								if(request.getParameter("contraceptionMM")!=null && !request.getParameter("contraceptionMM").equals("")){
									orgPatConcepTbl.setDurationUom(request.getParameter("contraceptionMM"));
								}
								if(request.getParameter("contraceptionDesc")!=null && !request.getParameter("contraceptionDesc").equals("")){
									orgPatConcepTbl.setContraceptionDesc(request.getParameter("contraceptionDesc"));
								}
								orgPatConcepTbl.setPatientDetailsTbl(patBean);
								orgPatConcepTbl.setPatientInitialAssesmentTbl(patIniTbl);
								orgPatConcepTbl.setGeneratedBy(genBy);
								orgPatConcepTbl.setGeneratedTime(resultdate);
								util.update(orgPatConcepTbl);
								
							}
						}else{
							orgPatConcepTbl.setMenstrualstatus(request.getParameter("contraceptionMethod"));
							if(request.getParameter("contraceptionAge")!=null && !request.getParameter("contraceptionAge").equals("")){
								String Age	=	request.getParameter("contraceptionAge");
								if(request.getParameter("contraceptionMM")!=null && !request.getParameter("contraceptionMM").equals("")){
									Age	=	Age.concat(request.getParameter("contraceptionMM"));
								}
								orgPatConcepTbl.setAgeatmenarche(Integer.parseInt(request.getParameter("contraceptionAge")));
							}
							if(request.getParameter("contraceptionMM")!=null && !request.getParameter("contraceptionMM").equals("")){
								orgPatConcepTbl.setDurationUom(request.getParameter("contraceptionMM"));
							}
							if(request.getParameter("contraceptionDesc")!=null && !request.getParameter("contraceptionDesc").equals("")){
								orgPatConcepTbl.setContraceptionDesc(request.getParameter("contraceptionDesc"));
							}
							orgPatConcepTbl.setPatientDetailsTbl(patBean);
							orgPatConcepTbl.setPatientInitialAssesmentTbl(patIniTbl);
							orgPatConcepTbl.setGeneratedBy(genBy);
							orgPatConcepTbl.setGeneratedTime(resultdate);
							util.save(orgPatConcepTbl);
						}
					}
					if(request.getParameter("tblHrtTablelength")!=null && !request.getParameter("tblHrtTablelength").equals("")){
						int hrtTblLength=Integer.parseInt(request.getParameter("tblHrtTablelength"));
						for(int i=1;i<=hrtTblLength;i++){
							OrganPatHrtHistoryTbl orgHrtTbl = new OrganPatHrtHistoryTbl();
							if(request.getParameter("hrtId"+i)!=null && !request.getParameter("hrtId"+i).equals("")){
								String hrtId  = request.getParameter("hrtId"+i);
								orgHrtTbl	=	(OrganPatHrtHistoryTbl)util.getObjectWithTwoConditions("OrganPatHrtHistoryTbl", "patienthrthistoryid", hrtId,"", "");
								if(orgHrtTbl!=null && !orgHrtTbl.equals("")){
									if(request.getParameter("hormone"+i)!=null && !request.getParameter("hormone"+i).equals("")){
										orgHrtTbl.setHormone(request.getParameter("hormone"+i));
									}
									if(request.getParameter("hrtfromDate"+i)!=null && !request.getParameter("hrtfromDate"+i).equals("")){
										SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
										String inputText = (request.getParameter("hrtfromDate"+i));
										Date date = sdf4.parse(inputText);
										orgHrtTbl.setFrom(date);
									}
									if(request.getParameter("hrttoDate"+i)!=null && !request.getParameter("hrttoDate"+i).equals("")){
										SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
										String inputText = (request.getParameter("hrttoDate"+i));;
										Date date = sdf4.parse(inputText);
										orgHrtTbl.setTo(date);
									}
									if(request.getParameter("hrtrouteOfAdmin"+i)!=null && !request.getParameter("hrtrouteOfAdmin"+i).equals("")){
										orgHrtTbl.setRouteofadmin(request.getParameter("hrtrouteOfAdmin"+i));
									}
									if(request.getParameter("hrtindexCancer"+i)!=null && !request.getParameter("hrtindexCancer"+i).equals("")){
										orgHrtTbl.setForindexcancer(request.getParameter("hrtindexCancer"+i));
									}
									orgHrtTbl.setPatientDetailsTbl(patBean);
									orgHrtTbl.setPatientInitialAssesmentTbl(patIniTbl);
									orgHrtTbl.setGeneratedBy(genBy);
									orgHrtTbl.setGeneratedTime(resultdate);
									util.update(orgHrtTbl);
								}
							}
							else{
								if(request.getParameter("hormone"+i)!=null && !request.getParameter("hormone"+i).equals("")){
									orgHrtTbl.setHormone(request.getParameter("hormone"+i));
								}
								if(request.getParameter("hrtfromDate"+i)!=null && !request.getParameter("hrtfromDate"+i).equals("")){
									SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
									String inputText = (request.getParameter("hrtfromDate"+i));
									Date date = sdf4.parse(inputText);
									orgHrtTbl.setFrom(date);
								}
								if(request.getParameter("hrttoDate"+i)!=null && !request.getParameter("hrttoDate"+i).equals("")){
									SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
									String inputText = (request.getParameter("hrttoDate"+i));;
									Date date = sdf4.parse(inputText);
									orgHrtTbl.setTo(date);
								}
								if(request.getParameter("hrtrouteOfAdmin"+i)!=null && !request.getParameter("hrtrouteOfAdmin"+i).equals("")){
									orgHrtTbl.setRouteofadmin(request.getParameter("hrtrouteOfAdmin"+i));
								}
								if(request.getParameter("hrtindexCancer"+i)!=null && !request.getParameter("hrtindexCancer"+i).equals("")){
									orgHrtTbl.setForindexcancer(request.getParameter("hrtindexCancer"+i));
								}
								orgHrtTbl.setPatientDetailsTbl(patBean);
								orgHrtTbl.setPatientInitialAssesmentTbl(patIniTbl);
								orgHrtTbl.setGeneratedBy(genBy);
								orgHrtTbl.setGeneratedTime(resultdate);
								util.save(orgHrtTbl);
							}
							}
					}
					OrganPatObstetricHistoryTbl orgObsTbl = new OrganPatObstetricHistoryTbl();
					String obsId = "";
					if(request.getParameter("obstricId")!=null && !request.getParameter("obstricId").equals("")){
						obsId = request.getParameter("obstricId");
								orgObsTbl	=	(OrganPatObstetricHistoryTbl)util.getObjectWithTwoConditions("OrganPatObstetricHistoryTbl", "id", obsId,"", "");
								if(orgObsTbl!=null && !orgObsTbl.equals("")){
								if(request.getParameter("gravida")!=null && !request.getParameter("gravida").equals("")){
								orgObsTbl.setGravida(request.getParameter("gravida"));
								}
								if(request.getParameter("para")!=null && !request.getParameter("para").equals("")){
									orgObsTbl.setPara(request.getParameter("para"));
								}
								if(request.getParameter("abortions")!=null && !request.getParameter("abortions").equals("")){
									orgObsTbl.setAbortions(Integer.parseInt(request.getParameter("abortions")));
								}
								if(request.getParameter("children")!=null && !request.getParameter("children").equals("")){
									orgObsTbl.setChildren(Integer.parseInt(request.getParameter("children")));
								}
								if(request.getParameter("pregnant")!=null && !request.getParameter("pregnant").equals("")){
									orgObsTbl.setPregnant(request.getParameter("pregnant"));
								}
								if(request.getParameter("Lactating")!=null && !request.getParameter("Lactating").equals("")){
									orgObsTbl.setLactating(request.getParameter("Lactating"));
								}
								if(request.getParameter("ageatfirst")!=null && !request.getParameter("ageatfirst").equals("")){
									orgObsTbl.setAgeatfirstdelivery(Integer.parseInt(request.getParameter("ageatfirst")));
								}
								if(request.getParameter("ageatlast")!=null && !request.getParameter("ageatlast").equals("")){
									orgObsTbl.setAgeatlastdelivery(Integer.parseInt(request.getParameter("ageatlast")));
								}
								if(request.getParameter("breastfeeding")!=null && !request.getParameter("breastfeeding").equals("")){
									orgObsTbl.setBreastfeeding(request.getParameter("breastfeeding"));
								}
								if(request.getParameter("durationobstetric")!=null && !request.getParameter("durationobstetric").equals("")){
									orgObsTbl.setDuration(Integer.parseInt(request.getParameter("durationobstetric")));
								}
								if(request.getParameter("durationobstetricMM")!=null && !request.getParameter("durationobstetricMM").equals("")){
									orgObsTbl.setDurationUom(request.getParameter("durationobstetricMM"));
								}
								if(request.getParameter("molarpregnancy")!=null && !request.getParameter("molarpregnancy").equals("")){
									orgObsTbl.setMolarpregnancy(request.getParameter("molarpregnancy"));
								}
								orgObsTbl.setPatientDetailsTbl(patBean);
								orgObsTbl.setPatientInitialAssesmentTbl(patIniTbl);
								orgObsTbl.setGeneratedBy(genBy);
								orgObsTbl.setGeneratedTime(resultdate);
								util.update(orgObsTbl);
						
					}}else{
						if(obstreticHistoryVal!=null && !obstreticHistoryVal.equals("") && obstreticHistoryVal.contains("Obstetric History Details") ){
							if(request.getParameter("gravida")!=null && !request.getParameter("gravida").equals("")){
							orgObsTbl.setGravida(request.getParameter("gravida"));
							}
							if(request.getParameter("para")!=null && !request.getParameter("para").equals("")){
								orgObsTbl.setPara(request.getParameter("para"));
							}
							if(request.getParameter("abortions")!=null && !request.getParameter("abortions").equals("")){
								orgObsTbl.setAbortions(Integer.parseInt(request.getParameter("abortions")));
							}
							if(request.getParameter("children")!=null && !request.getParameter("children").equals("")){
								orgObsTbl.setChildren(Integer.parseInt(request.getParameter("children")));
							}
							if(request.getParameter("pregnant")!=null && !request.getParameter("pregnant").equals("")){
								orgObsTbl.setPregnant(request.getParameter("pregnant"));
							}
							if(request.getParameter("Lactating")!=null && !request.getParameter("Lactating").equals("")){
								orgObsTbl.setLactating(request.getParameter("Lactating"));
							}
							if(request.getParameter("ageatfirst")!=null && !request.getParameter("ageatfirst").equals("")){
								orgObsTbl.setAgeatfirstdelivery(Integer.parseInt(request.getParameter("ageatfirst")));
							}
							if(request.getParameter("ageatlast")!=null && !request.getParameter("ageatlast").equals("")){
								orgObsTbl.setAgeatlastdelivery(Integer.parseInt(request.getParameter("ageatlast")));
							}
							if(request.getParameter("breastfeeding")!=null && !request.getParameter("breastfeeding").equals("")){
								orgObsTbl.setBreastfeeding(request.getParameter("breastfeeding"));
							}
							if(request.getParameter("durationobstetric")!=null && !request.getParameter("durationobstetric").equals("")){
								orgObsTbl.setDuration(Integer.parseInt(request.getParameter("durationobstetric")));
							}
							if(request.getParameter("durationobstetricMM")!=null && !request.getParameter("durationobstetricMM").equals("")){
								orgObsTbl.setDurationUom(request.getParameter("durationobstetricMM"));
							}
							if(request.getParameter("molarpregnancy")!=null && !request.getParameter("molarpregnancy").equals("")){
								orgObsTbl.setMolarpregnancy(request.getParameter("molarpregnancy"));
							}
							orgObsTbl.setPatientDetailsTbl(patBean);
							orgObsTbl.setPatientInitialAssesmentTbl(patIniTbl);
							orgObsTbl.setGeneratedBy(genBy);
							orgObsTbl.setGeneratedTime(resultdate);
							util.save(orgObsTbl);
					}
					}
				
					if(request.getParameter("coMorCheckNo")!=null && !request.getParameter("coMorCheckNo").equals("")){
						comorbidConditions =Integer.parseInt(request.getParameter("coMorCheckNo"));
					}
					if(request.getParameter("coMorCheck")!=null && !request.getParameter("coMorCheck").equals("")){
						if(request.getParameter("coMorCheckTblLength")!=null && !request.getParameter("coMorCheckTblLength").equals("")){
							comorbidConditions =1;
							int coMorCheckTblLength=Integer.parseInt(request.getParameter("coMorCheckTblLength"));
							for(int i=1;i<=coMorCheckTblLength;i++){
								String organCoMorbidId= "";
								if(request.getParameter("organPatIllId"+i)!=null && !request.getParameter("organPatIllId"+i).equals("")){
									organCoMorbidId = request.getParameter("organPatIllId"+i);
									orgComorbidBean	=	(OrganPatientCoMorbidTbl)util.getObjectWithTwoConditions("OrganPatientCoMorbidTbl", "organCoMorbidId", organCoMorbidId,"", "");
									if(orgComorbidBean!=null && !orgComorbidBean.equals("")){
										if(request.getParameter("comorbidConditionInCon"+i)!=null && !request.getParameter("comorbidConditionInCon"+i).equals("")){
											orgComorbidBean.setCondition(request.getParameter("comorbidConditionInCon"+i));
										}
										if(request.getParameter("comorbidAgeInCon"+i)!=null && !request.getParameter("comorbidAgeInCon"+i).equals("")){
											orgComorbidBean.setAgeOnsetDisease(Integer.parseInt(request.getParameter("comorbidAgeInCon"+i)));
										}
										if(request.getParameter("cormorbidDurationInCon"+i)!=null && !request.getParameter("cormorbidDurationInCon"+i).equals("")){
											orgComorbidBean.setDuration(Integer.parseInt(request.getParameter("cormorbidDurationInCon"+i)));
										}
										if(request.getParameter("cormorbidDurationUomInCon"+i)!=null && !request.getParameter("cormorbidDurationUomInCon"+i).equals("")){
											orgComorbidBean.setDurationUom(request.getParameter("cormorbidDurationUomInCon"+i));
										}
										if(request.getParameter("cormorbidDetailsInCon"+i)!=null && !request.getParameter("cormorbidDetailsInCon"+i).equals("")){
											orgComorbidBean.setDetailsTreatement(request.getParameter("cormorbidDetailsInCon"+i));
										}
										orgComorbidBean.setGeneratedBy(genBy);
										orgComorbidBean.setGeneratedTime(resultdate);
										util.update(orgComorbidBean);
									}
								}
									else{
										orgComorbidBean	=	new OrganPatientCoMorbidTbl();
										if(patBean!=null){
											orgComorbidBean.setPatientDetailsTbl(patBean);
										}
										orgComorbidBean.setPatientInitialAssesmentTbl(patIniTbl);
										if(request.getParameter("comorbidConditionInCon"+i)!=null && !request.getParameter("comorbidConditionInCon"+i).equals("")){
											orgComorbidBean.setCondition(request.getParameter("comorbidConditionInCon"+i));
										}
										if(request.getParameter("comorbidAgeInCon"+i)!=null && !request.getParameter("comorbidAgeInCon"+i).equals("")){
											orgComorbidBean.setAgeOnsetDisease(Integer.parseInt(request.getParameter("comorbidAgeInCon"+i)));
										}
										if(request.getParameter("cormorbidDurationInCon"+i)!=null && !request.getParameter("cormorbidDurationInCon"+i).equals("")){
											orgComorbidBean.setDuration(Integer.parseInt(request.getParameter("cormorbidDurationInCon"+i)));
										}
										if(request.getParameter("cormorbidDurationUomInCon"+i)!=null && !request.getParameter("cormorbidDurationUomInCon"+i).equals("")){
											orgComorbidBean.setDurationUom(request.getParameter("cormorbidDurationUomInCon"+i));
										}
										if(request.getParameter("cormorbidDetailsInCon"+i)!=null && !request.getParameter("cormorbidDetailsInCon"+i).equals("")){
											orgComorbidBean.setDetailsTreatement(request.getParameter("cormorbidDetailsInCon"+i));
										}
										orgComorbidBean.setGeneratedBy(genBy);
										orgComorbidBean.setGeneratedTime(resultdate);
										util.save(orgComorbidBean);
									}
								}
						}
					}
					if(request.getParameter("genExaCheck")!=null && !request.getParameter("genExaCheck").equals("")){
						generalExamination =1;
						OrganPatientGeneralExaminationTbl bean		=	new OrganPatientGeneralExaminationTbl();
						String fromHour	=	"";
						String fromMin	=	"";
						bean.setPatientDetailsTbl(patBean);
						String genId="";
						if(request.getParameter("genId")!=null && !request.getParameter("genId").equals("")){
							genId = request.getParameter("genId");
							bean	=	(OrganPatientGeneralExaminationTbl)util.getObjectWithTwoConditions("OrganPatientGeneralExaminationTbl", "id", genId,"", "");
							if(bean!=null && !bean.equals("")){
								if(request.getParameter("generalCondition")!=null && !request.getParameter("generalCondition").equals("")){
									bean.setGeneralcondition(request.getParameter("generalCondition"));
								}
								if(request.getParameter("date")!=null && !request.getParameter("date").equalsIgnoreCase("")){
									Date converteddate=util.convertStringToDateFormat(request.getParameter("date"));
									bean.setVitalDate(converteddate);
								}else {
									bean.setVitalDate(null);
								}
								
								if(request.getParameter("hh")!= null && request.getParameter("hh")!= "") {
									log.info("formHours           : "+request.getParameter("hh"));
									fromHour 					= 	request.getParameter("hh");
									bean.setVitalTime(fromHour);
									if (request.getParameter("mm") != null && request.getParameter("mm")!= "") {
										fromMin 					=	request.getParameter("mm");
										bean.setVitalTime(fromHour.concat(":").concat(fromMin));
										log.info("from min             : "+fromMin);
									} else {
										fromMin 					=	"0";
									}
								} 
								if(request.getParameter("heartRate")!=null && !request.getParameter("heartRate").equalsIgnoreCase("")){
									bean.setHeartRate(request.getParameter("heartRate"));
								}else{
									bean.setHeartRate(null);
								}
								
								if(request.getParameter("temperatureFrom")!=null && !request.getParameter("temperatureFrom").equalsIgnoreCase("")){
									bean.setTemperatureFrom(request.getParameter("temperatureFrom"));
								}else{
									bean.setTemperatureFrom(null);
								}
								
								if(request.getParameter("heightFeet")!=null && !request.getParameter("heightFeet").equalsIgnoreCase("")){
									bean.setHeightFeet(Double.parseDouble(request.getParameter("heightFeet")));
								}else{
									bean.setHeightFeet(null);
								}
								
								if(request.getParameter("heightInches")!=null && !request.getParameter("heightInches").equalsIgnoreCase("")){
									bean.setHeightInches(Double.parseDouble(request.getParameter("heightInches")));
								}else{
									bean.setHeightInches(null);
								}
								
								if(request.getParameter("weightPounds")!=null && !request.getParameter("weightPounds").equalsIgnoreCase("")){
									bean.setWeightPounds(Double.parseDouble(request.getParameter("weightPounds")));
								}else{
									bean.setWeightPounds(null);
								}
								
								if(request.getParameter("temperatureF")!=null && !request.getParameter("temperatureF").equalsIgnoreCase("")){
									bean.setTemperature(Double.parseDouble(request.getParameter("temperatureF")));
								}else{
									bean.setTemperature(null);
								}
								
								if(request.getParameter("respiration")!=null && !request.getParameter("respiration").equalsIgnoreCase("")){
									bean. setRespiratoryRate(request.getParameter("respiration"));
								}else{
									bean. setRespiratoryRate(null);
								}
								
								if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equalsIgnoreCase("")){
									bean.setSpo(Double.parseDouble(request.getParameter("spo2")));
								}else {
									bean.setSpo(null);
								}
								
								if(request.getParameter("height")!=null && !request.getParameter("height").equals("")){
									bean.setHeight(Double.parseDouble((request.getParameter("height"))));
								}
								if(request.getParameter("weight")!=null && !request.getParameter("weight").equals("")){
									bean.setWeight(Double.parseDouble(request.getParameter("weight")));
								}
								
								if(request.getParameter("bmi")!=null && !request.getParameter("bmi").equals("")){
									bean.setBmi(Double.parseDouble(request.getParameter("bmi")));
								}
								
								if(request.getParameter("painScore")!=null && !request.getParameter("painScore").equalsIgnoreCase("")){
									bean.setPainScore(request.getParameter("painScore"));
								}else{
									bean.setPainScore(null);
								}
								
								if(request.getParameter("bloodPressureSBP")!=null && !request.getParameter("bloodPressureSBP").equalsIgnoreCase("")){
									bean. setBpSbp(Double.parseDouble(request.getParameter("bloodPressureSBP")));
								}else{
									bean. setBpSbp(null);
								}
								
								if(request.getParameter("bloodPressureDBP")!=null && !request.getParameter("bloodPressureDBP").equalsIgnoreCase("")){
									bean.setBpDbp(Double.parseDouble(request.getParameter("bloodPressureDBP")));
								}else{
									bean.setBpDbp(null);
								}
								
								if(request.getParameter("comments")!=null && !request.getParameter("comments").equalsIgnoreCase("")){
									bean.setComments(request.getParameter("comments"));
								}else{
									bean.setComments(null);
								}
								
								if(request.getParameter("pallor")!=null && !request.getParameter("pallor").equals("")){
									bean.setPallor(request.getParameter("pallor"));
								}else{
									bean.setPallor(null);
								}
								
								if(request.getParameter("icterus")!=null && !request.getParameter("icterus").equals("")){
									bean.setIcterus(request.getParameter("icterus"));
								}else{
									bean.setIcterus(null);
								}
								
								if(request.getParameter("cyanosis")!=null && !request.getParameter("cyanosis").equals("")){
									bean.setCyanosis(request.getParameter("cyanosis"));
								}else{
									bean.setCyanosis(null);
								}

								if(request.getParameter("clubbing")!=null && !request.getParameter("clubbing").equals("")){
									bean.setClubbing(request.getParameter("clubbing"));
								}else{
									bean.setClubbing(null);
								}
								
								if(request.getParameter("oedema")!=null && !request.getParameter("oedema").equals("")){
									bean.setOedema(request.getParameter("oedema"));
								}else{
									bean.setOedema(null);
								}
								
								if(request.getParameter("obesity")!=null && !request.getParameter("obesity").equals("")){
									bean.setObesity(request.getParameter("obesity"));
								}else{
									bean.setObesity(null);
								}
								
								if(request.getParameter("purpura")!=null && !request.getParameter("purpura").equals("")){
									bean.setPurpura(request.getParameter("purpura"));
								}else{
									bean.setPurpura(null);
								}
								
								if(request.getParameter("nutrition")!=null && !request.getParameter("nutrition").equals("")){
									bean.setNutrition(request.getParameter("nutrition"));
								}else{
									bean.setNutrition(null);
								}

								if(request.getParameter("hydration")!=null && !request.getParameter("hydration").equals("")){
									bean.setHydration(request.getParameter("hydration"));
								}else{
									bean.setHydration(null);
								}
								
								if(request.getParameter("ecogId")!=null && !request.getParameter("ecogId").equals("")){
									MasterEcogTbl ecog = new MasterEcogTbl();
									ecog.setEcogId(Long.parseLong(request.getParameter("ecogId")));
									bean.setMasterEcogTbl(ecog);
								}
								bean.setGeneratedBy(genBy);
								bean.setGeneratedDate(resultdate);
								bean.setGeneratedTime(resultdate);
								util.update(bean);
							}
						
						}else{
							bean		=	new OrganPatientGeneralExaminationTbl();
							bean.setPatientDetailsTbl(patBean);
							bean.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("generalCondition")!=null && !request.getParameter("generalCondition").equals("")){
								bean.setGeneralcondition(request.getParameter("generalCondition"));
							}
							if(request.getParameter("date")!=null && !request.getParameter("date").equalsIgnoreCase("")){
								Date converteddate=util.convertStringToDateFormat(request.getParameter("date"));
								bean.setVitalDate(converteddate);
							}else {
								bean.setVitalDate(null);
							}
							
							if(request.getParameter("hh")!= null && request.getParameter("hh")!= "") {
								log.info("formHours           : "+request.getParameter("hh"));
								fromHour 					= 	request.getParameter("hh");
								bean.setVitalTime(fromHour);
								if (request.getParameter("mm") != null && request.getParameter("mm")!= "") {
									fromMin 					=	request.getParameter("mm");
									bean.setVitalTime(fromHour.concat(":").concat(fromMin));
									log.info("from min             : "+fromMin);
								} else {
									fromMin 					=	"0";
								}
							} 
							if(request.getParameter("heartRate")!=null && !request.getParameter("heartRate").equalsIgnoreCase("")){
								bean.setHeartRate(request.getParameter("heartRate"));
							}else{
								bean.setHeartRate(null);
							}
							
							if(request.getParameter("temperatureFrom")!=null && !request.getParameter("temperatureFrom").equalsIgnoreCase("")){
								bean.setTemperatureFrom(request.getParameter("temperatureFrom"));
							}else{
								bean.setTemperatureFrom(null);
							}
							
							if(request.getParameter("temperatureF")!=null && !request.getParameter("temperatureF").equalsIgnoreCase("")){
								bean.setTemperature(Double.parseDouble(request.getParameter("temperatureF")));
							}else{
								bean.setTemperature(null);
							}
							
							if(request.getParameter("respiration")!=null && !request.getParameter("respiration").equalsIgnoreCase("")){
								bean. setRespiratoryRate(request.getParameter("respiration"));
							}else{
								bean. setRespiratoryRate(null);
							}
							
							if(request.getParameter("spo2")!=null && !request.getParameter("spo2").equalsIgnoreCase("")){
								bean.setSpo(Double.parseDouble(request.getParameter("spo2")));
							}else {
								bean.setSpo(null);
							}
							
							if(request.getParameter("height")!=null && !request.getParameter("height").equals("")){
								bean.setHeight(Double.parseDouble((request.getParameter("height"))));
							}
							if(request.getParameter("weight")!=null && !request.getParameter("weight").equals("")){
								bean.setWeight(Double.parseDouble(request.getParameter("weight")));
							}
							
							if(request.getParameter("bmi")!=null && !request.getParameter("bmi").equals("")){
								bean.setBmi(Double.parseDouble(request.getParameter("bmi")));
							}
							
							if(request.getParameter("painScore")!=null && !request.getParameter("painScore").equalsIgnoreCase("")){
								bean.setPainScore(request.getParameter("painScore"));
							}else{
								bean.setPainScore(null);
							}
							
							if(request.getParameter("bloodPressureSBP")!=null && !request.getParameter("bloodPressureSBP").equalsIgnoreCase("")){
								bean. setBpSbp(Double.parseDouble(request.getParameter("bloodPressureSBP")));
							}else{
								bean. setBpSbp(null);
							}
							
							if(request.getParameter("bloodPressureDBP")!=null && !request.getParameter("bloodPressureDBP").equalsIgnoreCase("")){
								bean.setBpDbp(Double.parseDouble(request.getParameter("bloodPressureDBP")));
							}else{
								bean.setBpDbp(null);
							}
							
							if(request.getParameter("comments")!=null && !request.getParameter("comments").equalsIgnoreCase("")){
								bean.setComments(request.getParameter("comments"));
							}else{
								bean.setComments(null);
							}
							
							if(request.getParameter("pallor")!=null && !request.getParameter("pallor").equals("")){
								bean.setPallor(request.getParameter("pallor"));
							}else{
								bean.setPallor(null);
							}
							
							if(request.getParameter("icterus")!=null && !request.getParameter("icterus").equals("")){
								bean.setIcterus(request.getParameter("icterus"));
							}else{
								bean.setIcterus(null);
							}
							
							if(request.getParameter("cyanosis")!=null && !request.getParameter("cyanosis").equals("")){
								bean.setCyanosis(request.getParameter("cyanosis"));
							}else{
								bean.setCyanosis(null);
							}

							if(request.getParameter("clubbing")!=null && !request.getParameter("clubbing").equals("")){
								bean.setClubbing(request.getParameter("clubbing"));
							}else{
								bean.setClubbing(null);
							}
							
							if(request.getParameter("oedema")!=null && !request.getParameter("oedema").equals("")){
								bean.setOedema(request.getParameter("oedema"));
							}else{
								bean.setOedema(null);
							}
							
							if(request.getParameter("obesity")!=null && !request.getParameter("obesity").equals("")){
								bean.setObesity(request.getParameter("obesity"));
							}else{
								bean.setObesity(null);
							}
							
							if(request.getParameter("purpura")!=null && !request.getParameter("purpura").equals("")){
								bean.setPurpura(request.getParameter("purpura"));
							}else{
								bean.setPurpura(null);
							}
							
							if(request.getParameter("nutrition")!=null && !request.getParameter("nutrition").equals("")){
								bean.setNutrition(request.getParameter("nutrition"));
							}else{
								bean.setNutrition(null);
							}
							if(request.getParameter("hydration")!=null && !request.getParameter("hydration").equals("")){
								bean.setHydration(request.getParameter("hydration"));
							}else{
								bean.setHydration(null);
							}
							
							if(request.getParameter("ecogId")!=null && !request.getParameter("ecogId").equals("")){
								MasterEcogTbl ecog = new MasterEcogTbl();
								ecog.setEcogId(Long.parseLong(request.getParameter("ecogId")));
								bean.setMasterEcogTbl(ecog);
							}
							bean.setGeneratedBy(genBy);
							bean.setGeneratedDate(resultdate);
							bean.setGeneratedTime(resultdate);
							util.save(bean);
						}
					}
					
					int abdominalExamTbl=0;
					int headneckExamTbl = 0;
					int neurologicalExamTbl =0;
					
					PatientOrgansTbl patOrgTbl = null;;
					int pat =0;
					if(request.getParameter("patientAssessmentId")!=null && !request.getParameter("patientAssessmentId").equals("")){
						patientAssessmentId = request.getParameter("patientAssessmentId");
						patOrgTbl	=(PatientOrgansTbl)util.getObjectWithTwoConditions("PatientOrgansTbl", "patientInitialAssesmentTbl.patientAssessmentId", patientAssessmentId,"", "");
					}
					if(patOrgTbl==null || patOrgTbl.equals("")){
						patOrgTbl = new PatientOrgansTbl();
						pat = 1;
					}
					patOrgTbl.setPatientDetailsTbl(patBean);
					patOrgTbl.setPatientInitialAssesmentTbl(patIniTbl);
					
					if(request.getParameter("differentialDiagnosis")!=null && !request.getParameter("differentialDiagnosis").equals("")){
						
						int regrows = 0;
						if(request.getParameter("differentialDiagnosisTblLength")!=null && !request.getParameter("differentialDiagnosisTblLength").equals("")){
							regrows	=	Integer.parseInt(request.getParameter("differentialDiagnosisTblLength"));
						}
						OrganDifferntialDiagnosisTbl	defbl	=	null;
						for(int i=1;i<=regrows;i++){
							String differntialid= "";
							if(request.getParameter("differntialid"+i)!=null && !request.getParameter("differntialid"+i).equals("")){
								differntialid = request.getParameter("differntialid"+i);
								defbl	=	(OrganDifferntialDiagnosisTbl)util.getObjectWithTwoConditions("OrganDifferntialDiagnosisTbl", "differntialid", differntialid,"", "");
								defbl.setPatientDetailsTbl(patBean);
							if(request.getParameter("diffdiagnosis"+i)!=null && !request.getParameter("diffdiagnosis"+i).equals("")){
								defbl.setDignosis(request.getParameter("diffdiagnosis"+i));
							}
							if(request.getParameter("difflaterality"+i)!=null && !request.getParameter("difflaterality"+i).equals("")){
								defbl.setLaterality(request.getParameter("difflaterality"+i));
							}
							defbl.setPatientInitialAssesmentTbl(patIniTbl);
							defbl.setGeneratedBy(genBy);
							defbl.setGeneratedDate(resultdate);
							defbl.setGeneratedTime(resultdate);
							util.update(defbl);
							
						}else{
							defbl = new OrganDifferntialDiagnosisTbl();
							defbl.setPatientDetailsTbl(patBean);
							if(request.getParameter("diffdiagnosis"+i)!=null && !request.getParameter("diffdiagnosis"+i).equals("")){
								defbl.setDignosis(request.getParameter("diffdiagnosis"+i));
							}
							if(request.getParameter("difflaterality"+i)!=null && !request.getParameter("difflaterality"+i).equals("")){
								defbl.setLaterality(request.getParameter("difflaterality"+i));
							}
							defbl.setPatientInitialAssesmentTbl(patIniTbl);
							defbl.setGeneratedBy(genBy);
							defbl.setGeneratedDate(resultdate);
							defbl.setGeneratedTime(resultdate);
							util.save(defbl);
							
						}
						}
					}
					OrganPatientLifestyleHistoryTbl  pph 		=	null;
					MasterPersonalHistoryTbl  mph 		=	null;
					if(request.getParameter("lhCheckNo")!=null && !request.getParameter("lhCheckNo").equals("")){
						lifestylHabits =Integer.parseInt(request.getParameter("lhCheckNo"));
					}
					if(request.getParameter("lhCheck")!=null && !request.getParameter("lhCheck").equals("")){
						lifestylHabits	=	Integer.parseInt(request.getParameter("lhCheck"));
						patOrgTbl.setLifeStyleTbl(Integer.parseInt(request.getParameter("lhCheck")));
						
						if(request.getParameter("personaltablelength")!=null && !request.getParameter("personaltablelength").equals("")){
							int patFamLength=Integer.parseInt(request.getParameter("personaltablelength"));
							for(int i=1;i<=patFamLength;i++){
								log.info("------------:  start method in saving  Personal History ---------------");
								pph = new OrganPatientLifestyleHistoryTbl();
								pph.setPatientDetailsTbl(patBean);
								pph.setPatientInitialAssesmentTbl(patIniTbl);
								String organLifeStyleId="";
								String patientId  =  "";
								patientId  =  request.getParameter("patId");
								if(request.getParameter("hpersonalHistorys"+i)!=null && !request.getParameter("hpersonalHistorys"+i).equals("")){
									organLifeStyleId  =  request.getParameter("hpersonalHistorys"+i);
							    	orgLifeStyleIndBean	=	(OrganPatientLifestyleHistoryTbl)util.getObjectWithTwoConditions("OrganPatientLifestyleHistoryTbl", "masterPersonalHistoryTbl.personalHistoryId", organLifeStyleId,"patientDetailsTbl.patientId", patientId);
							    	if(orgLifeStyleIndBean!=null && !orgLifeStyleIndBean.equals("")){
										if(request.getParameter("pdescription"+i)!=null && !request.getParameter("pdescription"+i).equals("")){
											orgLifeStyleIndBean.setDescription(request.getParameter("pdescription"+i));
										}
										orgLifeStyleIndBean.setGeneratedBy(genBy);
										orgLifeStyleIndBean.setGeneratedDate(resultdate);
										orgLifeStyleIndBean.setGeneratedTime(resultdate);
										util.update(orgLifeStyleIndBean);
										
									}
							    	else{
										if(request.getParameter("hpersonalHistorys"+i)!=null && !request.getParameter("hpersonalHistorys"+i).equals("")){
											mph	=	new MasterPersonalHistoryTbl();
											mph.setPersonalHistoryId(Integer.parseInt(request.getParameter("hpersonalHistorys"+i)));
										}
										pph.setMasterPersonalHistoryTbl(mph);
										if(request.getParameter("pdescription"+i)!=null && !request.getParameter("pdescription"+i).equals("")){
											pph.setDescription(request.getParameter("pdescription"+i));
										}
										pph.setGeneratedDate(resultdate);
										pph.setGeneratedTime(resultdate);
										pph.setGeneratedBy(genBy);
										util.update(pph);
									
							           }
							    }
							}
						}
					}	
					

					if(request.getParameter("bonesoft")!=null && !request.getParameter("bonesoft").equals("")){
						
						int regrows = 0;
						patOrgTbl.setBonesOfTbl(Integer.parseInt(request.getParameter("bonesoft")));
						if(request.getParameter("boneSoftTblLength")!=null && !request.getParameter("boneSoftTblLength").equals("")){
							regrows	=	Integer.parseInt(request.getParameter("boneSoftTblLength"));
						
						}
						OrganPatBoneSoftExamTbl	orgBonesoft	=	null;
						for(int i=1;i<=regrows;i++){
							log.info("------------:  start  boneSoftTblLength ---------------");
							String bonesoftid = "";
							if(request.getParameter("organBoneSoftExamId"+i)!=null && !request.getParameter("organBoneSoftExamId"+i).equals("")){
								bonesoftid = request.getParameter("organBoneSoftExamId"+i);
								orgBonesoft	=	(OrganPatBoneSoftExamTbl)util.getObjectWithTwoConditions("OrganPatBoneSoftExamTbl", "organBoneSoftExamId", bonesoftid,"", "");
								if(orgBonesoft!=null && !orgBonesoft.equals("")){
									if(request.getParameter("bonesoftSite"+i)!=null && !request.getParameter("bonesoftSite"+i).equals("")){
										orgBonesoft.setSite(request.getParameter("bonesoftSite"+i));
									}
									if(request.getParameter("bonesoftLaterality"+i)!=null && !request.getParameter("bonesoftLaterality"+i).equals("")){
										orgBonesoft.setLaterality(request.getParameter("bonesoftLaterality"+i));
									}
									if(request.getParameter("bonesoftSize"+i)!=null && !request.getParameter("bonesoftSize"+i).equals("")){
										orgBonesoft.setSize(request.getParameter("bonesoftSize"+i));
									}
									if(request.getParameter("bonesoftTypeofgrowth"+i)!=null && !request.getParameter("bonesoftTypeofgrowth"+i).equals("")){
										orgBonesoft.setTypeOfGrowth(request.getParameter("bonesoftTypeofgrowth"+i));
									}
									if(request.getParameter("bonesoftConsistency"+i)!=null && !request.getParameter("bonesoftConsistency"+i).equals("")){
										orgBonesoft.setConsistency(request.getParameter("bonesoftConsistency"+i));
									}
									if(request.getParameter("bonesoftMargins"+i)!=null && !request.getParameter("bonesoftMargins"+i).equals("")){
										orgBonesoft.setMargins(request.getParameter("bonesoftMargins"+i));
									}
									if(request.getParameter("boneskin"+i)!=null && !request.getParameter("boneskin"+i).equals("")){
										orgBonesoft.setSkin(request.getParameter("boneskin"+i));
									}
									if(request.getParameter("bonesoftVasularityoflimb"+i)!=null && !request.getParameter("bonesoftVasularityoflimb"+i).equals("")){
										orgBonesoft.setVascularity(request.getParameter("bonesoftVasularityoflimb"+i));
									}
									if(request.getParameter("bonesoftNeurasurgicaloflimb"+i)!=null && !request.getParameter("bonesoftNeurasurgicaloflimb"+i).equals("")){
										orgBonesoft.setNeurodeficiet(request.getParameter("bonesoftNeurasurgicaloflimb"+i));
									}
									if(request.getParameter("bonemobility"+i)!=null && !request.getParameter("bonemobility"+i).equals("")){
										orgBonesoft.setMobility(request.getParameter("bonemobility"+i));
									}
									if(request.getParameter("bonesoftJointinvolve"+i)!=null && !request.getParameter("bonesoftJointinvolve"+i).equals("")){
										orgBonesoft.setJoint(request.getParameter("bonesoftJointinvolve"+i));
									}
									if(request.getParameter("bonesoftFractures"+i)!=null && !request.getParameter("bonesoftFractures"+i).equals("")){
										orgBonesoft.setFracture(request.getParameter("bonesoftFractures"+i));
									}
									orgBonesoft.setGeneratedBy(genBy);
									orgBonesoft.setGeneratedTime(resultdate);
									util.update(orgBonesoft);
								
									
								}
								}
								else{
								orgBonesoft = new OrganPatBoneSoftExamTbl();
								orgBonesoft.setPatientDetailsTbl(patBean);
								orgBonesoft.setPatientInitialAssesmentTbl(patIniTbl);
								if(request.getParameter("bonesoftSite"+i)!=null && !request.getParameter("bonesoftSite"+i).equals("")){
									orgBonesoft.setSite(request.getParameter("bonesoftSite"+i));
								}
								if(request.getParameter("bonesoftLaterality"+i)!=null && !request.getParameter("bonesoftLaterality"+i).equals("")){
									orgBonesoft.setLaterality(request.getParameter("bonesoftLaterality"+i));
								}
								if(request.getParameter("bonesoftSize"+i)!=null && !request.getParameter("bonesoftSize"+i).equals("")){
									orgBonesoft.setSize(request.getParameter("bonesoftSize"+i));
								}
								if(request.getParameter("bonesoftTypeofgrowth"+i)!=null && !request.getParameter("bonesoftTypeofgrowth"+i).equals("")){
									orgBonesoft.setTypeOfGrowth(request.getParameter("bonesoftTypeofgrowth"+i));
								}
								if(request.getParameter("bonesoftConsistency"+i)!=null && !request.getParameter("bonesoftConsistency"+i).equals("")){
									orgBonesoft.setConsistency(request.getParameter("bonesoftConsistency"+i));
								}
								if(request.getParameter("bonesoftMargins"+i)!=null && !request.getParameter("bonesoftMargins"+i).equals("")){
									orgBonesoft.setMargins(request.getParameter("bonesoftMargins"+i));
								}
								if(request.getParameter("boneskin"+i)!=null && !request.getParameter("boneskin"+i).equals("")){
									orgBonesoft.setSkin(request.getParameter("boneskin"+i));
								}
								if(request.getParameter("bonesoftVasularityoflimb"+i)!=null && !request.getParameter("bonesoftVasularityoflimb"+i).equals("")){
									orgBonesoft.setVascularity(request.getParameter("bonesoftVasularityoflimb"+i));
								}
								if(request.getParameter("bonesoftNeurasurgicaloflimb"+i)!=null && !request.getParameter("bonesoftNeurasurgicaloflimb"+i).equals("")){
									orgBonesoft.setNeurodeficiet(request.getParameter("bonesoftNeurasurgicaloflimb"+i));
								}
								if(request.getParameter("bonemobility"+i)!=null && !request.getParameter("bonemobility"+i).equals("")){
									orgBonesoft.setMobility(request.getParameter("bonemobility"+i));
								}
								if(request.getParameter("bonesoftJointinvolve"+i)!=null && !request.getParameter("bonesoftJointinvolve"+i).equals("")){
									orgBonesoft.setJoint(request.getParameter("bonesoftJointinvolve"+i));
								}
								if(request.getParameter("bonesoftFractures"+i)!=null && !request.getParameter("bonesoftFractures"+i).equals("")){
									orgBonesoft.setFracture(request.getParameter("bonesoftFractures"+i));
								}
								orgBonesoft.setGeneratedBy(genBy);
								orgBonesoft.setGeneratedTime(resultdate);
								util.save(orgBonesoft);
						
							}
							}
					}
					
					if(request.getParameter("bonesoftAbsent")!=null && !request.getParameter("bonesoftAbsent").equals("")){
						patOrgTbl.setBonesOfTbl(Integer.parseInt(request.getParameter("bonesoftAbsent")));
					}
					if(request.getParameter("bonesoftmornormal")!=null && !request.getParameter("bonesoftmornormal").equals("")){
						patOrgTbl.setBonesOfTbl(Integer.parseInt(request.getParameter("bonesoftmornormal")));
					}
					OrganPatientLeftBreastTbl orgLeftTbl = null;
					if(request.getParameter("organleftbreast")!=null && !request.getParameter("organleftbreast").equals("")){
						if(request.getParameter("organLeftBreastId")!=null && !request.getParameter("organLeftBreastId").equals("")){
								String organLeftBreastId = "";
								organLeftBreastId = request.getParameter("organLeftBreastId");
								orgLeftTbl	=	(OrganPatientLeftBreastTbl)util.getObjectWithTwoConditions("OrganPatientLeftBreastTbl", "organLeftBreastId", organLeftBreastId,"", "");
								if(orgLeftTbl!=null && !orgLeftTbl.equals("")){
									orgLeftTbl.setPatientDetailsTbl(patBean);
									orgLeftTbl.setPatientInitialAssesmentTbl(patIniTbl);
									patOrgTbl.setLeftBreastTbl(Integer.parseInt(request.getParameter("organleftbreast")));
									Integer leftNormal = 0;
									if(request.getParameter("leftbreastnormal")!=null && !request.getParameter("leftbreastnormal").equals("")){
										orgLeftTbl.setNormal(Integer.parseInt(request.getParameter("leftbreastnormal")));
										leftNormal = 0;
									}
									if(request.getParameter("leftbreastabnormal")!=null && !request.getParameter("leftbreastabnormal").equals("")){
										orgLeftTbl.setNormal(Integer.parseInt(request.getParameter("leftbreastabnormal")));
										leftNormal = 1; 
									}
									if(leftNormal==1){
										if(request.getParameter("leftbreastnipple")!=null && !request.getParameter("leftbreastnipple").equals("")){
											orgLeftTbl.setNippleDischarge(Integer.parseInt(request.getParameter("leftbreastnipple")));
										}
										if(request.getParameter("leftbreastpain")!=null && !request.getParameter("leftbreastpain").equals("")){
											orgLeftTbl.setPain(Integer.parseInt(request.getParameter("leftbreastpain")));
										}
										if(request.getParameter("leftbreastlump")!=null && !request.getParameter("leftbreastlump").equals("")){
											orgLeftTbl.setLump(Integer.parseInt(request.getParameter("leftbreastlump")));
										}	
										if(request.getParameter("leftbreastcyclical")!=null && !request.getParameter("leftbreastcyclical").equals("")){
											orgLeftTbl.setCyclical(Integer.parseInt(request.getParameter("leftbreastcyclical")));
										}
										
										if(request.getParameter("leftbreastnoncyclical")!=null && !request.getParameter("leftbreastnoncyclical").equals("")){
											orgLeftTbl.setCyclical(Integer.parseInt(request.getParameter("leftbreastnoncyclical")));
											if(request.getParameter("leftbreastduration")!=null && !request.getParameter("leftbreastduration").equals("")){
												orgLeftTbl.setNcDuration(request.getParameter("leftbreastduration"));
											}
											if(request.getParameter("leftbreastuom")!=null && !request.getParameter("leftbreastuom").equals("")){
												orgLeftTbl.setNcUom(request.getParameter("leftbreastuom"));
											}
											if(request.getParameter("leftbreastpainremarks")!=null && !request.getParameter("leftbreastpainremarks").equals("")){
												orgLeftTbl.setNcRemarks(request.getParameter("leftbreastpainremarks"));
											}
										}
										if(request.getParameter("leftbreastnodesNo")!=null && !request.getParameter("leftbreastnodesNo").equals("")){
											orgLeftTbl.setRegionalNodes(Integer.parseInt(request.getParameter("leftbreastnodesNo")));
										}	
									}
									util.update(orgLeftTbl);
								}
						 }else{
							 	orgLeftTbl = new OrganPatientLeftBreastTbl();
								orgLeftTbl.setPatientDetailsTbl(patBean);
								orgLeftTbl.setPatientInitialAssesmentTbl(patIniTbl);
								patOrgTbl.setLeftBreastTbl(Integer.parseInt(request.getParameter("organleftbreast")));
								Integer leftNormal = 0;
								if(request.getParameter("leftbreastnormal")!=null && !request.getParameter("leftbreastnormal").equals("")){
									orgLeftTbl.setNormal(Integer.parseInt(request.getParameter("leftbreastnormal")));
									leftNormal = 0;
								}
								if(request.getParameter("leftbreastabnormal")!=null && !request.getParameter("leftbreastabnormal").equals("")){
									orgLeftTbl.setNormal(Integer.parseInt(request.getParameter("leftbreastabnormal")));
									leftNormal = 1;
								}
								if(request.getParameter("leftbreastcomments")!=null && !request.getParameter("leftbreastcomments").equals("")){
									patOrgTbl.setLeftBreastRemarks(request.getParameter("leftbreastcomments"));
								}
								if(leftNormal==1){
									if(request.getParameter("leftbreastlump")!=null && !request.getParameter("leftbreastlump").equals("")){
										orgLeftTbl.setLump(Integer.parseInt(request.getParameter("leftbreastlump")));
									}
									if(request.getParameter("leftbreastnipple")!=null && !request.getParameter("leftbreastnipple").equals("")){
										orgLeftTbl.setNippleDischarge(Integer.parseInt(request.getParameter("leftbreastnipple")));
									}
									if(request.getParameter("leftbreastpain")!=null && !request.getParameter("leftbreastpain").equals("")){
										orgLeftTbl.setPain(Integer.parseInt(request.getParameter("leftbreastpain")));
									}
									if(request.getParameter("leftbreastcyclical")!=null && !request.getParameter("leftbreastcyclical").equals("")){
										orgLeftTbl.setCyclical(Integer.parseInt(request.getParameter("leftbreastcyclical")));
									}
									if(request.getParameter("leftbreastnoncyclical")!=null && !request.getParameter("leftbreastnoncyclical").equals("")){
										orgLeftTbl.setCyclical(Integer.parseInt(request.getParameter("leftbreastnoncyclical")));
										if(request.getParameter("leftbreastduration")!=null && !request.getParameter("leftbreastduration").equals("")){
											orgLeftTbl.setNcDuration(request.getParameter("leftbreastduration"));
										}
										if(request.getParameter("leftbreastuom")!=null && !request.getParameter("leftbreastuom").equals("")){
											orgLeftTbl.setNcUom(request.getParameter("leftbreastuom"));
										}
										if(request.getParameter("leftbreastpainremarks")!=null && !request.getParameter("leftbreastpainremarks").equals("")){
											orgLeftTbl.setNcRemarks(request.getParameter("leftbreastpainremarks"));
										}
									}
									if(request.getParameter("leftbreastnodesNo")!=null && !request.getParameter("leftbreastnodesNo").equals("")){
										orgLeftTbl.setRegionalNodes(Integer.parseInt(request.getParameter("leftbreastnodesNo")));
									}
								}
								
								util.save(orgLeftTbl);
						 }
						if(request.getParameter("leftbreastlump")!=null && !request.getParameter("leftbreastlump").equals("")){
							OrganPatientLeftBreastLumpTbl orgLeftLumpTbl = null;
							String organLeftBreastLumpId = "";
							
							int regrows = 0;
							if(request.getParameter("lumpLeftBreastTblLength")!=null && !request.getParameter("lumpLeftBreastTblLength").equals("")){
								regrows	=	Integer.parseInt(request.getParameter("lumpLeftBreastTblLength"));
							}
							for(int i=1;i<=regrows;i++){
								if(request.getParameter("organLeftBreastLumpId"+i)!=null && !request.getParameter("organLeftBreastLumpId"+i).equals("")){
									organLeftBreastLumpId = request.getParameter("organLeftBreastLumpId"+i);
									orgLeftLumpTbl	=	(OrganPatientLeftBreastLumpTbl)util.getObjectWithTwoConditions("OrganPatientLeftBreastLumpTbl", "organLeftBreastLumpId", organLeftBreastLumpId,"", "");
									if(orgLeftLumpTbl!=null && !orgLeftLumpTbl.equals("")){
										orgLeftLumpTbl.setPatientDetailsTbl(patBean);
										orgLeftLumpTbl.setPatientInitialAssesmentTbl(patIniTbl);
										if(request.getParameter("leftlumpsize"+i)!=null && !request.getParameter("leftlumpsize"+i).equals("")){
											orgLeftLumpTbl.setLumpSize(request.getParameter("leftlumpsize"+i));
										}
										if(request.getParameter("leftlumpquadrant"+i)!=null && !request.getParameter("leftlumpquadrant"+i).equals("")){
											orgLeftLumpTbl.setLumpQuadrant(request.getParameter("leftlumpquadrant"+i));
										}
										if(request.getParameter("leftlumpconsistency"+i)!=null && !request.getParameter("leftlumpconsistency"+i).equals("")){
											orgLeftLumpTbl.setLumpConsistency(request.getParameter("leftlumpconsistency"+i));
										}
										if(request.getParameter("leftlumpmobility"+i)!=null && !request.getParameter("leftlumpmobility"+i).equals("")){
											orgLeftLumpTbl.setLumpMobility(request.getParameter("leftlumpmobility"+i));
										}
										if(request.getParameter("leftlumpskin"+i)!=null && !request.getParameter("leftlumpskin"+i).equals("")){
											orgLeftLumpTbl.setLumpSkin(request.getParameter("leftlumpskin"+i));
										}
										if(request.getParameter("leftlumpnipplecomplex"+i)!=null && !request.getParameter("leftlumpnipplecomplex"+i).equals("")){
											orgLeftLumpTbl.setLumpNippleAreolarComplex(request.getParameter("leftlumpnipplecomplex"+i));
										}
										if(request.getParameter("leftlumpremarks"+i)!=null && !request.getParameter("leftlumpremarks"+i).equals("")){
											orgLeftLumpTbl.setLumpRemarks(request.getParameter("leftlumpremarks"+i));
										}
										orgLeftLumpTbl.setGeneratedBy(genBy);
										orgLeftLumpTbl.setGeneratedTime(resultdate);
										util.update(orgLeftLumpTbl);
										
								}
								}else{
										orgLeftLumpTbl = new OrganPatientLeftBreastLumpTbl();
										orgLeftLumpTbl.setPatientDetailsTbl(patBean);
										orgLeftLumpTbl.setPatientInitialAssesmentTbl(patIniTbl);
										if(request.getParameter("leftlumpsize"+i)!=null && !request.getParameter("leftlumpsize"+i).equals("")){
											orgLeftLumpTbl.setLumpSize(request.getParameter("leftlumpsize"+i));
										}
										if(request.getParameter("leftlumpquadrant"+i)!=null && !request.getParameter("leftlumpquadrant"+i).equals("")){
											orgLeftLumpTbl.setLumpQuadrant(request.getParameter("leftlumpquadrant"+i));
										}
										if(request.getParameter("leftlumpconsistency"+i)!=null && !request.getParameter("leftlumpconsistency"+i).equals("")){
											orgLeftLumpTbl.setLumpConsistency(request.getParameter("leftlumpconsistency"+i));
										}
										if(request.getParameter("leftlumpmobility"+i)!=null && !request.getParameter("leftlumpmobility"+i).equals("")){
											orgLeftLumpTbl.setLumpMobility(request.getParameter("leftlumpmobility"+i));
										}
										if(request.getParameter("leftlumpskin"+i)!=null && !request.getParameter("leftlumpskin"+i).equals("")){
											orgLeftLumpTbl.setLumpSkin(request.getParameter("leftlumpskin"+i));
										}
										if(request.getParameter("leftlumpnipplecomplex"+i)!=null && !request.getParameter("leftlumpnipplecomplex"+i).equals("")){
											orgLeftLumpTbl.setLumpNippleAreolarComplex(request.getParameter("leftlumpnipplecomplex"+i));
										}
										if(request.getParameter("leftlumpremarks"+i)!=null && !request.getParameter("leftlumpremarks"+i).equals("")){
											orgLeftLumpTbl.setLumpRemarks(request.getParameter("leftlumpremarks"+i));
										}
										orgLeftLumpTbl.setGeneratedBy(genBy);
										orgLeftLumpTbl.setGeneratedTime(resultdate);
										util.save(orgLeftLumpTbl);
										
								}
							}
						}
						if(request.getParameter("leftbreastnipple")!=null && !request.getParameter("leftbreastnipple").equals("")){
							OrganLeftNippleDischargeTbl orgLftNipTbl = null;
							if(request.getParameter("leftNippleId")!=null && !request.getParameter("leftNippleId").equals("")){
								String leftNippleId = request.getParameter("leftNippleId");
								orgLftNipTbl	=	(OrganLeftNippleDischargeTbl)util.getObjectWithTwoConditions("OrganLeftNippleDischargeTbl", "leftNippleId", leftNippleId,"", "");
								if(orgLftNipTbl!=null && !orgLftNipTbl.equals("")){
									orgLftNipTbl.setPatientDetailsTbl(patBean);
									orgLftNipTbl.setPatientInitialAssesmentTbl(patIniTbl);
								
									if(request.getParameter("leftbreastserous")!=null && !request.getParameter("leftbreastserous").equals("")){
										orgLftNipTbl.setSerous(Integer.parseInt(request.getParameter("leftbreastserous")));
									}
									if(request.getParameter("leftbreastgrumous")!=null && !request.getParameter("leftbreastgrumous").equals("")){
										orgLftNipTbl.setGrumous(Integer.parseInt(request.getParameter("leftbreastgrumous")));
									}
									if(request.getParameter("leftbreastbloodstaned")!=null && !request.getParameter("leftbreastbloodstaned").equals("")){
										orgLftNipTbl.setBloodStained(Integer.parseInt(request.getParameter("leftbreastbloodstaned")));
									}
									if(request.getParameter("leftbreastsingle")!=null && !request.getParameter("leftbreastsingle").equals("")){
										orgLftNipTbl.setSingle(Integer.parseInt(request.getParameter("leftbreastsingle")));
									}
									if(request.getParameter("leftbreastmultiple")!=null && !request.getParameter("leftbreastmultiple").equals("")){
										orgLftNipTbl.setMultiple(Integer.parseInt(request.getParameter("leftbreastmultiple")));
									}
									if(request.getParameter("leftbreastsingletextremarks")!=null && !request.getParameter("leftbreastsingletextremarks").equals("")){
										orgLftNipTbl.setSingleRemarks(request.getParameter("leftbreastsingletextremarks"));
									}
									if(request.getParameter("leftbreastmultipletextremarks")!=null && !request.getParameter("leftbreastmultipletextremarks").equals("")){
										orgLftNipTbl.setMultipleRemarks(request.getParameter("leftbreastmultipletextremarks"));
									}
									orgLftNipTbl.setGeneratedTime(resultdate);
									orgLftNipTbl.setGeneratedBy(genBy);
									util.update(orgLftNipTbl);		
								}
							}else{
								orgLftNipTbl = new OrganLeftNippleDischargeTbl();
								orgLftNipTbl.setPatientDetailsTbl(patBean);
								orgLftNipTbl.setPatientInitialAssesmentTbl(patIniTbl);
								
								if(request.getParameter("leftbreastserous")!=null && !request.getParameter("leftbreastserous").equals("")){
									orgLftNipTbl.setSerous(Integer.parseInt(request.getParameter("leftbreastserous")));
								}
								if(request.getParameter("leftbreastgrumous")!=null && !request.getParameter("leftbreastgrumous").equals("")){
									orgLftNipTbl.setGrumous(Integer.parseInt(request.getParameter("leftbreastgrumous")));
								}
								if(request.getParameter("leftbreastbloodstaned")!=null && !request.getParameter("leftbreastbloodstaned").equals("")){
									orgLftNipTbl.setBloodStained(Integer.parseInt(request.getParameter("leftbreastbloodstaned")));
								}
								if(request.getParameter("leftbreastsingle")!=null && !request.getParameter("leftbreastsingle").equals("")){
									orgLftNipTbl.setSingle(Integer.parseInt(request.getParameter("leftbreastsingle")));
								}
								if(request.getParameter("leftbreastmultiple")!=null && !request.getParameter("leftbreastmultiple").equals("")){
									orgLftNipTbl.setMultiple(Integer.parseInt(request.getParameter("leftbreastmultiple")));
								}
								if(request.getParameter("leftbreastsingletextremarks")!=null && !request.getParameter("leftbreastsingletextremarks").equals("")){
									orgLftNipTbl.setSingleRemarks(request.getParameter("leftbreastsingletextremarks"));
								}
								if(request.getParameter("leftbreastmultipletextremarks")!=null && !request.getParameter("leftbreastmultipletextremarks").equals("")){
									orgLftNipTbl.setMultipleRemarks(request.getParameter("leftbreastmultipletextremarks"));
								}
								orgLftNipTbl.setGeneratedTime(resultdate);
								orgLftNipTbl.setGeneratedBy(genBy);
								util.save(orgLftNipTbl);		
							}
					}	
						if(request.getParameter("leftbreastnodesyes")!=null && !request.getParameter("leftbreastnodesyes").equals("")){
						if(request.getParameter("organLeftBreRegiNodesId")!=null && !request.getParameter("organLeftBreRegiNodesId").equals("")){
							String organLeftBreRegiNodesId = request.getParameter("organLeftBreRegiNodesId");
							OrganPatientLeftBreRegiNodesTbl orgPatLeftAxilaTbl = null;
							orgPatLeftAxilaTbl	=	(OrganPatientLeftBreRegiNodesTbl)util.getObjectWithTwoConditions("OrganPatientLeftBreRegiNodesTbl", "organLeftBreRegiNodesId", organLeftBreRegiNodesId,"", "");
							if(orgPatLeftAxilaTbl!=null && !orgPatLeftAxilaTbl.equals("")){
								orgPatLeftAxilaTbl.setPatientDetailsTbl(patBean);
								orgPatLeftAxilaTbl.setPatientInitialAssesmentTbl(patIniTbl);
								if(request.getParameter("leftbreastaxila")!=null && !request.getParameter("leftbreastaxila").equals("")){
									orgPatLeftAxilaTbl.setAxilla(Integer.parseInt(request.getParameter("leftbreastaxila")));
									if(request.getParameter("leftbreastaxilasize")!=null && !request.getParameter("leftbreastaxilasize").equals("")){
										orgPatLeftAxilaTbl.setAxillaSize(request.getParameter("leftbreastaxilasize"));
									}
									if(request.getParameter("leftbreastaxilamaltredno")!=null && !request.getParameter("leftbreastaxilamaltredno").equals("")){
										orgPatLeftAxilaTbl.setAxillaMatted(Integer.parseInt(request.getParameter("leftbreastaxilamaltredno")));
									}
									if(request.getParameter("leftbreastaxilamaltredyes")!=null && !request.getParameter("leftbreastaxilamaltredyes").equals("")){
										orgPatLeftAxilaTbl.setAxillaMatted(Integer.parseInt(request.getParameter("leftbreastaxilamaltredyes")));
									}
									if(request.getParameter("leftbreastaxilamobileyes")!=null && !request.getParameter("leftbreastaxilamobileyes").equals("")){
										orgPatLeftAxilaTbl.setAxillaMobile(Integer.parseInt(request.getParameter("leftbreastaxilamobileyes")));
									}
									if(request.getParameter("leftbreastaxilamobileno")!=null && !request.getParameter("leftbreastaxilamobileno").equals("")){
										orgPatLeftAxilaTbl.setAxillaMobile(Integer.parseInt(request.getParameter("leftbreastaxilamobileno")));
									}
									if(request.getParameter("leftbreastaxilaremarks")!=null && !request.getParameter("leftbreastaxilaremarks").equals("")){
										orgPatLeftAxilaTbl.setAxillaRemarks(request.getParameter("leftbreastaxilaremarks"));
									}
								}
								if(request.getParameter("leftbreastsupramicular")!=null && !request.getParameter("leftbreastsupramicular").equals("")){
									orgPatLeftAxilaTbl.setSupraClavicular(Integer.parseInt(request.getParameter("leftbreastsupramicular")));
									if(request.getParameter("leftbreastsuprasize")!=null && !request.getParameter("leftbreastsuprasize").equals("")){
										orgPatLeftAxilaTbl.setSupraClavicularSize(request.getParameter("leftbreastsuprasize"));
									}
									if(request.getParameter("leftbreastsupraremarks")!=null && !request.getParameter("leftbreastsupraremarks").equals("")){
										orgPatLeftAxilaTbl.setSupraClavicularRemarks(request.getParameter("leftbreastsupraremarks"));
									}
								}
								if(request.getParameter("leftbreastcervical")!=null && !request.getParameter("leftbreastcervical").equals("")){
									orgPatLeftAxilaTbl.setCervical(Integer.parseInt(request.getParameter("leftbreastcervical")));
									if(request.getParameter("leftbreastcervicalsize")!=null && !request.getParameter("leftbreastcervicalsize").equals("")){
										orgPatLeftAxilaTbl.setCervicalSize(request.getParameter("leftbreastcervicalsize"));
									}
									if(request.getParameter("leftbreastcervicalremarks")!=null && !request.getParameter("leftbreastcervicalremarks").equals("")){
										orgPatLeftAxilaTbl.setCervicalRemarks(request.getParameter("leftbreastcervicalremarks"));
									}
								}
								if(request.getParameter("leftbreastmammay")!=null && !request.getParameter("leftbreastmammay").equals("")){
									orgPatLeftAxilaTbl.setInternalMammary(Integer.parseInt(request.getParameter("leftbreastmammay")));
									if(request.getParameter("leftbreastmammayremarks")!=null && !request.getParameter("leftbreastmammayremarks").equals("")){
										orgPatLeftAxilaTbl.setInternalMammaryRemarks(request.getParameter("leftbreastmammayremarks"));
									}
								}
								if(request.getParameter("leftbreastothers")!=null && !request.getParameter("leftbreastothers").equals("")){
									orgPatLeftAxilaTbl.setOthers(Integer.parseInt(request.getParameter("leftbreastothers")));
									if(request.getParameter("leftbreastregothremarks")!=null && !request.getParameter("leftbreastregothremarks").equals("")){
										orgPatLeftAxilaTbl.setOthersRemarks(request.getParameter("leftbreastregothremarks"));
									}
								}
								orgPatLeftAxilaTbl.setGeneratedBy(genBy);
								orgPatLeftAxilaTbl.setGeneratedTime(resultdate);
								util.update(orgPatLeftAxilaTbl);
							}
						}else{
							OrganPatientLeftBreRegiNodesTbl orgPatLeftAxilaTbl = new OrganPatientLeftBreRegiNodesTbl();
							orgPatLeftAxilaTbl.setPatientDetailsTbl(patBean);
							orgPatLeftAxilaTbl.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("leftbreastaxila")!=null && !request.getParameter("leftbreastaxila").equals("")){
								orgPatLeftAxilaTbl.setAxilla(Integer.parseInt(request.getParameter("leftbreastaxila")));
								if(request.getParameter("leftbreastaxilasize")!=null && !request.getParameter("leftbreastaxilasize").equals("")){
									orgPatLeftAxilaTbl.setAxillaSize(request.getParameter("leftbreastaxilasize"));
								}
								if(request.getParameter("leftbreastaxilamaltredno")!=null && !request.getParameter("leftbreastaxilamaltredno").equals("")){
									orgPatLeftAxilaTbl.setAxillaMatted(Integer.parseInt(request.getParameter("leftbreastaxilamaltredno")));
								}
								if(request.getParameter("leftbreastaxilamaltredyes")!=null && !request.getParameter("leftbreastaxilamaltredyes").equals("")){
									orgPatLeftAxilaTbl.setAxillaMatted(Integer.parseInt(request.getParameter("leftbreastaxilamaltredyes")));
								}
								if(request.getParameter("leftbreastaxilamobileyes")!=null && !request.getParameter("leftbreastaxilamobileyes").equals("")){
									orgPatLeftAxilaTbl.setAxillaMobile(Integer.parseInt(request.getParameter("leftbreastaxilamobileyes")));
								}
								if(request.getParameter("leftbreastaxilamobileno")!=null && !request.getParameter("leftbreastaxilamobileno").equals("")){
									orgPatLeftAxilaTbl.setAxillaMobile(Integer.parseInt(request.getParameter("leftbreastaxilamobileno")));
								}
								if(request.getParameter("leftbreastaxilaremarks")!=null && !request.getParameter("leftbreastaxilaremarks").equals("")){
									orgPatLeftAxilaTbl.setAxillaRemarks(request.getParameter("leftbreastaxilaremarks"));
								}
							}
							if(request.getParameter("leftbreastsupramicular")!=null && !request.getParameter("leftbreastsupramicular").equals("")){
								orgPatLeftAxilaTbl.setSupraClavicular(Integer.parseInt(request.getParameter("leftbreastsupramicular")));
								if(request.getParameter("leftbreastsuprasize")!=null && !request.getParameter("leftbreastsuprasize").equals("")){
									orgPatLeftAxilaTbl.setSupraClavicularSize(request.getParameter("leftbreastsuprasize"));
								}
								if(request.getParameter("leftbreastsupraremarks")!=null && !request.getParameter("leftbreastsupraremarks").equals("")){
									orgPatLeftAxilaTbl.setSupraClavicularRemarks(request.getParameter("leftbreastsupraremarks"));
								}
							}
							if(request.getParameter("leftbreastcervical")!=null && !request.getParameter("leftbreastcervical").equals("")){
								orgPatLeftAxilaTbl.setCervical(Integer.parseInt(request.getParameter("leftbreastcervical")));
								if(request.getParameter("leftbreastcervicalsize")!=null && !request.getParameter("leftbreastcervicalsize").equals("")){
									orgPatLeftAxilaTbl.setCervicalSize(request.getParameter("leftbreastcervicalsize"));
								}
								if(request.getParameter("leftbreastcervicalremarks")!=null && !request.getParameter("leftbreastcervicalremarks").equals("")){
									orgPatLeftAxilaTbl.setCervicalRemarks(request.getParameter("leftbreastcervicalremarks"));
								}
							}
							if(request.getParameter("leftbreastmammay")!=null && !request.getParameter("leftbreastmammay").equals("")){
								orgPatLeftAxilaTbl.setInternalMammary(Integer.parseInt(request.getParameter("leftbreastmammay")));
								if(request.getParameter("leftbreastmammayremarks")!=null && !request.getParameter("leftbreastmammayremarks").equals("")){
									orgPatLeftAxilaTbl.setInternalMammaryRemarks(request.getParameter("leftbreastmammayremarks"));
								}
							}
							if(request.getParameter("leftbreastothers")!=null && !request.getParameter("leftbreastothers").equals("")){
								orgPatLeftAxilaTbl.setOthers(Integer.parseInt(request.getParameter("leftbreastothers")));
								if(request.getParameter("leftbreastregothremarks")!=null && !request.getParameter("leftbreastregothremarks").equals("")){
									orgPatLeftAxilaTbl.setOthersRemarks(request.getParameter("leftbreastregothremarks"));
								}
							}
							orgPatLeftAxilaTbl.setGeneratedBy(genBy);
							orgPatLeftAxilaTbl.setGeneratedTime(resultdate);
							util.save(orgPatLeftAxilaTbl);
						}
						}
					}	
					
					OrganPatientRightBreastTbl orgRightTbl = null;
					if(request.getParameter("organrightbreast")!=null && !request.getParameter("organrightbreast").equals("")){
						if(request.getParameter("organRightBreastId")!=null && !request.getParameter("organRightBreastId").equals("")){
								String organRightBreastId = "";
								organRightBreastId = request.getParameter("organRightBreastId");
								orgRightTbl	=	(OrganPatientRightBreastTbl)util.getObjectWithTwoConditions("OrganPatientRightBreastTbl", "organRightBreastId", organRightBreastId,"", "");
								if(orgRightTbl!=null && !orgRightTbl.equals("")){
									orgRightTbl.setPatientDetailsTbl(patBean);
									orgRightTbl.setPatientInitialAssesmentTbl(patIniTbl);
									patOrgTbl.setRightBreastTbl(Integer.parseInt(request.getParameter("organrightbreast")));
									Integer rightNormal = 0;
									if(request.getParameter("rightbreastnormal")!=null && !request.getParameter("rightbreastnormal").equals("")){
										orgRightTbl.setNormal(Integer.parseInt(request.getParameter("rightbreastnormal")));
										rightNormal = 0;
									}
									if(request.getParameter("rightbreastabnormal")!=null && !request.getParameter("rightbreastabnormal").equals("")){
										orgRightTbl.setNormal(Integer.parseInt(request.getParameter("rightbreastabnormal")));
										rightNormal = 1; 
									}
									if(rightNormal==1){
										if(request.getParameter("rightbreastnipple")!=null && !request.getParameter("rightbreastnipple").equals("")){
											orgRightTbl.setNippleDischarge(Integer.parseInt(request.getParameter("rightbreastnipple")));
										}
										if(request.getParameter("rightbreastLump")!=null && !request.getParameter("rightbreastLump").equals("")){
											orgRightTbl.setLump(Integer.parseInt(request.getParameter("rightbreastLump")));
										}
										if(request.getParameter("rightbreastpain")!=null && !request.getParameter("rightbreastpain").equals("")){
											orgRightTbl.setPain(Integer.parseInt(request.getParameter("rightbreastpain")));
										if(request.getParameter("rightbreastcyclical")!=null && !request.getParameter("rightbreastcyclical").equals("")){
											orgRightTbl.setCyclical(Integer.parseInt(request.getParameter("rightbreastcyclical")));
										}
										if(request.getParameter("rightbreastnoncyclical")!=null && !request.getParameter("rightbreastnoncyclical").equals("")){
											orgRightTbl.setCyclical(Integer.parseInt(request.getParameter("rightbreastnoncyclical")));
											if(request.getParameter("rightbreastduration")!=null && !request.getParameter("rightbreastduration").equals("")){
												orgRightTbl.setNcDuration(request.getParameter("rightbreastduration"));
											}
											if(request.getParameter("rightbreastuom")!=null && !request.getParameter("rightbreastuom").equals("")){
												orgRightTbl.setNcUom(request.getParameter("rightbreastuom"));
											}
											if(request.getParameter("rightbreastpainremarks")!=null && !request.getParameter("rightbreastpainremarks").equals("")){
												orgRightTbl.setNcRemarks(request.getParameter("leftbreastpainremarks"));
											}
										}
										}
										if(request.getParameter("rightbreastnodesNo")!=null && !request.getParameter("rightbreastnodesNo").equals("")){
											orgRightTbl.setRegionalNodes(Integer.parseInt(request.getParameter("rightbreastnodesNo")));
										}	
									}
									util.update(orgRightTbl);
								}
						 }else{
							 	orgRightTbl = new OrganPatientRightBreastTbl();
							 	orgRightTbl.setPatientDetailsTbl(patBean);
							 	orgRightTbl.setPatientInitialAssesmentTbl(patIniTbl);
							 	patOrgTbl.setRightBreastTbl(Integer.parseInt(request.getParameter("organrightbreast")));
								Integer rightNormal = 0;
								if(request.getParameter("rightbreastnormal")!=null && !request.getParameter("rightbreastnormal").equals("")){
									orgRightTbl.setNormal(Integer.parseInt(request.getParameter("rightbreastnormal")));
									rightNormal = 0;
								}
								if(request.getParameter("rightbreastabnormal")!=null && !request.getParameter("rightbreastabnormal").equals("")){
									orgRightTbl.setNormal(Integer.parseInt(request.getParameter("rightbreastabnormal")));
									rightNormal = 1; 
								}
								if(rightNormal==1){
									if(request.getParameter("rightbreastnipple")!=null && !request.getParameter("rightbreastnipple").equals("")){
										orgRightTbl.setNippleDischarge(Integer.parseInt(request.getParameter("rightbreastnipple")));
									}
									if(request.getParameter("rightbreastLump")!=null && !request.getParameter("rightbreastLump").equals("")){
										orgRightTbl.setLump(Integer.parseInt(request.getParameter("rightbreastLump")));
									}
									if(request.getParameter("rightbreastpain")!=null && !request.getParameter("rightbreastpain").equals("")){
										orgRightTbl.setPain(Integer.parseInt(request.getParameter("rightbreastpain")));
									if(request.getParameter("rightbreastcyclical")!=null && !request.getParameter("rightbreastcyclical").equals("")){
										orgRightTbl.setCyclical(Integer.parseInt(request.getParameter("rightbreastcyclical")));
									}
									if(request.getParameter("rightbreastnoncyclical")!=null && !request.getParameter("rightbreastnoncyclical").equals("")){
										orgRightTbl.setCyclical(Integer.parseInt(request.getParameter("rightbreastnoncyclical")));
										if(request.getParameter("rightbreastduration")!=null && !request.getParameter("rightbreastduration").equals("")){
											orgRightTbl.setNcDuration(request.getParameter("rightbreastduration"));
										}
										if(request.getParameter("rightbreastuom")!=null && !request.getParameter("rightbreastuom").equals("")){
											orgRightTbl.setNcUom(request.getParameter("rightbreastuom"));
										}
										if(request.getParameter("rightbreastpainremarks")!=null && !request.getParameter("rightbreastpainremarks").equals("")){
											orgRightTbl.setNcRemarks(request.getParameter("leftbreastpainremarks"));
										}
									}
								}
									if(request.getParameter("rightbreastnodesNo")!=null && !request.getParameter("rightbreastnodesNo").equals("")){
										orgRightTbl.setRegionalNodes(Integer.parseInt(request.getParameter("rightbreastnodesNo")));
									}	
								}
								
								util.save(orgRightTbl);
						 }
						if(request.getParameter("rightbreastLump")!=null && !request.getParameter("rightbreastLump").equals("")){
							OrganPatientRightBreastLumpTbl orgRightLumpTbl = null;
							String organRightBreastLumpId = "";
						
							int regrows = 0;
							if(request.getParameter("lumpRightBreastTblLength")!=null && !request.getParameter("lumpRightBreastTblLength").equals("")){
								regrows	=	Integer.parseInt(request.getParameter("lumpRightBreastTblLength"));
							}
							for(int i=1;i<=regrows;i++){
								if(request.getParameter("organRightBreastLumpId"+i)!=null && !request.getParameter("organRightBreastLumpId"+i).equals("")){
									organRightBreastLumpId = request.getParameter("organRightBreastLumpId"+i);
									orgRightLumpTbl	=	(OrganPatientRightBreastLumpTbl)util.getObjectWithTwoConditions("OrganPatientRightBreastLumpTbl", "organRightBreastLumpId", organRightBreastLumpId,"", "");
									if(orgRightLumpTbl!=null && !orgRightLumpTbl.equals("")){
										orgRightLumpTbl.setPatientDetailsTbl(patBean);
										orgRightLumpTbl.setPatientInitialAssesmentTbl(patIniTbl);
										if(request.getParameter("lumpRightSize"+i)!=null && !request.getParameter("lumpRightSize"+i).equals("")){
											orgRightLumpTbl.setLumpSize(request.getParameter("lumpRightSize"+i));
										}
										if(request.getParameter("lumpRightQuadrant"+i)!=null && !request.getParameter("lumpRightQuadrant"+i).equals("")){
											orgRightLumpTbl.setLumpQuadrant(request.getParameter("lumpRightQuadrant"+i));
										}
										if(request.getParameter("lumpRightConsistency"+i)!=null && !request.getParameter("lumpRightConsistency"+i).equals("")){
											orgRightLumpTbl.setLumpConsistency(request.getParameter("lumpRightConsistency"+i));
										}
										if(request.getParameter("lumpRightMobility"+i)!=null && !request.getParameter("lumpRightMobility"+i).equals("")){
											orgRightLumpTbl.setLumpMobility(request.getParameter("lumpRightMobility"+i));
										}
										if(request.getParameter("lumpRightSkin"+i)!=null && !request.getParameter("lumpRightSkin"+i).equals("")){
											orgRightLumpTbl.setLumpSkin(request.getParameter("lumpRightSkin"+i));
										}
										if(request.getParameter("lumpRightNipplecomplex"+i)!=null && !request.getParameter("lumpRightNipplecomplex"+i).equals("")){
											orgRightLumpTbl.setLumpNippleAreolarComplex(request.getParameter("lumpRightNipplecomplex"+i));
										}
										if(request.getParameter("lumpRightRemarks"+i)!=null && !request.getParameter("lumpRightRemarks"+i).equals("")){
											orgRightLumpTbl.setLumpRemarks(request.getParameter("lumpRightRemarks"+i));
										}
										orgRightLumpTbl.setGeneratedBy(genBy);
										orgRightLumpTbl.setGeneratedTime(resultdate);
										util.update(orgRightLumpTbl);
										
										
								}
								}
								else{
										orgRightLumpTbl = new OrganPatientRightBreastLumpTbl();
										orgRightLumpTbl.setPatientDetailsTbl(patBean);
										orgRightLumpTbl.setPatientInitialAssesmentTbl(patIniTbl);
										if(request.getParameter("lumpRightSize"+i)!=null && !request.getParameter("lumpRightSize"+i).equals("")){
											orgRightLumpTbl.setLumpSize(request.getParameter("lumpRightSize"+i));
										}
										if(request.getParameter("lumpRightQuadrant"+i)!=null && !request.getParameter("lumpRightQuadrant"+i).equals("")){
											orgRightLumpTbl.setLumpQuadrant(request.getParameter("lumpRightQuadrant"+i));
										}
										if(request.getParameter("lumpRightConsistency"+i)!=null && !request.getParameter("lumpRightConsistency"+i).equals("")){
											orgRightLumpTbl.setLumpConsistency(request.getParameter("lumpRightConsistency"+i));
										}
										if(request.getParameter("lumpRightMobility"+i)!=null && !request.getParameter("lumpRightMobility"+i).equals("")){
											orgRightLumpTbl.setLumpMobility(request.getParameter("lumpRightMobility"+i));
										}
										if(request.getParameter("lumpRightSkin"+i)!=null && !request.getParameter("lumpRightSkin"+i).equals("")){
											orgRightLumpTbl.setLumpSkin(request.getParameter("lumpRightSkin"+i));
										}
										if(request.getParameter("lumpRightNipplecomplex"+i)!=null && !request.getParameter("lumpRightNipplecomplex"+i).equals("")){
											orgRightLumpTbl.setLumpNippleAreolarComplex(request.getParameter("lumpRightNipplecomplex"+i));
										}
										if(request.getParameter("lumpRightRemarks"+i)!=null && !request.getParameter("lumpRightRemarks"+i).equals("")){
											orgRightLumpTbl.setLumpRemarks(request.getParameter("lumpRightRemarks"+i));
										}
										orgRightLumpTbl.setGeneratedBy(genBy);
										orgRightLumpTbl.setGeneratedTime(resultdate);
										util.save(orgRightLumpTbl);
										
								}
							}
						}
						if(request.getParameter("rightbreastnipple")!=null && !request.getParameter("rightbreastnipple").equals("")){
							OrganRightNippleDischargeTbl orgRhtNipTbl = null;
							if(request.getParameter("rightNippleId")!=null && !request.getParameter("rightNippleId").equals("")){
								String righttNippleId = request.getParameter("rightNippleId");
								orgRhtNipTbl	=	(OrganRightNippleDischargeTbl)util.getObjectWithTwoConditions("OrganRightNippleDischargeTbl", "rightNippleId", righttNippleId,"", "");
								if(orgRhtNipTbl!=null && !orgRhtNipTbl.equals("")){
									orgRhtNipTbl.setPatientDetailsTbl(patBean);
									orgRhtNipTbl.setPatientInitialAssesmentTbl(patIniTbl);
									if(request.getParameter("rightbreastfree")!=null && !request.getParameter("rightbreastfree").equals("")){
										orgRhtNipTbl.setOrganfree(request.getParameter("rightbreastfree"));
									}else{
										orgRhtNipTbl.setOrganfree("0");
									}
									if(request.getParameter("rightbreastretracted")!=null && !request.getParameter("rightbreastretracted").equals("")){
										orgRhtNipTbl.setRetracted(request.getParameter("rightbreastretracted"));
									}else{
										orgRhtNipTbl.setRetracted("0");
									}
									if(request.getParameter("rightbreastinfiltrated")!=null && !request.getParameter("rightbreastinfiltrated").equals("")){
										orgRhtNipTbl.setInfiltrated(request.getParameter("rightbreastinfiltrated"));
									}else{
										orgRhtNipTbl.setInfiltrated("0");
									}
									if(request.getParameter("rightbreastpagets")!=null && !request.getParameter("rightbreastpagets").equals("")){
										orgRhtNipTbl.setPagets(request.getParameter("rightbreastpagets"));
									}else{
										orgRhtNipTbl.setPagets("0");
									}
									if(request.getParameter("rightbreastnippledischarge")!=null && !request.getParameter("rightbreastnippledischarge").equals("")){
										orgRhtNipTbl.setNippleareolarcomplex(request.getParameter("rightbreastnippledischarge"));
									}else{
										orgRhtNipTbl.setNippleareolarcomplex("0");
									}
									if(request.getParameter("rightbreastserous")!=null && !request.getParameter("rightbreastserous").equals("")){
										orgRhtNipTbl.setSerous(Integer.parseInt(request.getParameter("rightbreastserous")));
									}
									if(request.getParameter("rightbreastgrumous")!=null && !request.getParameter("rightbreastgrumous").equals("")){
										orgRhtNipTbl.setGrumous(Integer.parseInt(request.getParameter("rightbreastgrumous")));
									}
									if(request.getParameter("rightbreastbloodstaned")!=null && !request.getParameter("rightbreastbloodstaned").equals("")){
										orgRhtNipTbl.setBloodStained(Integer.parseInt(request.getParameter("rightbreastbloodstaned")));
									}
									if(request.getParameter("rightbreastsingle")!=null && !request.getParameter("rightbreastsingle").equals("")){
										orgRhtNipTbl.setSingle(Integer.parseInt(request.getParameter("rightbreastsingle")));
									}
									if(request.getParameter("rightbreastmultiple")!=null && !request.getParameter("rightbreastmultiple").equals("")){
										orgRhtNipTbl.setMultiple(Integer.parseInt(request.getParameter("rightbreastmultiple")));
									}
									if(request.getParameter("rightbreastsingletextremarks")!=null && !request.getParameter("rightbreastsingletextremarks").equals("")){
										orgRhtNipTbl.setSingleRemarks(request.getParameter("rightbreastsingletextremarks"));
									}
									if(request.getParameter("rightbreastmultipletextremarks")!=null && !request.getParameter("rightbreastmultipletextremarks").equals("")){
										orgRhtNipTbl.setMultipleRemarks(request.getParameter("rightbreastmultipletextremarks"));
									}
									orgRhtNipTbl.setGeneratedTime(resultdate);
									orgRhtNipTbl.setGeneratedBy(genBy);
									util.update(orgRhtNipTbl);		
								}
							}else{
								orgRhtNipTbl = new OrganRightNippleDischargeTbl();
								orgRhtNipTbl.setPatientDetailsTbl(patBean);
								orgRhtNipTbl.setPatientInitialAssesmentTbl(patIniTbl);
								if(request.getParameter("rightbreastfree")!=null && !request.getParameter("rightbreastfree").equals("")){
									orgRhtNipTbl.setOrganfree(request.getParameter("rightbreastfree"));
								}else{
									orgRhtNipTbl.setOrganfree("0");
								}
								if(request.getParameter("rightbreastretracted")!=null && !request.getParameter("rightbreastretracted").equals("")){
									orgRhtNipTbl.setRetracted(request.getParameter("rightbreastretracted"));
								}else{
									orgRhtNipTbl.setRetracted("0");
								}
								if(request.getParameter("rightbreastinfiltrated")!=null && !request.getParameter("rightbreastinfiltrated").equals("")){
									orgRhtNipTbl.setInfiltrated(request.getParameter("rightbreastinfiltrated"));
								}else{
									orgRhtNipTbl.setInfiltrated("0");
								}
								if(request.getParameter("rightbreastpagets")!=null && !request.getParameter("rightbreastpagets").equals("")){
									orgRhtNipTbl.setPagets(request.getParameter("rightbreastpagets"));
								}else{
									orgRhtNipTbl.setPagets("0");
								}
								if(request.getParameter("rightbreastnippledischarge")!=null && !request.getParameter("rightbreastnippledischarge").equals("")){
									orgRhtNipTbl.setNippleareolarcomplex(request.getParameter("rightbreastnippledischarge"));
								}else{
									orgRhtNipTbl.setNippleareolarcomplex("0");
								}
								if(request.getParameter("rightbreastserous")!=null && !request.getParameter("rightbreastserous").equals("")){
									orgRhtNipTbl.setSerous(Integer.parseInt(request.getParameter("rightbreastserous")));
								}
								if(request.getParameter("rightbreastgrumous")!=null && !request.getParameter("rightbreastgrumous").equals("")){
									orgRhtNipTbl.setGrumous(Integer.parseInt(request.getParameter("rightbreastgrumous")));
								}
								if(request.getParameter("rightbreastbloodstaned")!=null && !request.getParameter("rightbreastbloodstaned").equals("")){
									orgRhtNipTbl.setBloodStained(Integer.parseInt(request.getParameter("rightbreastbloodstaned")));
								}
								if(request.getParameter("rightbreastsingle")!=null && !request.getParameter("rightbreastsingle").equals("")){
									orgRhtNipTbl.setSingle(Integer.parseInt(request.getParameter("rightbreastsingle")));
								}
								if(request.getParameter("rightbreastmultiple")!=null && !request.getParameter("rightbreastmultiple").equals("")){
									orgRhtNipTbl.setMultiple(Integer.parseInt(request.getParameter("rightbreastmultiple")));
								}
								if(request.getParameter("rightbreastsingletextremarks")!=null && !request.getParameter("rightbreastsingletextremarks").equals("")){
									orgRhtNipTbl.setSingleRemarks(request.getParameter("rightbreastsingletextremarks"));
								}
								if(request.getParameter("rightbreastmultipletextremarks")!=null && !request.getParameter("rightbreastmultipletextremarks").equals("")){
									orgRhtNipTbl.setMultipleRemarks(request.getParameter("rightbreastmultipletextremarks"));
								}
								orgRhtNipTbl.setGeneratedTime(resultdate);
								orgRhtNipTbl.setGeneratedBy(genBy);
								util.save(orgRhtNipTbl);		
							}
					}	
						if(request.getParameter("rightbreastnodesyes")!=null && !request.getParameter("rightbreastnodesyes").equals("")){
						if(request.getParameter("organRighttBreRegiNodesId")!=null && !request.getParameter("organRighttBreRegiNodesId").equals("")){
							String organRighttBreRegiNodesId = request.getParameter("organRighttBreRegiNodesId");
							OrganPatientRightBreRegiNodesTbl orgPatRightAxilaTbl = null;
							orgPatRightAxilaTbl	=	(OrganPatientRightBreRegiNodesTbl)util.getObjectWithTwoConditions("OrganPatientRightBreRegiNodesTbl", "organRighttBreRegiNodesId", organRighttBreRegiNodesId,"", "");
							if(orgPatRightAxilaTbl!=null && !orgPatRightAxilaTbl.equals("")){
								orgPatRightAxilaTbl.setPatientDetailsTbl(patBean);
								orgPatRightAxilaTbl.setPatientInitialAssesmentTbl(patIniTbl);
								if(request.getParameter("rightbreastaxila")!=null && !request.getParameter("rightbreastaxila").equals("")){
									orgPatRightAxilaTbl.setAxilla(Integer.parseInt(request.getParameter("rightbreastaxila")));
									if(request.getParameter("rightbreastaxilasize")!=null && !request.getParameter("rightbreastaxilasize").equals("")){
										orgPatRightAxilaTbl.setAxillaSize(request.getParameter("rightbreastaxilasize"));
									}
									if(request.getParameter("rightbreastaxilamaltredno")!=null && !request.getParameter("rightbreastaxilamaltredno").equals("")){
										orgPatRightAxilaTbl.setAxillaMatted(Integer.parseInt(request.getParameter("rightbreastaxilamaltredno")));
									}
									if(request.getParameter("rightbreastaxilamaltredyes")!=null && !request.getParameter("rightbreastaxilamaltredyes").equals("")){
										orgPatRightAxilaTbl.setAxillaMatted(Integer.parseInt(request.getParameter("rightbreastaxilamaltredyes")));
									}
									if(request.getParameter("rightbreastaxilamobileyes")!=null && !request.getParameter("rightbreastaxilamobileyes").equals("")){
										orgPatRightAxilaTbl.setAxillaMobile(Integer.parseInt(request.getParameter("rightbreastaxilamobileyes")));
									}
									if(request.getParameter("rightbreastaxilamobileno")!=null && !request.getParameter("rightbreastaxilamobileno").equals("")){
										orgPatRightAxilaTbl.setAxillaMobile(Integer.parseInt(request.getParameter("rightbreastaxilamobileno")));
									}
									if(request.getParameter("rightbreastaxillaremarks")!=null && !request.getParameter("rightbreastaxillaremarks").equals("")){
										orgPatRightAxilaTbl.setAxillaRemarks(request.getParameter("rightbreastaxillaremarks"));
									}
								}
								if(request.getParameter("rightbreastsupramicular")!=null && !request.getParameter("rightbreastsupramicular").equals("")){
									orgPatRightAxilaTbl.setSupraClavicular(Integer.parseInt(request.getParameter("rightbreastsupramicular")));
									if(request.getParameter("rightbreastsuprasize")!=null && !request.getParameter("rightbreastsuprasize").equals("")){
										orgPatRightAxilaTbl.setSupraClavicularSize(request.getParameter("rightbreastsuprasize"));
									}
									if(request.getParameter("rightbreastsupraremarks")!=null && !request.getParameter("rightbreastsupraremarks").equals("")){
										orgPatRightAxilaTbl.setSupraClavicularRemarks(request.getParameter("rightbreastsupraremarks"));
									}
								}
								if(request.getParameter("rightbreastcervical")!=null && !request.getParameter("rightbreastcervical").equals("")){
									orgPatRightAxilaTbl.setCervical(Integer.parseInt(request.getParameter("rightbreastcervical")));
									if(request.getParameter("rightbreastcervicalsize")!=null && !request.getParameter("rightbreastcervicalsize").equals("")){
										orgPatRightAxilaTbl.setCervicalSize(request.getParameter("rightbreastcervicalsize"));
									}
									if(request.getParameter("rightbreastcervicalremarks")!=null && !request.getParameter("rightbreastcervicalremarks").equals("")){
										orgPatRightAxilaTbl.setCervicalRemarks(request.getParameter("rightbreastcervicalremarks"));
									}
								}
								if(request.getParameter("rightbreastmammay")!=null && !request.getParameter("rightbreastmammay").equals("")){
									orgPatRightAxilaTbl.setInternalMammary(Integer.parseInt(request.getParameter("rightbreastmammay")));
									if(request.getParameter("rightbreastmammayremarks")!=null && !request.getParameter("rightbreastmammayremarks").equals("")){
										orgPatRightAxilaTbl.setInternalMammaryRemarks(request.getParameter("rightbreastmammayremarks"));
									}
								}
								if(request.getParameter("rightbreastregothers")!=null && !request.getParameter("rightbreastregothers").equals("")){
									orgPatRightAxilaTbl.setOthers(Integer.parseInt(request.getParameter("rightbreastregothers")));
									if(request.getParameter("rightbreastregotherstext")!=null && !request.getParameter("rightbreastregotherstext").equals("")){
										orgPatRightAxilaTbl.setOthersRemarks(request.getParameter("rightbreastregotherstext"));
									}
								}
								orgPatRightAxilaTbl.setGeneratedBy(genBy);
								orgPatRightAxilaTbl.setGeneratedTime(resultdate);
								util.update(orgPatRightAxilaTbl);
							}
						}else{
							OrganPatientRightBreRegiNodesTbl orgPatRightAxilaTbl = new OrganPatientRightBreRegiNodesTbl();
							orgPatRightAxilaTbl.setPatientDetailsTbl(patBean);
							orgPatRightAxilaTbl.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("rightbreastaxila")!=null && !request.getParameter("rightbreastaxila").equals("")){
								orgPatRightAxilaTbl.setAxilla(Integer.parseInt(request.getParameter("rightbreastaxila")));
								if(request.getParameter("rightbreastaxilasize")!=null && !request.getParameter("rightbreastaxilasize").equals("")){
									orgPatRightAxilaTbl.setAxillaSize(request.getParameter("rightbreastaxilasize"));
								}
								if(request.getParameter("rightbreastaxilamaltredno")!=null && !request.getParameter("rightbreastaxilamaltredno").equals("")){
									orgPatRightAxilaTbl.setAxillaMatted(Integer.parseInt(request.getParameter("rightbreastaxilamaltredno")));
								}
								if(request.getParameter("rightbreastaxilamaltredyes")!=null && !request.getParameter("rightbreastaxilamaltredyes").equals("")){
									orgPatRightAxilaTbl.setAxillaMatted(Integer.parseInt(request.getParameter("rightbreastaxilamaltredyes")));
								}
								if(request.getParameter("rightbreastaxilamobileyes")!=null && !request.getParameter("rightbreastaxilamobileyes").equals("")){
									orgPatRightAxilaTbl.setAxillaMobile(Integer.parseInt(request.getParameter("rightbreastaxilamobileyes")));
								}
								if(request.getParameter("rightbreastaxilamobileno")!=null && !request.getParameter("rightbreastaxilamobileno").equals("")){
									orgPatRightAxilaTbl.setAxillaMobile(Integer.parseInt(request.getParameter("rightbreastaxilamobileno")));
								}
								if(request.getParameter("rightbreastaxillaremarks")!=null && !request.getParameter("rightbreastaxillaremarks").equals("")){
									orgPatRightAxilaTbl.setAxillaRemarks(request.getParameter("rightbreastaxillaremarks"));
								}
							}
							if(request.getParameter("rightbreastsupramicular")!=null && !request.getParameter("rightbreastsupramicular").equals("")){
								orgPatRightAxilaTbl.setSupraClavicular(Integer.parseInt(request.getParameter("rightbreastsupramicular")));
								if(request.getParameter("rightbreastsuprasize")!=null && !request.getParameter("rightbreastsuprasize").equals("")){
									orgPatRightAxilaTbl.setSupraClavicularSize(request.getParameter("rightbreastsuprasize"));
								}
								if(request.getParameter("rightbreastsupraremarks")!=null && !request.getParameter("rightbreastsupraremarks").equals("")){
									orgPatRightAxilaTbl.setSupraClavicularRemarks(request.getParameter("rightbreastsupraremarks"));
								}
							}
							if(request.getParameter("rightbreastcervical")!=null && !request.getParameter("rightbreastcervical").equals("")){
								orgPatRightAxilaTbl.setCervical(Integer.parseInt(request.getParameter("rightbreastcervical")));
								if(request.getParameter("rightbreastcervicalsize")!=null && !request.getParameter("rightbreastcervicalsize").equals("")){
									orgPatRightAxilaTbl.setCervicalSize(request.getParameter("rightbreastcervicalsize"));
								}
								if(request.getParameter("rightbreastcervicalremarks")!=null && !request.getParameter("rightbreastcervicalremarks").equals("")){
									orgPatRightAxilaTbl.setCervicalRemarks(request.getParameter("rightbreastcervicalremarks"));
								}
							}
							if(request.getParameter("rightbreastmammay")!=null && !request.getParameter("rightbreastmammay").equals("")){
								orgPatRightAxilaTbl.setInternalMammary(Integer.parseInt(request.getParameter("rightbreastmammay")));
								if(request.getParameter("rightbreastmammayremarks")!=null && !request.getParameter("rightbreastmammayremarks").equals("")){
									orgPatRightAxilaTbl.setInternalMammaryRemarks(request.getParameter("rightbreastmammayremarks"));
								}
							}
							if(request.getParameter("rightbreastregothers")!=null && !request.getParameter("rightbreastregothers").equals("")){
								orgPatRightAxilaTbl.setOthers(Integer.parseInt(request.getParameter("rightbreastregothers")));
								if(request.getParameter("rightbreastregotherstext")!=null && !request.getParameter("rightbreastregotherstext").equals("")){
									orgPatRightAxilaTbl.setOthersRemarks(request.getParameter("rightbreastregotherstext"));
								}
							}
							orgPatRightAxilaTbl.setGeneratedBy(genBy);
							orgPatRightAxilaTbl.setGeneratedTime(resultdate);
							util.save(orgPatRightAxilaTbl);
						}
						}
					}	
					OrganPatAbdomenSpeciExamTbl   orgPatAbdTbl = null;
					
					if(request.getParameter("gastrotumor")!=null && !request.getParameter("gastrotumor").equals("")){
					
					int regrows = 0;
					patOrgTbl.setPerAbdomenSpecificExamTbl(Integer.parseInt(request.getParameter("gastrotumor")));
					if(request.getParameter("gastroTumorTblLength")!=null && !request.getParameter("gastroTumorTblLength").equals("")){
						regrows	=	Integer.parseInt(request.getParameter("gastroTumorTblLength"));
					}
					
					for(int i=1;i<=regrows;i++){
						log.info("------------:  start    method in saving Obstretic History  ---------------");
						String organAbdomenSpeciExamId = "";
						
						if(request.getParameter("organAbdomenSpeciExamId"+i)!=null && !request.getParameter("organAbdomenSpeciExamId"+i).equals("")){
							organAbdomenSpeciExamId = request.getParameter("organAbdomenSpeciExamId"+i);
							orgPatAbdTbl	=	(OrganPatAbdomenSpeciExamTbl)util.getObjectWithTwoConditions("OrganPatAbdomenSpeciExamTbl", "organAbdomenSpeciExamId", organAbdomenSpeciExamId,"", "");
							if(orgPatAbdTbl!=null && !orgPatAbdTbl.equals("")){
								if(request.getParameter("gastroPerAbdosite"+i)!=null && !request.getParameter("gastroPerAbdosite"+i).equals("")){
									orgPatAbdTbl.setLumpQuadrant(request.getParameter("gastroPerAbdosite"+i));
								}
								if(request.getParameter("gastroPerabdomensize"+i)!=null && !request.getParameter("gastroPerabdomensize"+i).equals("")){
									orgPatAbdTbl.setSize(request.getParameter("gastroPerabdomensize"+i));
								}
								if(request.getParameter("gastroPerAbdtypeofgrowth"+i)!=null && !request.getParameter("gastroPerAbdtypeofgrowth"+i).equals("")){
									orgPatAbdTbl.setNatureOfLump(request.getParameter("gastroPerAbdtypeofgrowth"+i));
								}
								if(request.getParameter("gastroPerAbdconsistency"+i)!=null && !request.getParameter("gastroPerAbdconsistency"+i).equals("")){
									orgPatAbdTbl.setConsistency(request.getParameter("gastroPerAbdconsistency"+i));
								}
								if(request.getParameter("gastroPerAbdtenderness"+i)!=null && !request.getParameter("gastroPerAbdtenderness"+i).equals("")){
									orgPatAbdTbl.setTenderness(request.getParameter("gastroPerAbdtenderness"+i));
								}
								if(request.getParameter("gastroPerAbdmobility"+i)!=null && !request.getParameter("gastroPerAbdmobility"+i).equals("")){
									orgPatAbdTbl.setMobility(request.getParameter("gastroPerAbdmobility"+i));
								}
								if(request.getParameter("gastroPerAbdothers"+i)!=null && !request.getParameter("gastroPerAbdothers"+i).equals("")){
									orgPatAbdTbl.setOthers(request.getParameter("gastroPerAbdothers"+i));
								}
								orgPatAbdTbl.setGeneratedBy(genBy);
								orgPatAbdTbl.setGeneratedTime(resultdate);
								util.update(orgPatAbdTbl);
							}
						}else{
							orgPatAbdTbl = new OrganPatAbdomenSpeciExamTbl();
							orgPatAbdTbl.setPatientDetailsTbl(patBean);
							orgPatAbdTbl.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("gastroPerAbdosite"+i)!=null && !request.getParameter("gastroPerAbdosite"+i).equals("")){
								orgPatAbdTbl.setLumpQuadrant(request.getParameter("gastroPerAbdosite"+i));
							}
							if(request.getParameter("gastroPerabdomensize"+i)!=null && !request.getParameter("gastroPerabdomensize"+i).equals("")){
								orgPatAbdTbl.setSize(request.getParameter("gastroPerabdomensize"+i));
							}
							if(request.getParameter("gastroPerAbdtypeofgrowth"+i)!=null && !request.getParameter("gastroPerAbdtypeofgrowth"+i).equals("")){
								orgPatAbdTbl.setNatureOfLump(request.getParameter("gastroPerAbdtypeofgrowth"+i));
							}
							if(request.getParameter("gastroPerAbdconsistency"+i)!=null && !request.getParameter("gastroPerAbdconsistency"+i).equals("")){
								orgPatAbdTbl.setConsistency(request.getParameter("gastroPerAbdconsistency"+i));
							}
							if(request.getParameter("gastroPerAbdtenderness"+i)!=null && !request.getParameter("gastroPerAbdtenderness"+i).equals("")){
								orgPatAbdTbl.setTenderness(request.getParameter("gastroPerAbdtenderness"+i));
							}
							if(request.getParameter("gastroPerAbdmobility"+i)!=null && !request.getParameter("gastroPerAbdmobility"+i).equals("")){
								orgPatAbdTbl.setMobility(request.getParameter("gastroPerAbdmobility"+i));
							}
							if(request.getParameter("gastroPerAbdothers"+i)!=null && !request.getParameter("gastroPerAbdothers"+i).equals("")){
								orgPatAbdTbl.setOthers(request.getParameter("gastroPerAbdothers"+i));
							}
							orgPatAbdTbl.setGeneratedBy(genBy);
							orgPatAbdTbl.setGeneratedTime(resultdate);
							util.save(orgPatAbdTbl);
						}
					}
				}
					if(request.getParameter("gastrotumorAbsent")!=null && !request.getParameter("gastrotumorAbsent").equals("")){
						patOrgTbl.setPerAbdomenSpecificExamTbl(Integer.parseInt(request.getParameter("gastrotumorAbsent")));
					}
					if(request.getParameter("gastrotumornormal")!=null && !request.getParameter("gastrotumornormal").equals("")){
						patOrgTbl.setPerAbdomenSpecificExamTbl(Integer.parseInt(request.getParameter("gastrotumornormal")));
					}
					OrganPatientRectalSpeciExamTbl   orgPatRecTbl = null;
					
					if(request.getParameter("perrectal")!=null && !request.getParameter("perrectal").equals("")){
					int regrows1 = 0;
					
					patOrgTbl.setPerRectalSpecificExamTbl(Integer.parseInt(request.getParameter("perrectal")));
					if(request.getParameter("perRectalTblLength")!=null && !request.getParameter("perRectalTblLength").equals("")){
						regrows1	=	Integer.parseInt(request.getParameter("perRectalTblLength"));
					}
					for(int i=1;i<=regrows1;i++){
						log.info("------------:  start    method in saving Obstretic History  ---------------");
						String organRectalSpeciExamId = "";
						if(request.getParameter("organRectalSpeciExamId"+i)!=null && !request.getParameter("organRectalSpeciExamId"+i).equals("")){
							organRectalSpeciExamId = request.getParameter("organRectalSpeciExamId"+i);
							orgPatRecTbl	=	(OrganPatientRectalSpeciExamTbl)util.getObjectWithTwoConditions("OrganPatientRectalSpeciExamTbl", "organRectalSpeciExamId", organRectalSpeciExamId,"", "");
							if(orgPatRecTbl!=null && !orgPatRecTbl.equals("")){
								if(request.getParameter("gastroRectypeofgrowth"+i)!=null && !request.getParameter("gastroRectypeofgrowth"+i).equals("")){
									orgPatRecTbl.setTypeOfGrowth(request.getParameter("gastroRectypeofgrowth"+i));
								}
								if(request.getParameter("gastroRecDistancefromanalverge"+i)!=null && !request.getParameter("gastroRecDistancefromanalverge"+i).equals("")){
									orgPatRecTbl.setDistanceFromAnalVerge(request.getParameter("gastroRecDistancefromanalverge"+i));
								}
								if(request.getParameter("gastroRecExtentofgrowth"+i)!=null && !request.getParameter("gastroRecExtentofgrowth"+i).equals("")){
									orgPatRecTbl.setExtentOfGrowth(request.getParameter("gastroRecExtentofgrowth"+i));
								}
								if(request.getParameter("gastroRecmobility"+i)!=null && !request.getParameter("gastroRecmobility"+i).equals("")){
									orgPatRecTbl.setMobility(request.getParameter("gastroRecmobility"+i));
								}
								if(request.getParameter("gastroRecAnaltone"+i)!=null && !request.getParameter("gastroRecAnaltone"+i).equals("")){
									orgPatRecTbl.setAnalTone(request.getParameter("gastroRecAnaltone"+i));
								}
								if(request.getParameter("gastroRecOthers"+i)!=null && !request.getParameter("gastroRecOthers"+i).equals("")){
									orgPatRecTbl.setOthers(request.getParameter("gastroPerAbdothers"+i));
								}
								orgPatRecTbl.setGeneratedBy(genBy);
								orgPatRecTbl.setGeneratedTime(resultdate);
								if(request.getParameterValues("gastroRecInvolvement"+i)!=null && !request.getParameterValues("gastroRecInvolvement"+i).equals("")){
									String	values[]  = request.getParameterValues("gastroRecInvolvement"+i);
								String val	=	"";
								if(values.length>0){
									for(int j=0;j<values.length;j++){
										if(j<values.length){
											val	=	val.concat(values[j]).concat(",");
										}
									}  
								}
								String val1="";
								if (val.endsWith(",")) {
									val1 = val.substring(0, val.length() - 1) + " ";
								}else{
								val1=val;	
								}
								orgPatRecTbl.setInvolvement(val1);
								}
								util.update(orgPatRecTbl);
							
							}
						}else{
							orgPatRecTbl = new OrganPatientRectalSpeciExamTbl();
							orgPatRecTbl.setPatientDetailsTbl(patBean);
							orgPatRecTbl.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("gastroRectypeofgrowth"+i)!=null && !request.getParameter("gastroRectypeofgrowth"+i).equals("")){
								orgPatRecTbl.setTypeOfGrowth(request.getParameter("gastroRectypeofgrowth"+i));
							}
							if(request.getParameter("gastroRecDistancefromanalverge"+i)!=null && !request.getParameter("gastroRecDistancefromanalverge"+i).equals("")){
								orgPatRecTbl.setDistanceFromAnalVerge(request.getParameter("gastroRecDistancefromanalverge"+i));
							}
							if(request.getParameter("gastroRecExtentofgrowth"+i)!=null && !request.getParameter("gastroRecExtentofgrowth"+i).equals("")){
								orgPatRecTbl.setExtentOfGrowth(request.getParameter("gastroRecExtentofgrowth"+i));
							}
							if(request.getParameter("gastroRecmobility"+i)!=null && !request.getParameter("gastroRecmobility"+i).equals("")){
								orgPatRecTbl.setMobility(request.getParameter("gastroRecmobility"+i));
							}
							if(request.getParameter("gastroRecAnaltone"+i)!=null && !request.getParameter("gastroRecAnaltone"+i).equals("")){
								orgPatRecTbl.setMobility(request.getParameter("gastroRecAnaltone"+i));
							}
							if(request.getParameter("gastroRecOthers"+i)!=null && !request.getParameter("gastroRecOthers"+i).equals("")){
								orgPatRecTbl.setOthers(request.getParameter("gastroPerAbdothers"+i));
							}
							orgPatRecTbl.setGeneratedBy(genBy);
							orgPatRecTbl.setGeneratedTime(resultdate);
							if(request.getParameterValues("gastroRecInvolvement"+i)!=null && !request.getParameterValues("gastroRecInvolvement"+i).equals("")){
							String values[] 									=	request.getParameterValues("gastroRecInvolvement"+i);
							String val	=	"";
							if(values.length>0){
								for(int j=0;j<values.length;j++){
									if(j<values.length){
										val	=	val.concat(values[j]).concat(",");
									}
								}  
							}
							String val1="";
							if (val.endsWith(",")) {
								val1 = val.substring(0, val.length() - 1) + " ";
							}else{
							val1=val;	
							}
							orgPatRecTbl.setInvolvement(val1);
							}
							util.save(orgPatRecTbl);
							
						}
					}
				}
					if(request.getParameter("perrectalAbsent")!=null && !request.getParameter("perrectalAbsent").equals("")){
						patOrgTbl.setPerRectalSpecificExamTbl(Integer.parseInt(request.getParameter("perrectalAbsent")));
						
					}
					
					OrganPatientRectalUrologyExamTbl  orgPatRecUroloSpecTbl = null;
					if(request.getParameter("genitoperrectal")!=null && !request.getParameter("genitoperrectal").equals("")){
					
					int regrows2 = 0;
					patOrgTbl.setPerRectalExamTbl(Integer.parseInt(request.getParameter("genitoperrectal")));
					if(request.getParameter("genitoPerRectalTblLength")!=null && !request.getParameter("genitoPerRectalTblLength").equals("")){
						regrows2	=	Integer.parseInt(request.getParameter("genitoPerRectalTblLength"));
					}
					for(int i=1;i<=regrows2;i++){
						log.info("------------:  start OrganPatientRectalUrologyExamTbl  ---------------");
						String organAbdomenSpeciExamId = "";
						if(request.getParameter("organAbdomenSpeciExamId"+i)!=null && !request.getParameter("organAbdomenSpeciExamId"+i).equals("")){
							organAbdomenSpeciExamId = request.getParameter("organAbdomenSpeciExamId"+i);
							orgPatRecUroloSpecTbl	=	(OrganPatientRectalUrologyExamTbl)util.getObjectWithTwoConditions("OrganPatientRectalUrologyExamTbl", "organRectalUrologyId", organAbdomenSpeciExamId,"", "");
							if(orgPatRecUroloSpecTbl!=null && !orgPatRecUroloSpecTbl.equals("")){
								if(request.getParameter("genitoPerRecfindings"+i)!=null && !request.getParameter("genitoPerRecfindings"+i).equals("")){
									orgPatRecUroloSpecTbl.setFindings(request.getParameter("genitoPerRecfindings"+i));
								}
								orgPatRecUroloSpecTbl.setGeneratedBy(genBy);
								orgPatRecUroloSpecTbl.setGeneratedTime(resultdate);
								util.update(orgPatRecUroloSpecTbl);
								
							}
						}else{
							orgPatRecUroloSpecTbl = new OrganPatientRectalUrologyExamTbl();
							orgPatRecUroloSpecTbl.setPatientDetailsTbl(patBean);
							orgPatRecUroloSpecTbl.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("genitoPerRecfindings"+i)!=null && !request.getParameter("genitoPerRecfindings"+i).equals("")){
								orgPatRecUroloSpecTbl.setFindings(request.getParameter("genitoPerRecfindings"+i));
							}
							orgPatRecUroloSpecTbl.setGeneratedBy(genBy);
							orgPatRecUroloSpecTbl.setGeneratedTime(resultdate);
							util.save(orgPatRecUroloSpecTbl);
							
						}
						}
				}	
					if(request.getParameter("genitoPerrectalAbsent")!=null && !request.getParameter("genitoPerrectalAbsent").equals("")){
						patOrgTbl.setPerRectalExamTbl(Integer.parseInt(request.getParameter("genitoPerrectalAbsent")));
					}	
					if(request.getParameter("gastrotumornormal")!=null && !request.getParameter("gastrotumornormal").equals("")){
						patOrgTbl.setPerRectalExamTbl(Integer.parseInt(request.getParameter("gastrotumornormal")));
					}
					
					OrganPatientVaginalUrologyExamTbl  orgPatVagiUroloSpecTbl = null;
					
					if(request.getParameter("genitovaginal")!=null && !request.getParameter("genitovaginal").equals("")){
					
					int regrows3 = 0;
					patOrgTbl.setPerVaginalExamTbl(Integer.parseInt(request.getParameter("genitovaginal")));
					if(request.getParameter("genitoVaginalTblLength")!=null && !request.getParameter("genitoVaginalTblLength").equals("")){
						regrows3	=	Integer.parseInt(request.getParameter("genitoVaginalTblLength"));
					}
					for(int i=1;i<=regrows3;i++){
						log.info("------------:  start   genitoVaginalTblLength  ---------------");
						String organRectalVaginalId = "";
						if(request.getParameter("organRectalVaginalId"+i)!=null && !request.getParameter("organRectalVaginalId"+i).equals("")){
							organRectalVaginalId = request.getParameter("organRectalVaginalId"+i);
							orgPatVagiUroloSpecTbl	=	(OrganPatientVaginalUrologyExamTbl)util.getObjectWithTwoConditions("OrganPatientVaginalUrologyExamTbl", "organRectalVaginalId", organRectalVaginalId,"", "");
							if(orgPatVagiUroloSpecTbl!=null && !orgPatVagiUroloSpecTbl.equals("")){
								if(request.getParameter("genitoVagfindings"+i)!=null && !request.getParameter("genitoVagfindings"+i).equals("")){
									orgPatVagiUroloSpecTbl.setFindings(request.getParameter("genitoVagfindings"+i));
								}
								orgPatVagiUroloSpecTbl.setGeneratedBy(genBy);
								orgPatVagiUroloSpecTbl.setGeneratedTime(resultdate);
								util.update(orgPatVagiUroloSpecTbl);
							
							}
						}else{
							orgPatVagiUroloSpecTbl = new OrganPatientVaginalUrologyExamTbl();
							orgPatVagiUroloSpecTbl.setPatientDetailsTbl(patBean);
							orgPatVagiUroloSpecTbl.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("genitoVagfindings"+i)!=null && !request.getParameter("genitoVagfindings"+i).equals("")){
								orgPatVagiUroloSpecTbl.setFindings(request.getParameter("genitoVagfindings"+i));
							}
							orgPatVagiUroloSpecTbl.setGeneratedBy(genBy);
							orgPatVagiUroloSpecTbl.setGeneratedTime(resultdate);
							util.save(orgPatVagiUroloSpecTbl);
							
							
						}
					}
					}
					if(request.getParameter("genitovaginalAbsent")!=null && !request.getParameter("genitovaginalAbsent").equals("")){
						patOrgTbl.setPerVaginalExamTbl(Integer.parseInt(request.getParameter("genitovaginalAbsent")));
					}
					if(request.getParameter("gastrotumornormal")!=null && !request.getParameter("gastrotumornormal").equals("")){
						patOrgTbl.setPerVaginalExamTbl(Integer.parseInt(request.getParameter("gastrotumornormal")));
					}
					if(request.getParameter("organ")!=null && !request.getParameter("organ").equals("")){
						String organ = request.getParameter("organ");
						if(organ.equals("1008")){
							OrganPatientAbdominalExamTbl orgPatientAbdExamTbl =null;
							String organAbdominalExamId = "";
							if(request.getParameter("organAbdominalExamId")!=null && !request.getParameter("organAbdominalExamId").equals("")){
								organAbdominalExamId = request.getParameter("organAbdominalExamId");
								orgPatientAbdExamTbl	=	(OrganPatientAbdominalExamTbl)util.getObjectWithTwoConditions("OrganPatientAbdominalExamTbl", "organAbdominalExamId", organAbdominalExamId,"", "");
								if(orgPatientAbdExamTbl!=null && !orgPatientAbdExamTbl.equals("")){
									if(request.getParameter("hepatomegaly")!=null && !request.getParameter("hepatomegaly").equals("")){
										orgPatientAbdExamTbl.setHepatomegaly(1);
										if(request.getParameter("luchemiassize")!=null && !request.getParameter("luchemiassize").equals("")){
											orgPatientAbdExamTbl.setHepatomegalySize(request.getParameter("luchemiassize"));
										}
										if(request.getParameter("luchemiassizeTblcomments")!=null && !request.getParameter("luchemiassizeTblcomments").equals("")){
											orgPatientAbdExamTbl.setHepatomegalyRemarks(request.getParameter("luchemiassizeTblcomments"));
										}
									}
									if(request.getParameter("hepatomegalyAbsent")!=null && !request.getParameter("hepatomegalyAbsent").equals("")){
										orgPatientAbdExamTbl.setHepatomegaly(0);
									}
									if(request.getParameter("splemomegaly")!=null && !request.getParameter("splemomegaly").equals("")){
										orgPatientAbdExamTbl.setSplenomegaly(1);
										if(request.getParameter("splemomegalysize")!=null && !request.getParameter("splemomegalysize").equals("")){
											orgPatientAbdExamTbl.setSplenomegalySize(request.getParameter("splemomegalysize"));
										}
										if(request.getParameter("splemomegalySizeTblcomments")!=null && !request.getParameter("splemomegalySizeTblcomments").equals("")){
											orgPatientAbdExamTbl.setSplenomegalyRemarks(request.getParameter("splemomegalySizeTblcomments"));
										}
									}
									if(request.getParameter("splemomegalyAbsent")!=null && !request.getParameter("splemomegalyAbsent").equals("")){
										orgPatientAbdExamTbl.setSplenomegaly(0);
									}
									if(request.getParameter("ascites")!=null && !request.getParameter("ascites").equals("")){
										orgPatientAbdExamTbl.setAscites(1);
									}
									if(request.getParameter("ascitesAbsent")!=null && !request.getParameter("ascitesAbsent").equals("")){
										orgPatientAbdExamTbl.setAscites(0);
									}
									orgPatientAbdExamTbl.setGeneratedBy(genBy);
									orgPatientAbdExamTbl.setGeneratedTime(resultdate);
									util.update(orgPatientAbdExamTbl);
								}
							}else{
										orgPatientAbdExamTbl  =  new OrganPatientAbdominalExamTbl();								
										orgPatientAbdExamTbl.setPatientDetailsTbl(patBean);
										orgPatientAbdExamTbl.setPatientInitialAssesmentTbl(patIniTbl);
										abdominalExamTbl=1;
										patOrgTbl.setAbdominalExamTbl(abdominalExamTbl);
									if(request.getParameter("hepatomegaly")!=null && !request.getParameter("hepatomegaly").equals("")){
										orgPatientAbdExamTbl.setHepatomegaly(1);
										if(request.getParameter("luchemiassize")!=null && !request.getParameter("luchemiassize").equals("")){
											orgPatientAbdExamTbl.setHepatomegalySize(request.getParameter("luchemiassize"));
										}
										if(request.getParameter("luchemiassizeTblcomments")!=null && !request.getParameter("luchemiassizeTblcomments").equals("")){
											orgPatientAbdExamTbl.setHepatomegalyRemarks(request.getParameter("luchemiassizeTblcomments"));
										}
									}
									if(request.getParameter("hepatomegalyAbsent")!=null && !request.getParameter("hepatomegalyAbsent").equals("")){
										orgPatientAbdExamTbl.setHepatomegaly(0);
									}
									if(request.getParameter("splemomegaly")!=null && !request.getParameter("splemomegaly").equals("")){
										orgPatientAbdExamTbl.setSplenomegaly(1);
										if(request.getParameter("splemomegalysize")!=null && !request.getParameter("splemomegalysize").equals("")){
											orgPatientAbdExamTbl.setSplenomegalySize(request.getParameter("splemomegalysize"));
										}
										if(request.getParameter("splemomegalySizeTblcomments")!=null && !request.getParameter("splemomegalySizeTblcomments").equals("")){
											orgPatientAbdExamTbl.setSplenomegalyRemarks(request.getParameter("splemomegalySizeTblcomments"));
										}
									}
									if(request.getParameter("splemomegalyAbsent")!=null && !request.getParameter("splemomegalyAbsent").equals("")){
										orgPatientAbdExamTbl.setSplenomegaly(0);
									}
									if(request.getParameter("ascites")!=null && !request.getParameter("ascites").equals("")){
										orgPatientAbdExamTbl.setAscites(1);
									}
									if(request.getParameter("ascitesAbsent")!=null && !request.getParameter("ascitesAbsent").equals("")){
										orgPatientAbdExamTbl.setAscites(0);
									}
									orgPatientAbdExamTbl.setGeneratedBy(genBy);
									orgPatientAbdExamTbl.setGeneratedTime(resultdate);
									util.save(orgPatientAbdExamTbl);
								}
							}
					}
					OrganPatientHeadNeckExamTbl orgPatHeadExamTbl = null;
					
					if(request.getParameter("headNeck")!=null && !request.getParameter("headNeck").equals("")){
					
					int regrows4 = 0;
					headneckExamTbl =1;
					if(request.getParameter("headNeckTblLength")!=null && !request.getParameter("headNeckTblLength").equals("")){
						regrows4	=	Integer.parseInt(request.getParameter("headNeckTblLength"));
						patOrgTbl.setHeadneckExamTbl(headneckExamTbl);
					}
					for(int i=1;i<=regrows4;i++){
						log.info("------------:  start   OrganPatientHeadNeckExamTbl  ---------------");
						String organHeadNeckId = "";
						if(request.getParameter("organHeadNeckId"+i)!=null && !request.getParameter("organHeadNeckId"+i).equals("")){
							organHeadNeckId = request.getParameter("organHeadNeckId"+i);
							orgPatHeadExamTbl	=	(OrganPatientHeadNeckExamTbl)util.getObjectWithTwoConditions("OrganPatientHeadNeckExamTbl", "organHeadNeckId", organHeadNeckId,"", "");
							if(orgPatHeadExamTbl!=null && !orgPatHeadExamTbl.equals("")){
								if(request.getParameter("mainSite"+i)!=null && !request.getParameter("mainSite"+i).equals("")){
									MasterHeadNeckSiteTbl hsite = new MasterHeadNeckSiteTbl();
									hsite.setHeadneckId(Integer.parseInt(request.getParameter("mainSite"+i)));
									orgPatHeadExamTbl.setHeadNeckSiteTbl(hsite);
								}
								if(request.getParameter("subSite"+i)!=null && !request.getParameter("subSite"+i).equals("")){
									MasterHeadNeckSubsiteTbl hsunsite = new MasterHeadNeckSubsiteTbl();
									hsunsite.setHeadneckSubId(Integer.parseInt(request.getParameter("subSite"+i)));
									orgPatHeadExamTbl.setHeadNeckSubsiteTbl(hsunsite);
								}
								if(request.getParameter("headnecklaterility"+i)!=null && !request.getParameter("headnecklaterility"+i).equals("")){
									orgPatHeadExamTbl.setLaterily(request.getParameter("headnecklaterility"+i));
								}
								if(request.getParameter("headnecksizeincm"+i)!=null && !request.getParameter("headnecksizeincm"+i).equals("")){
									orgPatHeadExamTbl.setHeadNeckSize(request.getParameter("headnecksizeincm"+i));
								}
								if(request.getParameter("headnecktypeofgrowth"+i)!=null && !request.getParameter("headnecktypeofgrowth"+i).equals("")){
									orgPatHeadExamTbl.setTypeOfGrowth(request.getParameter("headnecktypeofgrowth"+i));
								}else{
									orgPatHeadExamTbl.setTypeOfGrowth(null);
								}
								if(request.getParameter("headneckconsistency"+i)!=null && !request.getParameter("headneckconsistency"+i).equals("")){
									orgPatHeadExamTbl.setConsistency(request.getParameter("headneckconsistency"+i));
								}else{
									orgPatHeadExamTbl.setConsistency(null);
								}
								if(request.getParameter("headneckmucosa"+i)!=null && !request.getParameter("headneckmucosa"+i).equals("")){
									orgPatHeadExamTbl.setExtentOfGrowthMucosa(Integer.parseInt(request.getParameter("headneckmucosa"+i)));
								}else{
									orgPatHeadExamTbl.setExtentOfGrowthMucosa(0);
								}
								if(request.getParameter("headnecksofttissue"+i)!=null && !request.getParameter("headnecksofttissue"+i).equals("")){
									orgPatHeadExamTbl.setExtentOfGrowthSoftTissue(Integer.parseInt(request.getParameter("headnecksofttissue"+i)));
								}else{
									orgPatHeadExamTbl.setExtentOfGrowthSoftTissue(0);
								}
								if(request.getParameter("headneckbone"+i)!=null && !request.getParameter("headneckbone"+i).equals("")){
									orgPatHeadExamTbl.setExtentOfGrowthBone(Integer.parseInt(request.getParameter("headneckbone"+i)));
								}else{
									orgPatHeadExamTbl.setExtentOfGrowthBone(0);
								}
								if(request.getParameter("headneckskin"+i)!=null && !request.getParameter("headneckskin"+i).equals("")){
									orgPatHeadExamTbl.setExtentOfGrowthSkin(Integer.parseInt(request.getParameter("headneckskin"+i)));
								}else{
									orgPatHeadExamTbl.setExtentOfGrowthSkin(0);
								}
								if(request.getParameter("headneckmuscle"+i)!=null && !request.getParameter("headneckmuscle"+i).equals("")){
									orgPatHeadExamTbl.setExtentOfGrowthMuscle(Integer.parseInt(request.getParameter("headneckmuscle"+i)));
								}else{
									orgPatHeadExamTbl.setExtentOfGrowthMuscle(0);
								}
								orgPatHeadExamTbl.setGeneratedBy(genBy);
								orgPatHeadExamTbl.setGeneratedTime(resultdate);
								util.update(orgPatHeadExamTbl);
								
							}
							
						}
						else{
							orgPatHeadExamTbl = new OrganPatientHeadNeckExamTbl();
							orgPatHeadExamTbl.setPatientDetailsTbl(patBean);
							orgPatHeadExamTbl.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("mainSite"+i)!=null && !request.getParameter("mainSite"+i).equals("")){
								MasterHeadNeckSiteTbl hsite = new MasterHeadNeckSiteTbl();
								hsite.setHeadneckId(Integer.parseInt(request.getParameter("mainSite"+i)));
								orgPatHeadExamTbl.setHeadNeckSiteTbl(hsite);
							}
							if(request.getParameter("subSite"+i)!=null && !request.getParameter("subSite"+i).equals("")){
								MasterHeadNeckSubsiteTbl hsunsite = new MasterHeadNeckSubsiteTbl();
								hsunsite.setHeadneckSubId(Integer.parseInt(request.getParameter("subSite"+i)));
								orgPatHeadExamTbl.setHeadNeckSubsiteTbl(hsunsite);
							}
							if(request.getParameter("headnecklaterility"+i)!=null && !request.getParameter("headnecklaterility"+i).equals("")){
								orgPatHeadExamTbl.setLaterily(request.getParameter("headnecklaterility"+i));
							}
							if(request.getParameter("headnecksizeincm"+i)!=null && !request.getParameter("headnecksizeincm"+i).equals("")){
								orgPatHeadExamTbl.setHeadNeckSize(request.getParameter("headnecksizeincm"+i));
							}
							if(request.getParameter("headnecktypeofgrowth"+i)!=null && !request.getParameter("headnecktypeofgrowth"+i).equals("")){
								orgPatHeadExamTbl.setTypeOfGrowth(request.getParameter("headnecktypeofgrowth"+i));
							}
							if(request.getParameter("headneckconsistency"+i)!=null && !request.getParameter("headneckconsistency"+i).equals("")){
								orgPatHeadExamTbl.setConsistency(request.getParameter("headneckconsistency"+i));
							}
							if(request.getParameter("headneckmucosa"+i)!=null && !request.getParameter("headneckmucosa"+i).equals("")){
								orgPatHeadExamTbl.setExtentOfGrowthMucosa(Integer.parseInt(request.getParameter("headneckmucosa"+i)));
							}
							if(request.getParameter("headnecksofttissue"+i)!=null && !request.getParameter("headnecksofttissue"+i).equals("")){
								orgPatHeadExamTbl.setExtentOfGrowthSoftTissue(Integer.parseInt(request.getParameter("headnecksofttissue"+i)));
							}
							if(request.getParameter("headneckbone"+i)!=null && !request.getParameter("headneckbone"+i).equals("")){
								orgPatHeadExamTbl.setExtentOfGrowthBone(Integer.parseInt(request.getParameter("headneckbone"+i)));
							}
							if(request.getParameter("headneckskin"+i)!=null && !request.getParameter("headneckskin"+i).equals("")){
								orgPatHeadExamTbl.setExtentOfGrowthSkin(Integer.parseInt(request.getParameter("headneckskin"+i)));
							}
							if(request.getParameter("headneckmuscle"+i)!=null && !request.getParameter("headneckmuscle"+i).equals("")){
								orgPatHeadExamTbl.setExtentOfGrowthMuscle(Integer.parseInt(request.getParameter("headneckmuscle"+i)));
							}
							orgPatHeadExamTbl.setGeneratedBy(genBy);
							orgPatHeadExamTbl.setGeneratedTime(resultdate);
							util.save(orgPatHeadExamTbl);
							
						}
					}
				}
					if(request.getParameter("headNeckAbsent")!=null && !request.getParameter("headNeckAbsent").equals("")){
						patOrgTbl.setHeadneckExamTbl(Integer.parseInt(request.getParameter("headNeckAbsent")));
					}
					if(request.getParameter("headNeckNormal")!=null && !request.getParameter("headNeckNormal").equals("")){
						patOrgTbl.setHeadneckExamTbl(Integer.parseInt(request.getParameter("headNeckNormal")));
					}
					if(request.getParameter("organ")!=null && !request.getParameter("organ").equals("")){
						String organ = request.getParameter("organ");
						if(organ.equals("1009")){
							String organNeurologyId ="";
							if(request.getParameter("organNeurologyId")!=null && !request.getParameter("organNeurologyId").equals("")){
								OrganPatientNeurologyTbl orgPatNeuTbl = null;;
								neurologicalExamTbl =1;
								patOrgTbl.setNeurologicalExamTbl(neurologicalExamTbl);
								organNeurologyId = request.getParameter("organNeurologyId");
								orgPatNeuTbl	=	(OrganPatientNeurologyTbl)util.getObjectWithTwoConditions("OrganPatientNeurologyTbl", "organNeurologyId", organNeurologyId,"", "");
								if(orgPatNeuTbl!=null && !orgPatNeuTbl.equals("")){
									orgPatNeuTbl.setPatientInitialAssesmentTbl(patIniTbl);		
									if(request.getParameter("cgs")!=null && !request.getParameter("cgs").equals("")){
										orgPatNeuTbl.setgCS(request.getParameter("cgs"));
									}			
									if(request.getParameter("cranialnervous")!=null && !request.getParameter("cranialnervous").equals("")){
										orgPatNeuTbl.setCranialNervesExamination(request.getParameter("cranialnervous"));
									}			
									if(request.getParameter("cranialnervous")!=null && !request.getParameter("cranialnervous").equals("")){
										orgPatNeuTbl.setCranialNervesExamination(request.getParameter("cranialnervous"));
									}
									if(request.getParameter("cranialnervousupperlimbs")!=null && !request.getParameter("cranialnervousupperlimbs").equals("")){
										orgPatNeuTbl.setUpperLimbs(request.getParameter("cranialnervousupperlimbs"));
									}
									if(request.getParameter("cranialnervouslowerlimbs")!=null && !request.getParameter("cranialnervouslowerlimbs").equals("")){
										orgPatNeuTbl.setLowerLimbs(request.getParameter("cranialnervouslowerlimbs"));
									}
									if(request.getParameter("biceps")!=null && !request.getParameter("biceps").equals("")){
										orgPatNeuTbl.setBiceps(request.getParameter("biceps"));
									}
									if(request.getParameter("triceps")!=null && !request.getParameter("triceps").equals("")){
										orgPatNeuTbl.setTriceps(request.getParameter("triceps"));
									}
									if(request.getParameter("kneejoin")!=null && !request.getParameter("kneejoin").equals("")){
										orgPatNeuTbl.setKneeJoint(request.getParameter("kneejoin"));
									}
									if(request.getParameter("anclejoin")!=null && !request.getParameter("anclejoin").equals("")){
										orgPatNeuTbl.setAnkleJoint(request.getParameter("anclejoin"));
									}
									if(request.getParameter("plantr")!=null && !request.getParameter("plantr").equals("")){
										orgPatNeuTbl.setPlantar(request.getParameter("plantr"));
									}
									if(request.getParameter("sensorstext")!=null && !request.getParameter("sensorstext").equals("")){
										orgPatNeuTbl.setSensoryExamination(request.getParameter("sensorstext"));
									}
									if(request.getParameter("cerebellartext")!=null && !request.getParameter("cerebellartext").equals("")){
										orgPatNeuTbl.setCerebellarExamination(request.getParameter("cerebellartext"));
									}
									orgPatNeuTbl.setGeneratedBy(genBy);
									orgPatNeuTbl.setGeneratedTime(resultdate);
									util.update(orgPatNeuTbl);
								}
							}
							else{
								OrganPatientNeurologyTbl orgPatNeuTbl = new OrganPatientNeurologyTbl();
								orgPatNeuTbl.setPatientDetailsTbl(patBean);
								neurologicalExamTbl =1;
								patOrgTbl.setNeurologicalExamTbl(neurologicalExamTbl);
								orgPatNeuTbl.setPatientInitialAssesmentTbl(patIniTbl);		
								if(request.getParameter("cgs")!=null && !request.getParameter("cgs").equals("")){
									orgPatNeuTbl.setgCS(request.getParameter("cgs"));
								}			
								if(request.getParameter("cranialnervous")!=null && !request.getParameter("cranialnervous").equals("")){
									orgPatNeuTbl.setCranialNervesExamination(request.getParameter("cranialnervous"));
								}			
								if(request.getParameter("cranialnervous")!=null && !request.getParameter("cranialnervous").equals("")){
									orgPatNeuTbl.setCranialNervesExamination(request.getParameter("cranialnervous"));
								}
								if(request.getParameter("cranialnervousupperlimbs")!=null && !request.getParameter("cranialnervousupperlimbs").equals("")){
									orgPatNeuTbl.setUpperLimbs(request.getParameter("cranialnervousupperlimbs"));
								}
								if(request.getParameter("cranialnervouslowerlimbs")!=null && !request.getParameter("cranialnervouslowerlimbs").equals("")){
									orgPatNeuTbl.setLowerLimbs(request.getParameter("cranialnervouslowerlimbs"));
								}
								if(request.getParameter("biceps")!=null && !request.getParameter("biceps").equals("")){
									orgPatNeuTbl.setBiceps(request.getParameter("biceps"));
								}
								if(request.getParameter("triceps")!=null && !request.getParameter("triceps").equals("")){
									orgPatNeuTbl.setTriceps(request.getParameter("triceps"));
								}
								if(request.getParameter("kneejoin")!=null && !request.getParameter("kneejoin").equals("")){
									orgPatNeuTbl.setKneeJoint(request.getParameter("kneejoin"));
								}
								if(request.getParameter("anclejoin")!=null && !request.getParameter("anclejoin").equals("")){
									orgPatNeuTbl.setAnkleJoint(request.getParameter("anclejoin"));
								}
								if(request.getParameter("plantr")!=null && !request.getParameter("plantr").equals("")){
									orgPatNeuTbl.setPlantar(request.getParameter("plantr"));
								}
								if(request.getParameter("sensorstext")!=null && !request.getParameter("sensorstext").equals("")){
									orgPatNeuTbl.setSensoryExamination(request.getParameter("sensorstext"));
								}
								if(request.getParameter("cerebellartext")!=null && !request.getParameter("cerebellartext").equals("")){
									orgPatNeuTbl.setCerebellarExamination(request.getParameter("cerebellartext"));
								}
								orgPatNeuTbl.setGeneratedBy(genBy);
								orgPatNeuTbl.setGeneratedTime(resultdate);
								util.save(orgPatNeuTbl);
							}
						}
					}
					OrganPatientRegionalLymphodalExamTbl   orgPatRegTbl = null;
					if(request.getParameter("regLymphodal")!=null && !request.getParameter("regLymphodal").equals("")){
						
					int regrows5 = 0;
					patOrgTbl.setRegionalLymphosalTbl(Integer.parseInt(request.getParameter("regLymphodal")));
					if(request.getParameter("regLymphodalTblLength")!=null && !request.getParameter("regLymphodalTblLength").equals("")){
						regrows5	=	Integer.parseInt(request.getParameter("regLymphodalTblLength"));
						
					}
					for(int i=1;i<=regrows5;i++){
						log.info("------------:  start    regLymphodalTblLength  ---------------");
						String organRegiLymphodalExamId  = "";
						
						if(request.getParameter("organRegiLymphodalExamId"+i)!=null && !request.getParameter("organRegiLymphodalExamId"+i).equals("")){
							organRegiLymphodalExamId = request.getParameter("organRegiLymphodalExamId"+i);
							orgPatRegTbl	=	(OrganPatientRegionalLymphodalExamTbl)util.getObjectWithTwoConditions("OrganPatientRegionalLymphodalExamTbl", "organRegiLymphodalExamId", organRegiLymphodalExamId,"", "");
							if(orgPatRegTbl!=null && !orgPatRegTbl.equals("")){
								if(request.getParameter("regLymNodegroup"+i)!=null && !request.getParameter("regLymNodegroup"+i).equals("")){
									orgPatRegTbl.setNodeGroup(request.getParameter("regLymNodegroup"+i));
								}
								if(request.getParameter("regLymLaterality"+i)!=null && !request.getParameter("regLymLaterality"+i).equals("")){
									orgPatRegTbl.setLaterality(request.getParameter("regLymLaterality"+i));
								}
								if(request.getParameter("regLympNoofnodes"+i)!=null && !request.getParameter("regLympNoofnodes"+i).equals("")){
									orgPatRegTbl.setNumberOfNodes(request.getParameter("regLympNoofnodes"+i));
								}
								if(request.getParameter("regLymSizeoflargestnode"+i)!=null && !request.getParameter("regLymSizeoflargestnode"+i).equals("")){
									orgPatRegTbl.setSizeOfNode(request.getParameter("regLymSizeoflargestnode"+i));
								}
								if(request.getParameter("regLympMobility"+i)!=null && !request.getParameter("regLympMobility"+i).equals("")){
									orgPatRegTbl.setMobility(request.getParameter("regLympMobility"+i));
								}
								if(request.getParameter("regLymConsistency"+i)!=null && !request.getParameter("regLymConsistency"+i).equals("")){
									orgPatRegTbl.setConsistency(request.getParameter("regLymConsistency"+i));
								}
								if(request.getParameterValues("regLympNodallevel"+i)!=null && !request.getParameterValues("regLympNodallevel"+i).equals("")){
									String values[] 									=	request.getParameterValues("regLympNodallevel"+i);
									String val	=	"";
									if(values.length>0){
										for(int j=0;j<values.length;j++){
											if(j<values.length){
												val	=	val.concat(values[j]).concat(",");
												}
										}  
									}
									String val1="";
									if (val.endsWith(",")) {
										val1 = val.substring(0, val.length() - 1) + " ";
									}else{
										val1=val;	
									}
									orgPatRegTbl.setNodalLevel(val1);
								}
								if(request.getParameter("regLymSkin"+i)!=null && !request.getParameter("regLymSkin"+i).equals("")){
									orgPatRegTbl.setSkin(request.getParameter("regLymSkin"+i));
								}
								orgPatRegTbl.setGeneratedBy(genBy);
								orgPatRegTbl.setGeneratedTime(resultdate);
								util.update(orgPatRegTbl);
								
							}
							
						}
						else{
							orgPatRegTbl = new OrganPatientRegionalLymphodalExamTbl();
							orgPatRegTbl.setPatientDetailsTbl(patBean);
							orgPatRegTbl.setPatientInitialAssesmentTbl(patIniTbl);
							
							if(request.getParameter("regLymNodegroup"+i)!=null && !request.getParameter("regLymNodegroup"+i).equals("")){
								orgPatRegTbl.setNodeGroup(request.getParameter("regLymNodegroup"+i));
							}
							if(request.getParameter("regLymLaterality"+i)!=null && !request.getParameter("regLymLaterality"+i).equals("")){
								orgPatRegTbl.setLaterality(request.getParameter("regLymLaterality"+i));
							}
							if(request.getParameter("regLympNoofnodes"+i)!=null && !request.getParameter("regLympNoofnodes"+i).equals("")){
								orgPatRegTbl.setNumberOfNodes(request.getParameter("regLympNoofnodes"+i));
							}
							if(request.getParameter("regLymSizeoflargestnode"+i)!=null && !request.getParameter("regLymSizeoflargestnode"+i).equals("")){
								orgPatRegTbl.setSizeOfNode(request.getParameter("regLymSizeoflargestnode"+i));
							}
							if(request.getParameter("regLympMobility"+i)!=null && !request.getParameter("regLympMobility"+i).equals("")){
								orgPatRegTbl.setMobility(request.getParameter("regLympMobility"+i));
							}
							if(request.getParameter("regLymConsistency"+i)!=null && !request.getParameter("regLymConsistency"+i).equals("")){
								orgPatRegTbl.setConsistency(request.getParameter("regLymConsistency"+i));
							}
							if(request.getParameter("regLympNodallevel"+i)!=null && !request.getParameter("regLympNodallevel"+i).equals("")){
								orgPatRegTbl.setNodalLevel(request.getParameter("regLympNodallevel"+i));
							}
							if(request.getParameter("regLymSkin"+i)!=null && !request.getParameter("regLymSkin"+i).equals("")){
								orgPatRegTbl.setSkin(request.getParameter("regLymSkin"+i));
							}
							
							orgPatRegTbl.setGeneratedBy(genBy);
							orgPatRegTbl.setGeneratedTime(resultdate);
							util.save(orgPatRegTbl);
							
						}
				}
					}
					if(request.getParameter("regLymphodalAbsent")!=null && !request.getParameter("regLymphodalAbsent").equals("")){
						patOrgTbl.setRegionalLymphosalTbl(Integer.parseInt(request.getParameter("regLymphodalAbsent")));
					}
					
					if(request.getParameter("systemicExa")!=null && !request.getParameter("systemicExa").equals("")){
						patOrgTbl.setSystemicExamTbl(Integer.parseInt(request.getParameter("systemicExa")));
						int regrows6 = 0;
					if(request.getParameter("systemicExaTblLength")!=null && !request.getParameter("systemicExaTblLength").equals("")){
						regrows6	=	Integer.parseInt(request.getParameter("systemicExaTblLength"));
						
					}
					for(int i=1;i<=regrows6;i++){
						String systemicId = "";
						if(request.getParameter("systemicId"+i)!=null && !request.getParameter("systemicId"+i).equals("")){
							systemicId = request.getParameter("systemicId"+i);
						}
							updateForSystemicExamination(systemicId,request.getParameter("cardioVascularSystem"+i),request.getParameter("respiratorySystem"+i),request.getParameter("centralNervousSystem"+i),request.getParameter("abdominalExamination"+i),genBy,resultdate,patBean,patIniTbl);
					}
					}	
					if(request.getParameter("systemicExaAbsent")!=null && !request.getParameter("systemicExaAbsent").equals("")){
						patOrgTbl.setSystemicExamTbl(Integer.parseInt(request.getParameter("systemicExaAbsent")));
					}
					OrganPatientAbdomenExternalTbl orgPatAbdExtTbl = null;
					if(request.getParameter("genito")!=null && !request.getParameter("genito").equals("")){
					
					int regrows7 = 0;
					patOrgTbl.setPerAbdomenExterGentaliaExamTbl(Integer.parseInt(request.getParameter("genito")));
					if(request.getParameter("genitoTblLength")!=null && !request.getParameter("genitoTblLength").equals("")){
						regrows7	=	Integer.parseInt(request.getParameter("genitoTblLength"));
						
					}
					for(int i=1;i<=regrows7;i++){
						log.info("------------:  start    genitoTblLength  ---------------");
						String organAbdomenId  = "";
						if(request.getParameter("organAbdomenId"+i)!=null && !request.getParameter("organAbdomenId"+i).equals("")){
							organAbdomenId = request.getParameter("organAbdomenId"+i);
							orgPatAbdExtTbl	=	(OrganPatientAbdomenExternalTbl)util.getObjectWithTwoConditions("OrganPatientAbdomenExternalTbl", "organAbdomenId", organAbdomenId,"", "");
							if(orgPatAbdExtTbl!=null && !orgPatAbdExtTbl.equals("")){
								if(request.getParameter("genitoPerAbdExtsite"+i)!=null && !request.getParameter("genitoPerAbdExtsite"+i).equals("")){
									orgPatAbdExtTbl.setSite(request.getParameter("genitoPerAbdExtsite"+i));
								}
								if(request.getParameter("genitoPerAbdExtLaterality"+i)!=null && !request.getParameter("genitoPerAbdExtLaterality"+i).equals("")){
									orgPatAbdExtTbl.setLaterality(request.getParameter("genitoPerAbdExtLaterality"+i));
								}
								if(request.getParameter("genitoPerAbdExtSize"+i)!=null && !request.getParameter("genitoPerAbdExtSize"+i).equals("")){
									orgPatAbdExtTbl.setAbdomenSize(request.getParameter("genitoPerAbdExtSize"+i));
								}
								if(request.getParameter("genitoPerAbdextTypeofgrowth"+i)!=null && !request.getParameter("genitoPerAbdextTypeofgrowth"+i).equals("")){
									orgPatAbdExtTbl.setTypeOfGrowth(request.getParameter("genitoPerAbdextTypeofgrowth"+i));
								}
								if(request.getParameter("genitoPerAbdExtconsistency"+i)!=null && !request.getParameter("genitoPerAbdExtconsistency"+i).equals("")){
									orgPatAbdExtTbl.setConsistency(request.getParameter("genitoPerAbdExtconsistency"+i));
								}
								if(request.getParameter("genitoPerAbdExttenderness"+i)!=null && !request.getParameter("genitoPerAbdExttenderness"+i).equals("")){
									orgPatAbdExtTbl.setTenderness(request.getParameter("genitoPerAbdExttenderness"+i));
								}
								if(request.getParameter("genitoPerAbdExtMobility"+i)!=null && !request.getParameter("genitoPerAbdExtMobility"+i).equals("")){
									orgPatAbdExtTbl.setMobility(request.getParameter("genitoPerAbdExtMobility"+i));
								}
								if(request.getParameter("genitoPerAbdExtOthers"+i)!=null && !request.getParameter("genitoPerAbdExtOthers"+i).equals("")){
									orgPatAbdExtTbl.setOthers(request.getParameter("genitoPerAbdExtOthers"+i));
								}
								
								orgPatAbdExtTbl.setGeneratedBy(genBy);
								orgPatAbdExtTbl.setGeneratedTime(resultdate);
								util.update(orgPatAbdExtTbl);
							}
						}else{
							orgPatAbdExtTbl = new OrganPatientAbdomenExternalTbl();
							orgPatAbdExtTbl.setPatientDetailsTbl(patBean);
							orgPatAbdExtTbl.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("genitoPerAbdExtsite"+i)!=null && !request.getParameter("genitoPerAbdExtsite"+i).equals("")){
								orgPatAbdExtTbl.setSite(request.getParameter("genitoPerAbdExtsite"+i));
							}
							if(request.getParameter("genitoPerAbdExtLaterality"+i)!=null && !request.getParameter("genitoPerAbdExtLaterality"+i).equals("")){
								orgPatAbdExtTbl.setLaterality(request.getParameter("genitoPerAbdExtLaterality"+i));
							}
							if(request.getParameter("genitoPerAbdExtSize"+i)!=null && !request.getParameter("genitoPerAbdExtSize"+i).equals("")){
								orgPatAbdExtTbl.setAbdomenSize(request.getParameter("genitoPerAbdExtSize"+i));
							}
							if(request.getParameter("genitoPerAbdextTypeofgrowth"+i)!=null && !request.getParameter("genitoPerAbdextTypeofgrowth"+i).equals("")){
								orgPatAbdExtTbl.setTypeOfGrowth(request.getParameter("genitoPerAbdextTypeofgrowth"+i));
							}
							if(request.getParameter("genitoPerAbdExtconsistency"+i)!=null && !request.getParameter("genitoPerAbdExtconsistency"+i).equals("")){
								orgPatAbdExtTbl.setConsistency(request.getParameter("genitoPerAbdExtconsistency"+i));
							}
							if(request.getParameter("genitoPerAbdExttenderness"+i)!=null && !request.getParameter("genitoPerAbdExttenderness"+i).equals("")){
								orgPatAbdExtTbl.setTenderness(request.getParameter("genitoPerAbdExttenderness"+i));
							}
							if(request.getParameter("genitoPerAbdExtMobility"+i)!=null && !request.getParameter("genitoPerAbdExtMobility"+i).equals("")){
								orgPatAbdExtTbl.setMobility(request.getParameter("genitoPerAbdExtMobility"+i));
							}
							if(request.getParameter("genitoPerAbdExtOthers"+i)!=null && !request.getParameter("genitoPerAbdExtOthers"+i).equals("")){
								orgPatAbdExtTbl.setOthers(request.getParameter("genitoPerAbdExtOthers"+i));
							}
							
							orgPatAbdExtTbl.setGeneratedBy(genBy);
							orgPatAbdExtTbl.setGeneratedTime(resultdate);
							util.save(orgPatAbdExtTbl);
						}
					}
				}
					if(request.getParameter("genitoExtAbsent")!=null && !request.getParameter("genitoExtAbsent").equals("")){
						patOrgTbl.setPerAbdomenExterGentaliaExamTbl(Integer.parseInt(request.getParameter("genitoExtAbsent")));
					}
					if(request.getParameter("genitoExtNormal")!=null && !request.getParameter("genitoExtNormal").equals("")){
						patOrgTbl.setPerAbdomenExterGentaliaExamTbl(Integer.parseInt(request.getParameter("genitoExtNormal")));
					}
					
					OrganPatientThoracicExamTbl orgPatThoTbl = null;
					if(request.getParameter("thoracic")!=null && !request.getParameter("thoracic").equals("")){
					
					int regrows8 = 0;
					patOrgTbl.setThoracicExamTbl(Integer.parseInt(request.getParameter("thoracic")));
					if(request.getParameter("thoracicTblLength")!=null && !request.getParameter("thoracicTblLength").equals("")){
						regrows8	=	Integer.parseInt(request.getParameter("thoracicTblLength"));
						
					}
					for(int i=1;i<=regrows8;i++){
						log.info("------------:  start    thoracicTblLength  ---------------");
						String organThoracicId = "";
						if(request.getParameter("organThoracicId"+i)!=null && !request.getParameter("organThoracicId"+i).equals("")){
							organThoracicId = request.getParameter("organThoracicId"+i);
							orgPatThoTbl	=	(OrganPatientThoracicExamTbl)util.getObjectWithTwoConditions("OrganPatientThoracicExamTbl", "organThoracicId", organThoracicId,"", "");
							if(orgPatThoTbl!=null && !orgPatThoTbl.equals("")){
								if(request.getParameter("thoracicsite"+i)!=null && !request.getParameter("thoracicsite"+i).equals("")){
									orgPatThoTbl.setThoracicExamSite(request.getParameter("thoracicsite"+i));
								}
								if(request.getParameter("thoraciclaterality"+i)!=null && !request.getParameter("thoraciclaterality"+i).equals("")){
									orgPatThoTbl.setLaterality(request.getParameter("thoraciclaterality"+i));
								}
								if(request.getParameter("thoracicsize"+i)!=null && !request.getParameter("thoracicsize"+i).equals("")){
									orgPatThoTbl.setSize(request.getParameter("thoracicsize"+i));
								}
								if(request.getParameter("thoracictypeofgrowth"+i)!=null && !request.getParameter("thoracictypeofgrowth"+i).equals("")){
									orgPatThoTbl.setLesion(request.getParameter("thoracictypeofgrowth"+i));
								}
								if(request.getParameter("thoracicextentofgrowth"+i)!=null && !request.getParameter("thoracicextentofgrowth"+i).equals("")){
									orgPatThoTbl.setExtentOfLesion(request.getParameter("thoracicextentofgrowth"+i));
								}
								if(request.getParameter("thoracicconsistency"+i)!=null && !request.getParameter("thoracicconsistency"+i).equals("")){
									orgPatThoTbl.setConsistency(request.getParameter("thoracicconsistency"+i));
								}
								if(request.getParameter("thoracicsvco"+i)!=null && !request.getParameter("thoracicsvco"+i).equals("")){
									orgPatThoTbl.setSvco(request.getParameter("thoracicsvco"+i));
								}
								if(request.getParameter("thoracicplural"+i)!=null && !request.getParameter("thoracicplural"+i).equals("")){
									orgPatThoTbl.setPleuralEffusion(request.getParameter("thoracicplural"+i));
								}
								if(request.getParameter("thoracicpericardial"+i)!=null && !request.getParameter("thoracicpericardial"+i).equals("")){
									orgPatThoTbl.setPericardialEffusion(request.getParameter("thoracicpericardial"+i));
								}
								if(request.getParameter("thoracicotherssites"+i)!=null && !request.getParameter("thoracicotherssites"+i).equals("")){
									orgPatThoTbl.setOthersSites(request.getParameter("thoracicotherssites"+i));
								}
								orgPatThoTbl.setGeneratedBy(genBy);
								orgPatThoTbl.setGeneratedTime(resultdate);
								util.update(orgPatThoTbl);
							}
						}
						else{
							orgPatThoTbl = new OrganPatientThoracicExamTbl();
							orgPatThoTbl.setPatientDetailsTbl(patBean);
							orgPatThoTbl.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("thoracicsite"+i)!=null && !request.getParameter("thoracicsite"+i).equals("")){
								
								orgPatThoTbl.setThoracicExamSite(request.getParameter("thoracicsite"+i));
							}
							if(request.getParameter("thoraciclaterality"+i)!=null && !request.getParameter("thoraciclaterality"+i).equals("")){
								orgPatThoTbl.setLaterality(request.getParameter("thoraciclaterality"+i));
							}
							if(request.getParameter("thoracicsize"+i)!=null && !request.getParameter("thoracicsize"+i).equals("")){
								orgPatThoTbl.setSize(request.getParameter("thoracicsize"+i));
							}
							if(request.getParameter("thoracictypeofgrowth"+i)!=null && !request.getParameter("thoracictypeofgrowth"+i).equals("")){
								orgPatThoTbl.setExtentOfLesion(request.getParameter("thoracictypeofgrowth"+i));
							}
							if(request.getParameter("thoracicconsistency"+i)!=null && !request.getParameter("thoracicconsistency"+i).equals("")){
								orgPatThoTbl.setConsistency(request.getParameter("thoracicconsistency"+i));
							}
							if(request.getParameter("thoracicsvco"+i)!=null && !request.getParameter("thoracicsvco"+i).equals("")){
								orgPatThoTbl.setSvco(request.getParameter("thoracicsvco"+i));
							}
							if(request.getParameter("thoracicplural"+i)!=null && !request.getParameter("thoracicplural"+i).equals("")){
								orgPatThoTbl.setPleuralEffusion(request.getParameter("thoracicplural"+i));
							}
							if(request.getParameter("thoracicpericardial"+i)!=null && !request.getParameter("thoracicpericardial"+i).equals("")){
								orgPatThoTbl.setPericardialEffusion(request.getParameter("thoracicpericardial"+i));
							}
							if(request.getParameter("thoracicotherssites"+i)!=null && !request.getParameter("thoracicotherssites"+i).equals("")){
								orgPatThoTbl.setOthersSites(request.getParameter("thoracicotherssites"+i));
							}
							orgPatThoTbl.setGeneratedBy(genBy);
							orgPatThoTbl.setGeneratedTime(resultdate);
							util.save(orgPatThoTbl);
						}
					}
				}
					
					if(request.getParameter("thoracicAbsent")!=null && !request.getParameter("thoracicAbsent").equals("")){
						patOrgTbl.setThoracicExamTbl(Integer.parseInt(request.getParameter("thoracicAbsent")));
					}	
					if(request.getParameter("thoracicNormal")!=null && !request.getParameter("thoracicNormal").equals("")){
						patOrgTbl.setThoracicExamTbl(Integer.parseInt(request.getParameter("thoracicNormal")));
					}	
					
					OrganPatientGenitalExamTbl orgPatGenTbl = null;
					if(request.getParameter("genitalGayne")!=null && !request.getParameter("genitalGayne").equals("")){
				
					int regrows9 = 0;
					patOrgTbl.setGenitalExamTbl(Integer.parseInt(request.getParameter("genitalGayne")));
					if(request.getParameter("genitalGayneocologyTblLength")!=null && !request.getParameter("genitalGayneocologyTblLength").equals("")){
						regrows9	=	Integer.parseInt(request.getParameter("genitalGayneocologyTblLength"));
					
					}
					for(int i=1;i<=regrows9;i++){
						log.info("------------:  start    thoracicTblLength  ---------------");
						String organGenitalExamId = "";
						if(request.getParameter("organGenitalExamId"+i)!=null && !request.getParameter("organGenitalExamId"+i).equals("")){
							organGenitalExamId = request.getParameter("organGenitalExamId"+i);
							orgPatGenTbl	=	(OrganPatientGenitalExamTbl)util.getObjectWithTwoConditions("OrganPatientGenitalExamTbl", "organGenitalExamId", organGenitalExamId,"", "");
							if(orgPatGenTbl!=null && !orgPatGenTbl.equals("")){
								if(request.getParameter("genitalvulva"+i)!=null && !request.getParameter("genitalvulva"+i).equals("")){
									orgPatGenTbl.setVulva(request.getParameter("genitalvulva"+i));
								}
								if(request.getParameter("genitalpervaginal"+i)!=null && !request.getParameter("genitalpervaginal"+i).equals("")){
									orgPatGenTbl.setPervaginal(request.getParameter("genitalpervaginal"+i));
								}
								if(request.getParameter("genitalperspeculam"+i)!=null && !request.getParameter("genitalperspeculam"+i).equals("")){
									orgPatGenTbl.setPerspeculam(request.getParameter("genitalperspeculam"+i));
								}
								if(request.getParameter("genitalgrowth"+i)!=null && !request.getParameter("genitalgrowth"+i).equals("")){
									orgPatGenTbl.setGrowth(request.getParameter("genitalgrowth"+i));
								}
								if(request.getParameter("genitalothers"+i)!=null && !request.getParameter("genitalothers"+i).equals("")){
									orgPatGenTbl.setOthers(request.getParameter("genitalothers"+i));
								}
								orgPatGenTbl.setGeneratedBy(genBy);
								orgPatGenTbl.setGeneratedTime(resultdate);
								
								if(request.getParameterValues("genitalfornices"+i)!=null && !request.getParameterValues("genitalfornices"+i).equals("")){
								String values[] 									=	request.getParameterValues("genitalfornices"+i);
								String val	=	"";
								if(values.length>0){
									for(int j=0;j<values.length;j++){
										if(j<values.length){
											val	=	val.concat(values[j]).concat(",");
										}
									}  
								}
								String val1="";
								if (val.endsWith(",")) {
									val1 = val.substring(0, val.length() - 1) + " ";
								}else{
								val1=val;	
								}
								orgPatGenTbl.setFornices(val1);
								}
								if(request.getParameterValues("genitalvaginalinvolve"+i)!=null && !request.getParameterValues("genitalvaginalinvolve"+i).equals("")){
								String values1[] 									=	request.getParameterValues("genitalvaginalinvolve"+i);
								String val2	=	"";
								if(values1.length>0){
									for(int j=0;j<values1.length;j++){
										if(j<values1.length){
											val2	=	val2.concat(values1[j]).concat(",");
										}
									}  
								}
								String val3="";
								if (val2.endsWith(",")) {
									val3 = val2.substring(0, val2.length() - 1) + " ";
								}else{
								val3=val2;	
								}
								orgPatGenTbl.setVaginalInvolvement(val3);
								}
								util.update(orgPatGenTbl);
							}
						
						}else{
							orgPatGenTbl = new OrganPatientGenitalExamTbl();
							orgPatGenTbl.setPatientDetailsTbl(patBean);
							orgPatGenTbl.setPatientInitialAssesmentTbl(patIniTbl);
							if(request.getParameter("genitalvulva"+i)!=null && !request.getParameter("genitalvulva"+i).equals("")){
								orgPatGenTbl.setVulva(request.getParameter("genitalvulva"+i));
							}
							if(request.getParameter("genitalpervaginal"+i)!=null && !request.getParameter("genitalpervaginal"+i).equals("")){
								orgPatGenTbl.setPervaginal(request.getParameter("genitalpervaginal"+i));
							}
							if(request.getParameter("genitalperspeculam"+i)!=null && !request.getParameter("genitalperspeculam"+i).equals("")){
								orgPatGenTbl.setPerspeculam(request.getParameter("genitalperspeculam"+i));
							}
							if(request.getParameter("genitalgrowth"+i)!=null && !request.getParameter("genitalgrowth"+i).equals("")){
								orgPatGenTbl.setGrowth(request.getParameter("genitalgrowth"+i));
							}
							if(request.getParameter("genitalothers"+i)!=null && !request.getParameter("genitalothers"+i).equals("")){
								orgPatGenTbl.setOthers(request.getParameter("genitalothers"+i));
							}
							orgPatGenTbl.setGeneratedBy(genBy);
							orgPatGenTbl.setGeneratedTime(resultdate);
							if(request.getParameterValues("genitalfornices"+i)!=null && !request.getParameterValues("genitalfornices"+i).equals("")){
							String values[] 									=	request.getParameterValues("genitalfornices"+i);
							String val	=	"";
							if(values.length>0){
								for(int j=0;j<values.length;j++){
									if(j<values.length){
										val	=	val.concat(values[j]).concat(",");
									}
								}  
							}
							String val1="";
							if (val.endsWith(",")) {
								val1 = val.substring(0, val.length() - 1) + " ";
							}else{
							val1=val;	
							}
							orgPatGenTbl.setFornices(val1);
							}
							if(request.getParameterValues("genitalvaginalinvolve"+i)!=null && !request.getParameterValues("genitalvaginalinvolve"+i).equals("")){
							String values1[] 									=	request.getParameterValues("genitalvaginalinvolve"+i);
							String val2	=	"";
							if(values1.length>0){
								for(int j=0;j<values1.length;j++){
									if(j<values1.length){
										val2	=	val2.concat(values1[j]).concat(",");
									}
								}  
							}
							String val3="";
							if (val2.endsWith(",")) {
								val3 = val2.substring(0, val2.length() - 1) + " ";
							}else{
							val3=val2;	
							}
							orgPatGenTbl.setVaginalInvolvement(val3);
							}
							util.save(orgPatGenTbl);
							
							
						}
					}
				}
					
					OrganPatientRectalBimanualExamTbl orgParPerBimTbl = null;
					String organRectalBimanualExam = "";
					if(request.getParameter("organRectalBimanualExam")!=null && !request.getParameter("organRectalBimanualExam").equals("")){
						organRectalBimanualExam = request.getParameter("organRectalBimanualExam");
						orgParPerBimTbl	=	(OrganPatientRectalBimanualExamTbl)util.getObjectWithTwoConditions("OrganPatientRectalBimanualExamTbl", "organRectalBimanualExam", organRectalBimanualExam,"", "");
						if(orgParPerBimTbl!=null && !orgParPerBimTbl.equals("")){
							if(request.getParameter("rightpara")!=null && !request.getParameter("rightpara").equals("")){
								orgParPerBimTbl.setRightSide(request.getParameter("rightpara"));
							}
							if(request.getParameter("leftpara")!=null && !request.getParameter("leftpara").equals("")){
								orgParPerBimTbl.setLeftSide(request.getParameter("leftpara"));
							}
							if(request.getParameter("rectovaginal")!=null && !request.getParameter("rectovaginal").equals("")){
								orgParPerBimTbl.setRectoVaginalSeptum(request.getParameter("rectovaginal"));
							}
							if(request.getParameter("figostage")!=null && !request.getParameter("figostage").equals("")){
								orgParPerBimTbl.setFigoStage(request.getParameter("figostage"));
							}
							
							util.update(orgParPerBimTbl);
						}
					}
					else{
						orgParPerBimTbl = new OrganPatientRectalBimanualExamTbl();
						boolean bimanual = true;
						if(request.getParameter("leftpara")!=null && !request.getParameter("leftpara").equals("")){
							orgParPerBimTbl.setLeftSide(request.getParameter("leftpara"));
							if(request.getParameter("rightpara")!=null && !request.getParameter("rightpara").equals("")){
								orgParPerBimTbl.setRightSide(request.getParameter("rightpara"));
							}
							if(request.getParameter("leftpara")!=null && !request.getParameter("leftpara").equals("")){
								orgParPerBimTbl.setLeftSide(request.getParameter("leftpara"));
							}
							if(request.getParameter("rectovaginal")!=null && !request.getParameter("rectovaginal").equals("")){
								orgParPerBimTbl.setRectoVaginalSeptum(request.getParameter("rectovaginal"));
							}
							if(request.getParameter("figostage")!=null && !request.getParameter("figostage").equals("")){
								orgParPerBimTbl.setFigoStage(request.getParameter("figostage"));
							}
							orgParPerBimTbl.setPatientDetailsTbl(patBean);
							orgParPerBimTbl.setPatientInitialAssesmentTbl(patIniTbl);
							orgParPerBimTbl.setGeneratedBy(genBy);
							orgParPerBimTbl.setGeneratedTime(resultdate);
							util.save(orgParPerBimTbl);
							bimanual = false;
						} if(bimanual){
							if(request.getParameter("rightpara")!=null && !request.getParameter("rightpara").equals("")){
								if(request.getParameter("leftpara")!=null && !request.getParameter("leftpara").equals("")){
									orgParPerBimTbl.setLeftSide(request.getParameter("leftpara"));
								}
								if(request.getParameter("rightpara")!=null && !request.getParameter("rightpara").equals("")){
									orgParPerBimTbl.setRightSide(request.getParameter("rightpara"));
								}
								if(request.getParameter("rectovaginal")!=null && !request.getParameter("rectovaginal").equals("")){
									orgParPerBimTbl.setRectoVaginalSeptum(request.getParameter("rectovaginal"));
								}
								if(request.getParameter("figostage")!=null && !request.getParameter("figostage").equals("")){
									orgParPerBimTbl.setFigoStage(request.getParameter("figostage"));
								}
								orgParPerBimTbl.setPatientDetailsTbl(patBean);
								orgParPerBimTbl.setPatientInitialAssesmentTbl(patIniTbl);
								orgParPerBimTbl.setGeneratedBy(genBy);
								orgParPerBimTbl.setGeneratedTime(resultdate);
								util.save(orgParPerBimTbl);
								bimanual = false;
							}
						} if(bimanual){
							if(request.getParameter("rectovaginal")!=null && !request.getParameter("rectovaginal").equals("")){
								orgParPerBimTbl.setRectoVaginalSeptum(request.getParameter("rectovaginal"));
								if(request.getParameter("rightpara")!=null && !request.getParameter("rightpara").equals("")){
									orgParPerBimTbl.setRightSide(request.getParameter("rightpara"));
								}
								if(request.getParameter("leftpara")!=null && !request.getParameter("leftpara").equals("")){
									orgParPerBimTbl.setLeftSide(request.getParameter("leftpara"));
								}
								if(request.getParameter("rectovaginal")!=null && !request.getParameter("rectovaginal").equals("")){
									orgParPerBimTbl.setRectoVaginalSeptum(request.getParameter("rectovaginal"));
								}
								if(request.getParameter("figostage")!=null && !request.getParameter("figostage").equals("")){
									orgParPerBimTbl.setFigoStage(request.getParameter("figostage"));
								}
								orgParPerBimTbl.setPatientDetailsTbl(patBean);
								orgParPerBimTbl.setPatientInitialAssesmentTbl(patIniTbl);
								orgParPerBimTbl.setGeneratedBy(genBy);
								orgParPerBimTbl.setGeneratedTime(resultdate);
								util.save(orgParPerBimTbl);
								bimanual = false;
							}
						}if(bimanual){
							if(request.getParameter("figostage")!=null && !request.getParameter("figostage").equals("")){
								orgParPerBimTbl.setFigoStage(request.getParameter("figostage"));
								if(request.getParameter("rightpara")!=null && !request.getParameter("rightpara").equals("")){
									orgParPerBimTbl.setRightSide(request.getParameter("rightpara"));
								}
								if(request.getParameter("leftpara")!=null && !request.getParameter("leftpara").equals("")){
									orgParPerBimTbl.setLeftSide(request.getParameter("leftpara"));
								}
								if(request.getParameter("rectovaginal")!=null && !request.getParameter("rectovaginal").equals("")){
									orgParPerBimTbl.setRectoVaginalSeptum(request.getParameter("rectovaginal"));
								}
								if(request.getParameter("figostage")!=null && !request.getParameter("figostage").equals("")){
									orgParPerBimTbl.setFigoStage(request.getParameter("figostage"));
								}
								orgParPerBimTbl.setPatientDetailsTbl(patBean);
								orgParPerBimTbl.setPatientInitialAssesmentTbl(patIniTbl);
								orgParPerBimTbl.setGeneratedBy(genBy);
								orgParPerBimTbl.setGeneratedTime(resultdate);
								util.save(orgParPerBimTbl);
								bimanual = false;
							}
						}
					}
					
					if(request.getParameter("genitalGynaecologyAbsent")!=null && !request.getParameter("genitalGynaecologyAbsent").equals("")){
						patOrgTbl.setGenitalExamTbl(Integer.parseInt(request.getParameter("genitalGynaecologyAbsent")));
					}
					Integer organId =0;
					MasterOrganTbl matOrg = null;
					if(request.getParameter("organ")!=null && !request.getParameter("organ").equals("")){
						organId = Integer.parseInt(request.getParameter("organ"));
						matOrg = new MasterOrganTbl();
						matOrg.setOrganId(organId);
					}
					if(matOrg!=null){
						patOrgTbl.setMasterOrganTbl(matOrg);
					}
					patOrgTbl.setGeneratedBy(genBy);
					patOrgTbl.setGeneratedTime(resultdate);
					
					if(request.getParameter("bonesoftcomments")!=null && !request.getParameter("bonesoftcomments").equals("")){
						patOrgTbl.setBonesOfRemarks(request.getParameter("bonesoftcomments"));
					}
					if(request.getParameter("leftbreastcomments")!=null && !request.getParameter("leftbreastcomments").equals("")){
						patOrgTbl.setLeftBreastRemarks(request.getParameter("leftbreastcomments"));
					}
					if(request.getParameter("rightbreastcomments")!=null && !request.getParameter("rightbreastcomments").equals("")){
						patOrgTbl.setRightBreastRemarks(request.getParameter("rightbreastcomments"));
					}
					if(request.getParameter("perabdominspecificcomments")!=null && !request.getParameter("perabdominspecificcomments").equals("")){
						patOrgTbl.setPerAbdomenSpecificExamRemarks(request.getParameter("perabdominspecificcomments"));
					}
					if(request.getParameter("perrectalspecificcomments")!=null && !request.getParameter("perrectalspecificcomments").equals("")){
						patOrgTbl.setPerRectalSpecificExamRemarks(request.getParameter("perrectalspecificcomments"));
					}
					if(request.getParameter("organgenitoperrectalcomments")!=null && !request.getParameter("organgenitoperrectalcomments").equals("")){
						patOrgTbl.setPerRectalExamRemarks(request.getParameter("organgenitoperrectalcomments"));
					}
					if(request.getParameter("pervaginalcomments")!=null && !request.getParameter("pervaginalcomments").equals("")){
						patOrgTbl.setPerVaginalExamRemarks(request.getParameter("pervaginalcomments"));
					}
					if(request.getParameter("luchemiastcomments")!=null && !request.getParameter("luchemiastcomments").equals("")){
						patOrgTbl.setAbdominalExamRemarks(request.getParameter("luchemiastcomments"));
					}
					if(request.getParameter("headneckcomments")!=null && !request.getParameter("headneckcomments").equals("")){
						patOrgTbl.setHeadneckExamRemarks(request.getParameter("headneckcomments"));
					}
					if(request.getParameter("neurologicalcomments")!=null && !request.getParameter("neurologicalcomments").equals("")){
						patOrgTbl.setNeurologicalExamRemarks(request.getParameter("neurologicalcomments"));
					}
					if(request.getParameter("regionallycomments")!=null && !request.getParameter("regionallycomments").equals("")){
						patOrgTbl.setRegionalLymphosalRemarks(request.getParameter("regionallycomments"));
					}
					if(request.getParameter("systemicExaComments")!=null && !request.getParameter("systemicExaComments").equals("")){
						patOrgTbl.setSystemicExamTblRemarks(request.getParameter("systemicExaComments"));
					}
					if(request.getParameter("perabdominextcomments")!=null && !request.getParameter("perabdominextcomments").equals("")){
						patOrgTbl.setPerAbdomenExterGentaliaExamRemarks(request.getParameter("perabdominextcomments"));
					}
					if(request.getParameter("thoraciccomments")!=null && !request.getParameter("thoraciccomments").equals("")){
						patOrgTbl.setThoracicExamRemarks(request.getParameter("thoraciccomments"));
					}
					if(request.getParameter("gynaecologycomments")!=null && !request.getParameter("gynaecologycomments").equals("")){
						patOrgTbl.setGenitalExamTblRemarks(request.getParameter("gynaecologycomments"));
					}
					
					
					if(pat==0){
						util.update(patOrgTbl);
					}else if(pat==1){
						util.save(patOrgTbl);
					}
					patIniTbl.setPresentingComplaints(presentingComplaints);
					patIniTbl.setPastHistory(pastHistory);
					patIniTbl.setDiagnosisCancerOutSide(diagnosisCancerOutSide);
					patIniTbl.setTreatmentCancerOutSide(treatmentCancerOutSide );
					patIniTbl.setFamilyHistory(familyHistory);
					patIniTbl.setComorbidConditions(comorbidConditions);
					patIniTbl.setLifestylHabits(lifestylHabits);
					patIniTbl.setMenstrualHistory(menstrualHistory);
					patIniTbl.setGeneralExamination(generalExamination);
					if(organId!=0){
						patIniTbl.setMasterOrganTbl(matOrg);
					}
					util.update(patIniTbl);
					OrganPatientMensturalStatusTbl orgmensTbl = null;
					if(request.getParameter("organMensturalStatusId")!=null && !request.getParameter("organMensturalStatusId").equals("")){
						String mensId	 = request.getParameter("organMensturalStatusId");
						orgmensTbl	=	(OrganPatientMensturalStatusTbl)util.getObjectWithTwoConditions("OrganPatientMensturalStatusTbl", "organMensturalStatusId", mensId,"", "");
						if(orgmensTbl!=null && !orgmensTbl.equals("")){
							if(request.getParameter("mensstatus")!=null && !request.getParameter("mensstatus").equals("")){
								orgmensTbl.setStatus(request.getParameter("mensstatus"));
							}
							if(request.getParameter("remarksForMensstatus")!=null && !request.getParameter("remarksForMensstatus").equals("")){
								orgmensTbl.setMensremarks(request.getParameter("remarksForMensstatus"));
							}
							orgmensTbl.setGeneratedBy(genBy);
							orgmensTbl.setGeneratedTime(resultdate);
							util.update(orgmensTbl);
						}
					}else{
						if(request.getParameter("mensstatus")!=null && !request.getParameter("mensstatus").equals("")){
							if(request.getParameter("remarksForMensstatus")!=null && !request.getParameter("remarksForMensstatus").equals("")){
								orgmensTbl.setMensremarks(request.getParameter("remarksForMensstatus"));
							}
							orgmensTbl.setGeneratedBy(genBy);
							orgmensTbl.setGeneratedTime(resultdate);
							util.save(orgmensTbl);
						}
					}
					
					
					PatientFinalDignosisTbl patFinDiagIcdsTbl = dao.selectPatFinIcdBean(patientid);
					if(patFinDiagIcdsTbl!=null && !patFinDiagIcdsTbl.equals("")){
						if(request.getParameter("icdcodeid")!=null && !request.getParameter("icdcodeid").equals("")){
							DiagnosisIcdCodesTbl diagIcdTbl = new DiagnosisIcdCodesTbl();
							diagIcdTbl.setIcdcodeid(Integer.parseInt(request.getParameter("icdcodeid")));
							patFinDiagIcdsTbl.setDiagnosisIcdCodesTbl(diagIcdTbl);
						}
							if(request.getParameter("tnm")!=null && !request.getParameter("tnm").equals("")){
								patFinDiagIcdsTbl.setTnmstage(request.getParameter("tnm"));
							}
							patFinDiagIcdsTbl.setPatientDetailsTbl(patBean);
							patFinDiagIcdsTbl.setGeneratedTime(resultdate);
							patFinDiagIcdsTbl.setGeneratedBy(genBy);
							util.update(patFinDiagIcdsTbl);
						
					}
					else{
						PatientFinalDignosisTbl patFinDiagIcdTbl = new PatientFinalDignosisTbl();
						if(request.getParameter("icdcodeid")!=null && !request.getParameter("icdcodeid").equals("")){
							DiagnosisIcdCodesTbl diagIcdTbl = new DiagnosisIcdCodesTbl();
							diagIcdTbl.setIcdcodeid(Integer.parseInt(request.getParameter("icdcodeid")));
							patFinDiagIcdTbl.setDiagnosisIcdCodesTbl(diagIcdTbl);
							if(request.getParameter("tnm")!=null && !request.getParameter("tnm").equals("")){
							patFinDiagIcdTbl.setTnmstage(request.getParameter("tnm"));
						}
						patFinDiagIcdTbl.setPatientDetailsTbl(patBean);
						patFinDiagIcdTbl.setGeneratedTime(resultdate);
						patFinDiagIcdTbl.setGeneratedBy(genBy);
						util.save(patFinDiagIcdTbl);
						}
					}
					request.setAttribute("status", "Patient Organs Details Updated Successfully");
				}else{
					request.setAttribute("status","resubmit");
					return mapping.findForward("success");
				}
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			response.setHeader("Cache-Control", "no-cache"); 
			return mapping.findForward("success");
		}	

	public String updateForSystemicExamination(String systemicId,String cardioVascularSystem,String respiratorySystem,String centralNervousSystem,String abdominalExamination,String genBy,Date resultdate,PatientDetailsTbl patBean,PatientInitialAssesmentTbl patIniTbl){
			log.info("----------updateForSystemicExamination--------");
			String	message			=	"";
			Session session		=	null;
			try{
				session			=	HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();
				OrganPatientSystemicExaminationTbl	orgPatSysExaTbl	=	null;
				if(systemicId!=null && !systemicId.equals("")){
					orgPatSysExaTbl	=	(OrganPatientSystemicExaminationTbl)util.getObjectWithTwoConditions("OrganPatientSystemicExaminationTbl", "systemicId", systemicId,"", "");
					if(orgPatSysExaTbl!=null &&!orgPatSysExaTbl.equals("")){
						if(cardioVascularSystem!=null && !cardioVascularSystem.equals("")){
							orgPatSysExaTbl.setCardioVascularSystem(cardioVascularSystem);
						}
						if(respiratorySystem!=null && !respiratorySystem.equals("")){
							orgPatSysExaTbl.setRespiratorySystem(respiratorySystem);
						}
						if(centralNervousSystem!=null && !centralNervousSystem.equals("")){
							orgPatSysExaTbl.setCentralNervousSystem(centralNervousSystem);
						}
						if(abdominalExamination!=null && !abdominalExamination.equals("")){
							orgPatSysExaTbl.setAbdominalExamination(abdominalExamination);
						}
						orgPatSysExaTbl.setGeneratedBy(genBy);
						orgPatSysExaTbl.setGeneratedTime(resultdate);
						util.update(orgPatSysExaTbl);
						message					=	"Record(s) saved successfully";
					}
				}else{
					orgPatSysExaTbl = new OrganPatientSystemicExaminationTbl();
					orgPatSysExaTbl.setPatientDetailsTbl(patBean);
					orgPatSysExaTbl.setPatientInitialAssesmentTbl(patIniTbl);
					if(cardioVascularSystem!=null && !cardioVascularSystem.equals("")){
						orgPatSysExaTbl.setCardioVascularSystem(cardioVascularSystem);
					}
					if(respiratorySystem!=null && !respiratorySystem.equals("")){
						orgPatSysExaTbl.setRespiratorySystem(respiratorySystem);
					}
					if(centralNervousSystem!=null && !centralNervousSystem.equals("")){
						orgPatSysExaTbl.setCentralNervousSystem(centralNervousSystem);
					}
					if(abdominalExamination!=null && !abdominalExamination.equals("")){
						orgPatSysExaTbl.setAbdominalExamination(abdominalExamination);
					}
					orgPatSysExaTbl.setGeneratedBy(genBy);
					orgPatSysExaTbl.setGeneratedTime(resultdate);
					util.save(orgPatSysExaTbl);
					message					=	"Record(s) saved successfully";
				}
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
			return message;
		}
		
		@SuppressWarnings("null")
		public ActionForward updatePatientJointClinic(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			log.info("-------: savePatientJointClinic:---------");
			try {
				TokenProcessor tp					=	TokenProcessor.getInstance();
				if(tp.isTokenValid(request,true)) {
					HttpSession session				=	request.getSession(false);
					PatientDetailsTbl patBean		=	null;
					UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					String genBy						=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null){
						genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					long serverTime 					=	System.currentTimeMillis(); 
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					
					if(request.getParameter("patId")!=null && !request.getParameter("patId").equals("")){
						patBean	=	new PatientDetailsTbl();
						patBean.setPatientId(request.getParameter("patId"));
					}
					JointPatientInvestigationTreatmentReviewTbl	treatmentReviewBean	=	null;
					JointPatientPriorTreatmentTbl	priorTreatmentBean	=	null;
					
					PatientJointClinicTbl jointTbl = null;
					String patientJointId = "";
					if(request.getParameter("patientJointId")!=null && !request.getParameter("patientJointId").equals("")){
						patientJointId = request.getParameter("patientJointId");
						jointTbl	=(PatientJointClinicTbl)util.getObjectWithTwoConditions("PatientJointClinicTbl", "patientJointId", patientJointId,"", "");
					}
					jointTbl.setPatientDetailsTbl(patBean);
					jointTbl.setGeneratedBy(genBy);
					util.update(jointTbl);
					
					int investigationTreatmentReview =0;
					int  cancerStaging = 0;		
					int  priorTreatment = 0;	
					int  planOfCare = 0;	
					int  treatmentSummary = 0;	
					
					
							if(request.getParameter("investreat")!=null && !request.getParameter("investreat").equals("")){
								if(request.getParameter("invesTreatTblLength")!=null && !request.getParameter("invesTreatTblLength").equals("")){
									investigationTreatmentReview = 1;
									int invesTreatTblLength=Integer.parseInt(request.getParameter("invesTreatTblLength"));
									for(int i=1;i<=invesTreatTblLength;i++){
										String jointPatientInvestigationId = "";
										if(request.getParameter("jointPatientInvestigationId"+i)!=null && !request.getParameter("jointPatientInvestigationId"+i).equals("")){
											jointPatientInvestigationId = request.getParameter("jointPatientInvestigationId"+i);
										treatmentReviewBean	=	(JointPatientInvestigationTreatmentReviewTbl)util.getObjectWithTwoConditions("JointPatientInvestigationTreatmentReviewTbl", "jointPatientInvestigationId", jointPatientInvestigationId,"", "");
										if(treatmentReviewBean!=null && !treatmentReviewBean.equals("")){
												treatmentReviewBean.setPatientDetailsTbl(patBean);
											}
										if(treatmentReviewBean!=null && !treatmentReviewBean.equals("")){
												if(request.getParameter("investigation"+i)!=null && !request.getParameter("investigation"+i).equals("")){
													treatmentReviewBean.setInvestigation(request.getParameter("investigation"+i));
												}
												if(request.getParameter("reportdate"+i)!=null && !request.getParameter("reportdate"+i).equals("")){
													SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
													String inputText = (request.getParameter("reportdate"+i));;
													Date date = sdf4.parse(inputText);
													treatmentReviewBean.setReportDate(date);
												}
												if(request.getParameter("impression"+i)!=null && !request.getParameter("impression"+i).equals("")){
													treatmentReviewBean.setImpressionSignificantFindings(request.getParameter("impression"+i));
												}
												treatmentReviewBean.setGeneratedBy(genBy);
												treatmentReviewBean.setGeneratedTime(resultdate);
												treatmentReviewBean.setPatientJointClinicTbl(jointTbl);
												util.update(treatmentReviewBean);
												}
											
											}
										
										else{
											treatmentReviewBean	=	new JointPatientInvestigationTreatmentReviewTbl();
											if(treatmentReviewBean!=null){
												treatmentReviewBean.setPatientDetailsTbl(patBean);
											}
											if(request.getParameter("investigation"+i)!=null && !request.getParameter("investigation"+i).equals("")){
												treatmentReviewBean.setInvestigation(request.getParameter("investigation"+i));
											}
											if(request.getParameter("reportdate"+i)!=null && !request.getParameter("reportdate"+i).equals("")){
												SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
												String inputText = (request.getParameter("reportdate"+i));;
												Date date = sdf4.parse(inputText);
												treatmentReviewBean.setReportDate(date);
											}
											if(request.getParameter("impression"+i)!=null && !request.getParameter("impression"+i).equals("")){
												treatmentReviewBean.setImpressionSignificantFindings(request.getParameter("impression"+i));
											}
											treatmentReviewBean.setGeneratedBy(genBy);
											treatmentReviewBean.setGeneratedTime(resultdate);
											treatmentReviewBean.setPatientJointClinicTbl(jointTbl);
											util.save(treatmentReviewBean);
										}
										
									}
								}
							}
						
					JointPatientCancerStagingTbl jointCancerTbl = null;
					if(request.getParameter("canceryes")!=null && !request.getParameter("canceryes").equals("")){
						jointTbl.setCancerStaging(1);
						cancerStaging = 1;
						String jointCancerStagingId="";
						if(request.getParameter("jointCancerStagingId")!=null && !request.getParameter("jointCancerStagingId").equals("")){
							jointCancerStagingId = request.getParameter("jointCancerStagingId");
							jointCancerTbl	=	(JointPatientCancerStagingTbl)util.getObjectWithTwoConditions("JointPatientCancerStagingTbl", "jointCancerStagingId", jointCancerStagingId,"", "");
						jointCancerTbl.setPatientDetailsTbl(patBean);
						jointCancerTbl.setPatientJointClinicTbl(jointTbl);
						if(request.getParameter("clinclstaging")!=null && !request.getParameter("clinclstaging").equals("")){
							jointCancerTbl.setClinicalStaging(Integer.parseInt(request.getParameter("clinclstaging")));
							if(request.getParameter("ct")!=null && !request.getParameter("ct").equals("")){
								jointCancerTbl.setCt(request.getParameter("ct"));
							}
							if(request.getParameter("cn")!=null && !request.getParameter("cn").equals("")){
								jointCancerTbl.setCn(request.getParameter("cn"));
							}
							if(request.getParameter("cm")!=null && !request.getParameter("cm").equals("")){
								jointCancerTbl.setCm(request.getParameter("cm"));
							}
						}
						else{
							jointCancerTbl.setClinicalStaging(0);
						}
						if(request.getParameter("poststaging")!=null && !request.getParameter("poststaging").equals("")){
							jointCancerTbl.setPostTreatmentStaging(Integer.parseInt(request.getParameter("poststaging")));
						if(request.getParameter("yt")!=null && !request.getParameter("yt").equals("")){
							jointCancerTbl.setYt(request.getParameter("yt"));
						}
						if(request.getParameter("yn")!=null && !request.getParameter("yn").equals("")){
							jointCancerTbl.setYn(request.getParameter("yn"));
						}
						if(request.getParameter("ym")!=null && !request.getParameter("ym").equals("")){
							jointCancerTbl.setYm(request.getParameter("ym"));
						}
						}
						else{
							jointCancerTbl.setPostTreatmentStaging(0);
						}
						if(request.getParameter("pathstaging")!=null && !request.getParameter("pathstaging").equals("")){
							jointCancerTbl.setPathologyStaging(Integer.parseInt(request.getParameter("pathstaging")));
						if(request.getParameter("pt")!=null && !request.getParameter("pt").equals("")){
							jointCancerTbl.setPt(request.getParameter("pt"));
						}
						if(request.getParameter("pn")!=null && !request.getParameter("pn").equals("")){
							jointCancerTbl.setPn(request.getParameter("pn"));
						}
						if(request.getParameter("pm")!=null && !request.getParameter("pm").equals("")){
							jointCancerTbl.setPm(request.getParameter("pm"));
						}
						if(request.getParameter("ypt")!=null && !request.getParameter("ypt").equals("")){
							jointCancerTbl.setYpt(request.getParameter("ypt"));
						}
						if(request.getParameter("ypn")!=null && !request.getParameter("ypn").equals("")){
							jointCancerTbl.setYpn(request.getParameter("ypn"));
						}
						if(request.getParameter("ypm")!=null && !request.getParameter("ypm").equals("")){
							jointCancerTbl.setYpm(request.getParameter("ypm"));
						}
						}else{
							jointCancerTbl.setPathologyStaging(0);
						}
						jointCancerTbl.setGeneratedTime(resultdate);
						jointCancerTbl.setPatientJointClinicTbl(jointTbl);
						boolean updateflag	=	false;
						updateflag=util.update(jointCancerTbl);;
						if(updateflag){
							request.setAttribute("status","Jointclinic Note updated Successfully");
						}else{
							request.setAttribute("status","Failure in updating of Jointclinic Note");
						}
						}
						else{
							jointCancerTbl=new JointPatientCancerStagingTbl();
							jointCancerTbl.setPatientDetailsTbl(patBean);
							jointCancerTbl.setPatientJointClinicTbl(jointTbl);
							if(request.getParameter("clinclstaging")!=null && !request.getParameter("clinclstaging").equals("")){
								jointCancerTbl.setClinicalStaging(Integer.parseInt(request.getParameter("clinclstaging")));
								if(request.getParameter("ct")!=null && !request.getParameter("ct").equals("")){
									jointCancerTbl.setCt(request.getParameter("ct"));
								}
								if(request.getParameter("cn")!=null && !request.getParameter("cn").equals("")){
									jointCancerTbl.setCn(request.getParameter("cn"));
								}
								if(request.getParameter("cm")!=null && !request.getParameter("cm").equals("")){
									jointCancerTbl.setCm(request.getParameter("cm"));
								}
							}
							else{
								jointCancerTbl.setClinicalStaging(0);
							}
							if(request.getParameter("poststaging")!=null && !request.getParameter("poststaging").equals("")){
								jointCancerTbl.setPostTreatmentStaging(Integer.parseInt(request.getParameter("poststaging")));
							if(request.getParameter("yt")!=null && !request.getParameter("yt").equals("")){
								jointCancerTbl.setYt(request.getParameter("yt"));
							}
							if(request.getParameter("yn")!=null && !request.getParameter("yn").equals("")){
								jointCancerTbl.setYn(request.getParameter("yn"));
							}
							if(request.getParameter("ym")!=null && !request.getParameter("ym").equals("")){
								jointCancerTbl.setYm(request.getParameter("ym"));
							}
							}
							else{
								jointCancerTbl.setPostTreatmentStaging(0);
							}
							if(request.getParameter("pathstaging")!=null && !request.getParameter("pathstaging").equals("")){
								jointCancerTbl.setPathologyStaging(Integer.parseInt(request.getParameter("pathstaging")));
							if(request.getParameter("pt")!=null && !request.getParameter("pt").equals("")){
								jointCancerTbl.setPt(request.getParameter("pt"));
							}
							if(request.getParameter("pn")!=null && !request.getParameter("pn").equals("")){
								jointCancerTbl.setPn(request.getParameter("pn"));
							}
							if(request.getParameter("pm")!=null && !request.getParameter("pm").equals("")){
								jointCancerTbl.setPm(request.getParameter("pm"));
							}
							if(request.getParameter("ypt")!=null && !request.getParameter("ypt").equals("")){
								jointCancerTbl.setYpt(request.getParameter("ypt"));
							}
							if(request.getParameter("ypn")!=null && !request.getParameter("ypn").equals("")){
								jointCancerTbl.setYpn(request.getParameter("ypn"));
							}
							if(request.getParameter("ypm")!=null && !request.getParameter("ypm").equals("")){
								jointCancerTbl.setYpm(request.getParameter("ypm"));
							}
							}else{
								jointCancerTbl.setPathologyStaging(0);
							}
							jointCancerTbl.setGeneratedTime(resultdate);
						   util.save(jointCancerTbl);
						}
						}
					
					if(request.getParameter("priortreat")!=null && !request.getParameter("priortreat").equals("")){
						if(request.getParameter("priorTreatTblLength")!=null && !request.getParameter("priorTreatTblLength").equals("")){
							priorTreatment = 1;	
							int priorTreatTblLength=Integer.parseInt(request.getParameter("priorTreatTblLength"));
							for(int i=1;i<=priorTreatTblLength;i++){
								String jointPriorTreatmentId="";
								if(request.getParameter("jointPriorTreatmentId"+i)!=null && !request.getParameter("jointPriorTreatmentId"+i).equals("")){
									jointPriorTreatmentId = request.getParameter("jointPriorTreatmentId"+i);
									priorTreatmentBean	=	(JointPatientPriorTreatmentTbl)util.getObjectWithTwoConditions("JointPatientPriorTreatmentTbl", "jointPriorTreatmentId", jointPriorTreatmentId,"", "");
									priorTreatmentBean.setPatientDetailsTbl(patBean);
									priorTreatmentBean.setPatientJointClinicTbl(jointTbl);
									
								if(request.getParameter("priormodality"+i)!=null && !request.getParameter("priormodality"+i).equals("")){
									priorTreatmentBean.setTreatmentModality(request.getParameter("priormodality"+i));
								}
								if(request.getParameter("priordate"+i)!=null && !request.getParameter("priordate"+i).equals("")){
									SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
									String inputText = (request.getParameter("priordate"+i));
									Date date = sdf4.parse(inputText);
									priorTreatmentBean.setTreatmentDate(date);
								}
								if(request.getParameter("priortreatmentdetails"+i)!=null && !request.getParameter("priortreatmentdetails"+i).equals("")){
									priorTreatmentBean.setTreatmentDetails(request.getParameter("priortreatmentdetails"+i));
								}
								priorTreatmentBean.setGeneratedBy(genBy);
								priorTreatmentBean.setGeneratedTime(resultdate);
								priorTreatmentBean.setPatientJointClinicTbl(jointTbl);
								boolean updateflag	=	false;
								updateflag=util.update(priorTreatmentBean);
								if(updateflag){
									request.setAttribute("status","Jointclinic Note updated Successfully");
								}else{
									request.setAttribute("status","Failure in updating of Jointclinic Note");
								}
								}
									
								else{
									priorTreatmentBean	=	new JointPatientPriorTreatmentTbl();
									if(priorTreatmentBean!=null){
										priorTreatmentBean.setPatientDetailsTbl(patBean);
									}
									if(request.getParameter("priormodality"+i)!=null && !request.getParameter("priormodality"+i).equals("")){
										priorTreatmentBean.setTreatmentModality(request.getParameter("priormodality"+i));
									}
									if(request.getParameter("priordate"+i)!=null && !request.getParameter("priordate"+i).equals("")){
										SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
										String inputText = (request.getParameter("priordate"+i));
										Date date = sdf4.parse(inputText);
										priorTreatmentBean.setTreatmentDate(date);
									}
									if(request.getParameter("priortreatmentdetails"+i)!=null && !request.getParameter("priortreatmentdetails"+i).equals("")){
										priorTreatmentBean.setTreatmentDetails(request.getParameter("priortreatmentdetails"+i));
									}
									priorTreatmentBean.setGeneratedBy(genBy);
									priorTreatmentBean.setGeneratedTime(resultdate);
									priorTreatmentBean.setPatientJointClinicTbl(jointTbl);
									util.save(priorTreatmentBean);
								}
								
							}
						}
					}
					
					JointPatientPlanOfCareTbl jointPlanTbl = null;
					String jointPlanOfCareId="";
					if(request.getParameter("jointPlanOfCareId")!=null && !request.getParameter("jointPlanOfCareId").equals("")){
						planOfCare=1;
						jointPlanOfCareId = request.getParameter("jointPlanOfCareId");
						jointPlanTbl	=	(JointPatientPlanOfCareTbl)util.getObjectWithTwoConditions("JointPatientPlanOfCareTbl", "jointPlanOfCareId", jointPlanOfCareId,"", "");
					
					if(request.getParameter("jointplanofcare")!=null && !request.getParameter("jointplanofcare").equals("")){
						jointPlanTbl.setPlanOfCare(request.getParameter("jointplanofcare"));
					}
					if(request.getParameter("plancaretext")!=null && !request.getParameter("plancaretext").equals("")){
						jointPlanTbl.setRemarks(request.getParameter("plancaretext"));
					}
					boolean updateflag	=	false;
					updateflag=util.update(jointPlanTbl);
					if(updateflag){
						request.setAttribute("status","Jointclinic Note updated Successfully");
					}else{
						request.setAttribute("status","Failure in updating of Jointclinic Note");
					}
					}else{
						if(request.getParameter("jointplanofcare")!=null && !request.getParameter("jointplanofcare").equals("")){
							jointPlanTbl.setPlanOfCare(request.getParameter("jointplanofcare"));
						}
						if(request.getParameter("plancaretext")!=null && !request.getParameter("plancaretext").equals("")){
							jointPlanTbl.setRemarks(request.getParameter("plancaretext"));
						}
						jointPlanTbl.setPatientJointClinicTbl(jointTbl);
						util.save(jointPlanTbl);	
						
					}
					 
					if(request.getParameter("jointPlanOfCareId")!=null && !request.getParameter("jointPlanOfCareId").equals("")){
						planOfCare=1;
						jointPlanOfCareId = request.getParameter("jointPlanOfCareId");
						jointPlanTbl	=	(JointPatientPlanOfCareTbl)util.getObjectWithTwoConditions("JointPatientPlanOfCareTbl", "jointPlanOfCareId", jointPlanOfCareId,"", "");
					if(request.getParameter("newtreatplan")!=null && !request.getParameter("newtreatplan").equals("")){
						jointPlanTbl.setNewTreatmentPlan(Integer.parseInt(request.getParameter("newtreatplan")));
						if(request.getParameter("newtreatplantext")!=null && !request.getParameter("newtreatplantext").equals("")){
							jointPlanTbl.setNewTreatmentPlanReason(request.getParameter("newtreatplantext"));
						}
					}
					else{
						jointPlanTbl.setNewTreatmentPlan(0);
					}
					if(request.getParameter("modiftreat")!=null && !request.getParameter("modiftreat").equals("")){
						jointPlanTbl.setModificationOfExisting(Integer.parseInt(request.getParameter("modiftreat")));
						if(request.getParameter("modiftreattext")!=null && !request.getParameter("modiftreattext").equals("")){
							jointPlanTbl.setModificationofExistingReason(request.getParameter("modiftreattext"));
						}
					}else{
						jointPlanTbl.setModificationOfExisting(0);
					}
					if(request.getParameter("contitreat")!=null && !request.getParameter("contitreat").equals("")){
						jointPlanTbl.setContinueExistingTreatment(Integer.parseInt(request.getParameter("contitreat")));
						if(request.getParameter("contitreattext")!=null && !request.getParameter("contitreattext").equals("")){
						jointPlanTbl.setContinueExistingTreatmentReason(request.getParameter("contitreattext"));
					}else{
						jointPlanTbl.setContinueExistingTreatment(0);
					}
					}
					if(request.getParameter("treatstop")!=null && !request.getParameter("treatstop").equals("")){
						jointPlanTbl.setTreatmentTobeStopped(Integer.parseInt(request.getParameter("treatstop")));
						if(request.getParameter("treatstoptext")!=null && !request.getParameter("treatstoptext").equals("")){
							jointPlanTbl.setTreatmentTobeStoppedReason(request.getParameter("treatstoptext"));
						}
					}else{
						jointPlanTbl.setTreatmentTobeStopped(0);
					}
					if(request.getParameter("notreat")!=null && !request.getParameter("notreat").equals("")){
						jointPlanTbl.setNoTreatment(Integer.parseInt(request.getParameter("notreat")));
						if(request.getParameter("notreattext")!=null && !request.getParameter("notreattext").equals("")){
							jointPlanTbl.setNoTreatmentReason(request.getParameter("notreattext"));
						}
					}else{
						jointPlanTbl.setNoTreatment(0);
					}
					if(request.getParameter("treatcomp")!=null && !request.getParameter("treatcomp").equals("")){
						jointPlanTbl.setTreatmentCompleted(Integer.parseInt(request.getParameter("treatcomp")));
					}
					if(request.getParameter("notreatcomp")!=null && !request.getParameter("notreatcomp").equals("")){
						jointPlanTbl.setTreatmentCompleted(Integer.parseInt(request.getParameter("notreatcomp")));
						if(request.getParameter("notreatcomptext")!=null && !request.getParameter("notreatcomptext").equals("")){
							jointPlanTbl.setTreatmentCompletedReason(request.getParameter("notreatcomptext"));
						}
					}
					boolean updateflag	=	false;
					updateflag=util.update(jointPlanTbl);
					if(updateflag){
						request.setAttribute("status","Jointclinic Note updated Successfully");
					}else{
						request.setAttribute("status","Failure in updating of Jointclinic Note");
					}
					}else{
						if(request.getParameter("newtreatplan")!=null && !request.getParameter("newtreatplan").equals("")){
							jointPlanTbl.setNewTreatmentPlan(Integer.parseInt(request.getParameter("newtreatplan")));
							if(request.getParameter("newtreatplantext")!=null && !request.getParameter("newtreatplantext").equals("")){
								jointPlanTbl.setNewTreatmentPlanReason(request.getParameter("newtreatplantext"));
							}
						}
						else{
							jointPlanTbl.setNewTreatmentPlan(0);
						}
						if(request.getParameter("modiftreat")!=null && !request.getParameter("modiftreat").equals("")){
							jointPlanTbl.setModificationOfExisting(Integer.parseInt(request.getParameter("modiftreat")));
							if(request.getParameter("modiftreattext")!=null && !request.getParameter("modiftreattext").equals("")){
								jointPlanTbl.setModificationofExistingReason(request.getParameter("modiftreattext"));
							}
						}else{
							jointPlanTbl.setModificationOfExisting(0);
						}
						if(request.getParameter("contitreat")!=null && !request.getParameter("contitreat").equals("")){
							jointPlanTbl.setContinueExistingTreatment(Integer.parseInt(request.getParameter("contitreat")));
							if(request.getParameter("contitreattext")!=null && !request.getParameter("contitreattext").equals("")){
							jointPlanTbl.setContinueExistingTreatmentReason(request.getParameter("contitreattext"));
						}else{
							jointPlanTbl.setContinueExistingTreatment(0);
						}
						}
						if(request.getParameter("treatstop")!=null && !request.getParameter("treatstop").equals("")){
							jointPlanTbl.setTreatmentTobeStopped(Integer.parseInt(request.getParameter("treatstop")));
							if(request.getParameter("treatstoptext")!=null && !request.getParameter("treatstoptext").equals("")){
								jointPlanTbl.setTreatmentTobeStoppedReason(request.getParameter("treatstoptext"));
							}
						}else{
							jointPlanTbl.setTreatmentTobeStopped(0);
						}
						if(request.getParameter("notreat")!=null && !request.getParameter("notreat").equals("")){
							jointPlanTbl.setNoTreatment(Integer.parseInt(request.getParameter("notreat")));
							if(request.getParameter("notreattext")!=null && !request.getParameter("notreattext").equals("")){
								jointPlanTbl.setNoTreatmentReason(request.getParameter("notreattext"));
							}
						}else{
							jointPlanTbl.setNoTreatment(0);
						}
						if(request.getParameter("treatcomp")!=null && !request.getParameter("treatcomp").equals("")){
							jointPlanTbl.setTreatmentCompleted(Integer.parseInt(request.getParameter("treatcomp")));
						}
						if(request.getParameter("notreatcomp")!=null && !request.getParameter("notreatcomp").equals("")){
							jointPlanTbl.setTreatmentCompleted(Integer.parseInt(request.getParameter("notreatcomp")));
							if(request.getParameter("notreatcomptext")!=null && !request.getParameter("notreatcomptext").equals("")){
								jointPlanTbl.setTreatmentCompletedReason(request.getParameter("notreatcomptext"));
							}
						}
						jointPlanTbl.setPatientJointClinicTbl(jointTbl);
						util.save(jointPlanTbl);
						}
						
					if(request.getParameter("jointPlanOfCareId")!=null && !request.getParameter("jointPlanOfCareId").equals("")){
						planOfCare=1;
						jointPlanOfCareId = request.getParameter("jointPlanOfCareId");
						jointPlanTbl	=	(JointPatientPlanOfCareTbl)util.getObjectWithTwoConditions("JointPatientPlanOfCareTbl", "jointPlanOfCareId", jointPlanOfCareId,"", "");
					if(request.getParameter("radicalcurative")!=null && !request.getParameter("radicalcurative").equals("")){
						jointPlanTbl.setRadicalCurative(Integer.parseInt(request.getParameter("radicalcurative")));
						if(request.getParameter("radicalcurativetext")!=null && !request.getParameter("radicalcurativetext").equals("")){
							jointPlanTbl.setRadicalCurativeReason(request.getParameter("radicalcurativetext"));
						}
					}else{
						jointPlanTbl.setRadicalCurative(0);
					}
					if(request.getParameter("palliasympto")!=null && !request.getParameter("palliasympto").equals("")){
						jointPlanTbl.setPalliativeSymptomatic(Integer.parseInt(request.getParameter("palliasympto")));
						if(request.getParameter("palliasymptotext")!=null && !request.getParameter("palliasymptotext").equals("")){
							jointPlanTbl.setPalliativeSymptomaticReason(request.getParameter("palliasymptotext"));
						}
					}else{
						jointPlanTbl.setPalliativeSymptomatic(0);
					}
					jointPlanTbl.setGeneratedTime(resultdate);
					jointPlanTbl.setPatientDetailsTbl(patBean);
					jointPlanTbl.setPatientJointClinicTbl(jointTbl);
					boolean updateflag	=	false;
					updateflag=util.update(jointPlanTbl);
					if(updateflag){
						request.setAttribute("status","Jointclinic Note updated Successfully");
					}else{
						request.setAttribute("status","Failure in updating of Jointclinic Note");
					}
					}else{
						if(request.getParameter("radicalcurative")!=null && !request.getParameter("radicalcurative").equals("")){
							jointPlanTbl.setRadicalCurative(Integer.parseInt(request.getParameter("radicalcurative")));
							if(request.getParameter("radicalcurativetext")!=null && !request.getParameter("radicalcurativetext").equals("")){
								jointPlanTbl.setRadicalCurativeReason(request.getParameter("radicalcurativetext"));
							}
						}else{
							jointPlanTbl.setRadicalCurative(0);
						}
						if(request.getParameter("palliasympto")!=null && !request.getParameter("palliasympto").equals("")){
							jointPlanTbl.setPalliativeSymptomatic(Integer.parseInt(request.getParameter("palliasympto")));
							if(request.getParameter("palliasymptotext")!=null && !request.getParameter("palliasymptotext").equals("")){
								jointPlanTbl.setPalliativeSymptomaticReason(request.getParameter("palliasymptotext"));
							}
						}else{
							jointPlanTbl.setPalliativeSymptomatic(0);
						}
						jointPlanTbl.setGeneratedTime(resultdate);
						jointPlanTbl.setPatientDetailsTbl(patBean);	
						jointPlanTbl.setPatientJointClinicTbl(jointTbl);
						util.save(jointPlanTbl);
						}
				
						
					JointPatientTreatmentSummaryTbl jointTreatSumTbl = null;
					String jointTreatmentSummaryId="";
					if(request.getParameter("jointTreatmentSummaryId")!=null && !request.getParameter("jointTreatmentSummaryId").equals("")){
					   treatmentSummary = 1;	
						jointTreatmentSummaryId = request.getParameter("jointTreatmentSummaryId");
						jointTreatSumTbl	=	(JointPatientTreatmentSummaryTbl)util.getObjectWithTwoConditions("JointPatientTreatmentSummaryTbl", "jointTreatmentSummaryId", jointTreatmentSummaryId,"", "");
					if(request.getParameter("chemotherapytype")!=null && !request.getParameter("chemotherapytype").equals("")){
						jointTreatSumTbl.setChemotherapy(request.getParameter("chemotherapytype"));
					}
					if(request.getParameter("Chemotherapyname")!=null && !request.getParameter("Chemotherapyname").equals("")){
						jointTreatSumTbl.setChemotherapyRemarks(request.getParameter("Chemotherapyname"));
					}
					if(request.getParameter("surgeryname")!=null && !request.getParameter("surgeryname").equals("")){
						jointTreatSumTbl.setSurgeryRemarks(request.getParameter("surgeryname"));
					}
					if(request.getParameter("radiotherapytype")!=null && !request.getParameter("radiotherapytype").equals("")){
						jointTreatSumTbl.setRadiotherapy(request.getParameter("radiotherapytype"));
					}
					if(request.getParameter("Radiotherapyname")!=null && !request.getParameter("Radiotherapyname").equals("")){
						jointTreatSumTbl.setRadiotherapyRemarks(request.getParameter("Radiotherapyname"));
					}
					if(request.getParameter("additionaltype")!=null && !request.getParameter("additionaltype").equals("")){
						jointTreatSumTbl.setAdditional(request.getParameter("additionaltype"));
					}
					if(request.getParameter("additionalext")!=null && !request.getParameter("additionalext").equals("")){
						jointTreatSumTbl.setAdditionalRemarks(request.getParameter("additionalext"));
					}
					if(request.getParameter("treatdetails")!=null && !request.getParameter("treatdetails").equals("")){
						jointTreatSumTbl.setTreatmentDetails(request.getParameter("treatdetails"));
					}
					if(request.getParameter("datecomp")!=null && !request.getParameter("datecomp").equals("")){
						SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
						String inputText = (request.getParameter("datecomp"));;
						Date date = sdf4.parse(inputText);
						jointTreatSumTbl.setDateOfCompletion(date);
					}
					if(request.getParameter("tumor")!=null && !request.getParameter("tumor").equals("")){
						jointTreatSumTbl.setTumor(request.getParameter("tumor"));
					}
					jointTreatSumTbl.setGeneratedTime(resultdate);
					jointTreatSumTbl.setPatientDetailsTbl(patBean);
					jointTreatSumTbl.setPatientJointClinicTbl(jointTbl);
					boolean updateflag	=	false;
					updateflag=util.update(jointTreatSumTbl);
					if(updateflag){
						request.setAttribute("status","Jointclinic Note updated Successfully");
					}else{
						request.setAttribute("status","Failure in updating of Jointclinic Note");
					}
					}else{
					jointTreatSumTbl =new JointPatientTreatmentSummaryTbl();
					if(request.getParameter("chemotherapytype")!=null && !request.getParameter("chemotherapytype").equals("")){
						jointTreatSumTbl.setChemotherapy(request.getParameter("chemotherapytype"));
					}
					if(request.getParameter("Chemotherapyname")!=null && !request.getParameter("Chemotherapyname").equals("")){
						jointTreatSumTbl.setChemotherapyRemarks(request.getParameter("Chemotherapyname"));
					}
					if(request.getParameter("surgeryname")!=null && !request.getParameter("surgeryname").equals("")){
						jointTreatSumTbl.setSurgeryRemarks(request.getParameter("surgeryname"));
					}
					if(request.getParameter("radiotherapytype")!=null && !request.getParameter("radiotherapytype").equals("")){
						jointTreatSumTbl.setRadiotherapy(request.getParameter("radiotherapytype"));
					}
					if(request.getParameter("Radiotherapyname")!=null && !request.getParameter("Radiotherapyname").equals("")){
						jointTreatSumTbl.setRadiotherapyRemarks(request.getParameter("Radiotherapyname"));
					}
					if(request.getParameter("additionaltype")!=null && !request.getParameter("additionaltype").equals("")){
						jointTreatSumTbl.setAdditional(request.getParameter("additionaltype"));
					}
					if(request.getParameter("additionalext")!=null && !request.getParameter("additionalext").equals("")){
						jointTreatSumTbl.setAdditionalRemarks(request.getParameter("additionalext"));
					}
					if(request.getParameter("treatdetails")!=null && !request.getParameter("treatdetails").equals("")){
						jointTreatSumTbl.setTreatmentDetails(request.getParameter("treatdetails"));
					}
					if(request.getParameter("datecomp")!=null && !request.getParameter("datecomp").equals("")){
						SimpleDateFormat sdf4 = new SimpleDateFormat("dd/MM/yyyy");
						String inputText = (request.getParameter("datecomp"));;
						Date date = sdf4.parse(inputText);
						jointTreatSumTbl.setDateOfCompletion(date);
					}
					if(request.getParameter("tumor")!=null && !request.getParameter("tumor").equals("")){
						jointTreatSumTbl.setTumor(request.getParameter("tumor"));
					}
					jointTreatSumTbl.setGeneratedTime(resultdate);
					jointTreatSumTbl.setPatientDetailsTbl(patBean);
					jointTreatSumTbl.setPatientJointClinicTbl(jointTbl);
					util.save(jointTreatSumTbl);
				}
					jointTbl.setInvestigationTreatmentReview(investigationTreatmentReview);
					jointTbl.setCancerStaging(cancerStaging);
					jointTbl.setPriorTreatment(priorTreatment);
					jointTbl.setPlanOfCare(planOfCare);
					jointTbl.setTreatmentSummary(treatmentSummary);
					util.update(jointTbl);
				}else{
						request.setAttribute("status","resubmit");
						return mapping.findForward("success1");
					 }
				}catch(Exception e) {
					log.error(e);
				}
					response.setHeader("Cache-Control", "no-cache"); 
					return mapping.findForward("success1");
			}
					
			
}