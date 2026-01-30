package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PatientImmunizationsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientImmunizationsTbl implements java.io.Serializable {

	// Fields

	private Integer patientImmunizationsId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String immunizationsDesc;
	private Date generatedDate;
	private String generatedBy;
	private String isDischargePrint;
	private String signOff;
	// Constructors

	/** default constructor */
	public PatientImmunizationsTbl() {
	}

	/** minimal constructor */
	public PatientImmunizationsTbl(Integer patientImmunizationsId) {
		this.patientImmunizationsId = patientImmunizationsId;
	}

	/** full constructor */
	public PatientImmunizationsTbl(Integer patientImmunizationsId,
			EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, String immunizationsDesc,
			Date generatedDate, String generatedBy) {
		this.patientImmunizationsId = patientImmunizationsId;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.immunizationsDesc = immunizationsDesc;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
	}

	// Property accessors

	public Integer getPatientImmunizationsId() {
		return this.patientImmunizationsId;
	}

	public void setPatientImmunizationsId(Integer patientImmunizationsId) {
		this.patientImmunizationsId = patientImmunizationsId;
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

	public String getImmunizationsDesc() {
		return this.immunizationsDesc;
	}

	public void setImmunizationsDesc(String immunizationsDesc) {
		this.immunizationsDesc = immunizationsDesc;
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