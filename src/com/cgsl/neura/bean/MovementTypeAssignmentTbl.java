package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MovementTypeAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MovementTypeAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer movementTypeAssignmentId;
	private MasterAccountKeyTbl masterAccountKeyTbl;
	private MasterMovementTypeTbl masterMovementTypeTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;

	// Constructors

	/** default constructor */
	public MovementTypeAssignmentTbl() {
	}

	/** full constructor */
	public MovementTypeAssignmentTbl(MasterAccountKeyTbl masterAccountKeyTbl,
			MasterMovementTypeTbl masterMovementTypeTbl,
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterAccountKeyTbl = masterAccountKeyTbl;
		this.masterMovementTypeTbl = masterMovementTypeTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	// Property accessors

	public Integer getMovementTypeAssignmentId() {
		return this.movementTypeAssignmentId;
	}

	public void setMovementTypeAssignmentId(Integer movementTypeAssignmentId) {
		this.movementTypeAssignmentId = movementTypeAssignmentId;
	}

	public MasterAccountKeyTbl getMasterAccountKeyTbl() {
		return this.masterAccountKeyTbl;
	}

	public void setMasterAccountKeyTbl(MasterAccountKeyTbl masterAccountKeyTbl) {
		this.masterAccountKeyTbl = masterAccountKeyTbl;
	}

	public MasterMovementTypeTbl getMasterMovementTypeTbl() {
		return this.masterMovementTypeTbl;
	}

	public void setMasterMovementTypeTbl(
			MasterMovementTypeTbl masterMovementTypeTbl) {
		this.masterMovementTypeTbl = masterMovementTypeTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

}