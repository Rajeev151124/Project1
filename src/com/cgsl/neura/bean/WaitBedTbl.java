package com.cgsl.neura.bean;

import java.util.Date;

/**
 * WaitBedTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class WaitBedTbl implements java.io.Serializable {

	// Fields

	private String waitingId;
	private EmpDetailsTbl empDetailsTbl;
	private MasterBedTbl masterBedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterPriorityTbl masterPriorityTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterWardTbl masterWardTbl;
	private Date dateFrom;
	private Date dateTo;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public WaitBedTbl() {
	}

	/** minimal constructor */
	public WaitBedTbl(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	/** full constructor */
	public WaitBedTbl(EmpDetailsTbl empDetailsTbl, MasterBedTbl masterBedTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterDepartmentTbl masterDepartmentTbl,
			MasterPriorityTbl masterPriorityTbl,
			PatientDetailsTbl patientDetailsTbl, MasterWardTbl masterWardTbl,
			Date dateFrom, Date dateTo, String generatedBy, Date generatedDate,
			Date generatedTime) {
		this.empDetailsTbl = empDetailsTbl;
		this.masterBedTbl = masterBedTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.masterPriorityTbl = masterPriorityTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.masterWardTbl = masterWardTbl;
		this.dateFrom = dateFrom;
		this.dateTo = dateTo;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public String getWaitingId() {
		return this.waitingId;
	}

	public void setWaitingId(String waitingId) {
		this.waitingId = waitingId;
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

	public MasterPriorityTbl getMasterPriorityTbl() {
		return this.masterPriorityTbl;
	}

	public void setMasterPriorityTbl(MasterPriorityTbl masterPriorityTbl) {
		this.masterPriorityTbl = masterPriorityTbl;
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

}