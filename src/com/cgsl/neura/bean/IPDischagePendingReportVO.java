package com.cgsl.neura.bean;

import java.io.Serializable;

public class IPDischagePendingReportVO implements Serializable{
	
	private String patientId="";
	private String patientName="";
	private String doctorName="";
	private String age="";
	private String admitDate="";
	private String nursingStation="";
	private String roomType="";
	private String bedName="";
	private long days=0;
	private String payerName="";
	private double paidAmount=0.00;
	private double patientAmount=0.00;
	private double payerAmount=0.00;
	private double balanceAmount=0.00;
	private double discountAmount=0.00;
	private double totalBillAmt=0.00;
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
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getAdmitDate() {
		return admitDate;
	}
	public void setAdmitDate(String admitDate) {
		this.admitDate = admitDate;
	}
	public String getNursingStation() {
		return nursingStation;
	}
	public void setNursingStation(String nursingStation) {
		this.nursingStation = nursingStation;
	}
	public String getRoomType() {
		return roomType;
	}
	public void setRoomType(String roomType) {
		this.roomType = roomType;
	}
	public String getBedName() {
		return bedName;
	}
	public void setBedName(String bedName) {
		this.bedName = bedName;
	}
	public long getDays() {
		return days;
	}
	public void setDays(long days) {
		this.days = days;
	}
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	public double getPaidAmount() {
		return paidAmount;
	}
	public void setPaidAmount(double paidAmount) {
		this.paidAmount = paidAmount;
	}
	public double getPatientAmount() {
		return patientAmount;
	}
	public void setPatientAmount(double patientAmount) {
		this.patientAmount = patientAmount;
	}
	public double getPayerAmount() {
		return payerAmount;
	}
	public void setPayerAmount(double payerAmount) {
		this.payerAmount = payerAmount;
	}
	
	public double getDiscountAmount() {
		return discountAmount;
	}
	public void setDiscountAmount(double discountAmount) {
		this.discountAmount = discountAmount;
	}
	public double getBalanceAmount() {
		return balanceAmount;
	}
	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}
	public double getTotalBillAmt() {
		return totalBillAmt;
	}
	public void setTotalBillAmt(double totalBillAmt) {
		this.totalBillAmt = totalBillAmt;
	}
}