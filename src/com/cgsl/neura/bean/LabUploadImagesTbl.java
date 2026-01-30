package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * LabUploadImagesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class LabUploadImagesTbl  extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer id;
	private LabTestTbl labTestTbl;
	private MasterTestgroupTbl masterTestgroupTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterTestTbl masterTestTbl;
	private LabSampleTbl labSampleTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private Integer imageId;
	private String path;

	// Constructors

	/** default constructor */
	public LabUploadImagesTbl() {
	}

	/** full constructor */
	public LabUploadImagesTbl(LabTestTbl labTestTbl,
			MasterTestgroupTbl masterTestgroupTbl,
			EpisodeDetailsTbl episodeDetailsTbl, MasterTestTbl masterTestTbl,
			LabSampleTbl labSampleTbl, PatientDetailsTbl patientDetailsTbl,
			Integer imageId, String path) {
		this.labTestTbl = labTestTbl;
		this.masterTestgroupTbl = masterTestgroupTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterTestTbl = masterTestTbl;
		this.labSampleTbl = labSampleTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.imageId = imageId;
		this.path = path;
	}

	// Property accessors

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public LabTestTbl getLabTestTbl() {
		return this.labTestTbl;
	}

	public void setLabTestTbl(LabTestTbl labTestTbl) {
		this.labTestTbl = labTestTbl;
	}

	public MasterTestgroupTbl getMasterTestgroupTbl() {
		return this.masterTestgroupTbl;
	}

	public void setMasterTestgroupTbl(MasterTestgroupTbl masterTestgroupTbl) {
		this.masterTestgroupTbl = masterTestgroupTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterTestTbl getMasterTestTbl() {
		return this.masterTestTbl;
	}

	public void setMasterTestTbl(MasterTestTbl masterTestTbl) {
		this.masterTestTbl = masterTestTbl;
	}

	public LabSampleTbl getLabSampleTbl() {
		return this.labSampleTbl;
	}

	public void setLabSampleTbl(LabSampleTbl labSampleTbl) {
		this.labSampleTbl = labSampleTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public Integer getImageId() {
		return this.imageId;
	}

	public void setImageId(Integer imageId) {
		this.imageId = imageId;
	}

	public String getPath() {
		return this.path;
	}

	public void setPath(String path) {
		this.path = path;
	}

}