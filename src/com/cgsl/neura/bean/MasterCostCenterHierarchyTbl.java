package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterCostCenterHierarchyTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCostCenterHierarchyTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer costCenterHierarchyId;
	private String costCenterHierarchyCode;
	private String costCenterHierarchyDesc;
	private Set masterControlAreaTbls = new HashSet(0);
	private Set costCenterAssignmentTbls = new HashSet(0);
	private Set ccHierarchyGroupAssignmentTbls = new HashSet(0);
	private Set ccGroupHierarchyAssignmentTbls = new HashSet(0);
	private Set empDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCostCenterHierarchyTbl() {
	}

	/** minimal constructor */
	public MasterCostCenterHierarchyTbl(String costCenterHierarchyCode) {
		this.costCenterHierarchyCode = costCenterHierarchyCode;
	}

	/** full constructor */
	public MasterCostCenterHierarchyTbl(String costCenterHierarchyCode,
			String costCenterHierarchyDesc, Set masterControlAreaTbls,
			Set costCenterAssignmentTbls, Set ccHierarchyGroupAssignmentTbls,
			Set ccGroupHierarchyAssignmentTbls, Set empDetailsTbls) {
		this.costCenterHierarchyCode = costCenterHierarchyCode;
		this.costCenterHierarchyDesc = costCenterHierarchyDesc;
		this.masterControlAreaTbls = masterControlAreaTbls;
		this.costCenterAssignmentTbls = costCenterAssignmentTbls;
		this.ccHierarchyGroupAssignmentTbls = ccHierarchyGroupAssignmentTbls;
		this.ccGroupHierarchyAssignmentTbls = ccGroupHierarchyAssignmentTbls;
		this.empDetailsTbls = empDetailsTbls;
	}

	// Property accessors

	public Integer getCostCenterHierarchyId() {
		return this.costCenterHierarchyId;
	}

	public void setCostCenterHierarchyId(Integer costCenterHierarchyId) {
		this.costCenterHierarchyId = costCenterHierarchyId;
	}

	public String getCostCenterHierarchyCode() {
		return this.costCenterHierarchyCode;
	}

	public void setCostCenterHierarchyCode(String costCenterHierarchyCode) {
		this.costCenterHierarchyCode = costCenterHierarchyCode;
	}

	public String getCostCenterHierarchyDesc() {
		return this.costCenterHierarchyDesc;
	}

	public void setCostCenterHierarchyDesc(String costCenterHierarchyDesc) {
		this.costCenterHierarchyDesc = costCenterHierarchyDesc;
	}

	public Set getMasterControlAreaTbls() {
		return this.masterControlAreaTbls;
	}

	public void setMasterControlAreaTbls(Set masterControlAreaTbls) {
		this.masterControlAreaTbls = masterControlAreaTbls;
	}

	public Set getCostCenterAssignmentTbls() {
		return this.costCenterAssignmentTbls;
	}

	public void setCostCenterAssignmentTbls(Set costCenterAssignmentTbls) {
		this.costCenterAssignmentTbls = costCenterAssignmentTbls;
	}

	public Set getCcHierarchyGroupAssignmentTbls() {
		return this.ccHierarchyGroupAssignmentTbls;
	}

	public void setCcHierarchyGroupAssignmentTbls(
			Set ccHierarchyGroupAssignmentTbls) {
		this.ccHierarchyGroupAssignmentTbls = ccHierarchyGroupAssignmentTbls;
	}

	public Set getCcGroupHierarchyAssignmentTbls() {
		return this.ccGroupHierarchyAssignmentTbls;
	}

	public void setCcGroupHierarchyAssignmentTbls(
			Set ccGroupHierarchyAssignmentTbls) {
		this.ccGroupHierarchyAssignmentTbls = ccGroupHierarchyAssignmentTbls;
	}

	public Set getEmpDetailsTbls() {
		return this.empDetailsTbls;
	}

	public void setEmpDetailsTbls(Set empDetailsTbls) {
		this.empDetailsTbls = empDetailsTbls;
	}

}