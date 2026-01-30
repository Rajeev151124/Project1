package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterCheckoutTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCheckoutTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer checkoutTypeId;
	private String checkoutTypeCode;
	private String checkoutTypeDesc;
	private Date generatedDate;
	private String generatedBy;

	// Property accessors

	public Integer getCheckoutTypeId() {
		return this.checkoutTypeId;
	}

	public void setCheckoutTypeId(Integer checkoutTypeId) {
		this.checkoutTypeId = checkoutTypeId;
	}
	
	public String getCheckoutTypeCode() {
		return checkoutTypeCode;
	}

	public void setCheckoutTypeCode(String checkoutTypeCode) {
		this.checkoutTypeCode = checkoutTypeCode;
	}

	public String getCheckoutTypeDesc() {
		return this.checkoutTypeDesc;
	}

	public void setCheckoutTypeDesc(String checkoutTypeDesc) {
		this.checkoutTypeDesc = checkoutTypeDesc;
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

}