package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterDeptDocWardTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDeptDocWardTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer deptDocWardId;
	private EmpDetailsTbl empDetailsTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterWardTbl masterWardTbl;
	private String generatedBy;

	// Constructors

	/** default constructor */
	public MasterDeptDocWardTbl() {
	}

	/** minimal constructor */
	public MasterDeptDocWardTbl(MasterDepartmentTbl masterDepartmentTbl,
			MasterWardTbl masterWardTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.masterWardTbl = masterWardTbl;
	}

	/** full constructor */
	public MasterDeptDocWardTbl(EmpDetailsTbl empDetailsTbl,
			MasterDepartmentTbl masterDepartmentTbl, MasterWardTbl masterWardTbl) {
		this.empDetailsTbl = empDetailsTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.masterWardTbl = masterWardTbl;
	}

	// Property accessors

	public Integer getDeptDocWardId() {
		return this.deptDocWardId;
	}

	public void setDeptDocWardId(Integer deptDocWardId) {
		this.deptDocWardId = deptDocWardId;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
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

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

}