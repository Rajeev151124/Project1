package com.cgsl.neura.bean;

import java.util.Date;

/**
 * MultiModeRefundDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MultiModeRefundDetailsTbl implements java.io.Serializable {

	// Fields

	private Integer multiModeRefundId;
	private RefundHeaderTbl refundHeaderTbl;
	private MasterPaymentModeTbl masterPaymentModeTbl;
	private CreditNoteTbl creditNoteTbl;
	private MasterBankTbl masterBankTbl;
	private Double amount;
	private String cardHolderName;
	private String cardNo;
	private String cardType;
	private String batchNo;
	private String generatedBy;
	private Date generatedDate;
	private String approvalNo;
	private Long tidNo;
	private String remarks;
	private String chequeNeftRno;
	private Date chequeDate;
	
	//Added for online Transaction
	private String branchName="";
	private String ifscCode="";

	// Constructors

	/** default constructor */
	public MultiModeRefundDetailsTbl() {
	}

	/** full constructor */
	
	public MultiModeRefundDetailsTbl(Integer multiModeRefundId,
			RefundHeaderTbl refundHeaderTbl,
			MasterPaymentModeTbl masterPaymentModeTbl,
			CreditNoteTbl creditNoteTbl, MasterBankTbl masterBankTbl,
			Double amount, String cardHolderName, String cardNo,
			String cardType, String batchNo, String generatedBy,
			Date generatedDate, String approvalNo, Long tidNo, String remarks,
			String chequeNeftRno, Date chequeDate) {
		super();
		this.multiModeRefundId = multiModeRefundId;
		this.refundHeaderTbl = refundHeaderTbl;
		this.masterPaymentModeTbl = masterPaymentModeTbl;
		this.creditNoteTbl = creditNoteTbl;
		this.masterBankTbl = masterBankTbl;
		this.amount = amount;
		this.cardHolderName = cardHolderName;
		this.cardNo = cardNo;
		this.cardType = cardType;
		this.batchNo = batchNo;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.approvalNo = approvalNo;
		this.tidNo = tidNo;
		this.remarks = remarks;
		this.chequeNeftRno = chequeNeftRno;
		this.chequeDate = chequeDate;
	}

	// Property accessors

	public Integer getMultiModeRefundId() {
		return this.multiModeRefundId;
	}

	public void setMultiModeRefundId(Integer multiModeRefundId) {
		this.multiModeRefundId = multiModeRefundId;
	}

	public RefundHeaderTbl getRefundHeaderTbl() {
		return this.refundHeaderTbl;
	}

	public void setRefundHeaderTbl(RefundHeaderTbl refundHeaderTbl) {
		this.refundHeaderTbl = refundHeaderTbl;
	}

	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return this.masterPaymentModeTbl;
	}

	public void setMasterPaymentModeTbl(
			MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
	}
	public Long getTidNo() {
		return tidNo;
	}

	public void setTidNo(Long tidNo) {
		this.tidNo = tidNo;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getChequeNeftRno() {
		return chequeNeftRno;
	}

	public void setChequeNeftRno(String chequeNeftRno) {
		this.chequeNeftRno = chequeNeftRno;
	}

	public Date getChequeDate() {
		return chequeDate;
	}

	public void setChequeDate(Date chequeDate) {
		this.chequeDate = chequeDate;
	}


	
	public CreditNoteTbl getCreditNoteTbl() {
		return this.creditNoteTbl;
	}

	public void setCreditNoteTbl(CreditNoteTbl creditNoteTbl) {
		this.creditNoteTbl = creditNoteTbl;
	}

	public MasterBankTbl getMasterBankTbl() {
		return this.masterBankTbl;
	}

	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
	}

	public Double getAmount() {
		return this.amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getCardHolderName() {
		return this.cardHolderName;
	}

	public void setCardHolderName(String cardHolderName) {
		this.cardHolderName = cardHolderName;
	}

	public String getCardNo() {
		return this.cardNo;
	}

	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}

	public String getCardType() {
		return this.cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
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

	public String getApprovalNo() {
		return this.approvalNo;
	}

	public void setApprovalNo(String approvalNo) {
		this.approvalNo = approvalNo;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}
	

}