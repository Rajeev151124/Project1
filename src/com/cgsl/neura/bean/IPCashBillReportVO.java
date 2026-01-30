
package com.cgsl.neura.bean;

import java.io.Serializable;

public class IPCashBillReportVO implements Serializable {
	
	String patientId="";
	String patientName="";
	String admissionDate="";
	String dischargeDate="";
	String episodeId="";
	String consDocName="";
	String departmentName="";
	String finalBillType="";
	String compName="";
	String payerName="";//Extra added for IP Credit Bill
	String finalBillNo="";
	double finalBillAmount=0.00;
	double paidAmount=0.00;
	double discountAmount=0.00;
	double refundAmount=0.00;
	double dueAmount=0.00;
	double netBillAmount=0.00;
	double approvedAmount=0.00;//Extra added for IP Credit Bill
	String userName="";
	String authorizeUserName="";
	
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
	public String getEpisodeId() {
		return episodeId;
	}
	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	public String getConsDocName() {
		return consDocName;
	}
	public void setConsDocName(String consDocName) {
		this.consDocName = consDocName;
	}
	public String getDepartmentName() {
		return departmentName;
	}
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	public String getFinalBillType() {
		return finalBillType;
	}
	public void setFinalBillType(String finalBillType) {
		this.finalBillType = finalBillType;
	}
	public String getCompName() {
		return compName;
	}
	public void setCompName(String compName) {
		this.compName = compName;
	}
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	public String getFinalBillNo() {
		return finalBillNo;
	}
	public void setFinalBillNo(String finalBillNo) {
		this.finalBillNo = finalBillNo;
	}
	public double getFinalBillAmount() {
		return finalBillAmount;
	}
	public void setFinalBillAmount(double finalBillAmount) {
		this.finalBillAmount = finalBillAmount;
	}
	public double getPaidAmount() {
		return paidAmount;
	}
	public void setPaidAmount(double paidAmount) {
		this.paidAmount = paidAmount;
	}
	public double getDiscountAmount() {
		return discountAmount;
	}
	public void setDiscountAmount(double discountAmount) {
		this.discountAmount = discountAmount;
	}
	public double getRefundAmount() {
		return refundAmount;
	}
	public void setRefundAmount(double refundAmount) {
		this.refundAmount = refundAmount;
	}
	public double getDueAmount() {
		return dueAmount;
	}
	public void setDueAmount(double dueAmount) {
		this.dueAmount = dueAmount;
	}
	
	public double getApprovedAmount() {
		return approvedAmount;
	}
	public void setApprovedAmount(double approvedAmount) {
		this.approvedAmount = approvedAmount;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getAuthorizeUserName() {
		return authorizeUserName;
	}
	public void setAuthorizeUserName(String authorizeUserName) {
		this.authorizeUserName = authorizeUserName;
	}
	public double getNetBillAmount() {
		return netBillAmount;
	}
	public void setNetBillAmount(double netBillAmount) {
		this.netBillAmount = netBillAmount;
	}
}
