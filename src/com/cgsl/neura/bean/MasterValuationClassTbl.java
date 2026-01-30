package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterValuationClassTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterValuationClassTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer valuationClassId;
	private String valuationClassCode;
	private String valuationClassDesc;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDateTime;
	private Set assignCostComponentValuationClassTbls = new HashSet(0);
	private Set masterMaterialServiceHeaderTbls = new HashSet(0);
	private Set masterMmfiIntegrationTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterValuationClassTbl() {
	}

	/** full constructor */
	public MasterValuationClassTbl(String valuationClassCode,
			String valuationClassDesc,
			Set assignCostComponentValuationClassTbls,
			Set masterMaterialServiceHeaderTbls, Set masterMmfiIntegrationTbls) {
		this.valuationClassCode = valuationClassCode;
		this.valuationClassDesc = valuationClassDesc;
		this.assignCostComponentValuationClassTbls = assignCostComponentValuationClassTbls;
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
		this.masterMmfiIntegrationTbls = masterMmfiIntegrationTbls;
	}

	// Property accessors

	public Integer getValuationClassId() {
		return this.valuationClassId;
	}

	public void setValuationClassId(Integer valuationClassId) {
		this.valuationClassId = valuationClassId;
	}

	public String getValuationClassCode() {
		return this.valuationClassCode;
	}

	public void setValuationClassCode(String valuationClassCode) {
		this.valuationClassCode = valuationClassCode;
	}

	public String getValuationClassDesc() {
		return this.valuationClassDesc;
	}

	public void setValuationClassDesc(String valuationClassDesc) {
		this.valuationClassDesc = valuationClassDesc;
	}

	public Set getAssignCostComponentValuationClassTbls() {
		return this.assignCostComponentValuationClassTbls;
	}

	public void setAssignCostComponentValuationClassTbls(
			Set assignCostComponentValuationClassTbls) {
		this.assignCostComponentValuationClassTbls = assignCostComponentValuationClassTbls;
	}

	public Set getMasterMaterialServiceHeaderTbls() {
		return this.masterMaterialServiceHeaderTbls;
	}

	public void setMasterMaterialServiceHeaderTbls(
			Set masterMaterialServiceHeaderTbls) {
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
	}

	public Set getMasterMmfiIntegrationTbls() {
		return this.masterMmfiIntegrationTbls;
	}

	public void setMasterMmfiIntegrationTbls(Set masterMmfiIntegrationTbls) {
		this.masterMmfiIntegrationTbls = masterMmfiIntegrationTbls;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getUpdatedDateTime() {
		return this.updatedDateTime;
	}

	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}

}