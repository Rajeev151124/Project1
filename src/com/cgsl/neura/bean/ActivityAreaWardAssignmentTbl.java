package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * ActivityAreaWardAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ActivityAreaWardAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer activityAreaWardAssignmentId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterDivisionTbl masterDivisionTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterActivityAreaTbl masterActivityAreaTbl;
	private MasterWardTbl masterWardTbl;

	// Constructors

	/** default constructor */
	public ActivityAreaWardAssignmentTbl() {
	}

	/** minimal constructor */
	public ActivityAreaWardAssignmentTbl(
			MasterDepartmentTbl masterDepartmentTbl,
			MasterActivityAreaTbl masterActivityAreaTbl,
			MasterWardTbl masterWardTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.masterActivityAreaTbl = masterActivityAreaTbl;
		this.masterWardTbl = masterWardTbl;
	}

	/** full constructor */
	public ActivityAreaWardAssignmentTbl(
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl,
			MasterDivisionTbl masterDivisionTbl,
			MasterDepartmentTbl masterDepartmentTbl,
			MasterActivityAreaTbl masterActivityAreaTbl,
			MasterWardTbl masterWardTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterDivisionTbl = masterDivisionTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.masterActivityAreaTbl = masterActivityAreaTbl;
		this.masterWardTbl = masterWardTbl;
	}

	// Property accessors

	public Integer getActivityAreaWardAssignmentId() {
		return this.activityAreaWardAssignmentId;
	}

	public void setActivityAreaWardAssignmentId(
			Integer activityAreaWardAssignmentId) {
		this.activityAreaWardAssignmentId = activityAreaWardAssignmentId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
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

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public MasterActivityAreaTbl getMasterActivityAreaTbl() {
		return this.masterActivityAreaTbl;
	}

	public void setMasterActivityAreaTbl(
			MasterActivityAreaTbl masterActivityAreaTbl) {
		this.masterActivityAreaTbl = masterActivityAreaTbl;
	}

	public MasterWardTbl getMasterWardTbl() {
		return this.masterWardTbl;
	}

	public void setMasterWardTbl(MasterWardTbl masterWardTbl) {
		this.masterWardTbl = masterWardTbl;
	}

}