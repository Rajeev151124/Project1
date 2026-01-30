package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterAccountAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAccountAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer accountAssignmentId;
	private String accountAssignmentCode;
	private String accountAssignmentDesc;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDateTime;
	
	// Property accessors	
	public Integer getAccountAssignmentId() {
		return accountAssignmentId;
	}
	public void setAccountAssignmentId(Integer accountAssignmentId) {
		this.accountAssignmentId = accountAssignmentId;
	}
	public String getAccountAssignmentCode() {
		return accountAssignmentCode;
	}
	public void setAccountAssignmentCode(String accountAssignmentCode) {
		this.accountAssignmentCode = accountAssignmentCode;
	}
	public String getAccountAssignmentDesc() {
		return accountAssignmentDesc;
	}
	public void setAccountAssignmentDesc(String accountAssignmentDesc) {
		this.accountAssignmentDesc = accountAssignmentDesc;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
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
	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}
	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}

}