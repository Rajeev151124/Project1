package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterGeneralledgerSeAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterGeneralledgerSeAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer generalledgerSeAssignmentId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterGeneralLedgerTbl masterGeneralLedgerTbl;

	// Constructors

	/** default constructor */
	public MasterGeneralledgerSeAssignmentTbl() {
	}

	/** full constructor */
	public MasterGeneralledgerSeAssignmentTbl(
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterGeneralLedgerTbl masterGeneralLedgerTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterGeneralLedgerTbl = masterGeneralLedgerTbl;
	}

	// Property accessors

	public Integer getGeneralledgerSeAssignmentId() {
		return this.generalledgerSeAssignmentId;
	}

	public void setGeneralledgerSeAssignmentId(
			Integer generalledgerSeAssignmentId) {
		this.generalledgerSeAssignmentId = generalledgerSeAssignmentId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterGeneralLedgerTbl getMasterGeneralLedgerTbl() {
		return this.masterGeneralLedgerTbl;
	}

	public void setMasterGeneralLedgerTbl(
			MasterGeneralLedgerTbl masterGeneralLedgerTbl) {
		this.masterGeneralLedgerTbl = masterGeneralLedgerTbl;
	}

}