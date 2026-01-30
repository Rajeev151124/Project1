package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PatientBannerNotesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientBannerNotesTbl implements java.io.Serializable {

	// Fields

	private Integer patientBannerNotesId;
	private EmpDetailsTbl empDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String patientBannerNotesDesc;
	private Date generatedDate;
	private String generatedBy;

	// Constructors

	/** default constructor */
	public PatientBannerNotesTbl() {
	}

	/** minimal constructor */
	public PatientBannerNotesTbl(Integer patientBannerNotesId) {
		this.patientBannerNotesId = patientBannerNotesId;
	}

	/** full constructor */
	public PatientBannerNotesTbl(Integer patientBannerNotesId,
			EmpDetailsTbl empDetailsTbl, EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, String patientBannerNotesDesc,
			Date generatedDate, String generatedBy) {
		this.patientBannerNotesId = patientBannerNotesId;
		this.empDetailsTbl = empDetailsTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.patientBannerNotesDesc = patientBannerNotesDesc;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
	}

	// Property accessors

	public Integer getPatientBannerNotesId() {
		return this.patientBannerNotesId;
	}

	public void setPatientBannerNotesId(Integer patientBannerNotesId) {
		this.patientBannerNotesId = patientBannerNotesId;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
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

	public String getPatientBannerNotesDesc() {
		return this.patientBannerNotesDesc;
	}

	public void setPatientBannerNotesDesc(String patientBannerNotesDesc) {
		this.patientBannerNotesDesc = patientBannerNotesDesc;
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

}