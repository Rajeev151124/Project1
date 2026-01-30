package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class ClinicalOpiateTbl extends ActionForm implements Serializable {
	
	private Integer clinicalOpiateId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String restingPulse;
	private String sweating;	
	private String restlessness;                                                                                                   
	private String pupilSize;
	private String boneAches;
	private String runnyNose;
	private String giUpset;
	private String tremor;
	private String yawning;
	private String anxiety;
	private String gooseFleshSkin;
	private String total;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	public Integer getClinicalOpiateId() {
		return clinicalOpiateId;
	}
	public void setClinicalOpiateId(Integer clinicalOpiateId) {
		this.clinicalOpiateId = clinicalOpiateId;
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
	public String getRestingPulse() {
		return restingPulse;
	}
	public void setRestingPulse(String restingPulse) {
		this.restingPulse = restingPulse;
	}
	public String getSweating() {
		return sweating;
	}
	public void setSweating(String sweating) {
		this.sweating = sweating;
	}
	public String getRestlessness() {
		return restlessness;
	}
	public void setRestlessness(String restlessness) {
		this.restlessness = restlessness;
	}
	public String getPupilSize() {
		return pupilSize;
	}
	public void setPupilSize(String pupilSize) {
		this.pupilSize = pupilSize;
	}
	public String getBoneAches() {
		return boneAches;
	}
	public void setBoneAches(String boneAches) {
		this.boneAches = boneAches;
	}
	public String getRunnyNose() {
		return runnyNose;
	}
	public void setRunnyNose(String runnyNose) {
		this.runnyNose = runnyNose;
	}
	public String getGiUpset() {
		return giUpset;
	}
	public void setGiUpset(String giUpset) {
		this.giUpset = giUpset;
	}
	public String getTremor() {
		return tremor;
	}
	public void setTremor(String tremor) {
		this.tremor = tremor;
	}
	public String getYawning() {
		return yawning;
	}
	public void setYawning(String yawning) {
		this.yawning = yawning;
	}
	public String getAnxiety() {
		return anxiety;
	}
	public void setAnxiety(String anxiety) {
		this.anxiety = anxiety;
	}
	public String getGooseFleshSkin() {
		return gooseFleshSkin;
	}
	public void setGooseFleshSkin(String gooseFleshSkin) {
		this.gooseFleshSkin = gooseFleshSkin;
	}
	public String getTotal() {
		return total;
	}
	public void setTotal(String total) {
		this.total = total;
	}
	public String getSignOff() {
		return signOff;
	}
	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDateTime() {
		return generatedDateTime;
	}
	public void setGeneratedDateTime(Date generatedDateTime) {
		this.generatedDateTime = generatedDateTime;
	}

}