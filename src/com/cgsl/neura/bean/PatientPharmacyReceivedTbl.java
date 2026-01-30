package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientPharmacyReceivedTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientPharmacyReceivedTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long confirmedId;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterStoreTbl masterStoreTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String batchNo;
	private Integer orderedQuantity;
	private Integer confirmedQuantity;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	private Date expDate;

	// Constructors

	/** default constructor */
	public PatientPharmacyReceivedTbl() {
	}

	/** full constructor */
	public PatientPharmacyReceivedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterLocationTbl masterLocationTbl, MasterStoreTbl masterStoreTbl,
			PatientDetailsTbl patientDetailsTbl, String batchNo,
			Integer orderedQuantity, Integer confirmedQuantity,
			Date generatedDate, String generatedBy, Date generatedTime,
			Date expDate) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterStoreTbl = masterStoreTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.batchNo = batchNo;
		this.orderedQuantity = orderedQuantity;
		this.confirmedQuantity = confirmedQuantity;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
		this.expDate = expDate;
	}

	// Property accessors

	public Long getConfirmedId() {
		return this.confirmedId;
	}

	public void setConfirmedId(Long confirmedId) {
		this.confirmedId = confirmedId;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public Integer getOrderedQuantity() {
		return this.orderedQuantity;
	}

	public void setOrderedQuantity(Integer orderedQuantity) {
		this.orderedQuantity = orderedQuantity;
	}

	public Integer getConfirmedQuantity() {
		return this.confirmedQuantity;
	}

	public void setConfirmedQuantity(Integer confirmedQuantity) {
		this.confirmedQuantity = confirmedQuantity;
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

	public Date getExpDate() {
		return this.expDate;
	}

	public void setExpDate(Date expDate) {
		this.expDate = expDate;
	}

}