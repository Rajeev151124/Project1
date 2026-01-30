package com.cgsl.neura.bean;

import java.util.Date;

/**
 * MedicalAdmissionRecordTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MedicalAdmissionRecordTbl implements java.io.Serializable {

	// Fields

	private Integer marId;
	private UserProfilesTbl userProfilesTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private String dilution;
	private String slotTime;
	private String actualSlotTime;
	private String drugAction;
	private String verifiedBy;
	private String remarks;
	private String remarksTime;
	private Date generatedDate;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public MedicalAdmissionRecordTbl() {
	}

	/** minimal constructor */
	public MedicalAdmissionRecordTbl(Integer marId) {
		this.marId = marId;
	}

	/** full constructor */
	public MedicalAdmissionRecordTbl(Integer marId,
			UserProfilesTbl userProfilesTbl,
			String dilution, String slotTime, String drugAction,
			String verifiedBy, String remarks, String remarksTime,
			Date generatedDate, Date generatedTime) {
		this.marId = marId;
		this.userProfilesTbl = userProfilesTbl;
		this.dilution = dilution;
		this.slotTime = slotTime;
		this.drugAction = drugAction;
		this.verifiedBy = verifiedBy;
		this.remarks = remarks;
		this.remarksTime = remarksTime;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public Integer getMarId() {
		return this.marId;
	}

	public void setMarId(Integer marId) {
		this.marId = marId;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return this.userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public String getDilution() {
		return this.dilution;
	}

	public void setDilution(String dilution) {
		this.dilution = dilution;
	}

	public String getSlotTime() {
		return this.slotTime;
	}

	public void setSlotTime(String slotTime) {
		this.slotTime = slotTime;
	}

	public String getActualSlotTime() {
		return actualSlotTime;
	}

	public void setActualSlotTime(String actualSlotTime) {
		this.actualSlotTime = actualSlotTime;
	}

	public String getDrugAction() {
		return this.drugAction;
	}

	public void setDrugAction(String drugAction) {
		this.drugAction = drugAction;
	}

	public String getVerifiedBy() {
		return this.verifiedBy;
	}

	public void setVerifiedBy(String verifiedBy) {
		this.verifiedBy = verifiedBy;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getRemarksTime() {
		return this.remarksTime;
	}

	public void setRemarksTime(String remarksTime) {
		this.remarksTime = remarksTime;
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

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}
	
}