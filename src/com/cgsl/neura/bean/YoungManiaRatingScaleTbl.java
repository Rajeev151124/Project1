package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;


public class YoungManiaRatingScaleTbl extends ActionForm implements Serializable {
	
	private Integer youngManiaId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String elevatedMood;
	private String increasedMotor;
	private String sexualInterest;
	private String sleep;
	private String irritability;
	private String speech;
	private String languageDisorder;
	private String contentscore;
	private String disruptiveAggressive;
	private String appearance;
	private String insight;
	private String total;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	
	public Integer getYoungManiaId() {
		return youngManiaId;
	}
	public void setYoungManiaId(Integer youngManiaId) {
		this.youngManiaId = youngManiaId;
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
	public String getElevatedMood() {
		return elevatedMood;
	}
	public void setElevatedMood(String elevatedMood) {
		this.elevatedMood = elevatedMood;
	}
	public String getIncreasedMotor() {
		return increasedMotor;
	}
	public void setIncreasedMotor(String increasedMotor) {
		this.increasedMotor = increasedMotor;
	}
	public String getSexualInterest() {
		return sexualInterest;
	}
	public void setSexualInterest(String sexualInterest) {
		this.sexualInterest = sexualInterest;
	}
	public String getSleep() {
		return sleep;
	}
	public void setSleep(String sleep) {
		this.sleep = sleep;
	}
	public String getIrritability() {
		return irritability;
	}
	public void setIrritability(String irritability) {
		this.irritability = irritability;
	}
	public String getSpeech() {
		return speech;
	}
	public void setSpeech(String speech) {
		this.speech = speech;
	}
	public String getLanguageDisorder() {
		return languageDisorder;
	}
	public void setLanguageDisorder(String languageDisorder) {
		this.languageDisorder = languageDisorder;
	}
	public String getContentscore() {
		return contentscore;
	}
	public void setContentscore(String contentscore) {
		this.contentscore = contentscore;
	}
	public String getDisruptiveAggressive() {
		return disruptiveAggressive;
	}
	public void setDisruptiveAggressive(String disruptiveAggressive) {
		this.disruptiveAggressive = disruptiveAggressive;
	}
	public String getAppearance() {
		return appearance;
	}
	public void setAppearance(String appearance) {
		this.appearance = appearance;
	}
	public String getInsight() {
		return insight;
	}
	public void setInsight(String insight) {
		this.insight = insight;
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
