package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.apache.struts.action.ActionForm;
/**
 * MasterAntibioticsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAntibioticsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long antibioticsId;
	private String antibioticsCode;
	private String antibioticsDesc;
	private Set labOrganResultTbls = new HashSet(0);
	private Set orgmsAntibioticsCnfgTbls = new HashSet(0);

	//new code
	
		private String generatedBy;
		private String updatedBy;
		private Date generatedDate;
		private Date updatedDateTime;
		private Date generatedTime;
	// Property accessors

	public Long getAntibioticsId() {
		return this.antibioticsId;
	}

	public void setAntibioticsId(Long antibioticsId) {
		this.antibioticsId = antibioticsId;
	}

	public String getAntibioticsCode() {
		return this.antibioticsCode;
	}

	public void setAntibioticsCode(String antibioticsCode) {
		this.antibioticsCode = antibioticsCode;
	}

	public String getAntibioticsDesc() {
		return this.antibioticsDesc;
	}

	public void setAntibioticsDesc(String antibioticsDesc) {
		this.antibioticsDesc = antibioticsDesc;
	}

	public Set getLabOrganResultTbls() {
		return this.labOrganResultTbls;
	}

	public void setLabOrganResultTbls(Set labOrganResultTbls) {
		this.labOrganResultTbls = labOrganResultTbls;
	}

	public Set getOrgmsAntibioticsCnfgTbls() {
		return this.orgmsAntibioticsCnfgTbls;
	}

	public void setOrgmsAntibioticsCnfgTbls(Set orgmsAntibioticsCnfgTbls) {
		this.orgmsAntibioticsCnfgTbls = orgmsAntibioticsCnfgTbls;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}

	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

}