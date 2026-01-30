package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterReasonCodesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterReasonCodesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer reasonId;
	private String reasonCode;
	private String reasonDesc;
	private String updatedBy;
	private Date updatedTime;
	private String generatedBy;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public MasterReasonCodesTbl() {
	}

	/** full constructor */
	public MasterReasonCodesTbl(String reasonCode, String reasonDesc) {
		this.reasonCode = reasonCode;
		this.reasonDesc = reasonDesc;
	}

	// Property accessors

	public Integer getReasonId() {
		return this.reasonId;
	}

	public void setReasonId(Integer reasonId) {
		this.reasonId = reasonId;
	}

	public String getReasonCode() {
		return this.reasonCode;
	}

	public void setReasonCode(String reasonCode) {
		this.reasonCode = reasonCode;
	}

	public String getReasonDesc() {
		return this.reasonDesc;
	}

	public void setReasonDesc(String reasonDesc) {
		this.reasonDesc = reasonDesc;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedTime() {
		return updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	
	

}