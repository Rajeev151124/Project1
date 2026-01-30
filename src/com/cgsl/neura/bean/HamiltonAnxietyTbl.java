package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class HamiltonAnxietyTbl extends ActionForm implements Serializable {
private Integer hamiltonAnxietyId;
private Integer anxiousScore;
private Integer tensionScore;
private Integer fearScore;
private Integer insomniaScore;
private Integer intellectualScore;
private Integer depressedScore;
private Integer somaticMuscularScore;
private Integer somaticSensoryScore;
private Integer cardiovascularScore;
private Integer respiratoryScore;
private Integer  gastointestinalScore;
private Integer genitourinary;
private Integer automaticSymptomScore;
private Integer behaviorScore;
private PatientDetailsTbl patientDetailsTbl;
private EpisodeDetailsTbl episodeDetailsTbl;
private Integer signOff;
private String generatedBy;
private Date generatedDateTime;
private Byte totalScore;
public Integer getHamiltonAnxietyId() {
	return hamiltonAnxietyId;
}
public void setHamiltonAnxietyId(Integer hamiltonAnxietyId) {
	this.hamiltonAnxietyId = hamiltonAnxietyId;
}
public Integer getAnxiousScore() {
	return anxiousScore;
}
public void setAnxiousScore(Integer anxiousScore) {
	this.anxiousScore = anxiousScore;
}
public Integer getTensionScore() {
	return tensionScore;
}
public void setTensionScore(Integer tensionScore) {
	this.tensionScore = tensionScore;
}
public Integer getFearScore() {
	return fearScore;
}
public void setFearScore(Integer fearScore) {
	this.fearScore = fearScore;
}
public Integer getInsomniaScore() {
	return insomniaScore;
}
public void setInsomniaScore(Integer insomniaScore) {
	this.insomniaScore = insomniaScore;
}
public Integer getIntellectualScore() {
	return intellectualScore;
}
public void setIntellectualScore(Integer intellectualScore) {
	this.intellectualScore = intellectualScore;
}
public Integer getDepressedScore() {
	return depressedScore;
}
public void setDepressedScore(Integer depressedScore) {
	this.depressedScore = depressedScore;
}
public Integer getSomaticMuscularScore() {
	return somaticMuscularScore;
}
public void setSomaticMuscularScore(Integer somaticMuscularScore) {
	this.somaticMuscularScore = somaticMuscularScore;
}
public Integer getSomaticSensoryScore() {
	return somaticSensoryScore;
}
public void setSomaticSensoryScore(Integer somaticSensoryScore) {
	this.somaticSensoryScore = somaticSensoryScore;
}
public Integer getCardiovascularScore() {
	return cardiovascularScore;
}
public void setCardiovascularScore(Integer cardiovascularScore) {
	this.cardiovascularScore = cardiovascularScore;
}
public Integer getRespiratoryScore() {
	return respiratoryScore;
}
public void setRespiratoryScore(Integer respiratoryScore) {
	this.respiratoryScore = respiratoryScore;
}
public Integer getGastointestinalScore() {
	return gastointestinalScore;
}
public void setGastointestinalScore(Integer gastointestinalScore) {
	this.gastointestinalScore = gastointestinalScore;
}
public Integer getGenitourinary() {
	return genitourinary;
}
public void setGenitourinary(Integer genitourinary) {
	this.genitourinary = genitourinary;
}
public Integer getAutomaticSymptomScore() {
	return automaticSymptomScore;
}
public void setAutomaticSymptomScore(Integer automaticSymptomScore) {
	this.automaticSymptomScore = automaticSymptomScore;
}
public Integer getBehaviorScore() {
	return behaviorScore;
}
public void setBehaviorScore(Integer behaviorScore) {
	this.behaviorScore = behaviorScore;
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
public Integer getSignOff() {
	return signOff;
}
public void setSignOff(Integer signOff) {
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
public Byte getTotalScore() {
	return totalScore;
}
public void setTotalScore(Byte totalScore) {
	this.totalScore = totalScore;
}
}
