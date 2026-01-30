package com.cgsl.neura.bean;

import java.util.Date;

/**
 * MasterCancerHistoryTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterCancerHistoryTbl implements java.io.Serializable {

	// Fields

	private Integer cancerId;
	private String cancerCode;
	private String cancerDesc;
	private String generatedBy;
	private Date generatedDate;



	// Property accessors

	public Integer getCancerId() {
		return this.cancerId;
	}

	public void setCancerId(Integer cancerId) {
		this.cancerId = cancerId;
	}

	public String getCancerCode() {
		return this.cancerCode;
	}

	public void setCancerCode(String cancerCode) {
		this.cancerCode = cancerCode;
	}

	public String getCancerDesc() {
		return this.cancerDesc;
	}

	public void setCancerDesc(String cancerDesc) {
		this.cancerDesc = cancerDesc;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

}