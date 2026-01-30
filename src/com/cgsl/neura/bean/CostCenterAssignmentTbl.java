package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * CostCenterAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CostCenterAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer costCenterAssignmentId;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl;
	private MasterCostCenterGroupTbl masterCostCenterGroupTbl;
	private MasterLocationTbl masterLocationTbl;

	// Constructors

	/** default constructor */
	public CostCenterAssignmentTbl() {
	}

	/** minimal constructor */
	public CostCenterAssignmentTbl(MasterCostCenterTbl masterCostCenterTbl,
			MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl,
			MasterCostCenterGroupTbl masterCostCenterGroupTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
		this.masterCostCenterHierarchyTbl = masterCostCenterHierarchyTbl;
		this.masterCostCenterGroupTbl = masterCostCenterGroupTbl;
	}

	/** full constructor */
	public CostCenterAssignmentTbl(MasterCostCenterTbl masterCostCenterTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl,
			MasterCostCenterGroupTbl masterCostCenterGroupTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterCostCenterHierarchyTbl = masterCostCenterHierarchyTbl;
		this.masterCostCenterGroupTbl = masterCostCenterGroupTbl;
	}

	// Property accessors

	public Integer getCostCenterAssignmentId() {
		return this.costCenterAssignmentId;
	}

	public void setCostCenterAssignmentId(Integer costCenterAssignmentId) {
		this.costCenterAssignmentId = costCenterAssignmentId;
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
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

	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	
	
}