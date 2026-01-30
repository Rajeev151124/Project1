package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MultiModePaymentDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MultiModePaymentDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields
	private Integer multiModePaymentId;
	private PaymentDetailsTbl paymentDetailsTbl;
	private MasterPaymentModeTbl masterPaymentModeTbl;
	private MasterBankTbl masterBankTbl;
	private Double amount;
	private String cardHolderName;
	private String cardNo;
	private String cardType;
	private String batchNo;
	private String approvalNo;
	private String generatedBy;
	private Date generatedDate;
	private Long tidNo;
	private String remarks;
	private String chequeNeftRno;
	private Date chequeDate;
	private String updatedBy;
	private Date updatedDate;
	

	// Constructors

	// Property accessors
	
	
	
	public String getChequeNeftRno() {
		return chequeNeftRno;
	}

	public Date getChequeDate() {
		return chequeDate;
	}

	public void setChequeDate(Date chequeDate) {
		this.chequeDate = chequeDate;
	}

	public void setChequeNeftRno(String chequeNeftRno) {
		this.chequeNeftRno = chequeNeftRno;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Integer getMultiModePaymentId() {
		return this.multiModePaymentId;
	}

	public void setMultiModePaymentId(Integer multiModePaymentId) {
		this.multiModePaymentId = multiModePaymentId;
	}

	public PaymentDetailsTbl getPaymentDetailsTbl() {
		return this.paymentDetailsTbl;
	}

	public void setPaymentDetailsTbl(PaymentDetailsTbl paymentDetailsTbl) {
		this.paymentDetailsTbl = paymentDetailsTbl;
	}

	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return this.masterPaymentModeTbl;
	}

	public void setMasterPaymentModeTbl(
			MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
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
		return approvalNo;
	}

	public void setApprovalNo(String approvalNo) {
		this.approvalNo = approvalNo;
	}

	public Long getTidNo() {
		return tidNo;
	}

	public void setTidNo(Long tidNo) {
		this.tidNo = tidNo;
	}
	
	

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	

	//added by uday
	@Override
	public String toString() {
		return "MultiModePaymentDetailsTbl [multiModePaymentId="
				+ multiModePaymentId + ", paymentDetailsTbl="
				+ paymentDetailsTbl + ", masterPaymentModeTbl="
				+ masterPaymentModeTbl + ", masterBankTbl=" + masterBankTbl
				+ ", amount=" + amount + ", cardHolderName=" + cardHolderName
				+ ", cardNo=" + cardNo + ", cardType=" + cardType
				+ ", batchNo=" + batchNo + ", approvalNo=" + approvalNo
				+ ", generatedBy=" + generatedBy + ", generatedDate="
				+ generatedDate + ", tidNo=" + tidNo + ", remarks=" + remarks
				+ ", chequeNeftRno=" + chequeNeftRno + ", chequeDate="
				+ chequeDate + ", updatedBy=" + updatedBy + ", updatedDate="
				+ updatedDate + "]";
	}
}