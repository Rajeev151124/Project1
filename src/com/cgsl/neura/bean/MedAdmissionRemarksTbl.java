package com.cgsl.neura.bean;

import java.util.Date;

/**
 * MedAdmissionRemarksTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MedAdmissionRemarksTbl implements java.io.Serializable {

	// Fields

	private Integer medAdmissionRemarksId;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private EmpDetailsTbl empDetailsTbl;
	private String status;
	private String statusTime;
	private String remarks;
	private Date generatedDate;

	// Constructors

	/** default constructor */
	public MedAdmissionRemarksTbl() {
	}

	/** minimal constructor */
	public MedAdmissionRemarksTbl(Integer medAdmissionRemarksId) {
		this.medAdmissionRemarksId = medAdmissionRemarksId;
	}

	/** full constructor */
	public MedAdmissionRemarksTbl(Integer medAdmissionRemarksId,
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl,
			EmpDetailsTbl empDetailsTbl, String status, String statusTime,
			String remarks, Date generatedDate) {
		this.medAdmissionRemarksId = medAdmissionRemarksId;
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
		this.empDetailsTbl = empDetailsTbl;
		this.status = status;
		this.statusTime = statusTime;
		this.remarks = remarks;
		this.generatedDate = generatedDate;
	}

	// Property accessors

	public Integer getMedAdmissionRemarksId() {
		return this.medAdmissionRemarksId;
	}

	public void setMedAdmissionRemarksId(Integer medAdmissionRemarksId) {
		this.medAdmissionRemarksId = medAdmissionRemarksId;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStatusTime() {
		return this.statusTime;
	}

	public void setStatusTime(String statusTime) {
		this.statusTime = statusTime;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

}