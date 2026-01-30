package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;


public class MasterRateTbl extends ActionForm implements java.io.Serializable {
	
	// Fields
	private Integer rateId;
	private String rateDesc;
	private String rateCode;
	
	public Integer getRateId() {
		return rateId;
	}
	public void setRateId(Integer rateId) {
		this.rateId = rateId;
	}
	public String getRateDesc() {
		return rateDesc;
	}
	public void setRateDesc(String rateDesc) {
		this.rateDesc = rateDesc;
	}
	public String getRateCode() {
		return rateCode;
	}
	public void setRateCode(String rateCode) {
		this.rateCode = rateCode;
	}
	
}