package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * DepartmentDivisionAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DepartmentDivisionAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer departmentDivisionAssignmentId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl;
	private MasterDivisionTbl masterDivisionTbl;
	private MasterDepartmentTbl masterDepartmentTbl;

	// Constructors

	/** default constructor */
	public DepartmentDivisionAssignmentTbl() {
	}

	/** minimal constructor */
	public DepartmentDivisionAssignmentTbl(MasterDivisionTbl masterDivisionTbl,
			MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDivisionTbl = masterDivisionTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	/** full constructor */
	public DepartmentDivisionAssignmentTbl(
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl,
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl,
			MasterDivisionTbl masterDivisionTbl,
			MasterDepartmentTbl masterDepartmentTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
		this.masterDivisionTbl = masterDivisionTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	// Property accessors

	public Integer getDepartmentDivisionAssignmentId() {
		return this.departmentDivisionAssignmentId;
	}

	public void setDepartmentDivisionAssignmentId(
			Integer departmentDivisionAssignmentId) {
		this.departmentDivisionAssignmentId = departmentDivisionAssignmentId;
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

	public MasterServiceMaterialGroupTbl getMasterServiceMaterialGroupTbl() {
		return this.masterServiceMaterialGroupTbl;
	}

	public void setMasterServiceMaterialGroupTbl(
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl) {
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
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

}