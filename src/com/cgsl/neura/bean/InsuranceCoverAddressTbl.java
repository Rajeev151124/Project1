package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class InsuranceCoverAddressTbl extends ActionForm {
	
	private Long InsuranceCoverId;
	private MsCustomerSpTbl msCustomerSpTbl;
    private String InsuranceCoverAddress;
    private Date generatedDate;
	private String generatedBy;
	private String updatedBy;
	private Date updatedDate;
	
    public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}
	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}
	public Long getInsuranceCoverId() {
		return InsuranceCoverId;
	}
	public void setInsuranceCoverId(Long insuranceCoverId) {
		InsuranceCoverId = insuranceCoverId;
	}
	public String getInsuranceCoverAddress() {
		return InsuranceCoverAddress;
	}
	public void setInsuranceCoverAddress(String insuranceCoverAddress) {
		InsuranceCoverAddress = insuranceCoverAddress;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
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
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	

}
