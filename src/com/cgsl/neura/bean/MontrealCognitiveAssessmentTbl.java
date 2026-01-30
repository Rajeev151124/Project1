package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class MontrealCognitiveAssessmentTbl extends ActionForm implements Serializable {
	
	private Integer montrealId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String visuospatialScore;
	private String namingScore;
	private String digitList;
	private String lettersList;
	private String subtractionScore;
	private String helpToday;
	private String maximumNumbers;
	private String abstractionScore;
	private String delayedRecall;
	private String orientationScore;
	private String totalScore;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	
	public Integer getMontrealId() {
		return montrealId;
	}
	public void setMontrealId(Integer montrealId) {
		this.montrealId = montrealId;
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
	public String getVisuospatialScore() {
		return visuospatialScore;
	}
	public void setVisuospatialScore(String visuospatialScore) {
		this.visuospatialScore = visuospatialScore;
	}
	public String getNamingScore() {
		return namingScore;
	}
	public void setNamingScore(String namingScore) {
		this.namingScore = namingScore;
	}
	public String getDigitList() {
		return digitList;
	}
	public void setDigitList(String digitList) {
		this.digitList = digitList;
	}
	public String getLettersList() {
		return lettersList;
	}
	public void setLettersList(String lettersList) {
		this.lettersList = lettersList;
	}
	public String getSubtractionScore() {
		return subtractionScore;
	}
	public void setSubtractionScore(String subtractionScore) {
		this.subtractionScore = subtractionScore;
	}
	public String getHelpToday() {
		return helpToday;
	}
	public void setHelpToday(String helpToday) {
		this.helpToday = helpToday;
	}
	public String getMaximumNumbers() {
		return maximumNumbers;
	}
	public void setMaximumNumbers(String maximumNumbers) {
		this.maximumNumbers = maximumNumbers;
	}
	public String getAbstractionScore() {
		return abstractionScore;
	}
	public void setAbstractionScore(String abstractionScore) {
		this.abstractionScore = abstractionScore;
	}
	public String getDelayedRecall() {
		return delayedRecall;
	}
	public void setDelayedRecall(String delayedRecall) {
		this.delayedRecall = delayedRecall;
	}
	public String getOrientationScore() {
		return orientationScore;
	}
	public void setOrientationScore(String orientationScore) {
		this.orientationScore = orientationScore;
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
