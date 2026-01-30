package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PatHistPresentIllnessTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatHistPresentIllnessTbl implements java.io.Serializable {

	// Fields

	private Integer patHistPresentIllnessId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterCheifComplaintsTbl masterCheifComplaintsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String description;
	private Date generatedDate;
	private String generatedBy;
	private Date updatedDate;
	private String updatedBy;
	private String isDischargePrint;
	private String signOff;

	// Constructors

	/** default constructor */
	public PatHistPresentIllnessTbl() {
	}

	/** minimal constructor */
	public PatHistPresentIllnessTbl(Integer patHistPresentIllnessId) {
		this.patHistPresentIllnessId = patHistPresentIllnessId;
	}

	/** full constructor */
	public PatHistPresentIllnessTbl(Integer patHistPresentIllnessId,
			EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, String description,
			Date generatedDate, String generatedBy, Date updatedDate,
			String updatedBy) {
		this.patHistPresentIllnessId = patHistPresentIllnessId;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.description = description;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.updatedDate = updatedDate;
		this.updatedBy = updatedBy;
	}

	// Property accessors

	public Integer getPatHistPresentIllnessId() {
		return this.patHistPresentIllnessId;
	}

	public void setPatHistPresentIllnessId(Integer patHistPresentIllnessId) {
		this.patHistPresentIllnessId = patHistPresentIllnessId;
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

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public MasterCheifComplaintsTbl getMasterCheifComplaintsTbl() {
		return masterCheifComplaintsTbl;
	}

	public void setMasterCheifComplaintsTbl(
			MasterCheifComplaintsTbl masterCheifComplaintsTbl) {
		this.masterCheifComplaintsTbl = masterCheifComplaintsTbl;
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