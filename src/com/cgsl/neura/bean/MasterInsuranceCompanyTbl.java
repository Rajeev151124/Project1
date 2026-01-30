package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class MasterInsuranceCompanyTbl extends ActionForm implements java.io.Serializable{
	// Fields	

	private Integer insuranceCompanyId;
	private String insuranceCompanyCode;
	private String insuranceCompanyType;
	
	public Integer getInsuranceCompanyId() {
		return insuranceCompanyId;
	}
	public void setInsuranceCompanyId(Integer insuranceCompanyId) {
		this.insuranceCompanyId = insuranceCompanyId;
	}
	public String getInsuranceCompanyCode() {
		return insuranceCompanyCode;
	}
	public void setInsuranceCompanyCode(String insuranceCompanyCode) {
		this.insuranceCompanyCode = insuranceCompanyCode;
	}
	public String getInsuranceCompanyType() {
		return insuranceCompanyType;
	}
	public void setInsuranceCompanyType(String insuranceCompanyType) {
		this.insuranceCompanyType = insuranceCompanyType;
	}
	
	
}
