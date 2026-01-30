package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MedicalDischargeActiveProblemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MedicalDischargeActiveProblemsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long id;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterActiveProblemsTbl masterActiveProblemsTbl;
	private MedicalDischargeDetailsTbl medicalDischargeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;

	// Constructors

	/** default constructor */
	public MedicalDischargeActiveProblemsTbl() {
	}

	/** full constructor */
	public MedicalDischargeActiveProblemsTbl(
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterActiveProblemsTbl masterActiveProblemsTbl,
			MedicalDischargeDetailsTbl medicalDischargeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterActiveProblemsTbl = masterActiveProblemsTbl;
		this.medicalDischargeDetailsTbl = medicalDischargeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
	}

	// Property accessors

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterActiveProblemsTbl getMasterActiveProblemsTbl() {
		return this.masterActiveProblemsTbl;
	}

	public void setMasterActiveProblemsTbl(
			MasterActiveProblemsTbl masterActiveProblemsTbl) {
		this.masterActiveProblemsTbl = masterActiveProblemsTbl;
	}

	public MedicalDischargeDetailsTbl getMedicalDischargeDetailsTbl() {
		return this.medicalDischargeDetailsTbl;
	}

	public void setMedicalDischargeDetailsTbl(
			MedicalDischargeDetailsTbl medicalDischargeDetailsTbl) {
		this.medicalDischargeDetailsTbl = medicalDischargeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

}