package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * PmrTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PmrTbl extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer pmrId;
	private AntiCoagulantChartTbl antiCoagulantChartTbl;
	private NursingNotesTbl nursingNotesTbl;
	private MasterTestTbl masterTestTbl;
	private PatientClinicalRecordTbl patientClinicalRecordTbl;
	private MedicalDischargeDetailsTbl medicalDischargeDetailsTbl;
	private LabResultTbl labResultTbl;
	private RadiologyPatientResultTbl radiologyPatientResultTbl;
	private AdmissionCheckListTbl admissionCheckListTbl;
//	private RadiologyPatientAcknowledgementTbl radiologyPatientAcknowledgementTbl;
	private String testName;
	private OtShedulingTbl otShedulingTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private DiabeticChartTbl diabeticChartTbl;
	private DietPlanTbl dietPlanTbl;
	private FinancialDischargeTbl financialDischargeTbl;
	private NurseAssessmentFormTbl nurseAssessmentFormTbl;
	private PatientDetailsTbl patientDetailsTbl;

	// Constructors

	/** default constructor */
	public PmrTbl() {
	}

	/** full constructor */


	// Property accessors

	public Integer getPmrId() {
		return this.pmrId;
	}

	public void setPmrId(Integer pmrId) {
		this.pmrId = pmrId;
	}

	public AntiCoagulantChartTbl getAntiCoagulantChartTbl() {
		return this.antiCoagulantChartTbl;
	}

	public void setAntiCoagulantChartTbl(
			AntiCoagulantChartTbl antiCoagulantChartTbl) {
		this.antiCoagulantChartTbl = antiCoagulantChartTbl;
	}

	public NursingNotesTbl getNursingNotesTbl() {
		return this.nursingNotesTbl;
	}

	public void setNursingNotesTbl(NursingNotesTbl nursingNotesTbl) {
		this.nursingNotesTbl = nursingNotesTbl;
	}

	public MasterTestTbl getMasterTestTbl() {
		return this.masterTestTbl;
	}

	public void setMasterTestTbl(MasterTestTbl masterTestTbl) {
		this.masterTestTbl = masterTestTbl;
	}

	public PatientClinicalRecordTbl getPatientClinicalRecordTbl() {
		return this.patientClinicalRecordTbl;
	}

	public void setPatientClinicalRecordTbl(
			PatientClinicalRecordTbl patientClinicalRecordTbl) {
		this.patientClinicalRecordTbl = patientClinicalRecordTbl;
	}

	public MedicalDischargeDetailsTbl getMedicalDischargeDetailsTbl() {
		return this.medicalDischargeDetailsTbl;
	}

	public void setMedicalDischargeDetailsTbl(
			MedicalDischargeDetailsTbl medicalDischargeDetailsTbl) {
		this.medicalDischargeDetailsTbl = medicalDischargeDetailsTbl;
	}

	public LabResultTbl getLabResultTbl() {
		return this.labResultTbl;
	}

	public void setLabResultTbl(LabResultTbl labResultTbl) {
		this.labResultTbl = labResultTbl;
	}

	public RadiologyPatientResultTbl getRadiologyPatientResultTbl() {
		return this.radiologyPatientResultTbl;
	}

	public void setRadiologyPatientResultTbl(
			RadiologyPatientResultTbl radiologyPatientResultTbl) {
		this.radiologyPatientResultTbl = radiologyPatientResultTbl;
	}

	public AdmissionCheckListTbl getAdmissionCheckListTbl() {
		return this.admissionCheckListTbl;
	}

	public void setAdmissionCheckListTbl(
			AdmissionCheckListTbl admissionCheckListTbl) {
		this.admissionCheckListTbl = admissionCheckListTbl;
	}

	public OtShedulingTbl getOtShedulingTbl() {
		return this.otShedulingTbl;
	}

	public void setOtShedulingTbl(OtShedulingTbl otShedulingTbl) {
		this.otShedulingTbl = otShedulingTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public DiabeticChartTbl getDiabeticChartTbl() {
		return this.diabeticChartTbl;
	}

	public void setDiabeticChartTbl(DiabeticChartTbl diabeticChartTbl) {
		this.diabeticChartTbl = diabeticChartTbl;
	}

	public DietPlanTbl getDietPlanTbl() {
		return this.dietPlanTbl;
	}

	public void setDietPlanTbl(DietPlanTbl dietPlanTbl) {
		this.dietPlanTbl = dietPlanTbl;
	}

	public FinancialDischargeTbl getFinancialDischargeTbl() {
		return this.financialDischargeTbl;
	}

	public void setFinancialDischargeTbl(
			FinancialDischargeTbl financialDischargeTbl) {
		this.financialDischargeTbl = financialDischargeTbl;
	}

	public NurseAssessmentFormTbl getNurseAssessmentFormTbl() {
		return this.nurseAssessmentFormTbl;
	}

	public void setNurseAssessmentFormTbl(
			NurseAssessmentFormTbl nurseAssessmentFormTbl) {
		this.nurseAssessmentFormTbl = nurseAssessmentFormTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public String getTestName() {
		return testName;
	}

	public void setTestName(String testName) {
		this.testName = testName;
	}
}