package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterMlcTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMlcTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer mlcTypeId;
	private String mlcTypeDesc;
	private String mlcTypeCode;
	private Date generatedDate;
	private String generatedBy;
	private Set secTriageDtlsErTbls = new HashSet(0);

	// Property accessors

	public Integer getMlcTypeId() {
		return this.mlcTypeId;
	}

	public void setMlcTypeId(Integer mlcTypeId) {
		this.mlcTypeId = mlcTypeId;
	}

	public String getMlcTypeDesc() {
		return this.mlcTypeDesc;
	}

	public void setMlcTypeDesc(String mlcTypeDesc) {
		this.mlcTypeDesc = mlcTypeDesc;
	}

	public String getMlcTypeCode() {
		return mlcTypeCode;
	}

	public void setMlcTypeCode(String mlcTypeCode) {
		this.mlcTypeCode = mlcTypeCode;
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