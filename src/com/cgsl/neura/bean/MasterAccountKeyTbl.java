package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterAccountKeyTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAccountKeyTbl extends ActionForm {

	// Fields

	private Integer accountKeyId;
	private String accountKeyCode;
	private String accountKeyDesc;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDateTime;


	// Property accessors

	public Integer getAccountKeyId() {
		return this.accountKeyId;
	}

	public void setAccountKeyId(Integer accountKeyId) {
		this.accountKeyId = accountKeyId;
	}

	public String getAccountKeyCode() {
		return this.accountKeyCode;
	}

	public void setAccountKeyCode(String accountKeyCode) {
		this.accountKeyCode = accountKeyCode;
	}

	public String getAccountKeyDesc() {
		return this.accountKeyDesc;
	}

	public void setAccountKeyDesc(String accountKeyDesc) {
		this.accountKeyDesc = accountKeyDesc;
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