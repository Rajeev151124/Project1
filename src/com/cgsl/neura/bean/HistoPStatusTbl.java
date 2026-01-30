package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * LabSampleTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class HistoPStatusTbl extends ActionForm implements java.io.Serializable {

	// Fields
    private Long histoId;
	private LabSampleMcTbl labSampleMcTbl;
	private UserProfilesTbl userProfilesTbl;
	private UserProfilesTbl userProfilesTblForSubmitedTo;
	private UserProfilesTbl userProfilesTblForReSubmitedTo;
    private String pstatus;
    private String submitedTo;
    private String reSubmitedTo;
	private Date generatedDate;
	private Date generatedTime;
	
	//getters & setters
	
	public Long getHistoId() {
		return histoId;
	}
	public void setHistoId(Long histoId) {
		this.histoId = histoId;
	}
	public LabSampleMcTbl getLabSampleMcTbl() {
		return labSampleMcTbl;
	}
	public void setLabSampleMcTbl(LabSampleMcTbl labSampleMcTbl) {
		this.labSampleMcTbl = labSampleMcTbl;
	}
	public UserProfilesTbl getUserProfilesTbl() {
		return userProfilesTbl;
	}
	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}
	public String getPstatus() {
		return pstatus;
	}
	public void setPstatus(String pstatus) {
		this.pstatus = pstatus;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public UserProfilesTbl getUserProfilesTblForSubmitedTo() {
		return userProfilesTblForSubmitedTo;
	}
	public void setUserProfilesTblForSubmitedTo(
			UserProfilesTbl userProfilesTblForSubmitedTo) {
		this.userProfilesTblForSubmitedTo = userProfilesTblForSubmitedTo;
	}
	public UserProfilesTbl getUserProfilesTblForReSubmitedTo() {
		return userProfilesTblForReSubmitedTo;
	}
	public void setUserProfilesTblForReSubmitedTo(
			UserProfilesTbl userProfilesTblForReSubmitedTo) {
		this.userProfilesTblForReSubmitedTo = userProfilesTblForReSubmitedTo;
	}
	public String getSubmitedTo() {
		return submitedTo;
	}
	public void setSubmitedTo(String submitedTo) {
		this.submitedTo = submitedTo;
	}
	public String getReSubmitedTo() {
		return reSubmitedTo;
	}
	public void setReSubmitedTo(String reSubmitedTo) {
		this.reSubmitedTo = reSubmitedTo;
	}
}