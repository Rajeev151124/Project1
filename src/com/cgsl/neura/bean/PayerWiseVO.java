package com.cgsl.neura.bean;

public class PayerWiseVO {
	private String speciality="";
	private String billingGrp="";
	private String companyName="";
	private String payerName="";
	private Integer noOfDischarges;
	private Double finalAmount;
	private Double AmtByPatient;
	private Double AmtByPayer;
	private Double patDisc;
	private Double payerDisc;
	private Double netDue;
	
	public String getSpeciality() {
		return speciality;
	}
	public void setSpeciality(String speciality) {
		this.speciality = speciality;
	}
	public String getBillingGrp() {
		return billingGrp;
	}
	public void setBillingGrp(String billingGrp) {
		this.billingGrp = billingGrp;
	}
	
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	
	public Integer getNoOfDischarges() {
		return noOfDischarges;
	}
	public void setNoOfDischarges(Integer noOfDischarges) {
		this.noOfDischarges = noOfDischarges;
	}
	public Double getFinalAmount() {
		return finalAmount;
	}
	public void setFinalAmount(Double finalAmount) {
		this.finalAmount = finalAmount;
	}
	public Double getAmtByPatient() {
		return AmtByPatient;
	}
	public void setAmtByPatient(Double amtByPatient) {
		AmtByPatient = amtByPatient;
	}
	public Double getAmtByPayer() {
		return AmtByPayer;
	}
	public void setAmtByPayer(Double amtByPayer) {
		AmtByPayer = amtByPayer;
	}
	public Double getPatDisc() {
		return patDisc;
	}
	public void setPatDisc(Double patDisc) {
		this.patDisc = patDisc;
	}
	public Double getPayerDisc() {
		return payerDisc;
	}
	public void setPayerDisc(Double payerDisc) {
		this.payerDisc = payerDisc;
	}
	public Double getNetDue() {
		return netDue;
	}
	public void setNetDue(Double netDue) {
		this.netDue = netDue;
	}
	
	
	
}
