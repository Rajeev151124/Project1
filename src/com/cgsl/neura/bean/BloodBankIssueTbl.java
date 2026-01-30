package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * BloodBankIssueTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class BloodBankIssueTbl extends ActionForm {

	// Fields

	private Long bbIssueId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private BloodBankCrossMatchTbl bloodBankCrossMatchTbl;
	private BbComponentSplittingTbl bbComponentSplittingTbl;
	private EmpDetailsTbl empDetailsTbl;
	private String component;
	private String issueStatus;
	private Date issueDate;
	private Date issueTime;
	private String generatedBy;
	private Date generatedDate;
	private String updatedBy;
	private Date updatedDate;
	private Long issuedQty;

	
	// Property accessors

	public Long getBbIssueId() {
		return bbIssueId;
	}

	public void setBbIssueId(Long bbIssueId) {
		this.bbIssueId = bbIssueId;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public BloodBankCrossMatchTbl getBloodBankCrossMatchTbl() {
		return this.bloodBankCrossMatchTbl;
	}

	public void setBloodBankCrossMatchTbl(
			BloodBankCrossMatchTbl bloodBankCrossMatchTbl) {
		this.bloodBankCrossMatchTbl = bloodBankCrossMatchTbl;
	}
	
	public BbComponentSplittingTbl getBbComponentSplittingTbl() {
		return this.bbComponentSplittingTbl;
	}

	public void setBbComponentSplittingTbl(
			BbComponentSplittingTbl bbComponentSplittingTbl) {
		this.bbComponentSplittingTbl = bbComponentSplittingTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public String getComponent() {
		return this.component;
	}

	public void setComponent(String component) {
		this.component = component;
	}

	public String getIssueStatus() {
		return this.issueStatus;
	}

	public void setIssueStatus(String issueStatus) {
		this.issueStatus = issueStatus;
	}

	public Date getIssueDate() {
		return this.issueDate;
	}

	public void setIssueDate(Date issueDate) {
		this.issueDate = issueDate;
	}

	public Date getIssueTime() {
		return this.issueTime;
	}

	public void setIssueTime(Date issueTime) {
		this.issueTime = issueTime;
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
	
	public Long getIssuedQty() {
		return issuedQty;
	}

	public void setIssuedQty(Long issuedQty) {
		this.issuedQty = issuedQty;
	}

}