package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PatientSocialHistoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */
//Used for saving co_morbid conditions in clinical record insted of social history
public class PatientSocialHistoryTbl implements java.io.Serializable {

	// Fields

	private Integer patientSocialHistoryId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String description;
	private Date generatedDate;
	private String generatedBy;
	private String isDischargePrint;
	private String signOff;

	// Constructors

	/** default constructor */
	public PatientSocialHistoryTbl() {
	}

	/** minimal constructor */
	public PatientSocialHistoryTbl(Integer patientSocialHistoryId) {
		this.patientSocialHistoryId = patientSocialHistoryId;
	}

	/** full constructor */
	public PatientSocialHistoryTbl(Integer patientSocialHistoryId,
			EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, String description,
			Date generatedDate, String generatedBy) {
		this.patientSocialHistoryId = patientSocialHistoryId;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.description = description;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
	}

	// Property accessors

	public Integer getPatientSocialHistoryId() {
		return this.patientSocialHistoryId;
	}

	public void setPatientSocialHistoryId(Integer patientSocialHistoryId) {
		this.patientSocialHistoryId = patientSocialHistoryId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public TurnAroundConsTbl getTurnAroundConsTbl() {
		return turnAroundConsTbl;
	}

	public void setTurnAroundConsTbl(TurnAroundConsTbl turnAroundConsTbl) {
		this.turnAroundConsTbl = turnAroundConsTbl;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getIsDischargePrint() {
		return isDischargePrint;
	}

	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	

}