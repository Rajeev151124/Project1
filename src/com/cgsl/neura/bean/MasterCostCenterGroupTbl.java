package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterCostCenterGroupTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCostCenterGroupTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer costCenterGroupId;
	private String costCenterGroupCode;
	private String costCenterGroupDesc;
	private Set costCenterAssignmentTbls = new HashSet(0);
	private Set ccGroupHierarchyAssignmentTbls = new HashSet(0);
	
	//new code
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public MasterCostCenterGroupTbl() {
	}

	/** full constructor */
	public MasterCostCenterGroupTbl(String costCenterGroupCode,
			String costCenterGroupDesc, Set costCenterAssignmentTbls,
			Set ccGroupHierarchyAssignmentTbls) {
		this.costCenterGroupCode = costCenterGroupCode;
		this.costCenterGroupDesc = costCenterGroupDesc;
		this.costCenterAssignmentTbls = costCenterAssignmentTbls;
		this.ccGroupHierarchyAssignmentTbls = ccGroupHierarchyAssignmentTbls;
	}

	// Property accessors

	public Integer getCostCenterGroupId() {
		return this.costCenterGroupId;
	}

	public void setCostCenterGroupId(Integer costCenterGroupId) {
		this.costCenterGroupId = costCenterGroupId;
	}

	public String getCostCenterGroupCode() {
		return this.costCenterGroupCode;
	}

	public void setCostCenterGroupCode(String costCenterGroupCode) {
		this.costCenterGroupCode = costCenterGroupCode;
	}

	public String getCostCenterGroupDesc() {
		return this.costCenterGroupDesc;
	}

	public void setCostCenterGroupDesc(String costCenterGroupDesc) {
		this.costCenterGroupDesc = costCenterGroupDesc;
	}

	public Set getCostCenterAssignmentTbls() {
		return this.costCenterAssignmentTbls;
	}

	public void setCostCenterAssignmentTbls(Set costCenterAssignmentTbls) {
		this.costCenterAssignmentTbls = costCenterAssignmentTbls;
	}

	public Set getCcGroupHierarchyAssignmentTbls() {
		return this.ccGroupHierarchyAssignmentTbls;
	}

	public void setCcGroupHierarchyAssignmentTbls(
			Set ccGroupHierarchyAssignmentTbls) {
		this.ccGroupHierarchyAssignmentTbls = ccGroupHierarchyAssignmentTbls;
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