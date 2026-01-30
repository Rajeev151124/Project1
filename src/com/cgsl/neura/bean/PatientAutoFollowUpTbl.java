package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;
/**
 * AccoutPaybleTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientAutoFollowUpTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer autofollowupid;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private Date autofollowupdate;
	private Date generatedTime;
	private String generatedBy;
	private Integer flag;
	private Date batchdate;
	
	public Integer getAutofollowupid() {
		return autofollowupid;
	}
	public void setAutofollowupid(Integer autofollowupid) {
		this.autofollowupid = autofollowupid;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public Date getAutofollowupdate() {
		return autofollowupdate;
	}
	public void setAutofollowupdate(Date autofollowupdate) {
		this.autofollowupdate = autofollowupdate;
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
	public Integer getFlag() {
		return flag;
	}
	public void setFlag(Integer flag) {
		this.flag = flag;
	}
	public Date getBatchdate() {
		return batchdate;
	}
	public void setBatchdate(Date batchdate) {
		this.batchdate = batchdate;
	}
}