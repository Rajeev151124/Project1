package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * AssignCostComponentValuationClassTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AssignCostComponentValuationClassTbl extends ActionForm implements
		java.io.Serializable {

	// Fields

	private Integer assignCostComponentValuationId;
	private MasterGlAccountTbl masterGlAccountTblByCostComponentGlAccountId;
	private MasterGlAccountTbl masterGlAccountTblByValuationGlAccountId;
	private MasterCostComponentTbl masterCostComponentTbl;
	private MasterValuationClassTbl masterValuationClassTbl;
	private String generatedBy;
	// Constructors

	/** default constructor */
	public AssignCostComponentValuationClassTbl() {
	}

	/** full constructor */
	public AssignCostComponentValuationClassTbl(
			MasterGlAccountTbl masterGlAccountTblByCostComponentGlAccountId,
			MasterGlAccountTbl masterGlAccountTblByValuationGlAccountId,
			MasterCostComponentTbl masterCostComponentTbl,
			MasterValuationClassTbl masterValuationClassTbl) {
		this.masterGlAccountTblByCostComponentGlAccountId = masterGlAccountTblByCostComponentGlAccountId;
		this.masterGlAccountTblByValuationGlAccountId = masterGlAccountTblByValuationGlAccountId;
		this.masterCostComponentTbl = masterCostComponentTbl;
		this.masterValuationClassTbl = masterValuationClassTbl;
	}

	// Property accessors

	public Integer getAssignCostComponentValuationId() {
		return this.assignCostComponentValuationId;
	}

	public void setAssignCostComponentValuationId(
			Integer assignCostComponentValuationId) {
		this.assignCostComponentValuationId = assignCostComponentValuationId;
	}

	public MasterGlAccountTbl getMasterGlAccountTblByCostComponentGlAccountId() {
		return this.masterGlAccountTblByCostComponentGlAccountId;
	}

	public void setMasterGlAccountTblByCostComponentGlAccountId(
			MasterGlAccountTbl masterGlAccountTblByCostComponentGlAccountId) {
		this.masterGlAccountTblByCostComponentGlAccountId = masterGlAccountTblByCostComponentGlAccountId;
	}

	public MasterGlAccountTbl getMasterGlAccountTblByValuationGlAccountId() {
		return this.masterGlAccountTblByValuationGlAccountId;
	}

	public void setMasterGlAccountTblByValuationGlAccountId(
			MasterGlAccountTbl masterGlAccountTblByValuationGlAccountId) {
		this.masterGlAccountTblByValuationGlAccountId = masterGlAccountTblByValuationGlAccountId;
	}

	public MasterCostComponentTbl getMasterCostComponentTbl() {
		return this.masterCostComponentTbl;
	}

	public void setMasterCostComponentTbl(
			MasterCostComponentTbl masterCostComponentTbl) {
		this.masterCostComponentTbl = masterCostComponentTbl;
	}

	public MasterValuationClassTbl getMasterValuationClassTbl() {
		return this.masterValuationClassTbl;
	}

	public void setMasterValuationClassTbl(
			MasterValuationClassTbl masterValuationClassTbl) {
		this.masterValuationClassTbl = masterValuationClassTbl;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

}