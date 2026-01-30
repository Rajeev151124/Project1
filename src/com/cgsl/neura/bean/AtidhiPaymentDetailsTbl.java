package com.cgsl.neura.bean;

import java.util.Date;

/**
 * AtidhiPaymentDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class AtidhiPaymentDetailsTbl implements java.io.Serializable {

	// Fields

	private String receiptId;
	private PatientPaymentHeaderTbl patientPaymentHeaderTbl;
	private RefundHeaderTbl refundHeaderTbl;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterBankTbl masterBankTbl;
	private DiscountHeaderTbl discountHeaderTbl;
	private MasterPaymentModeTbl masterPaymentModeTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private AtidhiDetailsTbl atidhiDetailsTbl;
	private String invoiceNo;
	//private String patientId;
	private Double totalAmount;
	private String paymentType;
	private String cardCheckNo;
	private Short fullPayment;
	private String generatedBy;
	private Date generatedDate;
	private Double totalMinAmount;
	private Date validityDate;
	private String cardHolderName;
	private String cardType;
	private String approvalNo;
	private String branchName;
	private Date generatedTime;
	private String invoiceSpNo;
	private String billSpNo;
	private String clearanceSpNo;
	private String customerSpCode;
	private Double authorizeAmount;
	private Double printCount;
	private String ipAddress;
	private String paymentRefNo;
	private String paymentDzRefNo;
	private Double refactor;
	private Date chequeDate;
	private String flag;

	// Property accessors

	public String getReceiptId() {
		return this.receiptId;
	}

	public void setReceiptId(String receiptId) {
		this.receiptId = receiptId;
	}

	public PatientPaymentHeaderTbl getPatientPaymentHeaderTbl() {
		return this.patientPaymentHeaderTbl;
	}

	public void setPatientPaymentHeaderTbl(
			PatientPaymentHeaderTbl patientPaymentHeaderTbl) {
		this.patientPaymentHeaderTbl = patientPaymentHeaderTbl;
	}

	public RefundHeaderTbl getRefundHeaderTbl() {
		return this.refundHeaderTbl;
	}

	public void setRefundHeaderTbl(RefundHeaderTbl refundHeaderTbl) {
		this.refundHeaderTbl = refundHeaderTbl;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return this.masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

	public MasterBankTbl getMasterBankTbl() {
		return this.masterBankTbl;
	}

	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
	}

	public DiscountHeaderTbl getDiscountHeaderTbl() {
		return this.discountHeaderTbl;
	}

	public void setDiscountHeaderTbl(DiscountHeaderTbl discountHeaderTbl) {
		this.discountHeaderTbl = discountHeaderTbl;
	}

	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return this.masterPaymentModeTbl;
	}

	public void setMasterPaymentModeTbl(
			MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	
	public AtidhiDetailsTbl getAtidhiDetailsTbl() {
		return atidhiDetailsTbl;
	}

	public void setAtidhiDetailsTbl(AtidhiDetailsTbl atidhiDetailsTbl) {
		this.atidhiDetailsTbl = atidhiDetailsTbl;
	}

	public String getInvoiceNo() {
		return this.invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public Double getTotalAmount() {
		return this.totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getPaymentType() {
		return this.paymentType;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}

	public String getCardCheckNo() {
		return this.cardCheckNo;
	}

	public void setCardCheckNo(String cardCheckNo) {
		this.cardCheckNo = cardCheckNo;
	}

	public Short getFullPayment() {
		return this.fullPayment;
	}

	public void setFullPayment(Short fullPayment) {
		this.fullPayment = fullPayment;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Double getTotalMinAmount() {
		return this.totalMinAmount;
	}

	public void setTotalMinAmount(Double totalMinAmount) {
		this.totalMinAmount = totalMinAmount;
	}

	public Date getValidityDate() {
		return this.validityDate;
	}

	public void setValidityDate(Date validityDate) {
		this.validityDate = validityDate;
	}

	public String getCardHolderName() {
		return this.cardHolderName;
	}

	public void setCardHolderName(String cardHolderName) {
		this.cardHolderName = cardHolderName;
	}

	public String getCardType() {
		return this.cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	public String getApprovalNo() {
		return this.approvalNo;
	}

	public void setApprovalNo(String approvalNo) {
		this.approvalNo = approvalNo;
	}

	public String getBranchName() {
		return this.branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getInvoiceSpNo() {
		return this.invoiceSpNo;
	}

	public void setInvoiceSpNo(String invoiceSpNo) {
		this.invoiceSpNo = invoiceSpNo;
	}

	public String getBillSpNo() {
		return this.billSpNo;
	}

	public void setBillSpNo(String billSpNo) {
		this.billSpNo = billSpNo;
	}

	public String getClearanceSpNo() {
		return this.clearanceSpNo;
	}

	public void setClearanceSpNo(String clearanceSpNo) {
		this.clearanceSpNo = clearanceSpNo;
	}

	public String getCustomerSpCode() {
		return this.customerSpCode;
	}

	public void setCustomerSpCode(String customerSpCode) {
		this.customerSpCode = customerSpCode;
	}

	public Double getAuthorizeAmount() {
		return this.authorizeAmount;
	}

	public void setAuthorizeAmount(Double authorizeAmount) {
		this.authorizeAmount = authorizeAmount;
	}

	public Double getPrintCount() {
		return this.printCount;
	}

	public void setPrintCount(Double printCount) {
		this.printCount = printCount;
	}

	public String getIpAddress() {
		return this.ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getPaymentRefNo() {
		return this.paymentRefNo;
	}

	public void setPaymentRefNo(String paymentRefNo) {
		this.paymentRefNo = paymentRefNo;
	}

	public String getPaymentDzRefNo() {
		return this.paymentDzRefNo;
	}

	public void setPaymentDzRefNo(String paymentDzRefNo) {
		this.paymentDzRefNo = paymentDzRefNo;
	}

	public Double getRefactor() {
		return this.refactor;
	}

	public void setRefactor(Double refactor) {
		this.refactor = refactor;
	}

	public Date getChequeDate() {
		return this.chequeDate;
	}

	public void setChequeDate(Date chequeDate) {
		this.chequeDate = chequeDate;
	}

	public String getFlag() {
		return this.flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

}