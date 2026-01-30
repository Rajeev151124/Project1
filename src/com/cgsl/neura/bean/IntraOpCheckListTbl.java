package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * IntraOpCheckListTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IntraOpCheckListTbl extends ActionForm implements java.io.Serializable {

	// Fields
	private String intraOpCheckListId;
	private OtPoaTbl otPoaTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EmpDetailsTbl empDetailsTblByAnesthetistId;
	private EmpDetailsTbl empDetailsTblBySurgeonId;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private EmpDetailsTbl empDetailsTblByTechnicianId;
	private PatientDetailsTbl patientDetailsTbl;
	private EmpDetailsTbl empDetailsTblByNurseId;
	private Date operationStartTime;
	private Date operationEndTime;
	private boolean isAllergyBandOn;
	private boolean isBloodArranged;
	private boolean isConsentTaken;
	private boolean isBowelWashGiven;
	private boolean isIdBandOn;
	private boolean isInvestigationDone;
	private boolean isNpo;
	private boolean isPacDone;
	private boolean isPartPreparationDone;
	private boolean isPreOpMedicationGiven;
	private boolean isMedicalClearanceObtained;
	private boolean isSiteMarkingDone;
	private boolean isValuableRemoved;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date operationDate;
	
	// Constructors

	/** default constructor */
	public IntraOpCheckListTbl() {
	}

	/** full constructor */
	public IntraOpCheckListTbl(OtPoaTbl otPoaTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			EmpDetailsTbl empDetailsTblByAnesthetistId,
			EmpDetailsTbl empDetailsTblBySurgeonId,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			EmpDetailsTbl empDetailsTblByTechnicianId,
			PatientDetailsTbl patientDetailsTbl,
			EmpDetailsTbl empDetailsTblByNurseId, 
			Date operationStartTime, Date operationEndTime,
			boolean isAllergyBandOn, boolean isBloodArranged, boolean isConsentTaken,
			boolean isBowelWashGiven, boolean isIdBandOn, boolean isInvestigationDone,
			boolean isNpo, boolean isPacDone, boolean isPartPreparationDone,
			boolean isPreOpMedicationGiven, boolean isMedicalClearanceObtained,
			boolean isSiteMarkingDone, boolean isValuableRemoved, String generatedBy,
			Date generatedDate, Date generatedTime, Date operationDate) {
		this.otPoaTbl = otPoaTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.empDetailsTblByAnesthetistId = empDetailsTblByAnesthetistId;
		this.empDetailsTblBySurgeonId = empDetailsTblBySurgeonId;
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.empDetailsTblByTechnicianId = empDetailsTblByTechnicianId;
		this.patientDetailsTbl = patientDetailsTbl;
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
		this.operationStartTime = operationStartTime;
		this.operationEndTime = operationEndTime;
		this.isAllergyBandOn = isAllergyBandOn;
		this.isBloodArranged = isBloodArranged;
		this.isConsentTaken = isConsentTaken;
		this.isBowelWashGiven = isBowelWashGiven;
		this.isIdBandOn = isIdBandOn;
		this.isInvestigationDone = isInvestigationDone;
		this.isNpo = isNpo;
		this.isPacDone = isPacDone;
		this.isPartPreparationDone = isPartPreparationDone;
		this.isPreOpMedicationGiven = isPreOpMedicationGiven;
		this.isMedicalClearanceObtained = isMedicalClearanceObtained;
		this.isSiteMarkingDone = isSiteMarkingDone;
		this.isValuableRemoved = isValuableRemoved;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.operationDate = operationDate;
	}

	// Property accessors

	public String getIntraOpCheckListId() {
		return this.intraOpCheckListId;
	}

	public void setIntraOpCheckListId(String intraOpCheckListId) {
		this.intraOpCheckListId = intraOpCheckListId;
	}

	public OtPoaTbl getOtPoaTbl() {
		return this.otPoaTbl;
	}

	public void setOtPoaTbl(OtPoaTbl otPoaTbl) {
		this.otPoaTbl = otPoaTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByAnesthetistId() {
		return this.empDetailsTblByAnesthetistId;
	}

	public void setEmpDetailsTblByAnesthetistId(
			EmpDetailsTbl empDetailsTblByAnesthetistId) {
		this.empDetailsTblByAnesthetistId = empDetailsTblByAnesthetistId;
	}

	public EmpDetailsTbl getEmpDetailsTblBySurgeonId() {
		return this.empDetailsTblBySurgeonId;
	}

	public void setEmpDetailsTblBySurgeonId(
			EmpDetailsTbl empDetailsTblBySurgeonId) {
		this.empDetailsTblBySurgeonId = empDetailsTblBySurgeonId;
	}

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByTechnicianId() {
		return this.empDetailsTblByTechnicianId;
	}

	public void setEmpDetailsTblByTechnicianId(
			EmpDetailsTbl empDetailsTblByTechnicianId) {
		this.empDetailsTblByTechnicianId = empDetailsTblByTechnicianId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByNurseId() {
		return this.empDetailsTblByNurseId;
	}

	public void setEmpDetailsTblByNurseId(EmpDetailsTbl empDetailsTblByNurseId) {
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
	}

	public Date getOperationStartTime() {
		return operationStartTime;
	}

	public void setOperationStartTime(Date operationStartTime) {
		this.operationStartTime = operationStartTime;
	}

	public Date getOperationEndTime() {
		return operationEndTime;
	}

	public void setOperationEndTime(Date operationEndTime) {
		this.operationEndTime = operationEndTime;
	}

	public boolean isIsAllergyBandOn() {
		return isAllergyBandOn;
	}

	public void setIsAllergyBandOn(boolean isAllergyBandOn) {
		this.isAllergyBandOn = isAllergyBandOn;
	}

	public boolean isIsBloodArranged() {
		return isBloodArranged;
	}

	public void setIsBloodArranged(boolean isBloodArranged) {
		this.isBloodArranged = isBloodArranged;
	}

	public boolean isIsConsentTaken() {
		return isConsentTaken;
	}

	public void setIsConsentTaken(boolean isConsentTaken) {
		this.isConsentTaken = isConsentTaken;
	}

	public boolean isIsBowelWashGiven() {
		return isBowelWashGiven;
	}

	public void setIsBowelWashGiven(boolean isBowelWashGiven) {
		this.isBowelWashGiven = isBowelWashGiven;
	}

	public boolean isIsIdBandOn() {
		return isIdBandOn;
	}

	public void setIsIdBandOn(boolean isIdBandOn) {
		this.isIdBandOn = isIdBandOn;
	}

	public boolean isIsInvestigationDone() {
		return isInvestigationDone;
	}

	public void setIsInvestigationDone(boolean isInvestigationDone) {
		this.isInvestigationDone = isInvestigationDone;
	}

	public boolean isIsNpo() {
		return isNpo;
	}

	public void setIsNpo(boolean isNpo) {
		this.isNpo = isNpo;
	}

	public boolean isIsPacDone() {
		return isPacDone;
	}

	public void setIsPacDone(boolean isPacDone) {
		this.isPacDone = isPacDone;
	}

	public boolean isIsPartPreparationDone() {
		return isPartPreparationDone;
	}

	public void setIsPartPreparationDone(boolean isPartPreparationDone) {
		this.isPartPreparationDone = isPartPreparationDone;
	}

	public boolean isIsPreOpMedicationGiven() {
		return isPreOpMedicationGiven;
	}

	public void setIsPreOpMedicationGiven(boolean isPreOpMedicationGiven) {
		this.isPreOpMedicationGiven = isPreOpMedicationGiven;
	}

	public boolean isIsMedicalClearanceObtained() {
		return isMedicalClearanceObtained;
	}

	public void setIsMedicalClearanceObtained(boolean isMedicalClearanceObtained) {
		this.isMedicalClearanceObtained = isMedicalClearanceObtained;
	}

	public boolean isIsSiteMarkingDone() {
		return isSiteMarkingDone;
	}

	public void setIsSiteMarkingDone(boolean isSiteMarkingDone) {
		this.isSiteMarkingDone = isSiteMarkingDone;
	}

	public boolean isIsValuableRemoved() {
		return isValuableRemoved;
	}

	public void setIsValuableRemoved(boolean isValuableRemoved) {
		this.isValuableRemoved = isValuableRemoved;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}		

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getOperationDate() {
		return operationDate;
	}

	public void setOperationDate(Date operationDate) {
		this.operationDate = operationDate;
	}

}