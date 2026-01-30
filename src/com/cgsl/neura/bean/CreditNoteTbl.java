package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * CreditNoteTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CreditNoteTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String creditNoteId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientPaymentHeaderTbl patientPaymentHeaderTbl;
	private MasterPaymentModeTbl masterPaymentModeTbl;//added by sagar
	private MasterBankTbl masterBankTbl;//added by  sagar 
	private Double totalBillAmount;
	private Double totalDiscountAmount;
	private Double totalRefundAmount;
	private Double netAmount;
	private Double selfUtilizedAmount;
	private Double payerUtilizedAmount;
	private Double patientPaidAmount;
	private Double totalDueAmount;
	private Double creditNoteAmount;
	private String receivedBy;
	private String reasonForCreditNote;
	private String phoneNo;
	private String payMode;
	private String generatedBy;
	private String documentNo;
	private Date generatedDate;
	private Date generatedTime;
	private String documentRefNo;
	private String chequeNo;
	private String accountHolderName;
	private String branchName;
	private String ifscCode;
	private String batchNo;
	private String remarks;
	private String cardNo;
	private Date paymodeDate;

	// Constructors

	/** default constructor */
	public CreditNoteTbl() {
	}

	/** minimal constructor */
	public CreditNoteTbl(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	/** full constructor *//*
	public CreditNoteTbl(EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl,PatientPaymentHeaderTbl patientPaymentHeaderTbl, Double totalBillAmount,
			Double totalDiscountAmount, Double totalRefundAmount,
			Double netAmount, Double selfUtilizedAmount,
			Double payerUtilizedAmount, Double patientPaidAmount,
			Double totalDueAmount, Double creditNoteAmount, String receivedBy,
			String reasonForCreditNote, String phoneNo, String payMode,
			String generatedBy, Date generatedDate, Date generatedTime) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.patientPaymentHeaderTbl = patientPaymentHeaderTbl;
		this.totalBillAmount = totalBillAmount;
		this.totalDiscountAmount = totalDiscountAmount;
		this.totalRefundAmount = totalRefundAmount;
		this.netAmount = netAmount;
		this.selfUtilizedAmount = selfUtilizedAmount;
		this.payerUtilizedAmount = payerUtilizedAmount;
		this.patientPaidAmount = patientPaidAmount;
		this.totalDueAmount = totalDueAmount;
		this.creditNoteAmount = creditNoteAmount;
		this.receivedBy = receivedBy;
		this.reasonForCreditNote = reasonForCreditNote;
		this.phoneNo = phoneNo;
		this.payMode = payMode;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
	}*/
	
	public CreditNoteTbl(String creditNoteId,
			EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl,
			PatientPaymentHeaderTbl patientPaymentHeaderTbl,
			MasterPaymentModeTbl masterPaymentModeTbl,
			MasterBankTbl masterBankTbl, Double totalBillAmount,
			Double totalDiscountAmount, Double totalRefundAmount,
			Double netAmount, Double selfUtilizedAmount,
			Double payerUtilizedAmount, Double patientPaidAmount,
			Double totalDueAmount, Double creditNoteAmount, String receivedBy,
			String reasonForCreditNote, String phoneNo, String payMode,
			String generatedBy, String documentNo, Date generatedDate,
			Date generatedTime, String documentRefNo, String chequeNo,
			String accountHolderName, String branchName, String ifscCode,
			String batchNo, String remarks, String cardNo, Date paymodeDate) {
		super();
		this.creditNoteId = creditNoteId;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.patientPaymentHeaderTbl = patientPaymentHeaderTbl;
		this.masterPaymentModeTbl = masterPaymentModeTbl;
		this.masterBankTbl = masterBankTbl;
		this.totalBillAmount = totalBillAmount;
		this.totalDiscountAmount = totalDiscountAmount;
		this.totalRefundAmount = totalRefundAmount;
		this.netAmount = netAmount;
		this.selfUtilizedAmount = selfUtilizedAmount;
		this.payerUtilizedAmount = payerUtilizedAmount;
		this.patientPaidAmount = patientPaidAmount;
		this.totalDueAmount = totalDueAmount;
		this.creditNoteAmount = creditNoteAmount;
		this.receivedBy = receivedBy;
		this.reasonForCreditNote = reasonForCreditNote;
		this.phoneNo = phoneNo;
		this.payMode = payMode;
		this.generatedBy = generatedBy;
		this.documentNo = documentNo;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.documentRefNo = documentRefNo;
		this.chequeNo = chequeNo;
		this.accountHolderName = accountHolderName;
		this.branchName = branchName;
		this.ifscCode = ifscCode;
		this.batchNo = batchNo;
		this.remarks = remarks;
		this.cardNo = cardNo;
		this.paymodeDate = paymodeDate;
	}
	

	// Property accessors

	public String getCreditNoteId() {
		return this.creditNoteId;
	}
	

	public void setCreditNoteId(String creditNoteId) {
		this.creditNoteId = creditNoteId;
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

	public Double getTotalBillAmount() {
		return this.totalBillAmount;
	}

	public void setTotalBillAmount(Double totalBillAmount) {
		this.totalBillAmount = totalBillAmount;
	}

	public Double getTotalDiscountAmount() {
		return this.totalDiscountAmount;
	}

	public void setTotalDiscountAmount(Double totalDiscountAmount) {
		this.totalDiscountAmount = totalDiscountAmount;
	}

	public Double getTotalRefundAmount() {
		return this.totalRefundAmount;
	}

	public void setTotalRefundAmount(Double totalRefundAmount) {
		this.totalRefundAmount = totalRefundAmount;
	}

	public Double getNetAmount() {
		return this.netAmount;
	}

	public void setNetAmount(Double netAmount) {
		this.netAmount = netAmount;
	}

	public Double getSelfUtilizedAmount() {
		return this.selfUtilizedAmount;
	}

	public void setSelfUtilizedAmount(Double selfUtilizedAmount) {
		this.selfUtilizedAmount = selfUtilizedAmount;
	}

	public Double getPayerUtilizedAmount() {
		return this.payerUtilizedAmount;
	}

	public void setPayerUtilizedAmount(Double payerUtilizedAmount) {
		this.payerUtilizedAmount = payerUtilizedAmount;
	}

	public Double getPatientPaidAmount() {
		return this.patientPaidAmount;
	}

	public void setPatientPaidAmount(Double patientPaidAmount) {
		this.patientPaidAmount = patientPaidAmount;
	}

	public Double getTotalDueAmount() {
		return this.totalDueAmount;
	}

	public void setTotalDueAmount(Double totalDueAmount) {
		this.totalDueAmount = totalDueAmount;
	}

	public Double getCreditNoteAmount() {
		return this.creditNoteAmount;
	}

	public void setCreditNoteAmount(Double creditNoteAmount) {
		this.creditNoteAmount = creditNoteAmount;
	}

	public String getReceivedBy() {
		return this.receivedBy;
	}

	public void setReceivedBy(String receivedBy) {
		this.receivedBy = receivedBy;
	}

	public String getReasonForCreditNote() {
		return this.reasonForCreditNote;
	}

	public void setReasonForCreditNote(String reasonForCreditNote) {
		this.reasonForCreditNote = reasonForCreditNote;
	}

	public String getPhoneNo() {
		return this.phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getPayMode() {
		return this.payMode;
	}

	public void setPayMode(String payMode) {
		this.payMode = payMode;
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

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getDocumentNo() {
		return documentNo;
	}

	public void setDocumentNo(String documentNo) {
		this.documentNo = documentNo;
	}

	public String getDocumentRefNo() {
		return documentRefNo;
	}

	public void setDocumentRefNo(String documentRefNo) {
		this.documentRefNo = documentRefNo;
	}

	public PatientPaymentHeaderTbl getPatientPaymentHeaderTbl() {
		return patientPaymentHeaderTbl;
	}

	public void setPatientPaymentHeaderTbl(
			PatientPaymentHeaderTbl patientPaymentHeaderTbl) {
		this.patientPaymentHeaderTbl = patientPaymentHeaderTbl;
	}

	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return masterPaymentModeTbl;
	}

	public MasterBankTbl getMasterBankTbl() {
		return masterBankTbl;
	}

	public String getChequeNo() {
		return chequeNo;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public String getBranchName() {
		return branchName;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public String getBatchNo() {
		return batchNo;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setMasterPaymentModeTbl(MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
	}

	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
	}

	public void setChequeNo(String chequeNo) {
		this.chequeNo = chequeNo;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getCardNo() {
		return cardNo;
	}

	public Date getPaymodeDate() {
		return paymodeDate;
	}

	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}

	public void setPaymodeDate(Date paymodeDate) {
		this.paymodeDate = paymodeDate;
	}
	
	
}