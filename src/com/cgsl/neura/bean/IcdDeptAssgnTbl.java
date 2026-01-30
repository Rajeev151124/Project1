package com.cgsl.neura.bean;

import java.util.Date;

/**
 * IcdDeptAssgnTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IcdDeptAssgnTbl implements java.io.Serializable {

	// Fields

	private Integer icdDeptAssgnId;
	private MasterIcdCodesTbl masterIcdCodesTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private String generatedBy;
	private Date generatedDate;
	private masterIcdCodesDllTbl masterIcdCodesDllTbl;

	// Constructors

	/** default constructor */
	public IcdDeptAssgnTbl() {
	}

	/** full constructor */
	public IcdDeptAssgnTbl(MasterIcdCodesTbl masterIcdCodesTbl,
			MasterDepartmentTbl masterDepartmentTbl, String generatedBy,
			Date generatedDate) {
		this.masterIcdCodesTbl = masterIcdCodesTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
	}

	// Property accessors

	public Integer getIcdDeptAssgnId() {
		return this.icdDeptAssgnId;
	}

	public void setIcdDeptAssgnId(Integer icdDeptAssgnId) {
		this.icdDeptAssgnId = icdDeptAssgnId;
	}

	public MasterIcdCodesTbl getMasterIcdCodesTbl() {
		return this.masterIcdCodesTbl;
	}

	public void setMasterIcdCodesTbl(MasterIcdCodesTbl masterIcdCodesTbl) {
		this.masterIcdCodesTbl = masterIcdCodesTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public masterIcdCodesDllTbl getMasterIcdCodesDllTbl() {
		return masterIcdCodesDllTbl;
	}

	public void setMasterIcdCodesDllTbl(masterIcdCodesDllTbl masterIcdCodesDllTbl) {
		this.masterIcdCodesDllTbl = masterIcdCodesDllTbl;
	}
	

}