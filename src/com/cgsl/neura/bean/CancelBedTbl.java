package com.cgsl.neura.bean;

import java.util.Date;

/**
 * CancelBedTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CancelBedTbl implements java.io.Serializable {

	// Fields

	private String cancelingId;
	private MasterBedManagementReasonTbl masterBedManagementReasonTbl;
	private EmpDetailsTbl empDetailsTbl;
	private MasterBedTbl masterBedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterWardTbl masterWardTbl;
	private String bookingId;
	private Date dateFrom;
	private Date dateTo;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String bookingGeneratedBy;
	private Date bookedDate;
	private String waitingGeneratedBy;
	private Date waitingDate;
	private String waitingId;

	// Constructors

	/** default constructor */
	public CancelBedTbl() {
	}

	/** minimal constructor */
	public CancelBedTbl(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	/** full constructor */
	public CancelBedTbl(
			MasterBedManagementReasonTbl masterBedManagementReasonTbl,
			EmpDetailsTbl empDetailsTbl, MasterBedTbl masterBedTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterDepartmentTbl masterDepartmentTbl,
			PatientDetailsTbl patientDetailsTbl, MasterWardTbl masterWardTbl,
			String bookingId, Date dateFrom, Date dateTo, String generatedBy,
			Date generatedDate, Date generatedTime, String waitingId) {
		this.masterBedManagementReasonTbl = masterBedManagementReasonTbl;
		this.empDetailsTbl = empDetailsTbl;
		this.masterBedTbl = masterBedTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.masterWardTbl = masterWardTbl;
		this.bookingId = bookingId;
		this.dateFrom = dateFrom;
		this.dateTo = dateTo;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.waitingId = waitingId;
	}

	// Property accessors

	public String getCancelingId() {
		return this.cancelingId;
	}

	public void setCancelingId(String cancelingId) {
		this.cancelingId = cancelingId;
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

	public String getBookingId() {
		return this.bookingId;
	}

	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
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

	public String getBookingGeneratedBy() {
		return bookingGeneratedBy;
	}

	public void setBookingGeneratedBy(String bookingGeneratedBy) {
		this.bookingGeneratedBy = bookingGeneratedBy;
	}

	public Date getBookedDate() {
		return bookedDate;
	}

	public void setBookedDate(Date bookedDate) {
		this.bookedDate = bookedDate;
	}

	public String getWaitingGeneratedBy() {
		return waitingGeneratedBy;
	}

	public void setWaitingGeneratedBy(String waitingGeneratedBy) {
		this.waitingGeneratedBy = waitingGeneratedBy;
	}

	public Date getWaitingDate() {
		return waitingDate;
	}

	public void setWaitingDate(Date waitingDate) {
		this.waitingDate = waitingDate;
	}

	public String getWaitingId() {
		return this.waitingId;
	}

	public void setWaitingId(String waitingId) {
		this.waitingId = waitingId;
	}

}