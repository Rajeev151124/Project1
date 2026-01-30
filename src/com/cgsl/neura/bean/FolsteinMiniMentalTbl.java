package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class FolsteinMiniMentalTbl extends ActionForm implements Serializable{
	
	private Integer miniMentalId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String firstTaskScore;
	private String secondTaskScore;
	private String thirdTaskScore;
	private String fourthTaskScore;
	private String fifthTaskScore;
	private String sixthTaskScore;
	private String sevenTaskScore;
	private String eightTaskScore;
	private String nineTaskScore;
	private String tenTaskScore;
	private String elevenTaskScore;
	private String total;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	
	public Integer getMiniMentalId() {
		return miniMentalId;
	}
	public void setMiniMentalId(Integer miniMentalId) {
		this.miniMentalId = miniMentalId;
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
	public String getFirstTaskScore() {
		return firstTaskScore;
	}
	public void setFirstTaskScore(String firstTaskScore) {
		this.firstTaskScore = firstTaskScore;
	}
	public String getSecondTaskScore() {
		return secondTaskScore;
	}
	public void setSecondTaskScore(String secondTaskScore) {
		this.secondTaskScore = secondTaskScore;
	}
	public String getThirdTaskScore() {
		return thirdTaskScore;
	}
	public void setThirdTaskScore(String thirdTaskScore) {
		this.thirdTaskScore = thirdTaskScore;
	}
	public String getFourthTaskScore() {
		return fourthTaskScore;
	}
	public void setFourthTaskScore(String fourthTaskScore) {
		this.fourthTaskScore = fourthTaskScore;
	}
	public String getFifthTaskScore() {
		return fifthTaskScore;
	}
	public void setFifthTaskScore(String fifthTaskScore) {
		this.fifthTaskScore = fifthTaskScore;
	}
	public String getSixthTaskScore() {
		return sixthTaskScore;
	}
	public void setSixthTaskScore(String sixthTaskScore) {
		this.sixthTaskScore = sixthTaskScore;
	}
	public String getSevenTaskScore() {
		return sevenTaskScore;
	}
	public void setSevenTaskScore(String sevenTaskScore) {
		this.sevenTaskScore = sevenTaskScore;
	}
	public String getEightTaskScore() {
		return eightTaskScore;
	}
	public void setEightTaskScore(String eightTaskScore) {
		this.eightTaskScore = eightTaskScore;
	}
	public String getNineTaskScore() {
		return nineTaskScore;
	}
	public void setNineTaskScore(String nineTaskScore) {
		this.nineTaskScore = nineTaskScore;
	}
	public String getTenTaskScore() {
		return tenTaskScore;
	}
	public void setTenTaskScore(String tenTaskScore) {
		this.tenTaskScore = tenTaskScore;
	}
	public String getElevenTaskScore() {
		return elevenTaskScore;
	}
	public void setElevenTaskScore(String elevenTaskScore) {
		this.elevenTaskScore = elevenTaskScore;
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
