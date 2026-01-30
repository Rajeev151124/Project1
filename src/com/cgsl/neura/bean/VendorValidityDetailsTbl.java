package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterVendorTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class VendorValidityDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields
private Integer vendorValidityId;
private MasterVendorTbl masterVendorTbl;
private Date fromValidity;
private Date toValidity;
private String workOrderNo;
private String contractValue;
private String status;
private String generatedBy;
private Date generatedDate;


public Integer getVendorValidityId() {
	return vendorValidityId;
}
public void setVendorValidityId(Integer vendorValidityId) {
	this.vendorValidityId = vendorValidityId;
}
public MasterVendorTbl getMasterVendorTbl() {
	return masterVendorTbl;
}
public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
	this.masterVendorTbl = masterVendorTbl;
}
public Date getFromValidity() {
	return fromValidity;
}
public void setFromValidity(Date fromValidity) {
	this.fromValidity = fromValidity;
}
public Date getToValidity() {
	return toValidity;
}
public void setToValidity(Date toValidity) {
	this.toValidity = toValidity;
}
public String getWorkOrderNo() {
	return workOrderNo;
}
public void setWorkOrderNo(String workOrderNo) {
	this.workOrderNo = workOrderNo;
}
public String getContractValue() {
	return contractValue;
}
public void setContractValue(String contractValue) {
	this.contractValue = contractValue;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}
public String getGeneratedBy() {
	return generatedBy;
}
public void setGeneratedBy(String generatedBy) {
	this.generatedBy = generatedBy;
}
public Date getGeneratedDate() {
	return generatedDate;
}
public void setGeneratedDate(Date generatedDate) {
	this.generatedDate = generatedDate;
}

}