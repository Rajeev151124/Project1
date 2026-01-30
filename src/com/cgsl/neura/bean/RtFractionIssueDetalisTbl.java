package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * RtFractionIssueDetalisTbl entity. @author MyEclipse Persistence Tools
 */

public class RtFractionIssueDetalisTbl extends ActionForm {

	// Fields

	private Integer rtFractionId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private String radiotherapyNo;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private Long issueQuantity;
	private Long pendingQuantity;
	private UserProfilesTbl userProfilesTbl;//
	private String remarks;
	private Byte deleteFlag;


	// Property accessors

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Integer getRtFractionId() {
		return this.rtFractionId;
	}

	public void setRtFractionId(Integer rtFractionId) {
		this.rtFractionId = rtFractionId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public String getRadiotherapyNo() {
		return this.radiotherapyNo;
	}

	public void setRadiotherapyNo(String radiotherapyNo) {
		this.radiotherapyNo = radiotherapyNo;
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

	public Long getIssueQuantity() {
		return this.issueQuantity;
	}

	public void setIssueQuantity(Long issueQuantity) {
		this.issueQuantity = issueQuantity;
	}

	public Long getPendingQuantity() {
		return this.pendingQuantity;
	}

	public void setPendingQuantity(Long pendingQuantity) {
		this.pendingQuantity = pendingQuantity;
	}

	
	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}
	
	public Byte getDeleteFlag() {
		return deleteFlag;
	}

	public void setDeleteFlag(Byte deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

}