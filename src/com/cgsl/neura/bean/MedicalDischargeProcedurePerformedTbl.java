package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MedicalDischargeProcedurePerformedTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MedicalDischargeProcedurePerformedTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long id;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MedicalDischargeDetailsTbl medicalDischargeDetailsTbl;
	private String captureFrom;

	// Constructors

	/** default constructor */
	public MedicalDischargeProcedurePerformedTbl() {
	}

	/** full constructor */
	public MedicalDischargeProcedurePerformedTbl(
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			PatientDetailsTbl patientDetailsTbl,
			MedicalDischargeDetailsTbl medicalDischargeDetailsTbl,
			String captureFrom) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.medicalDischargeDetailsTbl = medicalDischargeDetailsTbl;
		this.captureFrom = captureFrom;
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

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MedicalDischargeDetailsTbl getMedicalDischargeDetailsTbl() {
		return this.medicalDischargeDetailsTbl;
	}

	public void setMedicalDischargeDetailsTbl(
			MedicalDischargeDetailsTbl medicalDischargeDetailsTbl) {
		this.medicalDischargeDetailsTbl = medicalDischargeDetailsTbl;
	}

	public String getCaptureFrom() {
		return this.captureFrom;
	}

	public void setCaptureFrom(String captureFrom) {
		this.captureFrom = captureFrom;
	}

}