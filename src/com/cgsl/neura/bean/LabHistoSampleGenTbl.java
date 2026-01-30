package com.cgsl.neura.bean;

import java.util.Date;

/**
 * LabHistoSampleGenTbl entity. @author MyEclipse Persistence Tools
 */

public class LabHistoSampleGenTbl implements java.io.Serializable {

	// Fields

	private Long labHistoId;
	private LabSampleMcTbl labSampleMcTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private String status;
	private String sampleGenId;
	private String generatedBy;
	private Date generatedDate;
	private String updatedBy;
	private Date updatedDate;
	private Date generatedTime;
	private Date updatedTime;

	// Constructors

	/** default constructor */
	public LabHistoSampleGenTbl() {
	}

	/** minimal constructor */
	public LabHistoSampleGenTbl(LabSampleMcTbl labSampleMcTbl,
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.labSampleMcTbl = labSampleMcTbl;
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	/** full constructor */
	public LabHistoSampleGenTbl(LabSampleMcTbl labSampleMcTbl,
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl, String status,
			String sampleGenId, String generatedBy, Date generatedDate,
			String updatedBy, Date updatedDate) {
		this.labSampleMcTbl = labSampleMcTbl;
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
		this.status = status;
		this.sampleGenId = sampleGenId;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.updatedBy = updatedBy;
		this.updatedDate = updatedDate;
	}

	// Property accessors

	public Long getLabHistoId() {
		return this.labHistoId;
	}

	public void setLabHistoId(Long labHistoId) {
		this.labHistoId = labHistoId;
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

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getSampleGenId() {
		return this.sampleGenId;
	}

	public void setSampleGenId(String sampleGenId) {
		this.sampleGenId = sampleGenId;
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

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getUpdatedTime() {
		return updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}

}