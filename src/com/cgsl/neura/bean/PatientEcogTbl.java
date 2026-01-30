package com.cgsl.neura.bean;


import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientEcogTbl entity. @author MyEclipse Persistence Tools
 */

public class PatientEcogTbl extends ActionForm  {

	// Fields

	private Long patientEcogId;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterEcogTbl masterEcogTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String generatedBy;
	private Date genertedDate;


	
	// Property accessors

	public Long getPatientEcogId() {
		return this.patientEcogId;
	}

	public void setPatientEcogId(Long patientEcogId) {
		this.patientEcogId = patientEcogId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterEcogTbl getMasterEcogTbl() {
		return this.masterEcogTbl;
	}

	public void setMasterEcogTbl(MasterEcogTbl masterEcogTbl) {
		this.masterEcogTbl = masterEcogTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGenertedDate() {
		return genertedDate;
	}

	public void setGenertedDate(Date genertedDate) {
		this.genertedDate = genertedDate;
	}

	

}