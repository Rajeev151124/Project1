package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * ProfitCenterGroupAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ProfitCenterGroupAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer profitCenterGroupAssignmentId;
	private MasterProfitCenterGroupTbl masterProfitCenterGroupTbl;
	private MasterProfitCenterHierarchyTbl masterProfitCenterHierarchyTbl;

	// Constructors

	/** default constructor */
	public ProfitCenterGroupAssignmentTbl() {
	}

	/** minimal constructor */
	public ProfitCenterGroupAssignmentTbl(
			MasterProfitCenterGroupTbl masterProfitCenterGroupTbl) {
		this.masterProfitCenterGroupTbl = masterProfitCenterGroupTbl;
	}

	/** full constructor */
	public ProfitCenterGroupAssignmentTbl(
			MasterProfitCenterGroupTbl masterProfitCenterGroupTbl,
			MasterProfitCenterHierarchyTbl masterProfitCenterHierarchyTbl) {
		this.masterProfitCenterGroupTbl = masterProfitCenterGroupTbl;
		this.masterProfitCenterHierarchyTbl = masterProfitCenterHierarchyTbl;
	}

	// Property accessors

	public Integer getProfitCenterGroupAssignmentId() {
		return this.profitCenterGroupAssignmentId;
	}

	public void setProfitCenterGroupAssignmentId(
			Integer profitCenterGroupAssignmentId) {
		this.profitCenterGroupAssignmentId = profitCenterGroupAssignmentId;
	}

	public MasterProfitCenterGroupTbl getMasterProfitCenterGroupTbl() {
		return this.masterProfitCenterGroupTbl;
	}

	public void setMasterProfitCenterGroupTbl(
			MasterProfitCenterGroupTbl masterProfitCenterGroupTbl) {
		this.masterProfitCenterGroupTbl = masterProfitCenterGroupTbl;
	}

	public MasterProfitCenterHierarchyTbl getMasterProfitCenterHierarchyTbl() {
		return this.masterProfitCenterHierarchyTbl;
	}

	public void setMasterProfitCenterHierarchyTbl(
			MasterProfitCenterHierarchyTbl masterProfitCenterHierarchyTbl) {
		this.masterProfitCenterHierarchyTbl = masterProfitCenterHierarchyTbl;
	}

}