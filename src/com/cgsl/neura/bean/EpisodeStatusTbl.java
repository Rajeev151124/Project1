package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * EpisodeStatusTbl entity. @author MyEclipse Persistence Tools
 */

public class EpisodeStatusTbl extends ActionForm {

	// Fields

	private Long episodeStatusId;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private Date arrivedTime;
	private Date procedureStart;
	private Date procedureTime;
	private String generatedBy;
	private Date generatedTime;
	private Date checkOutTime;
	private Date generatedDate;

	// Constructors

	/** default constructor */
	public EpisodeStatusTbl() {
	}

	/** minimal constructor */
	
	/** full constructor */
	
	
	

	// Property accessors

	
	public EpisodeStatusTbl(Long episodeStatusId,
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl,
			Date arrivedTime, Date procedureStart, Date procedureTime,
			String generatedBy, Date generatedTime) {
		super();
		this.episodeStatusId = episodeStatusId;
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
		this.arrivedTime = arrivedTime;
		this.procedureStart = procedureStart;
		this.procedureTime = procedureTime;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
	}

	public Long getEpisodeStatusId() {
		return episodeStatusId;
	}

	public void setEpisodeStatusId(Long episodeStatusId) {
		this.episodeStatusId = episodeStatusId;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public Date getArrivedTime() {
		return arrivedTime;
	}

	public void setArrivedTime(Date arrivedTime) {
		this.arrivedTime = arrivedTime;
	}

	public Date getProcedureStart() {
		return procedureStart;
	}

	public void setProcedureStart(Date procedureStart) {
		this.procedureStart = procedureStart;
	}

	public Date getProcedureTime() {
		return procedureTime;
	}

	public void setProcedureTime(Date procedureTime) {
		this.procedureTime = procedureTime;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getCheckOutTime() {
		return checkOutTime;
	}

	public void setCheckOutTime(Date checkOutTime) {
		this.checkOutTime = checkOutTime;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	
	
	

		
}