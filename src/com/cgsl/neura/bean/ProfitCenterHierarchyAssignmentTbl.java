package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * ProfitCenterHierarchyAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ProfitCenterHierarchyAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer profitCenterHierarchyAssignmentId;
	private MasterGroupTbl masterGroupTbl;
	private MasterProfitCenterHierarchyTbl masterProfitCenterHierarchyTbl;

	// Constructors

	/** default constructor */
	public ProfitCenterHierarchyAssignmentTbl() {
	}

	/** minimal constructor */
	public ProfitCenterHierarchyAssignmentTbl(
			MasterProfitCenterHierarchyTbl masterProfitCenterHierarchyTbl) {
		this.masterProfitCenterHierarchyTbl = masterProfitCenterHierarchyTbl;
	}

	/** full constructor */
	public ProfitCenterHierarchyAssignmentTbl(MasterGroupTbl masterGroupTbl,
			MasterProfitCenterHierarchyTbl masterProfitCenterHierarchyTbl) {
		this.masterGroupTbl = masterGroupTbl;
		this.masterProfitCenterHierarchyTbl = masterProfitCenterHierarchyTbl;
	}

	// Property accessors

	public Integer getProfitCenterHierarchyAssignmentId() {
		return this.profitCenterHierarchyAssignmentId;
	}

	public void setProfitCenterHierarchyAssignmentId(
			Integer profitCenterHierarchyAssignmentId) {
		this.profitCenterHierarchyAssignmentId = profitCenterHierarchyAssignmentId;
	}

	public MasterGroupTbl getMasterGroupTbl() {
		return this.masterGroupTbl;
	}

	public void setMasterGroupTbl(MasterGroupTbl masterGroupTbl) {
		this.masterGroupTbl = masterGroupTbl;
	}

	public MasterProfitCenterHierarchyTbl getMasterProfitCenterHierarchyTbl() {
		return this.masterProfitCenterHierarchyTbl;
	}

	public void setMasterProfitCenterHierarchyTbl(
			MasterProfitCenterHierarchyTbl masterProfitCenterHierarchyTbl) {
		this.masterProfitCenterHierarchyTbl = masterProfitCenterHierarchyTbl;
	}

}