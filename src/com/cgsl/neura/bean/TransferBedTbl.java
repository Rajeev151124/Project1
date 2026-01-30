package com.cgsl.neura.bean;

import java.util.Date;

/**
 * TransferBedTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class TransferBedTbl implements java.io.Serializable {

	// Fields

	private String transferingId;
	private MasterBedManagementReasonTbl masterBedManagementReasonTbl;
	private EmpDetailsTbl empDetailsTbl;
	private MasterBedTbl masterBedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private BookBedTbl bookBedTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private Date dateFrom;
	private Date dateTo;
	private MasterWardTbl masterWardTbl;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private MasterBedTbl fromBedId;

	public MasterBedTbl getFromBedId() {
		return fromBedId;
	}

	public void setFromBedId(MasterBedTbl fromBedId) {
		this.fromBedId = fromBedId;
	}

	//Aswini Added
	private MasterNursingStationTbl masterNursingStationTbl;
	// Constructors

	/** default constructor */
	public TransferBedTbl() {
	}

	/** minimal constructor */
	public TransferBedTbl(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	/** full constructor */
	public TransferBedTbl(
			MasterBedManagementReasonTbl masterBedManagementReasonTbl,
			EmpDetailsTbl empDetailsTbl, MasterBedTbl masterBedTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterDepartmentTbl masterDepartmentTbl, BookBedTbl bookBedTbl,
			PatientDetailsTbl patientDetailsTbl, Date dateFrom, Date dateTo,
			MasterWardTbl masterWardTbl, String generatedBy, Date generatedDate,
			Date generatedTime) {
		this.masterBedManagementReasonTbl = masterBedManagementReasonTbl;
		this.empDetailsTbl = empDetailsTbl;
		this.masterBedTbl = masterBedTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.bookBedTbl = bookBedTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.dateFrom = dateFrom;
		this.dateTo = dateTo;
		this.masterWardTbl = masterWardTbl;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public String getTransferingId() {
		return this.transferingId;
	}

	public void setTransferingId(String transferingId) {
		this.transferingId = transferingId;
	}

	public MasterBedManagementReasonTbl getMasterBedManagementReasonTbl() {
		return this.masterBedManagementReasonTbl;
	}

	public void setMasterBedManagementReasonTbl(
			MasterBedManagementReasonTbl masterBedManagementReasonTbl) {
		this.masterBedManagementReasonTbl = masterBedManagementReasonTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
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

	public BookBedTbl getBookBedTbl() {
		return this.bookBedTbl;
	}

	public void setBookBedTbl(BookBedTbl bookBedTbl) {
		this.bookBedTbl = bookBedTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public Date getDateFrom() {
		return this.dateFrom;
	}

	public void setDateFrom(Date dateFrom) {
		this.dateFrom = dateFrom;
	}

	public Date getDateTo() {
		return this.dateTo;
	}

	public void setDateTo(Date dateTo) {
		this.dateTo = dateTo;
	}

	public MasterWardTbl getMasterWardTbl() {
		return masterWardTbl;
	}

	public void setMasterWardTbl(MasterWardTbl masterWardTbl) {
		this.masterWardTbl = masterWardTbl;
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

	public void setMasterNursingStationTbl(
			MasterNursingStationTbl masterNursingStationTbl) {
		this.masterNursingStationTbl = masterNursingStationTbl;
	}

}