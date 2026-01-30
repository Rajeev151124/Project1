package com.cgsl.neura.bean;

import java.io.Serializable;

public class IpdFinalReportVO implements Serializable {

	String PatientId = "";
	String patientName = "";
	String episodeId = "";
	String receiptNo = "";
	String payerName = "";
	Double totalBillAmount;
	Double paidAmt;
	Double discount;
	Double creditNote;
	Double payerContribution;
	Double patientContribution;
	String admissionDate = "";
	String dischargeDate = "";
	String userName = "";
	String patientType;
	String payer;
	String gpReferral;
	String otherReferral;

	public String getPatientId() {
		return PatientId;
	}

	public void setPatientId(String patientId) {
		PatientId = patientId;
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

	public String getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}

	public Double getTotalBillAmount() {
		return totalBillAmount;
	}

	public void setTotalBillAmount(Double totalBillAmount) {
		this.totalBillAmount = totalBillAmount;
	}

	public Double getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(Double paidAmt) {
		this.paidAmt = paidAmt;
	}

	public Double getDiscount() {
		return discount;
	}

	public void setDiscount(Double discount) {
		this.discount = discount;
	}

	public Double getCreditNote() {
		return creditNote;
	}

	public void setCreditNote(Double creditNote) {
		this.creditNote = creditNote;
	}

	public Double getPayerContribution() {
		return payerContribution;
	}

	public void setPayerContribution(Double payerContribution) {
		this.payerContribution = payerContribution;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	public Double getPatientContribution() {
		return patientContribution;
	}

	public void setPatientContribution(Double patientContribution) {
		this.patientContribution = patientContribution;
	}

	public String getAdmissionDate() {
		return admissionDate;
	}

	public void setAdmissionDate(String admissionDate) {
		this.admissionDate = admissionDate;
	}

	public String getDischargeDate() {
		return dischargeDate;
	}

	public void setDischargeDate(String dischargeDate) {
		this.dischargeDate = dischargeDate;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPatientType() {
		return patientType;
	}

	public void setPatientType(String patientType) {
		this.patientType = patientType;
	}

	public String getPayer() {
		return payer;
	}

	public void setPayer(String payer) {
		this.payer = payer;
	}

	public String getGpReferral() {
		return gpReferral;
	}

	public void setGpReferral(String gpReferral) {
		this.gpReferral = gpReferral;
	}

	public String getOtherReferral() {
		return otherReferral;
	}

	public void setOtherReferral(String otherReferral) {
		this.otherReferral = otherReferral;
	}

}