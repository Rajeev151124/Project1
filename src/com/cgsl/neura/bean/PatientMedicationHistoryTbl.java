package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PatientMedicationHistoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientMedicationHistoryTbl implements java.io.Serializable {

	// Fields

	private Integer patientMedicationHistoryId;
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
	public PatientMedicationHistoryTbl() {
	}

	/** minimal constructor */
	public PatientMedicationHistoryTbl(Integer patientMedicationHistoryId) {
		this.patientMedicationHistoryId = patientMedicationHistoryId;
	}

	/** full constructor */
	public PatientMedicationHistoryTbl(Integer patientMedicationHistoryId,
			EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, String description,
			Date generatedDate, String generatedBy) {
		this.patientMedicationHistoryId = patientMedicationHistoryId;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.description = description;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
	}

	// Property accessors

	public Integer getPatientMedicationHistoryId() {
		return this.patientMedicationHistoryId;
	}

	public void setPatientMedicationHistoryId(Integer patientMedicationHistoryId) {
		this.patientMedicationHistoryId = patientMedicationHistoryId;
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