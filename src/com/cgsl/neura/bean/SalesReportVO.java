
package com.cgsl.neura.bean;

import java.io.Serializable;


public class SalesReportVO implements Serializable,Cloneable{
	private String invoiceNo;
	private String generatedDate;
	private String patientId="";
	private String patientName="";
	private String episodeId="";
	private String specialityName="";
	private String specialityCode="";
	private String subSpecialityName="";
	private String subSpecialityCode="";
	private String serviceName;
	private String serviceCode;
	private String doctorName;
	private String doctorId;
	private Double amount;
	private String departmentName;
	private String departmentCode;
	//extra fields for the doctor wise revenue summery report
	private Integer	noOfBills;
	private Double grossBill;
	private Double paidAmount;
	private Double discountAmount;
	private Double cancelledAmount;
	private Double outstandingAmount;
	private Double refundAmount;
	private String age="";
	private String type="";
	private String generatedBy;
	private String remarks;
	
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(String generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getEpisodeId() {
		return episodeId;
	}
	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	public String getSpecialityName() {
		return specialityName;
	}
	public void setSpecialityName(String specialityName) {
		this.specialityName = specialityName;
	}
	public String getSpecialityCode() {
		return specialityCode;
	}
	public void setSpecialityCode(String specialityCode) {
		this.specialityCode = specialityCode;
	}
	
	public String getSubSpecialityName() {
		return subSpecialityName;
	}
	public void setSubSpecialityName(String subSpecialityName) {
		this.subSpecialityName = subSpecialityName;
	}
	public String getSubSpecialityCode() {
		return subSpecialityCode;
	}
	public void setSubSpecialityCode(String subSpecialityCode) {
		this.subSpecialityCode = subSpecialityCode;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public String getServiceCode() {
		return serviceCode;
	}
	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getDepartmentName() {
		return departmentName;
	}
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	public String getDepartmentCode() {
		return departmentCode;
	}
	public void setDepartmentCode(String departmentCode) {
		this.departmentCode = departmentCode;
	}
	public Integer getNoOfBills() {
		return noOfBills;
	}
	public void setNoOfBills(Integer noOfBills) {
		this.noOfBills = noOfBills;
	}
	public Double getGrossBill() {
		return grossBill;
	}
	public void setGrossBill(Double grossBill) {
		this.grossBill = grossBill;
	}
	public Double getPaidAmount() {
		return paidAmount;
	}
	public void setPaidAmount(Double paidAmount) {
		this.paidAmount = paidAmount;
	}
	public Double getDiscountAmount() {
		return discountAmount;
	}
	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}
	public Double getCancelledAmount() {
		return cancelledAmount;
	}
	public void setCancelledAmount(Double cancelledAmount) {
		this.cancelledAmount = cancelledAmount;
	}
	public Double getOutstandingAmount() {
		return outstandingAmount;
	}
	public void setOutstandingAmount(Double outstandingAmount) {
		this.outstandingAmount = outstandingAmount;
	}
	public Double getRefundAmount() {
		return refundAmount;
	}
	public void setRefundAmount(Double refundAmount) {
		this.refundAmount = refundAmount;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	
}
