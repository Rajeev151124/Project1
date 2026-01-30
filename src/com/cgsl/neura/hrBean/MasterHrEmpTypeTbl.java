package com.cgsl.neura.hrBean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterHrEmpTypeTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterHrEmpTypeTbl implements java.io.Serializable {

	// Fields

	private Integer empHrId;
	private String empHrDesc;
	private Set employeeProfDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterHrEmpTypeTbl() {
	}

	/** minimal constructor */
	public MasterHrEmpTypeTbl(Integer empHrId) {
		this.empHrId = empHrId;
	}

	/** full constructor */
	public MasterHrEmpTypeTbl(Integer empHrId, String empHrDesc,
			Set employeeProfDetailsTbls) {
		this.empHrId = empHrId;
		this.empHrDesc = empHrDesc;
		this.employeeProfDetailsTbls = employeeProfDetailsTbls;
	}

	// Property accessors

	public Integer getEmpHrId() {
		return this.empHrId;
	}

	public void setEmpHrId(Integer empHrId) {
		this.empHrId = empHrId;
	}

	public String getEmpHrDesc() {
		return this.empHrDesc;
	}

	public void setEmpHrDesc(String empHrDesc) {
		this.empHrDesc = empHrDesc;
	}

	public Set getEmployeeProfDetailsTbls() {
		return this.employeeProfDetailsTbls;
	}

	public void setEmployeeProfDetailsTbls(Set employeeProfDetailsTbls) {
		this.employeeProfDetailsTbls = employeeProfDetailsTbls;
	}

}