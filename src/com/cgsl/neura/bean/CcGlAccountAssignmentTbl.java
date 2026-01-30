package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * CcGlAccountAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CcGlAccountAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer ccGlAccountAssignmentId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterCostComponentTbl masterCostComponentTbl;
	private MasterGlAccountTbl masterGlAccountTbl;

	// Constructors

	/** default constructor */
	public CcGlAccountAssignmentTbl() {
	}

	/** minimal constructor */
	public CcGlAccountAssignmentTbl(
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterCostComponentTbl masterCostComponentTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterCostComponentTbl = masterCostComponentTbl;
	}

	/** full constructor */
	public CcGlAccountAssignmentTbl(
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterCostComponentTbl masterCostComponentTbl,
			MasterGlAccountTbl masterGlAccountTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterCostComponentTbl = masterCostComponentTbl;
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	// Property accessors

	public Integer getCcGlAccountAssignmentId() {
		return this.ccGlAccountAssignmentId;
	}

	public void setCcGlAccountAssignmentId(Integer ccGlAccountAssignmentId) {
		this.ccGlAccountAssignmentId = ccGlAccountAssignmentId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterCostComponentTbl getMasterCostComponentTbl() {
		return this.masterCostComponentTbl;
	}

	public void setMasterCostComponentTbl(
			MasterCostComponentTbl masterCostComponentTbl) {
		this.masterCostComponentTbl = masterCostComponentTbl;
	}

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

}