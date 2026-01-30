package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class OrganPatientHistoryTakenTbl extends ActionForm implements java.io.Serializable{
	private int organPatHisId;
	private PatientDetailsTbl PatientDetailsTbl;
	private EpisodeDetailsTbl EpisodeDetailsTbl;
	private String patientName;
	private String other;
	private String historyNotassed;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	public int getOrganPatHisId() {
		return organPatHisId;
	}
	public void setOrganPatHisId(int organPatHisId) {
		this.organPatHisId = organPatHisId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return PatientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		PatientDetailsTbl = patientDetailsTbl;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return EpisodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		EpisodeDetailsTbl = episodeDetailsTbl;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getOther() {
		return other;
	}
	public void setOther(String other) {
		this.other = other;
	}
	public String getHistoryNotassed() {
		return historyNotassed;
	}
	public void setHistoryNotassed(String historyNotassed) {
		this.historyNotassed = historyNotassed;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	
}
