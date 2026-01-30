package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class CognitiveFabAtBedsideTbl extends ActionForm implements Serializable{
   
	private Integer cognitiveId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String similaritiesScore;
	private String lexicalFluency;
	private String motorSeries;
	private String conflictingInstructions;
	private String goNoGo;
	private String prehensionBehaviour;
	private String totalScore;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	
	public Integer getCognitiveId() {
		return cognitiveId;
	}
	public void setCognitiveId(Integer cognitiveId) {
		this.cognitiveId = cognitiveId;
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
	public String getSimilaritiesScore() {
		return similaritiesScore;
	}
	public void setSimilaritiesScore(String similaritiesScore) {
		this.similaritiesScore = similaritiesScore;
	}
	public String getLexicalFluency() {
		return lexicalFluency;
	}
	public void setLexicalFluency(String lexicalFluency) {
		this.lexicalFluency = lexicalFluency;
	}
	public String getMotorSeries() {
		return motorSeries;
	}
	public void setMotorSeries(String motorSeries) {
		this.motorSeries = motorSeries;
	}
	public String getConflictingInstructions() {
		return conflictingInstructions;
	}
	public void setConflictingInstructions(String conflictingInstructions) {
		this.conflictingInstructions = conflictingInstructions;
	}
	public String getGoNoGo() {
		return goNoGo;
	}
	public void setGoNoGo(String goNoGo) {
		this.goNoGo = goNoGo;
	}
	public String getPrehensionBehaviour() {
		return prehensionBehaviour;
	}
	public void setPrehensionBehaviour(String prehensionBehaviour) {
		this.prehensionBehaviour = prehensionBehaviour;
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
