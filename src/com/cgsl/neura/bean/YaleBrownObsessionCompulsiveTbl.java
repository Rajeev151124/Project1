package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class YaleBrownObsessionCompulsiveTbl extends ActionForm implements Serializable  {
	
	private Integer yaleBrownId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String timeOccupied;
	private String interferenceObsessive;
	private String distressObsessive;
	private String resistanceObsessions;
	private String degreeControlObsessive;
	private String timeSpentPerforming;
	private String interferenceCompulsive;
	private String distressCompulsive;
	private String resistanceCompulsions;
	private String degreeControlCompulsive;
	private String totalScore;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	
	public Integer getYaleBrownId() {
		return yaleBrownId;
	}
	public void setYaleBrownId(Integer yaleBrownId) {
		this.yaleBrownId = yaleBrownId;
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
	public String getTimeOccupied() {
		return timeOccupied;
	}
	public void setTimeOccupied(String timeOccupied) {
		this.timeOccupied = timeOccupied;
	}
	public String getInterferenceObsessive() {
		return interferenceObsessive;
	}
	public void setInterferenceObsessive(String interferenceObsessive) {
		this.interferenceObsessive = interferenceObsessive;
	}
	public String getDistressObsessive() {
		return distressObsessive;
	}
	public void setDistressObsessive(String distressObsessive) {
		this.distressObsessive = distressObsessive;
	}
	public String getResistanceObsessions() {
		return resistanceObsessions;
	}
	public void setResistanceObsessions(String resistanceObsessions) {
		this.resistanceObsessions = resistanceObsessions;
	}
	public String getDegreeControlObsessive() {
		return degreeControlObsessive;
	}
	public void setDegreeControlObsessive(String degreeControlObsessive) {
		this.degreeControlObsessive = degreeControlObsessive;
	}
	public String getTimeSpentPerforming() {
		return timeSpentPerforming;
	}
	public void setTimeSpentPerforming(String timeSpentPerforming) {
		this.timeSpentPerforming = timeSpentPerforming;
	}
	public String getInterferenceCompulsive() {
		return interferenceCompulsive;
	}
	public void setInterferenceCompulsive(String interferenceCompulsive) {
		this.interferenceCompulsive = interferenceCompulsive;
	}
	public String getDistressCompulsive() {
		return distressCompulsive;
	}
	public void setDistressCompulsive(String distressCompulsive) {
		this.distressCompulsive = distressCompulsive;
	}
	public String getResistanceCompulsions() {
		return resistanceCompulsions;
	}
	public void setResistanceCompulsions(String resistanceCompulsions) {
		this.resistanceCompulsions = resistanceCompulsions;
	}
	public String getDegreeControlCompulsive() {
		return degreeControlCompulsive;
	}
	public void setDegreeControlCompulsive(String degreeControlCompulsive) {
		this.degreeControlCompulsive = degreeControlCompulsive;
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
