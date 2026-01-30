package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * EpisodeTagTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class EpisodeTagTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer episodeTagId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String tagType;
	private Date tagDate;
	private Date tagTime;
	private Integer tagBy;
	private boolean medicoLegalCertificate;

	// Constructors

	/** default constructor */
	public EpisodeTagTbl() {
	}

	/** full constructor */
	public EpisodeTagTbl(EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, String tagType, Date tagDate,
			Date tagTime, Integer tagBy, boolean medicoLegalCertificate) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.tagType = tagType;
		this.tagDate = tagDate;
		this.tagTime = tagTime;
		this.tagBy = tagBy;
		this.medicoLegalCertificate = medicoLegalCertificate;
	}

	// Property accessors

	public Integer getEpisodeTagId() {
		return this.episodeTagId;
	}

	public void setEpisodeTagId(Integer episodeTagId) {
		this.episodeTagId = episodeTagId;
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

	public String getTagType() {
		return this.tagType;
	}

	public void setTagType(String tagType) {
		this.tagType = tagType;
	}

	public Date getTagDate() {
		return this.tagDate;
	}

	public void setTagDate(Date tagDate) {
		this.tagDate = tagDate;
	}

	public Date getTagTime() {
		return this.tagTime;
	}

	public void setTagTime(Date tagTime) {
		this.tagTime = tagTime;
	}

	public Integer getTagBy() {
		return this.tagBy;
	}

	public void setTagBy(Integer tagBy) {
		this.tagBy = tagBy;
	}

	public boolean isMedicoLegalCertificate() {
		return medicoLegalCertificate;
	}

	public void setMedicoLegalCertificate(boolean medicoLegalCertificate) {
		this.medicoLegalCertificate = medicoLegalCertificate;
	}

}