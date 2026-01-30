package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * NurseAssessmentFormTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class NurseAssessmentFormTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String nurseAssessmentId;
	private MasterBedTbl masterBedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterDietPreferenceTbl masterDietPreferenceTbl;
	private MasterModeAdmissionTbl masterModeAdmissionTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterLanguageTbl masterLanguageTbl;
	private MasterWardTbl masterWardTbl;
	private EmpDetailsTbl empDetailsTblByConsultantId;
	private EmpDetailsTbl empDetailsTblByNurseId;
	private boolean isDiabetic;
	private boolean isHypertension;
	private boolean age;
	private boolean isSpeechHearBarrier;
	private boolean isFamilySupport;
	private boolean isInternationalPatient;
	private boolean isHighRiskDrug;
	private boolean isDrug;
	private boolean isBloodTransfusion;
	private boolean isVentilatorBipap;
	private boolean isSyriangeInfusionPump;
	private boolean isTracheotomy;
	private boolean isNasalFaceMask;
	private boolean isHighRiskNerology;
	private boolean isHighRiskSurgery;
	private boolean isHistoryFall;
	private boolean isGaintDependent;
	private boolean isMentalStatusDisoriented;
	private Integer totalScore;
	private boolean isBedScore;
	private String rednessSkin;
	private String createdBy;
	private Date createdDate;
	private Date createdTime;
	private boolean isReligionNeed;
	private boolean isBladderNeed;
	private boolean isBowelNeed;
	private boolean isCradiac;
	
