package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * LaborCheckListTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class LaborCheckListTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String laborCheckListId;
	private MasterBedTbl masterBedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	/*private MasterWardTbl masterWardTbl;*/
	private EmpDetailsTbl empDetailsTblByConsultantId;
	private EmpDetailsTbl empDetailsTblByNurseId;
	private MasterNursingStationTbl masterNursingStationTbl;
	private boolean isIdBandOn;
	private boolean isAllergyBandOn;
	private boolean isNillPerOral;
	private boolean isBowelWashGiven;
	private boolean isPartPreparationDone;
	private boolean isTrueLaborPainsOccured;
	private boolean isImmunizationDone;
	private boolean isValuableRemoved;
	private String remarks;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public LaborCheckListTbl() {
	}



	public String getLaborCheckListId() {
		return this.laborCheckListId;
	}

	public void setLaborCheckListId(String laborCheckListId) {
		this.laborCheckListId = laborCheckListId;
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

	/*public MasterWardTbl getMasterWardTbl() {
		return this.masterWardTbl;
	}

	public void setMasterWardTbl(MasterWardTbl masterWardTbl) {
		this.masterWardTbl = masterWardTbl;
	}*/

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

	public boolean getIsIdBandOn() {
		return this.isIdBandOn;
	}

	public void setIsIdBandOn(boolean isIdBandOn) {
		this.isIdBandOn = isIdBandOn;
	}

	public boolean getIsAllergyBandOn() {
		return this.isAllergyBandOn;
	}

	public void setIsAllergyBandOn(boolean isAllergyBandOn) {
		this.isAllergyBandOn = isAllergyBandOn;
	}

	public boolean getIsNillPerOral() {
		return this.isNillPerOral;
	}

	public void setIsNillPerOral(boolean isNillPerOral) {
		this.isNillPerOral = isNillPerOral;
	}

	public boolean getIsBowelWashGiven() {
		return this.isBowelWashGiven;
	}

	public void setIsBowelWashGiven(boolean isBowelWashGiven) {
		this.isBowelWashGiven = isBowelWashGiven;
	}

	public boolean getIsPartPreparationDone() {
		return this.isPartPreparationDone;
	}

	public void setIsPartPreparationDone(boolean isPartPreparationDone) {
		this.isPartPreparationDone = isPartPreparationDone;
	}

	public boolean getIsTrueLaborPainsOccured() {
		return this.isTrueLaborPainsOccured;
	}

	public void setIsTrueLaborPainsOccured(boolean isTrueLaborPainsOccured) {
		this.isTrueLaborPainsOccured = isTrueLaborPainsOccured;
	}

	public boolean getIsImmunizationDone() {
		return this.isImmunizationDone;
	}

	public void setIsImmunizationDone(boolean isImmunizationDone) {
		this.isImmunizationDone = isImmunizationDone;
	}

	public boolean getIsValuableRemoved() {
		return this.isValuableRemoved;
	}

	public void setIsValuableRemoved(boolean isValuableRemoved) {
		this.isValuableRemoved = isValuableRemoved;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public MasterNursingStationTbl getMasterNursingStationTbl() {
		return masterNursingStationTbl;
	}
	public void setMasterNursingStationTbl(MasterNursingStationTbl masterNursingStationTbl) {
		this.masterNursingStationTbl = masterNursingStationTbl;
	}
}