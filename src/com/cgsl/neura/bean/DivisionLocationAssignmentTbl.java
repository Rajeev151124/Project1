package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * DivisionLocationAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DivisionLocationAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer divisionLocationAssignmentId;
	private MasterLocationTbl masterLocationTbl;
	private MasterDivisionTbl masterDivisionTbl;

	// Constructors

	/** default constructor */
	public DivisionLocationAssignmentTbl() {
	}

	/** full constructor */
	public DivisionLocationAssignmentTbl(MasterLocationTbl masterLocationTbl,
			MasterDivisionTbl masterDivisionTbl) {
		this.masterLocationTbl = masterLocationTbl;
		this.masterDivisionTbl = masterDivisionTbl;
	}

	// Property accessors

	public Integer getDivisionLocationAssignmentId() {
		return this.divisionLocationAssignmentId;
	}

	public void setDivisionLocationAssignmentId(
			Integer divisionLocationAssignmentId) {
		this.divisionLocationAssignmentId = divisionLocationAssignmentId;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterDivisionTbl getMasterDivisionTbl() {
		return this.masterDivisionTbl;
	}

	public void setMasterDivisionTbl(MasterDivisionTbl masterDivisionTbl) {
		this.masterDivisionTbl = masterDivisionTbl;
	}

}