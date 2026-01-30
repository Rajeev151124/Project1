package com.cgsl.neura.bean;

import java.util.Date;



public class PharmacyVO implements java.io.Serializable{
	
	Double	price;
	Integer	quantity;
	Date	genDate;
	String	materialDesc;
	String	serviceCode;
	Double	totalAmount;
	private Double patientContribution;
	private Double payerContribution;
	Byte isNonPayer;
	
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public Date getGenDate() {
		return genDate;
	}
	public void setGenDate(Date genDate) {
		this.genDate = genDate;
	}
	public String getMaterialDesc() {
		return materialDesc;
	}
	public void setMaterialDesc(String materialDesc) {
		this.materialDesc = materialDesc;
	}
	public String getServiceCode() {
		return serviceCode;
	}
	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Double getPatientContribution() {
		return patientContribution;
	}
	public void setPatientContribution(Double patientContribution) {
		this.patientContribution = patientContribution;
	}
	public Double getPayerContribution() {
		return payerContribution;
	}
	public void setPayerContribution(Double payerContribution) {
		this.payerContribution = payerContribution;
	}
	public Byte getIsNonPayer() {
		return isNonPayer;
	}
	public void setIsNonPayer(Byte isNonPayer) {
		this.isNonPayer = isNonPayer;
	}
	
}