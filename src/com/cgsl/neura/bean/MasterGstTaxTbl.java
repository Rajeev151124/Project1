package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterTaxTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterGstTaxTbl  {

	// Fields

	private Integer gstTaxId;
	private String taxFlag;
	private Double taxRate;
	
	
	
	public Integer getGstTaxId() {
		return gstTaxId;
	}
	public void setGstTaxId(Integer gstTaxId) {
		this.gstTaxId = gstTaxId;
	}
	public String getTaxFlag() {
		return taxFlag;
	}
	public void setTaxFlag(String taxFlag) {
		this.taxFlag = taxFlag;
	}
	public Double getTaxRate() {
		return taxRate;
	}
	public void setTaxRate(Double taxRate) {
		this.taxRate = taxRate;
	}
	
	

}