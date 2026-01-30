package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class SimpsonAngusExtraPyramidalTbl extends ActionForm implements Serializable  {
	
	private Integer simpsonId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String gaitScore;
	private String armDropping;
	private String shoulderShaking;
	private String elbowRigidity;
	private String wristFixation;
	private String legPendulous;
	private String headDropping;
	private String glabellaTap;
	private String tremorScore;
	private String salivationScore;
	private String totalScore;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	
	public Integer getSimpsonId() {
		return simpsonId;
	}
	public void setSimpsonId(Integer simpsonId) {
		this.simpsonId = simpsonId;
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
	public String getGaitScore() {
		return gaitScore;
	}
	public void setGaitScore(String gaitScore) {
		this.gaitScore = gaitScore;
	}
	public String getArmDropping() {
		return armDropping;
	}
	public void setArmDropping(String armDropping) {
		this.armDropping = armDropping;
	}
	public String getShoulderShaking() {
		return shoulderShaking;
	}
	public void setShoulderShaking(String shoulderShaking) {
		this.shoulderShaking = shoulderShaking;
	}
	public String getElbowRigidity() {
		return elbowRigidity;
	}
	public void setElbowRigidity(String elbowRigidity) {
		this.elbowRigidity = elbowRigidity;
	}
	public String getWristFixation() {
		return wristFixation;
	}
	public void setWristFixation(String wristFixation) {
		this.wristFixation = wristFixation;
	}
	public String getLegPendulous() {
		return legPendulous;
	}
	public void setLegPendulous(String legPendulous) {
		this.legPendulous = legPendulous;
	}
	public String getHeadDropping() {
		return headDropping;
	}
	public void setHeadDropping(String headDropping) {
		this.headDropping = headDropping;
	}
	public String getGlabellaTap() {
		return glabellaTap;
	}
	public void setGlabellaTap(String glabellaTap) {
		this.glabellaTap = glabellaTap;
	}
	public String getTremorScore() {
		return tremorScore;
	}
	public void setTremorScore(String tremorScore) {
		this.tremorScore = tremorScore;
	}
	public String getSalivationScore() {
		return salivationScore;
	}
	public void setSalivationScore(String salivationScore) {
		this.salivationScore = salivationScore;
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
