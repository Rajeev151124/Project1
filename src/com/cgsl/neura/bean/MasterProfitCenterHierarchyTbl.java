package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterProfitCenterHierarchyTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterProfitCenterHierarchyTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer profitCenterHierarchyId;
	private String profitCenterHierarchyCode;
	private String profitCenterHierarchyDesc;
	private Set profitCenterAssignmentTbls = new HashSet(0);
	private Set profitCenterGroupAssignmentTbls = new HashSet(0);
	private Set profitCenterHierarchyAssignmentTbls = new HashSet(0);
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Date generatedTime;
	// Constructors

	/** default constructor */
	public MasterProfitCenterHierarchyTbl() {
	}

	/** full constructor */
	public MasterProfitCenterHierarchyTbl(String profitCenterHierarchyCode,
			String profitCenterHierarchyDesc, Set profitCenterAssignmentTbls,
			Set profitCenterGroupAssignmentTbls,
			Set profitCenterHierarchyAssignmentTbls) {
		this.profitCenterHierarchyCode = profitCenterHierarchyCode;
		this.profitCenterHierarchyDesc = profitCenterHierarchyDesc;
		this.profitCenterAssignmentTbls = profitCenterAssignmentTbls;
		this.profitCenterGroupAssignmentTbls = profitCenterGroupAssignmentTbls;
		this.profitCenterHierarchyAssignmentTbls = profitCenterHierarchyAssignmentTbls;
		this.generatedBy = generatedBy;
		this.updatedBy = updatedBy;
		this.generatedDate = generatedDate;
		this.updatedDateTime = updatedDateTime;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public Integer getProfitCenterHierarchyId() {
		return this.profitCenterHierarchyId;
	}

	public void setProfitCenterHierarchyId(Integer profitCenterHierarchyId) {
		this.profitCenterHierarchyId = profitCenterHierarchyId;
	}

	public String getProfitCenterHierarchyCode() {
		return this.profitCenterHierarchyCode;
	}

	public void setProfitCenterHierarchyCode(String profitCenterHierarchyCode) {
		this.profitCenterHierarchyCode = profitCenterHierarchyCode;
	}

	public String getProfitCenterHierarchyDesc() {
		return this.profitCenterHierarchyDesc;
	}

	public void setProfitCenterHierarchyDesc(String profitCenterHierarchyDesc) {
		this.profitCenterHierarchyDesc = profitCenterHierarchyDesc;
	}

	public Set getProfitCenterAssignmentTbls() {
		return this.profitCenterAssignmentTbls;
	}

	public void setProfitCenterAssignmentTbls(Set profitCenterAssignmentTbls) {
		this.profitCenterAssignmentTbls = profitCenterAssignmentTbls;
	}

	public Set getProfitCenterGroupAssignmentTbls() {
		return this.profitCenterGroupAssignmentTbls;
	}

	public void setProfitCenterGroupAssignmentTbls(
			Set profitCenterGroupAssignmentTbls) {
		this.profitCenterGroupAssignmentTbls = profitCenterGroupAssignmentTbls;
	}

	public Set getProfitCenterHierarchyAssignmentTbls() {
		return this.profitCenterHierarchyAssignmentTbls;
	}

	public void setProfitCenterHierarchyAssignmentTbls(
			Set profitCenterHierarchyAssignmentTbls) {
		this.profitCenterHierarchyAssignmentTbls = profitCenterHierarchyAssignmentTbls;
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
	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}
	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
}