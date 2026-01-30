package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * WardDeptAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class WardDeptAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer wardDeptAssignmentId;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterWardTbl masterWardTbl;

	// Constructors

	/** default constructor */
	public WardDeptAssignmentTbl() {
	}

	/** full constructor */
	public WardDeptAssignmentTbl(MasterDepartmentTbl masterDepartmentTbl,
			MasterWardTbl masterWardTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.masterWardTbl = masterWardTbl;
	}

	// Property accessors

	public Integer getWardDeptAssignmentId() {
		return this.wardDeptAssignmentId;
	}

	public void setWardDeptAssignmentId(Integer wardDeptAssignmentId) {
		this.wardDeptAssignmentId = wardDeptAssignmentId;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public MasterWardTbl getMasterWardTbl() {
		return this.masterWardTbl;
	}

	public void setMasterWardTbl(MasterWardTbl masterWardTbl) {
		this.masterWardTbl = masterWardTbl;
	}

}