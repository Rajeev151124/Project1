package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterApplicabilityTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterApplicabilityTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer applicabilityId;
	private String applicabilityDesc;
	private String applicabilityCode;
	private Set masterSchemeDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterApplicabilityTbl() {
	}

	/** minimal constructor */
	public MasterApplicabilityTbl(Integer applicabilityId) {
		this.applicabilityId = applicabilityId;
	}

	/** full constructor */
	public MasterApplicabilityTbl(Integer applicabilityId,
			String applicabilityDesc, String applicabilityCode,
			Set masterSchemeDetailsTbls) {
		this.applicabilityId = applicabilityId;
		this.applicabilityDesc = applicabilityDesc;
		this.applicabilityCode = applicabilityCode;
		this.masterSchemeDetailsTbls = masterSchemeDetailsTbls;
	}

	// Property accessors

	public Integer getApplicabilityId() {
		return this.applicabilityId;
	}

	public void setApplicabilityId(Integer applicabilityId) {
		this.applicabilityId = applicabilityId;
	}

	public String getApplicabilityDesc() {
		return this.applicabilityDesc;
	}

	public void setApplicabilityDesc(String applicabilityDesc) {
		this.applicabilityDesc = applicabilityDesc;
	}

	public String getApplicabilityCode() {
		return this.applicabilityCode;
	}

	public void setApplicabilityCode(String applicabilityCode) {
		this.applicabilityCode = applicabilityCode;
	}

	public Set getMasterSchemeDetailsTbls() {
		return this.masterSchemeDetailsTbls;
	}

	public void setMasterSchemeDetailsTbls(Set masterSchemeDetailsTbls) {
		this.masterSchemeDetailsTbls = masterSchemeDetailsTbls;
	}

}