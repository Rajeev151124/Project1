package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * CorporatePartialPaymentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CorporatePartialPaymentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer corporatePartialPaymentId;
	private PaymentDetailsTbl paymentDetailsTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private CorporatePaymentTbl corporatePaymentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterBankTbl masterBankTbl;
	private String invoiceNo;
	private String billNo;
	private String clearanceNo;
	private Double payAmount;
	private Double disallowance;
	private Double discount;
	private Double tds;
	private Date generatedDate;
	private String generatedBy;
	private String baseInvoiceNo;
	private String referenceNo;
	private String paymentMode;
	private Double deductions;
	
	// Property accessors

	public Double getDeductions() {
		return deductions;
	}

	public void setDeductions(Double deductions) {
		this.deductions = deductions;
	}

	public Integer getCorporatePartialPaymentId() {
		return this.corporatePartialPaymentId;
	}

	public void setCorporatePartialPaymentId(Integer corporatePartialPaymentId) {
		this.corporatePartialPaymentId = corporatePartialPaymentId;
	}

	public PaymentDetailsTbl getPaymentDetailsTbl() {
		return this.paymentDetailsTbl;
	}

	public void setPaymentDetailsTbl(PaymentDetailsTbl paymentDetailsTbl) {
		this.paymentDetailsTbl = paymentDetailsTbl;
	}

	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return this.msCustomerSpTbl;
	}

	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public CorporatePaymentTbl getCorporatePaymentTbl() {
		return this.corporatePaymentTbl;
	}

	public void setCorporatePaymentTbl(CorporatePaymentTbl corporatePaymentTbl) {
		this.corporatePaymentTbl = corporatePaymentTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterBankTbl getMasterBankTbl() {
		return this.masterBankTbl;
	}

	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
	}

	public String getInvoiceNo() {
		return this.invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getBillNo() {
		return this.billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	public String getClearanceNo() {
		return this.clearanceNo;
	}

	public void setClearanceNo(String clearanceNo) {
		this.clearanceNo = clearanceNo;
	}

	public Double getPayAmount() {
		return this.payAmount;
	}

	public void setPayAmount(Double payAmount) {
		this.payAmount = payAmount;
	}

	public Double getDisallowance() {
		return this.disallowance;
	}

	public void setDisallowance(Double disallowance) {
		this.disallowance = disallowance;
	}

	public Double getDiscount() {
		return this.discount;
	}

	public void setDiscount(Double discount) {
		this.discount = discount;
	}

	public Double getTds() {
		return this.tds;
	}

	public void setTds(Double tds) {
		this.tds = tds;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getBaseInvoiceNo() {
		return baseInvoiceNo;
	}

	public void setBaseInvoiceNo(String baseInvoiceNo) {
		this.baseInvoiceNo = baseInvoiceNo;
	}

	public String getReferenceNo() {
		return referenceNo;
	}

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

}