// adding extrac properties
	
	public String processName	=	"";
	// Constructors

	/** default constructor */
	public NurseAssessmentFormTbl() {
	}

	/** full constructor */
	public NurseAssessmentFormTbl(MasterBedTbl masterBedTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterDietPreferenceTbl masterDietPreferenceTbl,
			MasterModeAdmissionTbl masterModeAdmissionTbl,
			MasterDepartmentTbl masterDepartmentTbl,
			PatientDetailsTbl patientDetailsTbl,
			MasterLanguageTbl masterLanguageTbl, MasterWardTbl masterWardTbl,
			EmpDetailsTbl empDetailsTblByConsultantId,
			EmpDetailsTbl empDetailsTblByNurseId, boolean isDiabetic,
			boolean isHypertension, boolean age, boolean isSpeechHearBarrier,
			boolean isFamilySupport, boolean isInternationalPatient,
			boolean isHighRiskDrug, boolean isDrug, boolean isBloodTransfusion,
			boolean isVentilatorBipap, boolean isSyriangeInfusionPump,
			boolean isTracheotomy, boolean isNasalFaceMask, boolean isHighRiskNerology,
			boolean isHighRiskSurgery, boolean isHistoryFall, boolean isGaintDependent,
			boolean isMentalStatusDisoriented, Integer totalScore,
			boolean isBedScore, String rednessSkin, String createdBy,
			Date createdDate, Date createdTime, boolean isReligionNeed,
			boolean isBladderNeed, boolean isBowelNeed, boolean isCradiac) {
		this.masterBedTbl = masterBedTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterDietPreferenceTbl = masterDietPreferenceTbl;
		this.masterModeAdmissionTbl = masterModeAdmissionTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.masterLanguageTbl = masterLanguageTbl;
		this.masterWardTbl = masterWardTbl;
		this.empDetailsTblByConsultantId = empDetailsTblByConsultantId;
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
		this.isDiabetic = isDiabetic;
		this.isHypertension = isHypertension;
		this.age = age;
		this.isSpeechHearBarrier = isSpeechHearBarrier;
		this.isFamilySupport = isFamilySupport;
		this.isInternationalPatient = isInternationalPatient;
		this.isHighRiskDrug = isHighRiskDrug;
		this.isDrug = isDrug;
		this.isBloodTransfusion = isBloodTransfusion;
		this.isVentilatorBipap = isVentilatorBipap;
		this.isSyriangeInfusionPump = isSyriangeInfusionPump;
		this.isTracheotomy = isTracheotomy;
		this.isNasalFaceMask = isNasalFaceMask;
		this.isHighRiskNerology = isHighRiskNerology;
		this.isHighRiskSurgery = isHighRiskSurgery;
		this.isHistoryFall = isHistoryFall;
		this.isGaintDependent = isGaintDependent;
		this.isMentalStatusDisoriented = isMentalStatusDisoriented;
		this.totalScore = totalScore;
		this.isBedScore = isBedScore;
		this.rednessSkin = rednessSkin;
		this.createdBy = createdBy;
		this.createdDate = createdDate;
		this.createdTime = createdTime;
		this.isReligionNeed = isReligionNeed;
		this.isBladderNeed = isBladderNeed;
		this.isBowelNeed = isBowelNeed;
		this.isCradiac = isCradiac;
	}

	// Property accessors

	public String getNurseAssessmentId() {
		return this.nurseAssessmentId;
	}

	public void setNurseAssessmentId(String nurseAssessmentId) {
		this.nurseAssessmentId = nurseAssessmentId;
	}

	public MasterBedTbl getMasterBedTbl() {
		return this.masterBedTbl;
	}

	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterDietPreferenceTbl getMasterDietPreferenceTbl() {
		return this.masterDietPreferenceTbl;
	}

	public void setMasterDietPreferenceTbl(
			MasterDietPreferenceTbl masterDietPreferenceTbl) {
		this.masterDietPreferenceTbl = masterDietPreferenceTbl;
	}

	public MasterModeAdmissionTbl getMasterModeAdmissionTbl() {
		return this.masterModeAdmissionTbl;
	}

	public void setMasterModeAdmissionTbl(
			MasterModeAdmissionTbl masterModeAdmissionTbl) {
		this.masterModeAdmissionTbl = masterModeAdmissionTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterLanguageTbl getMasterLanguageTbl() {
		return this.masterLanguageTbl;
	}

	public void setMasterLanguageTbl(MasterLanguageTbl masterLanguageTbl) {
		this.masterLanguageTbl = masterLanguageTbl;
	}

	public MasterWardTbl getMasterWardTbl() {
		return this.masterWardTbl;
	}

	public void setMasterWardTbl(MasterWardTbl masterWardTbl) {
		this.masterWardTbl = masterWardTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByConsultantId() {
		return this.empDetailsTblByConsultantId;
	}

	public void setEmpDetailsTblByConsultantId(
			EmpDetailsTbl empDetailsTblByConsultantId) {
		this.empDetailsTblByConsultantId = empDetailsTblByConsultantId;
	}

	public EmpDetailsTbl getEmpDetailsTblByNurseId() {
		return this.empDetailsTblByNurseId;
	}

	public void setEmpDetailsTblByNurseId(EmpDetailsTbl empDetailsTblByNurseId) {
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
	}

	public boolean getIsDiabetic() {
		return this.isDiabetic;
	}

	public void setIsDiabetic(boolean isDiabetic) {
		this.isDiabetic = isDiabetic;
	}

	public boolean getIsHypertension() {
		return this.isHypertension;
	}

	public void setIsHypertension(boolean isHypertension) {
		this.isHypertension = isHypertension;
	}

	public boolean getAge() {
		return this.age;
	}

	public void setAge(boolean age) {
		this.age = age;
	}

	public boolean getIsSpeechHearBarrier() {
		return this.isSpeechHearBarrier;
	}

	public void setIsSpeechHearBarrier(boolean isSpeechHearBarrier) {
		this.isSpeechHearBarrier = isSpeechHearBarrier;
	}

	public boolean getIsFamilySupport() {
		return this.isFamilySupport;
	}

	public void setIsFamilySupport(boolean isFamilySupport) {
		this.isFamilySupport = isFamilySupport;
	}

	public boolean getIsInternationalPatient() {
		return this.isInternationalPatient;
	}

	public void setIsInternationalPatient(boolean isInternationalPatient) {
		this.isInternationalPatient = isInternationalPatient;
	}

	public boolean getIsHighRiskDrug() {
		return this.isHighRiskDrug;
	}

	public void setIsHighRiskDrug(boolean isHighRiskDrug) {
		this.isHighRiskDrug = isHighRiskDrug;
	}

	public boolean getIsDrug() {
		return this.isDrug;
	}

	public void setIsDrug(boolean isDrug) {
		this.isDrug = isDrug;
	}

	public boolean getIsBloodTransfusion() {
		return this.isBloodTransfusion;
	}

	public void setIsBloodTransfusion(boolean isBloodTransfusion) {
		this.isBloodTransfusion = isBloodTransfusion;
	}

	public boolean getIsVentilatorBipap() {
		return this.isVentilatorBipap;
	}

	public void setIsVentilatorBipap(boolean isVentilatorBipap) {
		this.isVentilatorBipap = isVentilatorBipap;
	}

	public boolean getIsSyriangeInfusionPump() {
		return this.isSyriangeInfusionPump;
	}

	public void setIsSyriangeInfusionPump(boolean isSyriangeInfusionPump) {
		this.isSyriangeInfusionPump = isSyriangeInfusionPump;
	}

	public boolean getIsTracheotomy() {
		return this.isTracheotomy;
	}

	public void setIsTracheotomy(boolean isTracheotomy) {
		this.isTracheotomy = isTracheotomy;
	}

	public boolean getIsNasalFaceMask() {
		return this.isNasalFaceMask;
	}

	public void setIsNasalFaceMask(boolean isNasalFaceMask) {
		this.isNasalFaceMask = isNasalFaceMask;
	}

	public boolean getIsHighRiskNerology() {
		return this.isHighRiskNerology;
	}

	public void setIsHighRiskNerology(boolean isHighRiskNerology) {
		this.isHighRiskNerology = isHighRiskNerology;
	}

	public boolean getIsHighRiskSurgery() {
		return this.isHighRiskSurgery;
	}

	public void setIsHighRiskSurgery(boolean isHighRiskSurgery) {
		this.isHighRiskSurgery = isHighRiskSurgery;
	}

	public boolean getIsHistoryFall() {
		return this.isHistoryFall;
	}

	public void setIsHistoryFall(boolean isHistoryFall) {
		this.isHistoryFall = isHistoryFall;
	}

	public boolean getIsGaintDependent() {
		return this.isGaintDependent;
	}

	public void setIsGaintDependent(boolean isGaintDependent) {
		this.isGaintDependent = isGaintDependent;
	}

	public boolean getIsMentalStatusDisoriented() {
		return this.isMentalStatusDisoriented;
	}

	public void setIsMentalStatusDisoriented(boolean isMentalStatusDisoriented) {
		this.isMentalStatusDisoriented = isMentalStatusDisoriented;
	}

	public Integer getTotalScore() {
		return this.totalScore;
	}

	public void setTotalScore(Integer totalScore) {
		this.totalScore = totalScore;
	}

	public boolean getIsBedScore() {
		return this.isBedScore;
	}

	public void setIsBedScore(boolean isBedScore) {
		this.isBedScore = isBedScore;
	}

	public String getRednessSkin() {
		return this.rednessSkin;
	}

	public void setRednessSkin(String rednessSkin) {
		this.rednessSkin = rednessSkin;
	}

	public String getCreatedBy() {
		return this.createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedDate() {
		return this.createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Date getCreatedTime() {
		return this.createdTime;
	}

	public void setCreatedTime(Date createdTime) {
		this.createdTime = createdTime;
	}

	public boolean getIsReligionNeed() {
		return this.isReligionNeed;
	}

	public void setIsReligionNeed(boolean isReligionNeed) {
		this.isReligionNeed = isReligionNeed;
	}

	public boolean getIsBladderNeed() {
		return this.isBladderNeed;
	}

	public void setIsBladderNeed(boolean isBladderNeed) {
		this.isBladderNeed = isBladderNeed;
	}

	public boolean getIsBowelNeed() {
		return this.isBowelNeed;
	}

	public void setIsBowelNeed(boolean isBowelNeed) {
		this.isBowelNeed = isBowelNeed;
	}

	public boolean getIsCradiac() {
		return this.isCradiac;
	}

	public void setIsCradiac(boolean isCradiac) {
		this.isCradiac = isCradiac;
	}

	public String getProcessName() {
		return processName;
	}

	public void setProcessName(String processName) {
		this.processName = processName;
	}

}