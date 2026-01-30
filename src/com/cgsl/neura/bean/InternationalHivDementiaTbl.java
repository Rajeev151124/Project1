package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class InternationalHivDementiaTbl extends ActionForm implements Serializable {
	
	private Integer demantiaId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String motorSpeed;
	private String psychomotorSpeed;
	private String memoryRecall;
	private String totalScore;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	public Integer getDemantiaId() {
		return demantiaId;
	}
	public void setDemantiaId(Integer demantiaId) {
		this.demantiaId = demantiaId;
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
	public String getMotorSpeed() {
		return motorSpeed;
	}
	public void setMotorSpeed(String motorSpeed) {
		this.motorSpeed = motorSpeed;
	}
	public String getPsychomotorSpeed() {
		return psychomotorSpeed;
	}
	public void setPsychomotorSpeed(String psychomotorSpeed) {
		this.psychomotorSpeed = psychomotorSpeed;
	}
	public String getMemoryRecall() {
		return memoryRecall;
	}
	public void setMemoryRecall(String memoryRecall) {
		this.memoryRecall = memoryRecall;
	}
	public String getTotalScore() {
		return totalScore;
	}
	public void setTotalScore(String totalScore) {
		this.totalScore = totalScore;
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
