package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * AtidhiTransferRoomTbl entity. @author MyEclipse Persistence Tools
 */

public class AtidhiTransferRoomTbl extends ActionForm{

	// Fields

	private Long transferingId;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterBedTbl masterBedTbl;
	private AtidhiBookRoomTbl atidhiBookRoomTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterRateTypeTbl masterRateTypeTbl;
	private MasterBedManagementReasonTbl masterBedManagementReasonTbl;
	private Date dateFrom;
	private Date dateTo;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Double currentRoomCharge;
	private Double previousRoomCharge;

	

	// Property accessors

	public Long getTransferingId() {
		return this.transferingId;
	}

	public void setTransferingId(Long transferingId) {
		this.transferingId = transferingId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterBedTbl getMasterBedTbl() {
		return this.masterBedTbl;
	}

	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
	}

	public AtidhiBookRoomTbl getAtidhiBookRoomTbl() {
		return this.atidhiBookRoomTbl;
	}

	public void setAtidhiBookRoomTbl(AtidhiBookRoomTbl atidhiBookRoomTbl) {
		this.atidhiBookRoomTbl = atidhiBookRoomTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return this.masterRateTypeTbl;
	}

	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
	}

	public MasterBedManagementReasonTbl getMasterBedManagementReasonTbl() {
		return masterBedManagementReasonTbl;
	}

	public void setMasterBedManagementReasonTbl(
			MasterBedManagementReasonTbl masterBedManagementReasonTbl) {
		this.masterBedManagementReasonTbl = masterBedManagementReasonTbl;
	}

	public Date getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(Date dateFrom) {
		this.dateFrom = dateFrom;
	}

	public Date getDateTo() {
		return dateTo;
	}

	public void setDateTo(Date dateTo) {
		this.dateTo = dateTo;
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

	public Double getCurrentRoomCharge() {
		return this.currentRoomCharge;
	}

	public void setCurrentRoomCharge(Double currentRoomCharge) {
		this.currentRoomCharge = currentRoomCharge;
	}

	public Double getPreviousRoomCharge() {
		return this.previousRoomCharge;
	}

	public void setPreviousRoomCharge(Double previousRoomCharge) {
		this.previousRoomCharge = previousRoomCharge;
	}

}