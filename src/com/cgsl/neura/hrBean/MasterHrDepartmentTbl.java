package com.cgsl.neura.hrBean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterHrDepartmentTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterHrDepartmentTbl implements java.io.Serializable {

	// Fields

	private Integer deptHrId;
	private String deptHrCode;
	private String deptHrDesc;
	private Set employeeProfDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterHrDepartmentTbl() {
	}

	/** minimal constructor */
	public MasterHrDepartmentTbl(Integer deptHrId) {
		this.deptHrId = deptHrId;
	}

	/** full constructor */
	public MasterHrDepartmentTbl(Integer deptHrId, String deptHrCode,
			String deptHrDesc, Set employeeProfDetailsTbls) {
		this.deptHrId = deptHrId;
		this.deptHrCode = deptHrCode;
		this.deptHrDesc = deptHrDesc;
		this.employeeProfDetailsTbls = employeeProfDetailsTbls;
	}

	// Property accessors

	public Integer getDeptHrId() {
		return this.deptHrId;
	}

	public void setDeptHrId(Integer deptHrId) {
		this.deptHrId = deptHrId;
	}

	public String getDeptHrCode() {
		return this.deptHrCode;
	}

	public void setDeptHrCode(String deptHrCode) {
		this.deptHrCode = deptHrCode;
	}

	public String getDeptHrDesc() {
		return this.deptHrDesc;
	}

	public void setDeptHrDesc(String deptHrDesc) {
		this.deptHrDesc = deptHrDesc;
	}

	public Set getEmployeeProfDetailsTbls() {
		return this.employeeProfDetailsTbls;
	}

	public void setEmployeeProfDetailsTbls(Set employeeProfDetailsTbls) {
		this.employeeProfDetailsTbls = employeeProfDetailsTbls;
	}

}