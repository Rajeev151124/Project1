package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MsMechanismOfInjTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsMechanismOfInjTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer mechanismOfInjId;
	private String mechanismOfInjDesc;
	private String mechanismOfInjCode;
	private Date generatedDate;
	private String generatedBy;
	private Set secTriageDtlsErTbls = new HashSet(0);

	// Property accessors

	public Integer getMechanismOfInjId() {
		return this.mechanismOfInjId;
	}

	public void setMechanismOfInjId(Integer mechanismOfInjId) {
		this.mechanismOfInjId = mechanismOfInjId;
	}

	public String getMechanismOfInjDesc() {
		return this.mechanismOfInjDesc;
	}

	public void setMechanismOfInjDesc(String mechanismOfInjDesc) {
		this.mechanismOfInjDesc = mechanismOfInjDesc;
	}

	
	public String getMechanismOfInjCode() {
		return mechanismOfInjCode;
	}

	public void setMechanismOfInjCode(String mechanismOfInjCode) {
		this.mechanismOfInjCode = mechanismOfInjCode;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Set getSecTriageDtlsErTbls() {
		return this.secTriageDtlsErTbls;
	}

	public void setSecTriageDtlsErTbls(Set secTriageDtlsErTbls) {
		this.secTriageDtlsErTbls = secTriageDtlsErTbls;
	}

}