package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * DischargeCheckListTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DischargeCheckListTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String dischargeCheckListId;
	private MasterBedTbl masterBedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterWardTbl masterWardTbl;
	private EmpDetailsTbl empDetailsTblByNurseId;
	private EmpDetailsTbl empDetailsTblByConsultantId;
	private Date dischargeDate;
	private String createdBy;
	private Date createdDate;
	private Date createdTime;
	public boolean isUpdate=false;
	public boolean isDeath=true;
	public boolean alive;
	public boolean fetch;
	
	private String isDeathCertificateHandover;	
	private String isIdBandRemoved;
	private String isAllergyBandRemoved;
	private String isInvasiveRemoved;
	private String isDischargeSummaryHandover;
	private String isInvestigationHandover;
	private String isValuableReturned;
	private String isDeathSummaryHandover;
	private String isFollowUpVisits;
	private String isEmergencyContactNo;
	private String isFollowUpTreatment;
	private String isDischargeSummaryExplained;
	private String isExplainedMedDoseFreq;
	private String isWoundDrainsRemoved;
	private String isUrinaryCatheterRemoved;
	private String isElectrodesRemoved;
	private String isPlasterMarksRemoved;
	private String isDressingRemovedChanged;
	private String isExplainedWoundDressing;
	private String isExplainedSafetyMeasures;
	private String isMedEquipEducationGiven;
	private String isExplainedRehabilitation;
	private String isTakeHomeMedicationExpl;
	private String isHandedOverCd;
	private String isPharmacyReturns;
	private String othersSpecify;
	private String remarks;
	private Byte checkOut;
	// Constructors

	private String dischargeStatus="";
	private String dischargeType="";
	private String roomName="";
	private String nursingStationName="";
	private String updatedBy;
	private Date updatedDate; 
	/** default constructor */
	public DischargeCheckListTbl() {
	}

	// Property accessors
	public String getDischargeCheckListId() {
		return this.dischargeCheckListId;
	}

	public void setDischargeCheckListId(String dischargeCheckListId) {
		this.dischargeCheckListId = dischargeCheckListId;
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

	public MasterWardTbl getMasterWardTbl() {
		return this.masterWardTbl;
	}

	public void setMasterWardTbl(MasterWardTbl masterWardTbl) {
		this.masterWardTbl = masterWardTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByNurseId() {
		return this.empDetailsTblByNurseId;
	}

	public void setEmpDetailsTblByNurseId(EmpDetailsTbl empDetailsTblByNurseId) {
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
	}

	public EmpDetailsTbl getEmpDetailsTblByConsultantId() {
		return this.empDetailsTblByConsultantId;
	}

	public void setEmpDetailsTblByConsultantId(
			EmpDetailsTbl empDetailsTblByConsultantId) {
		this.empDetailsTblByConsultantId = empDetailsTblByConsultantId;
	}

	public Date getDischargeDate() {
		return this.dischargeDate;
	}

	public void setDischargeDate(Date dischargeDate) {
		this.dischargeDate = dischargeDate;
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

	public boolean IsIsUpdate() {
		return isUpdate;
	}

	public void setIsUpdate(boolean isUpdate) {
		this.isUpdate = isUpdate;
	}

	public boolean isIsDeath() {
		return isDeath;
	}

	public void setIsDeath(boolean isDeath) {
		this.isDeath = isDeath;
	}

	public boolean isIsAlive() {
		return alive;
	}

	public void setIsAlive(boolean alive) {
		this.alive = alive;
	}

	public boolean isIsFetch() {
		return fetch;
	}

	public void setIsFetch(boolean fetch) {
		this.fetch = fetch;
	}

	public String getDischargeStatus() {
		return dischargeStatus;
	}

	public void setDischargeStatus(String dischargeStatus) {
		this.dischargeStatus = dischargeStatus;
	}

	public String getRoomName() {
		return roomName;
	}

	public void setRoomName(String roomName) {
		this.roomName = roomName;
	}

	public String getNursingStationName() {
		return nursingStationName;
	}

	public void setNursingStationName(String nursingStationName) {
		this.nursingStationName = nursingStationName;
	}



	public String getIsDeathCertificateHandover() {
		return isDeathCertificateHandover;
	}



	public void setIsDeathCertificateHandover(String isDeathCertificateHandover) {
		this.isDeathCertificateHandover = isDeathCertificateHandover;
	}



	public String getIsIdBandRemoved() {
		return isIdBandRemoved;
	}



	public void setIsIdBandRemoved(String isIdBandRemoved) {
		this.isIdBandRemoved = isIdBandRemoved;
	}



	public String getIsAllergyBandRemoved() {
		return isAllergyBandRemoved;
	}



	public void setIsAllergyBandRemoved(String isAllergyBandRemoved) {
		this.isAllergyBandRemoved = isAllergyBandRemoved;
	}



	public String getIsInvasiveRemoved() {
		return isInvasiveRemoved;
	}



	public void setIsInvasiveRemoved(String isInvasiveRemoved) {
		this.isInvasiveRemoved = isInvasiveRemoved;
	}



	public String getIsDischargeSummaryHandover() {
		return isDischargeSummaryHandover;
	}



	public void setIsDischargeSummaryHandover(String isDischargeSummaryHandover) {
		this.isDischargeSummaryHandover = isDischargeSummaryHandover;
	}



	public String getIsInvestigationHandover() {
		return isInvestigationHandover;
	}



	public void setIsInvestigationHandover(String isInvestigationHandover) {
		this.isInvestigationHandover = isInvestigationHandover;
	}



	public String getIsValuableReturned() {
		return isValuableReturned;
	}



	public void setIsValuableReturned(String isValuableReturned) {
		this.isValuableReturned = isValuableReturned;
	}



	public String getIsDeathSummaryHandover() {
		return isDeathSummaryHandover;
	}



	public void setIsDeathSummaryHandover(String isDeathSummaryHandover) {
		this.isDeathSummaryHandover = isDeathSummaryHandover;
	}



	public String getIsFollowUpVisits() {
		return isFollowUpVisits;
	}



	public void setIsFollowUpVisits(String isFollowUpVisits) {
		this.isFollowUpVisits = isFollowUpVisits;
	}



	public String getIsEmergencyContactNo() {
		return isEmergencyContactNo;
	}



	public void setIsEmergencyContactNo(String isEmergencyContactNo) {
		this.isEmergencyContactNo = isEmergencyContactNo;
	}



	public String getIsFollowUpTreatment() {
		return isFollowUpTreatment;
	}



	public void setIsFollowUpTreatment(String isFollowUpTreatment) {
		this.isFollowUpTreatment = isFollowUpTreatment;
	}



	public String getIsDischargeSummaryExplained() {
		return isDischargeSummaryExplained;
	}



	public void setIsDischargeSummaryExplained(String isDischargeSummaryExplained) {
		this.isDischargeSummaryExplained = isDischargeSummaryExplained;
	}



	public String getIsExplainedMedDoseFreq() {
		return isExplainedMedDoseFreq;
	}



	public void setIsExplainedMedDoseFreq(String isExplainedMedDoseFreq) {
		this.isExplainedMedDoseFreq = isExplainedMedDoseFreq;
	}



	public String getIsWoundDrainsRemoved() {
		return isWoundDrainsRemoved;
	}



	public void setIsWoundDrainsRemoved(String isWoundDrainsRemoved) {
		this.isWoundDrainsRemoved = isWoundDrainsRemoved;
	}



	public String getIsUrinaryCatheterRemoved() {
		return isUrinaryCatheterRemoved;
	}



	public void setIsUrinaryCatheterRemoved(String isUrinaryCatheterRemoved) {
		this.isUrinaryCatheterRemoved = isUrinaryCatheterRemoved;
	}



	public String getIsElectrodesRemoved() {
		return isElectrodesRemoved;
	}



	public void setIsElectrodesRemoved(String isElectrodesRemoved) {
		this.isElectrodesRemoved = isElectrodesRemoved;
	}



	public String getIsPlasterMarksRemoved() {
		return isPlasterMarksRemoved;
	}



	public void setIsPlasterMarksRemoved(String isPlasterMarksRemoved) {
		this.isPlasterMarksRemoved = isPlasterMarksRemoved;
	}



	public String getIsDressingRemovedChanged() {
		return isDressingRemovedChanged;
	}



	public void setIsDressingRemovedChanged(String isDressingRemovedChanged) {
		this.isDressingRemovedChanged = isDressingRemovedChanged;
	}



	public String getIsExplainedWoundDressing() {
		return isExplainedWoundDressing;
	}



	public void setIsExplainedWoundDressing(String isExplainedWoundDressing) {
		this.isExplainedWoundDressing = isExplainedWoundDressing;
	}



	public String getIsExplainedSafetyMeasures() {
		return isExplainedSafetyMeasures;
	}



	public void setIsExplainedSafetyMeasures(String isExplainedSafetyMeasures) {
		this.isExplainedSafetyMeasures = isExplainedSafetyMeasures;
	}



	public String getIsMedEquipEducationGiven() {
		return isMedEquipEducationGiven;
	}



	public void setIsMedEquipEducationGiven(String isMedEquipEducationGiven) {
		this.isMedEquipEducationGiven = isMedEquipEducationGiven;
	}



	public String getIsExplainedRehabilitation() {
		return isExplainedRehabilitation;
	}



	public void setIsExplainedRehabilitation(String isExplainedRehabilitation) {
		this.isExplainedRehabilitation = isExplainedRehabilitation;
	}



	public String getIsTakeHomeMedicationExpl() {
		return isTakeHomeMedicationExpl;
	}



	public void setIsTakeHomeMedicationExpl(String isTakeHomeMedicationExpl) {
		this.isTakeHomeMedicationExpl = isTakeHomeMedicationExpl;
	}



	public String getIsHandedOverCd() {
		return isHandedOverCd;
	}



	public void setIsHandedOverCd(String isHandedOverCd) {
		this.isHandedOverCd = isHandedOverCd;
	}



	public String getIsPharmacyReturns() {
		return isPharmacyReturns;
	}



	public void setIsPharmacyReturns(String isPharmacyReturns) {
		this.isPharmacyReturns = isPharmacyReturns;
	}



	public String getOthersSpecify() {
		return othersSpecify;
	}



	public void setOthersSpecify(String othersSpecify) {
		this.othersSpecify = othersSpecify;
	}



	public String getRemarks() {
		return remarks;
	}



	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}



	public Byte getCheckOut() {
		return checkOut;
	}



	public void setCheckOut(Byte checkOut) {
		this.checkOut = checkOut;
	}
	
	public String getUpdatedBy() {
		return updatedBy;
	}



	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}



	public Date getUpdatedDate() {
		return updatedDate;
	}



	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getDischargeType() {
		return dischargeType;
	}

	public void setDischargeType(String dischargeType) {
		this.dischargeType = dischargeType;
	}

	
	
}