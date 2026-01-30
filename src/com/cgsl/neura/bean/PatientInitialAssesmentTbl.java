package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientInitialAssesmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer patientAssessmentId;
	private PatientDetailsTbl patientDetailsTbl;
	private EmpDetailsTbl empDetailsTbl;
	private String historyFrom;
	private String historyRemarks;
	private Integer presentingComplaints;
	
	private String negHistory;
	private Integer pastHistory;
	private String hisOfPresentIllnes;
	
	private Integer diagnosisCancerOutSide;
	private Integer treatmentCancerOutSide;
	private Integer familyHistory;
	private Integer comorbidConditions;
	private Integer lifestylHabits;
	private Integer menstrualHistory;
	private Integer generalExamination;
	private Integer differentialDiagnosis;
	private MasterOrganTbl masterOrganTbl; 
	
	private String generatedBy;
	private Date generatedTime;
	private String diagnosis;
	
	
	private String icdcode;
	private String tnmStage;
	private Integer signOff;
	private String updatedBy;
	private Date updatedTime;
	private String signOffBy;
	private Date signOffTime;
	
	private String menstrualhistoryremarks;
	private String obstetrichistoryremarks;
	
	private Integer hisOfDrugAlrg;
	private String hisOfDrugAlrgRemarks;
	private String planOfCare;
	
	public Integer getPatientAssessmentId() {
		return patientAssessmentId;
	}
	public void setPatientAssessmentId(Integer patientAssessmentId) {
		this.patientAssessmentId = patientAssessmentId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	
	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}
	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}
	public String getHistoryFrom() {
		return historyFrom;
	}
	public void setHistoryFrom(String historyFrom) {
		this.historyFrom = historyFrom;
	}
	public String getHistoryRemarks() {
		return historyRemarks;
	}
	public void setHistoryRemarks(String historyRemarks) {
		this.historyRemarks = historyRemarks;
	}
	public Integer getPresentingComplaints() {
		return presentingComplaints;
	}
	public void setPresentingComplaints(Integer presentingComplaints) {
		this.presentingComplaints = presentingComplaints;
	}
	public String getNegHistory() {
		return negHistory;
	}
	public void setNegHistory(String negHistory) {
		this.negHistory = negHistory;
	}
	public Integer getPastHistory() {
		return pastHistory;
	}
	public void setPastHistory(Integer pastHistory) {
		this.pastHistory = pastHistory;
	}
	public Integer getDiagnosisCancerOutSide() {
		return diagnosisCancerOutSide;
	}
	public void setDiagnosisCancerOutSide(Integer diagnosisCancerOutSide) {
		this.diagnosisCancerOutSide = diagnosisCancerOutSide;
	}
	public Integer getTreatmentCancerOutSide() {
		return treatmentCancerOutSide;
	}
	public void setTreatmentCancerOutSide(Integer treatmentCancerOutSide) {
		this.treatmentCancerOutSide = treatmentCancerOutSide;
	}
	public Integer getFamilyHistory() {
		return familyHistory;
	}
	public void setFamilyHistory(Integer familyHistory) {
		this.familyHistory = familyHistory;
	}
	public Integer getComorbidConditions() {
		return comorbidConditions;
	}
	public void setComorbidConditions(Integer comorbidConditions) {
		this.comorbidConditions = comorbidConditions;
	}
	public Integer getLifestylHabits() {
		return lifestylHabits;
	}
	public void setLifestylHabits(Integer lifestylHabits) {
		this.lifestylHabits = lifestylHabits;
	}
	public Integer getMenstrualHistory() {
		return menstrualHistory;
	}
	public void setMenstrualHistory(Integer menstrualHistory) {
		this.menstrualHistory = menstrualHistory;
	}
	public Integer getGeneralExamination() {
		return generalExamination;
	}
	public void setGeneralExamination(Integer generalExamination) {
		this.generalExamination = generalExamination;
	}
	public Integer getDifferentialDiagnosis() {
		return differentialDiagnosis;
	}
	public void setDifferentialDiagnosis(Integer differentialDiagnosis) {
		this.differentialDiagnosis = differentialDiagnosis;
	}
	public MasterOrganTbl getMasterOrganTbl() {
		return masterOrganTbl;
	}
	public void setMasterOrganTbl(MasterOrganTbl masterOrganTbl) {
		this.masterOrganTbl = masterOrganTbl;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getDiagnosis() {
		return diagnosis;
	}
	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}
	public String getIcdcode() {
		return icdcode;
	}
	public void setIcdcode(String icdcode) {
		this.icdcode = icdcode;
	}
	
	public String getTnmStage() {
		return tnmStage;
	}
	public void setTnmStage(String tnmStage) {
		this.tnmStage = tnmStage;
	}
	public Integer getSignOff() {
		return signOff;
	}
	public void setSignOff(Integer signOff) {
		this.signOff = signOff;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedTime() {
		return updatedTime;
	}
	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}
	public String getSignOffBy() {
		return signOffBy;
	}
	public void setSignOffBy(String signOffBy) {
		this.signOffBy = signOffBy;
	}
	public Date getSignOffTime() {
		return signOffTime;
	}
	public void setSignOffTime(Date signOffTime) {
		this.signOffTime = signOffTime;
	}
	

	public String getHisOfPresentIllnes() {
		return hisOfPresentIllnes;
	}
	public void setHisOfPresentIllnes(String hisOfPresentIllnes) {
		this.hisOfPresentIllnes = hisOfPresentIllnes;
	}
	public String getMenstrualhistoryremarks() {
		return menstrualhistoryremarks;
	}
	public void setMenstrualhistoryremarks(String menstrualhistoryremarks) {
		this.menstrualhistoryremarks = menstrualhistoryremarks;
	}
	public String getObstetrichistoryremarks() {
		return obstetrichistoryremarks;
	}
	public void setObstetrichistoryremarks(String obstetrichistoryremarks) {
		this.obstetrichistoryremarks = obstetrichistoryremarks;
	}
	public Integer getHisOfDrugAlrg() {
		return hisOfDrugAlrg;
	}
	public void setHisOfDrugAlrg(Integer hisOfDrugAlrg) {
		this.hisOfDrugAlrg = hisOfDrugAlrg;
	}
	public String getHisOfDrugAlrgRemarks() {
		return hisOfDrugAlrgRemarks;
	}
	public void setHisOfDrugAlrgRemarks(String hisOfDrugAlrgRemarks) {
		this.hisOfDrugAlrgRemarks = hisOfDrugAlrgRemarks;
	}
	public String getPlanOfCare() {
		return planOfCare;
	}
	public void setPlanOfCare(String planOfCare) {
		this.planOfCare = planOfCare;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}