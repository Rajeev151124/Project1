package com.cgsl.neura.bean;

import java.util.Date;

/**
 * MultiModeRefundDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpMultiModeRefundDetailsTbl implements java.io.Serializable {

	// Fields

	private Integer ipMultiModeRefundId;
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
	
	
	
	public Integer getIpMultiModeRefundId() {
		return ipMultiModeRefundId;
	}
	public void setIpMultiModeRefundId(Integer ipMultiModeRefundId) {
		this.ipMultiModeRefundId = ipMultiModeRefundId;
	}
	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return masterPaymentModeTbl;
	}
	public void setMasterPaymentModeTbl(MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
	}
	public CreditNoteTbl getCreditNoteTbl() {
		return creditNoteTbl;
	}
	public void setCreditNoteTbl(CreditNoteTbl creditNoteTbl) {
		this.creditNoteTbl = creditNoteTbl;
	}
	public MasterBankTbl getMasterBankTbl() {
		return masterBankTbl;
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
		return cardHolderName;
	}
	public void setCardHolderName(String cardHolderName) {
		this.cardHolderName = cardHolderName;
	}
	public String getCardNo() {
		return cardNo;
	}
	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}
	public String getCardType() {
		return cardType;
	}
	public void setCardType(String cardType) {
		this.cardType = cardType;
	}
	public String getBatchNo() {
		return batchNo;
	}
	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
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
	

}