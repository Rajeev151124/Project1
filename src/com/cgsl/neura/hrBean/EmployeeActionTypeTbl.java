package com.cgsl.neura.hrBean;

import java.util.HashSet;
import java.util.Set;

/**
 * EmployeeActionTypeTbl entity. @author MyEclipse Persistence Tools
 */

public class EmployeeActionTypeTbl implements java.io.Serializable {

	// Fields

	private Long actionTypeId;
	private String actionTypeCode;
	private String actionTypeDesc;
	private Set employeeProfDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public EmployeeActionTypeTbl() {
	}

	/** minimal constructor */
	public EmployeeActionTypeTbl(Long actionTypeId) {
		this.actionTypeId = actionTypeId;
	}

	/** full constructor */
	public EmployeeActionTypeTbl(Long actionTypeId, String actionTypeCode,
			String actionTypeDesc, Set employeeProfDetailsTbls) {
		this.actionTypeId = actionTypeId;
		this.actionTypeCode = actionTypeCode;
		this.actionTypeDesc = actionTypeDesc;
		this.employeeProfDetailsTbls = employeeProfDetailsTbls;
	}

	// Property accessors

	public Long getActionTypeId() {
		return this.actionTypeId;
	}

	public void setActionTypeId(Long actionTypeId) {
		this.actionTypeId = actionTypeId;
	}

	public String getActionTypeCode() {
		return this.actionTypeCode;
	}

	public void setActionTypeCode(String actionTypeCode) {
		this.actionTypeCode = actionTypeCode;
	}

	public String getActionTypeDesc() {
		return this.actionTypeDesc;
	}

	public void setActionTypeDesc(String actionTypeDesc) {
		this.actionTypeDesc = actionTypeDesc;
	}

	public Set getEmployeeProfDetailsTbls() {
		return this.employeeProfDetailsTbls;
	}

	public void setEmployeeProfDetailsTbls(Set employeeProfDetailsTbls) {
		this.employeeProfDetailsTbls = employeeProfDetailsTbls;
	}

}