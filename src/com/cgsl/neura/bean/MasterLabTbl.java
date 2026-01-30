package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterLabTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterLabTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer labId;
	private MasterDepartmentTbl masterDepartmentTbl;
	private String labDesc;
	private Set masterTestgroupTbls = new HashSet(0);
	private Set masterTestTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterLabTbl() {
	}

	/** full constructor */
	public MasterLabTbl(MasterDepartmentTbl masterDepartmentTbl,
			String labDesc, Set masterTestgroupTbls, Set masterTestTbls) {
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.labDesc = labDesc;
		this.masterTestgroupTbls = masterTestgroupTbls;
		this.masterTestTbls = masterTestTbls;
	}

	// Property accessors

	public Integer getLabId() {
		return this.labId;
	}

	public void setLabId(Integer labId) {
		this.labId = labId;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public String getLabDesc() {
		return this.labDesc;
	}

	public void setLabDesc(String labDesc) {
		this.labDesc = labDesc;
	}

	public Set getMasterTestgroupTbls() {
		return this.masterTestgroupTbls;
	}

	public void setMasterTestgroupTbls(Set masterTestgroupTbls) {
		this.masterTestgroupTbls = masterTestgroupTbls;
	}

	public Set getMasterTestTbls() {
		return this.masterTestTbls;
	}

	public void setMasterTestTbls(Set masterTestTbls) {
		this.masterTestTbls = masterTestTbls;
	}

}