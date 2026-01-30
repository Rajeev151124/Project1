package com.cgsl.neura.bean;

import java.util.Date;

public class OpBillDueVO {
	
	private String patientId;
	private String episodeId;
	private Date date;
	private String patientName;
	private String doctorName;
	private String splty;
	private String opBillNo;
	private String payerName;
	private Double finalBillAmt;
	private Double discountAmt;
	private Double amtReceived;
	private Double dueAmt;
	private String userName;
	private Date authorizeTime;
	
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getEpisodeId() {
		return episodeId;
	}
	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getSplty() {
		return splty;
	}
	public void setSplty(String splty) {
		this.splty = splty;
	}
	public String getOpBillNo() {
		return opBillNo;
	}
	public void setOpBillNo(String opBillNo) {
		this.opBillNo = opBillNo;
	}
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	public Double getFinalBillAmt() {
		return finalBillAmt;
	}
	public void setFinalBillAmt(Double finalBillAmt) {
		this.finalBillAmt = finalBillAmt;
	}
	public Double getDiscountAmt() {
		return discountAmt;
	}
	public void setDiscountAmt(Double discountAmt) {
		this.discountAmt = discountAmt;
	}
	public Double getDueAmt() {
		return dueAmt;
	}
	public void setDueAmt(Double dueAmt) {
		this.dueAmt = dueAmt;
	}
	
	public Double getAmtReceived() {
		return amtReceived;
	}
	public void setAmtReceived(Double amtReceived) {
		this.amtReceived = amtReceived;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public Date getAuthorizeTime() {
		return authorizeTime;
	}
	public void setAuthorizeTime(Date authorizeTime) {
		this.authorizeTime = authorizeTime;
	}
	
	
	
}
