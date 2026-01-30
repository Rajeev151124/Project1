package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * SplDepModeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class SplDepModeTbl extends ActionForm {

	// Fields

	private Long splDepModeId;
	private MasterPaymentModeTbl masterPaymentModeTbl;
	private SplDepHeaderTbl splDepHeaderTbl;
	private MasterBankTbl masterBankTbl;
	private Double amount;
	private String cardHolderName;
	private Long cardNum;
	private String cardType;
	private String batchNum;
	private String approvalNo;
	private String tid;
	private String updatedBy;
	private String generatedBy;
	private Date generatedDate;
	private String chequeNeftRno;
	private Date generatedTime;
	private Date updatedTime;
	private Date chequeDate;
	private String transactionType; //added by saipriya for special deposite report

	
	// Property accessors

	public Long getSplDepModeId() {
		return this.splDepModeId;
	}

	public void setSplDepModeId(Long splDepModeId) {
		this.splDepModeId = splDepModeId;
	}

	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return this.masterPaymentModeTbl;
	}

	public void setMasterPaymentModeTbl(
			MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
	}

	public SplDepHeaderTbl getSplDepHeaderTbl() {
		return this.splDepHeaderTbl;
	}

	public void setSplDepHeaderTbl(SplDepHeaderTbl splDepHeaderTbl) {
		this.splDepHeaderTbl = splDepHeaderTbl;
	}

	public MasterBankTbl getMasterBankTbl() {
		return this.masterBankTbl;
	}

	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
	}

	public Double getAmount() {
		return amount;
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

	public Long getCardNum() {
		return this.cardNum;
	}

	public void setCardNum(Long cardNum) {
		this.cardNum = cardNum;
	}

	public String getCardType() {
		return this.cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	public String getBatchNum() {
		return this.batchNum;
	}

	public void setBatchNum(String batchNum) {
		this.batchNum = batchNum;
	}

	public String getApprovalNo() {
		return this.approvalNo;
	}

	public void setApprovalNo(String approvalNo) {
		this.approvalNo = approvalNo;
	}

	public String getTid() {
		return this.tid;
	}

	public void setTid(String tid) {
		this.tid = tid;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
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

	public String getChequeNeftRno() {
		return this.chequeNeftRno;
	}

	public void setChequeNeftRno(String chequeNeftRno) {
		this.chequeNeftRno = chequeNeftRno;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getUpdatedTime() {
		return this.updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}

	public Date getChequeDate() {
		return chequeDate;
	}

	public void setChequeDate(Date chequeDate) {
		this.chequeDate = chequeDate;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}
    
	
}