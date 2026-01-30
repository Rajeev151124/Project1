package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * CcHierarchyGroupAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CcHierarchyGroupAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer ccHierarchyGroupAssignmentId;
	private MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl;
	private MasterGroupTbl masterGroupTbl;

	// Constructors

	/** default constructor */
	public CcHierarchyGroupAssignmentTbl() {
	}

	/** full constructor */
	public CcHierarchyGroupAssignmentTbl(
			MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl,
			MasterGroupTbl masterGroupTbl) {
		this.masterCostCenterHierarchyTbl = masterCostCenterHierarchyTbl;
		this.masterGroupTbl = masterGroupTbl;
	}

	// Property accessors

	public Integer getCcHierarchyGroupAssignmentId() {
		return this.ccHierarchyGroupAssignmentId;
	}

	public void setCcHierarchyGroupAssignmentId(
			Integer ccHierarchyGroupAssignmentId) {
		this.ccHierarchyGroupAssignmentId = ccHierarchyGroupAssignmentId;
	}

	public MasterCostCenterHierarchyTbl getMasterCostCenterHierarchyTbl() {
		return this.masterCostCenterHierarchyTbl;
	}

	public void setMasterCostCenterHierarchyTbl(
			MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl) {
		this.masterCostCenterHierarchyTbl = masterCostCenterHierarchyTbl;
	}

	public MasterGroupTbl getMasterGroupTbl() {
		return this.masterGroupTbl;
	}

	public void setMasterGroupTbl(MasterGroupTbl masterGroupTbl) {
		this.masterGroupTbl = masterGroupTbl;
	}

}