package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * OtProcedurePerformedTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OtProcedurePerformedTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long id;
	private OtPoaTbl otPoaTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String captureFrom;
	private String processId;

	// Constructors

	/** default constructor */
	public OtProcedurePerformedTbl() {
	}

	/** full constructor */
	public OtProcedurePerformedTbl(OtPoaTbl otPoaTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			PatientDetailsTbl patientDetailsTbl, String captureFrom,
			String processId) {
		this.otPoaTbl = otPoaTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.captureFrom = captureFrom;
		this.processId = processId;
	}

	// Property accessors

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public OtPoaTbl getOtPoaTbl() {
		return this.otPoaTbl;
	}

	public void setOtPoaTbl(OtPoaTbl otPoaTbl) {
		this.otPoaTbl = otPoaTbl;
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

	public String getCaptureFrom() {
		return this.captureFrom;
	}

	public void setCaptureFrom(String captureFrom) {
		this.captureFrom = captureFrom;
	}

	public String getProcessId() {
		return this.processId;
	}

	public void setProcessId(String processId) {
		this.processId = processId;
	}

}