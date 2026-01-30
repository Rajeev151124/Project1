package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class LabIntegrationResponseTbl extends ActionForm implements java.io.Serializable{
	private Long extLabId;
	private String slimsOrderNo;
    private Boolean status;
    private String message;
    private String patientId;
    private String billNo;
    private String visitNo;
    private String customerName;
    private String dob;
    private String gender;
    private String mobile;
    private String email;
    private String generatedBy;
    private Date generatedDate;
    private Date generatedTime;
	public Long getExtLabId() {
		return extLabId;
	}
	public void setExtLabId(Long extLabId) {
		this.extLabId = extLabId;
	}
	public String getSlimsOrderNo() {
		return slimsOrderNo;
	}
	public void setSlimsOrderNo(String slimsOrderNo) {
		this.slimsOrderNo = slimsOrderNo;
	}
	
	public Boolean getStatus() {
		return status;
	}
	public void setStatus(Boolean status) {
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
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getBillNo() {
		return billNo;
	}
	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}
	public String getVisitNo() {
		return visitNo;
	}
	public void setVisitNo(String visitNo) {
		this.visitNo = visitNo;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getServiceCode() {
		return serviceCode;
	}
	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public String getLocationCode() {
		return locationCode;
	}
	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}
	public String getClientCode() {
		return clientCode;
	}
	public void setClientCode(String clientCode) {
		this.clientCode = clientCode;
	}
	private String serviceCode;
    private String serviceName;
    private Integer serviceRenderedId;
    private String consultingDr;
    public String getConsultingDr() {
		return consultingDr;
	}
	public void setConsultingDr(String consultingDr) {
		this.consultingDr = consultingDr;
	}
	public Integer getServiceRenderedId() {
		return serviceRenderedId;
	}
	public void setServiceRenderedId(Integer serviceRenderedId) {
		this.serviceRenderedId = serviceRenderedId;
	}
	private String locationCode;
    private String clientCode;
}
