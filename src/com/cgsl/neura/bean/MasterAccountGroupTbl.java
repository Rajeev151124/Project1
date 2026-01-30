package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterAccountGroupTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAccountGroupTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer accountGroupId;
	private String accountGroupCode;
	private String accountGroupDesc;
	private Long fromNo;
	private Long toNo;
	private String accountType;
	private Set masterAccountGroupAssignmentTbls = new HashSet(0);
	private Set masterGlAccountTbls = new HashSet(0);
	private String updatedBy;
	private Date updatedTime;
	private String generatedBy;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public MasterAccountGroupTbl() {
	}

	/** full constructor */
	public MasterAccountGroupTbl(String accountGroupCode,
			String accountGroupDesc, Long fromNo, Long toNo,
			Set masterAccountGroupAssignmentTbls, Set masterVendorTbls,
			Set masterGlAccountTbls) {
		this.accountGroupCode = accountGroupCode;
		this.accountGroupDesc = accountGroupDesc;
		this.fromNo = fromNo;
		this.toNo = toNo;
		this.masterAccountGroupAssignmentTbls = masterAccountGroupAssignmentTbls;
		this.masterGlAccountTbls = masterGlAccountTbls;
	}

	// Property accessors

	public Integer getAccountGroupId() {
		return this.accountGroupId;
	}

	public void setAccountGroupId(Integer accountGroupId) {
		this.accountGroupId = accountGroupId;
	}

	public String getAccountGroupCode() {
		return this.accountGroupCode;
	}

	public void setAccountGroupCode(String accountGroupCode) {
		this.accountGroupCode = accountGroupCode;
	}

	public String getAccountGroupDesc() {
		return this.accountGroupDesc;
	}

	public void setAccountGroupDesc(String accountGroupDesc) {
		this.accountGroupDesc = accountGroupDesc;
	}

	public Long getFromNo() {
		return this.fromNo;
	}

	public void setFromNo(Long fromNo) {
		this.fromNo = fromNo;
	}

	public Long getToNo() {
		return this.toNo;
	}

	public void setToNo(Long toNo) {
		this.toNo = toNo;
	}

	public Set getMasterAccountGroupAssignmentTbls() {
		return this.masterAccountGroupAssignmentTbls;
	}

	public void setMasterAccountGroupAssignmentTbls(
			Set masterAccountGroupAssignmentTbls) {
		this.masterAccountGroupAssignmentTbls = masterAccountGroupAssignmentTbls;
	}

	public Set getMasterGlAccountTbls() {
		return this.masterGlAccountTbls;
	}

	public void setMasterGlAccountTbls(Set masterGlAccountTbls) {
		this.masterGlAccountTbls = masterGlAccountTbls;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedTime() {
		return updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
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

}