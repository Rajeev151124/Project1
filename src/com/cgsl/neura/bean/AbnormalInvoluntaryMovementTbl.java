package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class AbnormalInvoluntaryMovementTbl extends ActionForm implements Serializable{
	
	private Integer abnormalId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String faceExpression;
	private String armPerioalArea;
	private String jawScore;
	private String tongueScore;
	private String upperScore;
	private String lowerScore;
	private String neckShoulders;
	private String abnormalMovements;
	private String incapacitationScore;
	private String patientAwareness;
	private String currentProblems;
	private String denturesScore;
	private String edentiaScore;
	private String movementsDisappear;
	private String totalScore;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	
	public Integer getAbnormalId() {
		return abnormalId;
	}
	public void setAbnormalId(Integer abnormalId) {
		this.abnormalId = abnormalId;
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
	public String getFaceExpression() {
		return faceExpression;
	}
	public void setFaceExpression(String faceExpression) {
		this.faceExpression = faceExpression;
	}
	public String getArmPerioalArea() {
		return armPerioalArea;
	}
	public void setArmPerioalArea(String armPerioalArea) {
		this.armPerioalArea = armPerioalArea;
	}
	public String getJawScore() {
		return jawScore;
	}
	public void setJawScore(String jawScore) {
		this.jawScore = jawScore;
	}
	public String getTongueScore() {
		return tongueScore;
	}
	public void setTongueScore(String tongueScore) {
		this.tongueScore = tongueScore;
	}
	public String getUpperScore() {
		return upperScore;
	}
	public void setUpperScore(String upperScore) {
		this.upperScore = upperScore;
	}
	public String getLowerScore() {
		return lowerScore;
	}
	public void setLowerScore(String lowerScore) {
		this.lowerScore = lowerScore;
	}
	public String getNeckShoulders() {
		return neckShoulders;
	}
	public void setNeckShoulders(String neckShoulders) {
		this.neckShoulders = neckShoulders;
	}
	public String getAbnormalMovements() {
		return abnormalMovements;
	}
	public void setAbnormalMovements(String abnormalMovements) {
		this.abnormalMovements = abnormalMovements;
	}
	public String getIncapacitationScore() {
		return incapacitationScore;
	}
	public void setIncapacitationScore(String incapacitationScore) {
		this.incapacitationScore = incapacitationScore;
	}
	public String getPatientAwareness() {
		return patientAwareness;
	}
	public void setPatientAwareness(String patientAwareness) {
		this.patientAwareness = patientAwareness;
	}
	public String getCurrentProblems() {
		return currentProblems;
	}
	public void setCurrentProblems(String currentProblems) {
		this.currentProblems = currentProblems;
	}
	public String getDenturesScore() {
		return denturesScore;
	}
	public void setDenturesScore(String denturesScore) {
		this.denturesScore = denturesScore;
	}
	public String getEdentiaScore() {
		return edentiaScore;
	}
	public void setEdentiaScore(String edentiaScore) {
		this.edentiaScore = edentiaScore;
	}
	public String getMovementsDisappear() {
		return movementsDisappear;
	}
	public void setMovementsDisappear(String movementsDisappear) {
		this.movementsDisappear = movementsDisappear;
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
