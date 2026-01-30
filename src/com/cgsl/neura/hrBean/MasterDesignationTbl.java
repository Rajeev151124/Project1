package com.cgsl.neura.hrBean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterDesignationTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterDesignationTbl implements java.io.Serializable {

	// Fields

	private Long designId;
	private String designCode;
	private String designDesc;
	private Set employeeProfDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterDesignationTbl() {
	}

	/** minimal constructor */
	public MasterDesignationTbl(Long designId) {
		this.designId = designId;
	}

	/** full constructor */
	public MasterDesignationTbl(Long designId, String designCode,
			String designDesc, Set employeeProfDetailsTbls) {
		this.designId = designId;
		this.designCode = designCode;
		this.designDesc = designDesc;
		this.employeeProfDetailsTbls = employeeProfDetailsTbls;
	}

	// Property accessors

	public Long getDesignId() {
		return this.designId;
	}

	public void setDesignId(Long designId) {
		this.designId = designId;
	}

	public String getDesignCode() {
		return this.designCode;
	}

	public void setDesignCode(String designCode) {
		this.designCode = designCode;
	}

	public String getDesignDesc() {
		return this.designDesc;
	}

	public void setDesignDesc(String designDesc) {
		this.designDesc = designDesc;
	}

	public Set getEmployeeProfDetailsTbls() {
		return this.employeeProfDetailsTbls;
	}

	public void setEmployeeProfDetailsTbls(Set employeeProfDetailsTbls) {
		this.employeeProfDetailsTbls = employeeProfDetailsTbls;
	}

}