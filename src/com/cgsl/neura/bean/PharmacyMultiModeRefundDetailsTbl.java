package com.cgsl.neura.bean;

import java.util.Date;

/**
 * MultiModeRefundDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 * 
 * Ramakrishna
 */

public class PharmacyMultiModeRefundDetailsTbl implements java.io.Serializable {

	// Fields

	private Integer multiModeRefundId;
	private PharmacyRefundHeaderTbl pharmacyRefundHeaderTbl;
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

	// Constructors

	/** default constructor */
	public PharmacyMultiModeRefundDetailsTbl() {
	}

	
	public Integer getMultiModeRefundId() {
		return this.multiModeRefundId;
	}

	public void setMultiModeRefundId(Integer multiModeRefundId) {
		this.multiModeRefundId = multiModeRefundId;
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


	public PharmacyRefundHeaderTbl getPharmacyRefundHeaderTbl() {
		return pharmacyRefundHeaderTbl;
	}


	public void setPharmacyRefundHeaderTbl(
			PharmacyRefundHeaderTbl pharmacyRefundHeaderTbl) {
		this.pharmacyRefundHeaderTbl = pharmacyRefundHeaderTbl;
	}
	
	

}