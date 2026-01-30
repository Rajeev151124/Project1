package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class DoctorWiseDailyRevenueReportVO extends ActionForm {
	
	 private String doctorId;
	 private String doctorName;
	 private String speciality;
	 private String spltyCode;
	 private String patientId;
	 private String patientName;
	 private String invoiceNo;
	 private String invoiceDate;
	 private double grossBillAmt;
	 private double discount;
	 private double cancelledAmt;
	 private double netAmt;
	 private String discntAuthBy;
	 private String remarks;
	 private Date invoiceDate1;
	
	
	 public String getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getSpeciality() {
		return speciality;
	}
	public void setSpeciality(String speciality) {
		this.speciality = speciality;
	}
	public String getSpltyCode() {
		return spltyCode;
	}
	public void setSpltyCode(String spltyCode) {
		this.spltyCode = spltyCode;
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
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getInvoiceDate() {
		return invoiceDate;
	}
	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
	public double getGrossBillAmt() {
		return grossBillAmt;
	}
	public void setGrossBillAmt(double grossBillAmt) {
		this.grossBillAmt = grossBillAmt;
	}
	public double getDiscount() {
		return discount;
	}
	public void setDiscount(double discount) {
		this.discount = discount;
	}
	public double getCancelledAmt() {
		return cancelledAmt;
	}
	public void setCancelledAmt(double cancelledAmt) {
		this.cancelledAmt = cancelledAmt;
	}
	public double getNetAmt() {
		return netAmt;
	}
	public void setNetAmt(double netAmt) {
		this.netAmt = netAmt;
	}
	public String getDiscntAuthBy() {
		return discntAuthBy;
	}
	public void setDiscntAuthBy(String discntAuthBy) {
		this.discntAuthBy = discntAuthBy;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public Date getInvoiceDate1() {
		return invoiceDate1;
	}
	public void setInvoiceDate1(Date invoiceDate1) {
		this.invoiceDate1 = invoiceDate1;
	}
}
