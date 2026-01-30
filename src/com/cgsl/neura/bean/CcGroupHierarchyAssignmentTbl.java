package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * CcGroupHierarchyAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CcGroupHierarchyAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer ccGroupHierarchyAssignmentId;
	private MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl;
	private MasterCostCenterGroupTbl masterCostCenterGroupTbl;

	// Constructors

	/** default constructor */
	public CcGroupHierarchyAssignmentTbl() {
	}

	/** full constructor */
	public CcGroupHierarchyAssignmentTbl(
			MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl,
			MasterCostCenterGroupTbl masterCostCenterGroupTbl) {
		this.masterCostCenterHierarchyTbl = masterCostCenterHierarchyTbl;
		this.masterCostCenterGroupTbl = masterCostCenterGroupTbl;
	}

	// Property accessors

	public Integer getCcGroupHierarchyAssignmentId() {
		return this.ccGroupHierarchyAssignmentId;
	}

	public void setCcGroupHierarchyAssignmentId(
			Integer ccGroupHierarchyAssignmentId) {
		this.ccGroupHierarchyAssignmentId = ccGroupHierarchyAssignmentId;
	}

	public MasterCostCenterHierarchyTbl getMasterCostCenterHierarchyTbl() {
		return this.masterCostCenterHierarchyTbl;
	}

	public void setMasterCostCenterHierarchyTbl(
			MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl) {
		this.masterCostCenterHierarchyTbl = masterCostCenterHierarchyTbl;
	}

	public MasterCostCenterGroupTbl getMasterCostCenterGroupTbl() {
		return this.masterCostCenterGroupTbl;
	}

	public void setMasterCostCenterGroupTbl(
			MasterCostCenterGroupTbl masterCostCenterGroupTbl) {
		this.masterCostCenterGroupTbl = masterCostCenterGroupTbl;
	}

}