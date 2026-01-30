package com.cgsl.neura.bean;

import java.util.Date;

/**
 * CostComponentTransactionTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CostComponentTransactionTbl implements java.io.Serializable {

	// Fields

	private Integer costTransactionId;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
	private Double costPrice;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	private Integer confirmedQuantity;

	// Constructors

	/** default constructor */
	public CostComponentTransactionTbl() {
	}

	/** minimal constructor */
	public CostComponentTransactionTbl(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	/** full constructor */
	public CostComponentTransactionTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl,
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl,
			MasterDepartmentTbl masterDepartmentTbl,
			PatientDetailsTbl patientDetailsTbl,
			MasterGlAccountTbl masterGlAccountTbl, Double costPrice,
			Date generatedDate, String generatedBy, Date generatedTime,
			Integer confirmedQuantity) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.masterGlAccountTbl = masterGlAccountTbl;
		this.costPrice = costPrice;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
		this.confirmedQuantity = confirmedQuantity;
	}

	// Property accessors

	public Integer getCostTransactionId() {
		return this.costTransactionId;
	}

	public void setCostTransactionId(Integer costTransactionId) {
		this.costTransactionId = costTransactionId;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterServiceMaterialGroupTbl getMasterServiceMaterialGroupTbl() {
		return this.masterServiceMaterialGroupTbl;
	}

	public void setMasterServiceMaterialGroupTbl(
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl) {
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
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

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	public Double getCostPrice() {
		return this.costPrice;
	}

	public void setCostPrice(Double costPrice) {
		this.costPrice = costPrice;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Integer getConfirmedQuantity() {
		return this.confirmedQuantity;
	}

	public void setConfirmedQuantity(Integer confirmedQuantity) {
		this.confirmedQuantity = confirmedQuantity;
	}

}