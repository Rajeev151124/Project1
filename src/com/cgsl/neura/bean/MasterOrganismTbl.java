package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Date;
import java.util.Set;
import org.apache.struts.action.ActionForm;
/**
 * MasterOrganismTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterOrganismTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long organismId;
	private String organismCode;
	private String organismDesc;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Date generatedTime;
	private Set orgmsAntibioticsCnfgTbls = new HashSet(0);
	private Set labOrganResultTbls = new HashSet(0);

	
	// Property accessors

	public Long getOrganismId() {
		return this.organismId;
	}

	public void setOrganismId(Long organismId) {
		this.organismId = organismId;
	}

	public String getOrganismCode() {
		return this.organismCode;
	}

	public void setOrganismCode(String organismCode) {
		this.organismCode = organismCode;
	}

	public String getOrganismDesc() {
		return this.organismDesc;
	}

	public void setOrganismDesc(String organismDesc) {
		this.organismDesc = organismDesc;
	}

	public Set getOrgmsAntibioticsCnfgTbls() {
		return this.orgmsAntibioticsCnfgTbls;
	}

	public void setOrgmsAntibioticsCnfgTbls(Set orgmsAntibioticsCnfgTbls) {
		this.orgmsAntibioticsCnfgTbls = orgmsAntibioticsCnfgTbls;
	}

	public Set getLabOrganResultTbls() {
		return this.labOrganResultTbls;
	}

	public void setLabOrganResultTbls(Set labOrganResultTbls) {
		this.labOrganResultTbls = labOrganResultTbls;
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