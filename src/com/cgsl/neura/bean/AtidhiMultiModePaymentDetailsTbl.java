package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * AtidhiMultiModePaymentDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class AtidhiMultiModePaymentDetailsTbl extends ActionForm {

	// Fields

	private Integer multiModePaymentId;
	private AtidhiPaymentDetailsTbl atidhiPaymentDetailsTbl;
	private MasterBankTbl masterBankTbl;
	private MasterPaymentModeTbl masterPaymentModeTbl;
	private Double amount;
	private String cardHolderName;
	private String cardNo;
	private String cardType;
	private String batchNo;
	private String generatedBy;
	private Date generatedDate;
	private String approvalNo;
	private Long tidNo;
	private String chequeNeftRno;
	private String remarks;
	private Date chequeDate;


	// Property accessors

	public AtidhiPaymentDetailsTbl getAtidhiPaymentDetailsTbl() {
		return atidhiPaymentDetailsTbl;
	}

	public Integer getMultiModePaymentId() {
		return multiModePaymentId;
	}

	public void setMultiModePaymentId(Integer multiModePaymentId) {
		this.multiModePaymentId = multiModePaymentId;
	}

	public void setAtidhiPaymentDetailsTbl(
			AtidhiPaymentDetailsTbl atidhiPaymentDetailsTbl) {
		this.atidhiPaymentDetailsTbl = atidhiPaymentDetailsTbl;
	}

	public MasterBankTbl getMasterBankTbl() {
		return this.masterBankTbl;
	}

	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
	}

	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return this.masterPaymentModeTbl;
	}

	public void setMasterPaymentModeTbl(
			MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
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

	public Long getTidNo() {
		return this.tidNo;
	}

	public void setTidNo(Long tidNo) {
		this.tidNo = tidNo;
	}

	public String getChequeNeftRno() {
		return this.chequeNeftRno;
	}

	public void setChequeNeftRno(String chequeNeftRno) {
		this.chequeNeftRno = chequeNeftRno;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Date getChequeDate() {
		return this.chequeDate;
	}

	public void setChequeDate(Date chequeDate) {
		this.chequeDate = chequeDate;
	}

}