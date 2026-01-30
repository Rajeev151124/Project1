package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * CorporatePaymentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CorporatePaymentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String corporatePaymentId;
	private PaymentDetailsTbl paymentDetailsTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterBankTbl masterBankTbl;
	private Double amount;//mapped amount to creditAmount in database
	private String invoiceNo;
	private String billNo;
	private String clearanceNo;
	private Date generateDate;
	private String generatedBy;
	//Extra added
	private Double disallowance;
	private Double discount;
	private Double tds;
	private Double netAmount;
	private String paymentMode;
	private String referenceNo;
	private Double payAmount;
	//extra added columns in corporate pay
	private Date amtRecvDate;
	private String optReferenceNo1;
	private String optReferenceNo2;
	private Double deductions;
	private String remarks;
	//added for corporate partial payment
	private Double dueAmount;
	private Byte flag;
	
	public Double getDueAmount() {
		return dueAmount;
	}

	public void setDueAmount(Double dueAmount) {
		this.dueAmount = dueAmount;
	}

	public Byte getFlag() {
		return flag;
	}

	public void setFlag(Byte flag) {
		this.flag = flag;
	}
	
	public Double getDeductions() {
		return deductions;
	}

	public void setDeductions(Double deductions) {
		this.deductions = deductions;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	// Property accessors	

	public String getCorporatePaymentId() {
		return this.corporatePaymentId;
	}

	public Date getAmtRecvDate() {
		return amtRecvDate;
	}

	public void setAmtRecvDate(Date amtRecvDate) {
		this.amtRecvDate = amtRecvDate;
	}

	public void setCorporatePaymentId(String corporatePaymentId) {
		this.corporatePaymentId = corporatePaymentId;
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

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getInvoiceNo() {
		return this.invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getClearanceNo() {
		return this.clearanceNo;
	}

	public void setClearanceNo(String clearanceNo) {
		this.clearanceNo = clearanceNo;
	}

	public String getBillNo() {
		return billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	public Date getGenerateDate() {
		return generateDate;
	}

	public void setGenerateDate(Date generateDate) {
		this.generateDate = generateDate;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Double getDisallowance() {
		return disallowance;
	}

	public void setDisallowance(Double disallowance) {
		this.disallowance = disallowance;
	}

	public Double getDiscount() {
		return discount;
	}

	public void setDiscount(Double discount) {
		this.discount = discount;
	}

	public Double getTds() {
		return tds;
	}

	public void setTds(Double tds) {
		this.tds = tds;
	}

	public Double getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(Double netAmount) {
		this.netAmount = netAmount;
	}

	public MasterBankTbl getMasterBankTbl() {
		return masterBankTbl;
	}

	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getReferenceNo() {
		return referenceNo;
	}

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	public Double getPayAmount() {
		return payAmount;
	}

	public void setPayAmount(Double payAmount) {
		this.payAmount = payAmount;
	}

	public String getOptReferenceNo1() {
		return optReferenceNo1;
	}

	public void setOptReferenceNo1(String optReferenceNo1) {
		this.optReferenceNo1 = optReferenceNo1;
	}

	public String getOptReferenceNo2() {
		return optReferenceNo2;
	}

	public void setOptReferenceNo2(String optReferenceNo2) {
		this.optReferenceNo2 = optReferenceNo2;
	}
	

}