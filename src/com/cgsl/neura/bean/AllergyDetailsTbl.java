package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * AllergyDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AllergyDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	//private AllergyDetailsTblId id;
	
	private Integer itemId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterAllergenTbl masterAllergenTbl;
	private MasterAllergyReactionsTbl masterAllergyReactionsTbl;
	private MasterAllergyCategoryTbl masterAllergyCategoryTbl;
	private MasterMoleculeTbl masterMoleculeTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	
	private MasterLocationTbl masterLocationTbl;
	
	private String status;
	private Date recordedDate;
	private String recordedTime;
	private String recordedBy;
	private String isDischargePrint;
	private String allergenRemarks;
	private String allergyReactionRemarks;
	private String allergyCategoryRemarks;
	private String remarks;
	// Constructors

	/** default constructor */
	public AllergyDetailsTbl() {
	}

	/** minimal constructor */
	

	/** full constructor */
	

	// Property accessors

	

	

	public MasterAllergenTbl getMasterAllergenTbl() {
		return this.masterAllergenTbl;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public void setMasterAllergenTbl(MasterAllergenTbl masterAllergenTbl) {
		this.masterAllergenTbl = masterAllergenTbl;
	}

	public MasterAllergyReactionsTbl getMasterAllergyReactionsTbl() {
		return this.masterAllergyReactionsTbl;
	}

	public void setMasterAllergyReactionsTbl(
			MasterAllergyReactionsTbl masterAllergyReactionsTbl) {
		this.masterAllergyReactionsTbl = masterAllergyReactionsTbl;
	}

	public MasterAllergyCategoryTbl getMasterAllergyCategoryTbl() {
		return this.masterAllergyCategoryTbl;
	}

	public void setMasterAllergyCategoryTbl(
			MasterAllergyCategoryTbl masterAllergyCategoryTbl) {
		this.masterAllergyCategoryTbl = masterAllergyCategoryTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getRecordedDate() {
		return this.recordedDate;
	}

	public void setRecordedDate(Date recordedDate) {
		this.recordedDate = recordedDate;
	}

	public String getRecordedTime() {
		return this.recordedTime;
	}

	public void setRecordedTime(String recordedTime) {
		this.recordedTime = recordedTime;
	}

	public String getRecordedBy() {
		return this.recordedBy;
	}

	public void setRecordedBy(String recordedBy) {
		this.recordedBy = recordedBy;
	}

	public Integer getItemId() {
		return itemId;
	}

	public void setItemId(Integer itemId) {
		this.itemId = itemId;
	}
	
	

	public String getIsDischargePrint() {
		return isDischargePrint;
	}

	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getAllergenRemarks() {
		return allergenRemarks;
	}

	public void setAllergenRemarks(String allergenRemarks) {
		this.allergenRemarks = allergenRemarks;
	}

	public String getAllergyReactionRemarks() {
		return allergyReactionRemarks;
	}

	public void setAllergyReactionRemarks(String allergyReactionRemarks) {
		this.allergyReactionRemarks = allergyReactionRemarks;
	}

	public String getAllergyCategoryRemarks() {
		return allergyCategoryRemarks;
	}

	public void setAllergyCategoryRemarks(String allergyCategoryRemarks) {
		this.allergyCategoryRemarks = allergyCategoryRemarks;
	}

	public MasterMoleculeTbl getMasterMoleculeTbl() {
		return masterMoleculeTbl;
	}

	public void setMasterMoleculeTbl(MasterMoleculeTbl masterMoleculeTbl) {
		this.masterMoleculeTbl = masterMoleculeTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
	
	

	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	
	
	
	
	
}