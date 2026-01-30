package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientPainScoreTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientPainScoreTbl extends ActionForm {

	// Fields

	private Long patientPainScoreId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String painScoreValue;
	private String painScoreRemarks;
	private String generatedBy;
	private Date generatedDate;
	private String signoff;

	// Constructors

	/** default constructor */
	public PatientPainScoreTbl() {
	}

	/** minimal constructor */
	public PatientPainScoreTbl(Long patientPainScoreId) {
		this.patientPainScoreId = patientPainScoreId;
	}

	/** full constructor */
	public PatientPainScoreTbl(Long patientPainScoreId,
			EpisodeDetailsTbl episodeDetailsTbl,
			TurnAroundConsTbl turnAroundConsTbl,
			PatientDetailsTbl patientDetailsTbl, String painScoreValue,
			String painScoreRemarks, String generatedBy, Date generatedDate,
			String signoff) {
		this.patientPainScoreId = patientPainScoreId;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.turnAroundConsTbl = turnAroundConsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.painScoreValue = painScoreValue;
		this.painScoreRemarks = painScoreRemarks;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.signoff = signoff;
	}

	// Property accessors

	public Long getPatientPainScoreId() {
		return this.patientPainScoreId;
	}

	public void setPatientPainScoreId(Long patientPainScoreId) {
		this.patientPainScoreId = patientPainScoreId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public TurnAroundConsTbl getTurnAroundConsTbl() {
		return this.turnAroundConsTbl;
	}

	public void setTurnAroundConsTbl(TurnAroundConsTbl turnAroundConsTbl) {
		this.turnAroundConsTbl = turnAroundConsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getPainScoreValue() {
		return this.painScoreValue;
	}

	public void setPainScoreValue(String painScoreValue) {
		this.painScoreValue = painScoreValue;
	}

	public String getPainScoreRemarks() {
		return this.painScoreRemarks;
	}

	public void setPainScoreRemarks(String painScoreRemarks) {
		this.painScoreRemarks = painScoreRemarks;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getSignoff() {
		return this.signoff;
	}

	public void setSignoff(String signoff) {
		this.signoff = signoff;
	}

}