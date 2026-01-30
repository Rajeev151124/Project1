package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientSurgicalHistoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientSurgicalHistoryTbl extends ActionForm implements java.io.Serializable  {

	// Fields

	private Integer id;
	private MasterPastMedicalSurgicalHistoryTbl masterPastMedicalSurgicalHistoryTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String processId;
	private String description;
	private String historyType;
	private Date startDate;
	private Date startTime;
	private Date endDate;
	private Date endTime;
	private String captureFrom;
	private Date generatedDate;
	private String generatedBy;
	private String isDischargePrint;
	private String signOff;

	
	// Property accessors

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public MasterPastMedicalSurgicalHistoryTbl getMasterPastMedicalSurgicalHistoryTbl() {
		return this.masterPastMedicalSurgicalHistoryTbl;
	}

	public void setMasterPastMedicalSurgicalHistoryTbl(
			MasterPastMedicalSurgicalHistoryTbl masterPastMedicalSurgicalHistoryTbl) {
		this.masterPastMedicalSurgicalHistoryTbl = masterPastMedicalSurgicalHistoryTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public TurnAroundConsTbl getTurnAroundConsTbl() {
		return turnAroundConsTbl;
	}

	public void setTurnAroundConsTbl(TurnAroundConsTbl turnAroundConsTbl) {
		this.turnAroundConsTbl = turnAroundConsTbl;
	}

	public String getProcessId() {
		return this.processId;
	}

	public void setProcessId(String processId) {
		this.processId = processId;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getStartDate() {
		return this.startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getStartTime() {
		return this.startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getEndDate() {
		return this.endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public Date getEndTime() {
		return this.endTime;
	}

	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public String getCaptureFrom() {
		return this.captureFrom;
	}

	public void setCaptureFrom(String captureFrom) {
		this.captureFrom = captureFrom;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getHistoryType() {
		return historyType;
	}

	public void setHistoryType(String historyType) {
		this.historyType = historyType;
	}

	public String getIsDischargePrint() {
		return isDischargePrint;
	}

	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	
}