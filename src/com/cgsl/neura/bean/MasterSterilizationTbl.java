package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterSterilizationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterSterilizationTbl extends ActionForm {

	// Fields

	private Long sterlId;
	private String sterlCode;
	private String sterlDesc;
	private Set cssdMiscellaneousTbls = new HashSet(0);

	

	// Property accessors

	public Long getSterlId() {
		return this.sterlId;
	}

	public void setSterlId(Long sterlId) {
		this.sterlId = sterlId;
	}

	public String getSterlCode() {
		return this.sterlCode;
	}

	public void setSterlCode(String sterlCode) {
		this.sterlCode = sterlCode;
	}

	public String getSterlDesc() {
		return this.sterlDesc;
	}

	public void setSterlDesc(String sterlDesc) {
		this.sterlDesc = sterlDesc;
	}
	public Set getCssdMiscellaneousTbls() {
		return this.cssdMiscellaneousTbls;
	}

	public void setCssdMiscellaneousTbls(Set cssdMiscellaneousTbls) {
		this.cssdMiscellaneousTbls = cssdMiscellaneousTbls;
	}
}