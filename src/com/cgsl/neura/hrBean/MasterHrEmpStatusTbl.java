package com.cgsl.neura.hrBean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterHrEmpStatusTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterHrEmpStatusTbl implements java.io.Serializable {

	// Fields

	private Long empStatusId;
	private String empStatusDesc;
	private Set employeeProfDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterHrEmpStatusTbl() {
	}

	/** minimal constructor */
	public MasterHrEmpStatusTbl(Long empStatusId) {
		this.empStatusId = empStatusId;
	}

	/** full constructor */
	public MasterHrEmpStatusTbl(Long empStatusId, String empStatusDesc,
			Set employeeProfDetailsTbls) {
		this.empStatusId = empStatusId;
		this.empStatusDesc = empStatusDesc;
		this.employeeProfDetailsTbls = employeeProfDetailsTbls;
	}

	// Property accessors

	public Long getEmpStatusId() {
		return this.empStatusId;
	}

	public void setEmpStatusId(Long empStatusId) {
		this.empStatusId = empStatusId;
	}

	public String getEmpStatusDesc() {
		return this.empStatusDesc;
	}

	public void setEmpStatusDesc(String empStatusDesc) {
		this.empStatusDesc = empStatusDesc;
	}

	public Set getEmployeeProfDetailsTbls() {
		return this.employeeProfDetailsTbls;
	}

	public void setEmployeeProfDetailsTbls(Set employeeProfDetailsTbls) {
		this.employeeProfDetailsTbls = employeeProfDetailsTbls;
	}

}