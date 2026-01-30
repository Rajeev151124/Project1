package com.cgsl.neura.hrBean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterPositionTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterPositionTbl implements java.io.Serializable {

	// Fields

	private Long positionId;
	private String positionCode;
	private String positionDesc;
	private Set employeeProfDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterPositionTbl() {
	}

	/** minimal constructor */
	public MasterPositionTbl(Long positionId) {
		this.positionId = positionId;
	}

	/** full constructor */
	public MasterPositionTbl(Long positionId, String positionCode,
			String positionDesc, Set employeeProfDetailsTbls) {
		this.positionId = positionId;
		this.positionCode = positionCode;
		this.positionDesc = positionDesc;
		this.employeeProfDetailsTbls = employeeProfDetailsTbls;
	}

	// Property accessors

	public Long getPositionId() {
		return this.positionId;
	}

	public void setPositionId(Long positionId) {
		this.positionId = positionId;
	}

	public String getPositionCode() {
		return this.positionCode;
	}

	public void setPositionCode(String positionCode) {
		this.positionCode = positionCode;
	}

	public String getPositionDesc() {
		return this.positionDesc;
	}

	public void setPositionDesc(String positionDesc) {
		this.positionDesc = positionDesc;
	}

	public Set getEmployeeProfDetailsTbls() {
		return this.employeeProfDetailsTbls;
	}

	public void setEmployeeProfDetailsTbls(Set employeeProfDetailsTbls) {
		this.employeeProfDetailsTbls = employeeProfDetailsTbls;
	}

}