package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class BillOutStandingReportVO extends ActionForm {
	
	private String generatedDate;
	private String patientId;
	private String patientName;
	private String sponsor;
	private String billNo;
	private Double billAmt;
	private Double discount;
	private Double canceledAmt;
	private Double paidAmt;
	private Double netAmt;
	private Date generatedDate1;
	private Double outStandingAmt;
	private String remark;
	
		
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
	public String getSponsor() {
		return sponsor;
	}
	public void setSponsor(String sponsor) {
		this.sponsor = sponsor;
	}
	public String getBillNo() {
		return billNo;
	}
	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}
	public Double getBillAmt() {
		return billAmt;
	}
	public void setBillAmt(Double billAmt) {
		this.billAmt = billAmt;
	}
	public Double getDiscount() {
		return discount;
	}
	public void setDiscount(Double discount) {
		this.discount = discount;
	}
	public Double getCanceledAmt() {
		return canceledAmt;
	}
	public void setCanceledAmt(Double canceledAmt) {
		this.canceledAmt = canceledAmt;
	}
	public Double getPaidAmt() {
		return paidAmt;
	}
	public void setPaidAmt(Double paidAmt) {
		this.paidAmt = paidAmt;
	}
	public Double getNetAmt() {
		return netAmt;
	}
	public void setNetAmt(Double netAmt) {
		this.netAmt = netAmt;
	}
	public Date getGeneratedDate1() {
		return generatedDate1;
	}
	public void setGeneratedDate1(Date generatedDate1) {
		this.generatedDate1 = generatedDate1;
	}
	public Double getOutStandingAmt() {
		return outStandingAmt;
	}
	public void setOutStandingAmt(Double outStandingAmt) {
		this.outStandingAmt = outStandingAmt;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	

}
