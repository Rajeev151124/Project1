package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterRateTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterRateTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer rateTypeId;
	private String rateTypeDesc;
	private String rateTypeCode;
	private String priorityZone;
	private String episodeType;
	private String generatedBy;
	private String updatedBy;
	
	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Integer getRateTypeId() {
		return rateTypeId;
	}

	public void setRateTypeId(Integer rateTypeId) {
		this.rateTypeId = rateTypeId;
	}

	public String getRateTypeDesc() {
		return this.rateTypeDesc;
	}

	public void setRateTypeDesc(String rateTypeDesc) {
		this.rateTypeDesc = rateTypeDesc;
	}

	public String getRateTypeCode() {
		return rateTypeCode;
	}

	public void setRateTypeCode(String rateTypeCode) {
		this.rateTypeCode = rateTypeCode;
	}

	public String getPriorityZone() {
		return priorityZone;
	}

	public void setPriorityZone(String priorityZone) {
		this.priorityZone = priorityZone;
	}

	public String getEpisodeType() {
		return episodeType;
	}

	public void setEpisodeType(String episodeType) {
		this.episodeType = episodeType;
	}

}