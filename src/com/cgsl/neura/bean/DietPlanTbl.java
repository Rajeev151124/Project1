package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * DietPlanTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DietPlanTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String dietPlanId;
	private MasterDietProfileTbl masterDietProfileTbl;
	private MasterBedTbl masterBedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterDietPreferenceTbl masterDietPreferenceTbl;
	private MasterDietModifierTbl masterDietModifierTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterDietTypeTbl masterDietTypeTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterWardTbl masterWardTbl;
	private PatientDiagnosisTbl patientDiagnosisTbl;
//	private String diagnosis;
	private String allergies;
	private Date fromDate;
	private Date toDate;
	private String modification;
	private String specialItem;
	private String others;
	private Short npo;
	private String generatedBy;
	private Set dietServicePlanMaterialTbls = new HashSet(0);
	private boolean updateFlag=false;
    private String calories="";
    private boolean patientDetailsStatus=true;
    private boolean bedStatus=false;
    private boolean episodeStatus=true;
    private boolean episodeOpenStatus = true;
    private boolean setNPOStatus=false;
    private boolean patientExist=false;
  
	/** default constructor */
	public DietPlanTbl() {
	}
	public boolean getUpdateFlag() {
		return updateFlag;
	}
	public void setUpdateFlag(boolean b) {
		updateFlag = b;
	}
	public String getDietPlanId() {
		return this.dietPlanId;
	}

	public void setDietPlanId(String dietPlanId) {
		this.dietPlanId = dietPlanId;
	}

	public MasterDietProfileTbl getMasterDietProfileTbl() {
		return this.masterDietProfileTbl;
	}

	public void setMasterDietProfileTbl(
			MasterDietProfileTbl masterDietProfileTbl) {
		this.masterDietProfileTbl = masterDietProfileTbl;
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

	public MasterDietModifierTbl getMasterDietModifierTbl() {
		return this.masterDietModifierTbl;
	}

	public void setMasterDietModifierTbl(
			MasterDietModifierTbl masterDietModifierTbl) {
		this.masterDietModifierTbl = masterDietModifierTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public MasterDietTypeTbl getMasterDietTypeTbl() {
		return this.masterDietTypeTbl;
	}

	public void setMasterDietTypeTbl(MasterDietTypeTbl masterDietTypeTbl) {
		this.masterDietTypeTbl = masterDietTypeTbl;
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

	public String getAllergies() {
		return allergies;
	}
	public void setAllergies(String allergies) {
		this.allergies = allergies;
	}
	public Date getFromDate() {
		return this.fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return this.toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	public String getModification() {
		return this.modification;
	}

	public void setModification(String modification) {
		this.modification = modification;
	}

	public String getSpecialItem() {
		return this.specialItem;
	}

	public void setSpecialItem(String specialItem) {
		this.specialItem = specialItem;
	}

	public String getOthers() {
		return this.others;
	}

	public void setOthers(String others) {
		this.others = others;
	}

	public Short getNpo() {
		return this.npo;
	}

	public void setNpo(Short npo) {
		this.npo = npo;
	}

	public Set getDietServicePlanMaterialTbls() {
		return this.dietServicePlanMaterialTbls;
	}

	public void setDietServicePlanMaterialTbls(Set dietServicePlanMaterialTbls) {
		this.dietServicePlanMaterialTbls = dietServicePlanMaterialTbls;
	}
	public String getCalories() {
		return calories;
	}
	public void setCalories(String calories) {
		this.calories = calories;
	}
	public boolean isPatientDetailsStatus() {
		return patientDetailsStatus;
	}
	public void setPatientDetailsStatus(boolean patientDetailsStatus) {
		this.patientDetailsStatus = patientDetailsStatus;
	}
	public boolean isBedStatus() {
		return bedStatus;
	}
	public void setBedStatus(boolean bedStatus) {
		this.bedStatus = bedStatus;
	}
	public boolean isEpisodeStatus() {
		return episodeStatus;
	}
	public void setEpisodeStatus(boolean episodeStatus) {
		this.episodeStatus = episodeStatus;
	}
	public boolean isEpisodeOpenStatus() {
		return episodeOpenStatus;
	}
	public void setEpisodeOpenStatus(boolean episodeOpenStatus) {
		this.episodeOpenStatus = episodeOpenStatus;
	}
	public boolean isSetNPOStatus() {
		return setNPOStatus;
	}
	public void setSetNPOStatus(boolean setNPOStatus) {
		this.setNPOStatus = setNPOStatus;
	}
	public boolean isPatientExist() {
		return patientExist;
	}
	public void setPatientExist(boolean patientExist) {
		this.patientExist = patientExist;
	}
	public PatientDiagnosisTbl getPatientDiagnosisTbl() {
		return patientDiagnosisTbl;
	}
	public void setPatientDiagnosisTbl(PatientDiagnosisTbl patientDiagnosisTbl) {
		this.patientDiagnosisTbl = patientDiagnosisTbl;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
}