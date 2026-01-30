package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;


public class MasterBillPatientStatusTbl extends ActionForm implements java.io.Serializable {
	
	// Fields
	private Integer billPatientStatusId;
	private String billPatientStatusDesc;
	private String billPatientStatusCode;
	
	public Integer getBillPatientStatusId() {
		return billPatientStatusId;
	}
	public void setBillPatientStatusId(Integer billPatientStatusId) {
		this.billPatientStatusId = billPatientStatusId;
	}
	public String getBillPatientStatusDesc() {
		return billPatientStatusDesc;
	}
	public void setBillPatientStatusDesc(String billPatientStatusDesc) {
		this.billPatientStatusDesc = billPatientStatusDesc;
	}
	public String getBillPatientStatusCode() {
		return billPatientStatusCode;
	}
	public void setBillPatientStatusCode(String billPatientStatusCode) {
		this.billPatientStatusCode = billPatientStatusCode;
	}
	
	
}