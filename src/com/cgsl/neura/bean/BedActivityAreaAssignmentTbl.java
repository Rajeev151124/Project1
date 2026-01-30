package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * BedActivityAreaAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class BedActivityAreaAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer bedActivityAreaAssignmentId;
	private MasterBedTbl masterBedTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterDivisionTbl masterDivisionTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterActivityAreaTbl masterActivityAreaTbl;
	private MasterWardTbl masterWardTbl;

	// Constructors

	/** default constructor */
	public BedActivityAreaAssignmentTbl() {
	}

	/** minimal constructor */
	public BedActivityAreaAssignmentTbl(MasterBedTbl masterBedTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl,
			MasterActivityAreaTbl masterActivityAreaTbl) {
		this.masterBedTbl = masterBedTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterActivityAreaTbl = masterActivityAreaTbl;
	}

	/** full constructor */
	public BedActivityAreaAssignmentTbl(MasterBedTbl masterBedTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl,
			MasterDivisionTbl masterDivisionTbl,
			MasterDepartmentTbl masterDepartmentTbl,
			MasterActivityAreaTbl masterActivityAreaTbl,
			MasterWardTbl masterWardTbl) {
		this.masterBedTbl = masterBedTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterDivisionTbl = masterDivisionTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.masterActivityAreaTbl = masterActivityAreaTbl;
		this.masterWardTbl = masterWardTbl;
	}

	// Property accessors

	public Integer getBedActivityAreaAssignmentId() {
		return this.bedActivityAreaAssignmentId;
	}

	public void setBedActivityAreaAssignmentId(
			Integer bedActivityAreaAssignmentId) {
		this.bedActivityAreaAssignmentId = bedActivityAreaAssignmentId;
	}

	public MasterBedTbl getMasterBedTbl() {
		return this.masterBedTbl;
	}

	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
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