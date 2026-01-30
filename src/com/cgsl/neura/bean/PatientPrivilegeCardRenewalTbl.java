package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterStateTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientPrivilegeCardRenewalTbl extends ActionForm implements java.io.Serializable {

	// Fields  

	private Long privilegeCardRenewalId;
	private PatientDetailsTbl patientDetailsTbl;
	private Date cardExpiredOn;
	private Date validUpto;
	private Double renewalCharge;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private MasterPaymentModeTbl masterPaymentModeTbl;
	private MasterBankTbl masterBankTbl;
	private String cardHolderName;
	private String cardNo;
	private String cardType;
	private String batchNo;
	private String approvalNo;
	private Long tidNo;
	private String remarks;
	private String chequeNeftRno;
	private Date chequeDate;
	
	// Property accessors
	
	
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public Long getPrivilegeCardRenewalId() {
		return privilegeCardRenewalId;
	}
	public void setPrivilegeCardRenewalId(Long privilegeCardRenewalId) {
		this.privilegeCardRenewalId = privilegeCardRenewalId;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public Date getCardExpiredOn() {
		return cardExpiredOn;
	}
	public void setCardExpiredOn(Date cardExpiredOn) {
		this.cardExpiredOn = cardExpiredOn;
	}
	public Date getValidUpto() {
		return validUpto;
	}
	public void setValidUpto(Date validUpto) {
		this.validUpto = validUpto;
	}
	public Double getRenewalCharge() {
		return renewalCharge;
	}
	public void setRenewalCharge(Double renewalCharge) {
		this.renewalCharge = renewalCharge;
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
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return masterPaymentModeTbl;
	}
	public void setMasterPaymentModeTbl(MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
	}
	public MasterBankTbl getMasterBankTbl() {
		return masterBankTbl;
	}
	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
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