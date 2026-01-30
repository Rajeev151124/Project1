package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * LabServiceRepeatedTestTbl entity. @author MyEclipse Persistence Tools
 */

public class LabServiceRepeatedTestTbl extends ActionForm {

	// Fields

	private Long labServiceTestId;
	private PatientDetailsTbl patientDetailsTbl;
	private LabResultMcTbl labResultMcTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private LabSampleMcTbl labSampleMcTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private Long repeatedTestCount;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String reason;
	private String suggestedBy;

	// Constructors

	/** default constructor */
	public LabServiceRepeatedTestTbl() {
	}

	/** minimal constructor */
	public LabServiceRepeatedTestTbl(Long labServiceTestId) {
		this.labServiceTestId = labServiceTestId;
	}

	/** full constructor */
	public LabServiceRepeatedTestTbl(Long labServiceTestId,
			PatientDetailsTbl patientDetailsTbl, LabResultMcTbl labResultMcTbl,
			EpisodeDetailsTbl episodeDetailsTbl, LabSampleMcTbl labSampleMcTbl,
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl,
			Long repeatedTestCount, String generatedBy, Date generatedDate,
			Date generatedTime) {
		this.labServiceTestId = labServiceTestId;
		this.patientDetailsTbl = patientDetailsTbl;
		this.labResultMcTbl = labResultMcTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.labSampleMcTbl = labSampleMcTbl;
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
		this.repeatedTestCount = repeatedTestCount;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public Long getLabServiceTestId() {
		return this.labServiceTestId;
	}

	public void setLabServiceTestId(Long labServiceTestId) {
		this.labServiceTestId = labServiceTestId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public LabResultMcTbl getLabResultMcTbl() {
		return this.labResultMcTbl;
	}

	public void setLabResultMcTbl(LabResultMcTbl labResultMcTbl) {
		this.labResultMcTbl = labResultMcTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public LabSampleMcTbl getLabSampleMcTbl() {
		return this.labSampleMcTbl;
	}

	public void setLabSampleMcTbl(LabSampleMcTbl labSampleMcTbl) {
		this.labSampleMcTbl = labSampleMcTbl;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public Long getRepeatedTestCount() {
		return this.repeatedTestCount;
	}

	public void setRepeatedTestCount(Long repeatedTestCount) {
		this.repeatedTestCount = repeatedTestCount;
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

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getSuggestedBy() {
		return suggestedBy;
	}

	public void setSuggestedBy(String suggestedBy) {
		this.suggestedBy = suggestedBy;
	}

}