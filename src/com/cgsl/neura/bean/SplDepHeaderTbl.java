package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * SplDepHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class SplDepHeaderTbl  extends ActionForm {
	// Fields

	private String splDepHeaderId;
	private MasterCurrencyTbl masterCurrencyTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterBankTbl masterBankTbl;
	private MasterPaymentModeTbl  masterPaymentModeTbl;
	private String remarks;
	private String updatedBy;
	private String generatedBy;
	private Date generatedDate;
	private Date updatedTime;
	private Double depositedAmount;
	private Double usedAmount;
	private Double availableAmount;
	private Double refundedAmount;
	private Double adjustPayAmount;
	private String transactonType;
	private Long refactor;
	private Set splDepModeTbls = new HashSet(0);
	private Integer printCount;
	
	// Property accessors

	public String getSplDepHeaderId() {
		return this.splDepHeaderId;
	}

	public void setSplDepHeaderId(String splDepHeaderId) {
		this.splDepHeaderId = splDepHeaderId;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return this.masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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

	public Date getUpdatedTime() {
		return this.updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}

	

	public Double getDepositedAmount() {
		return depositedAmount;
	}

	public void setDepositedAmount(Double depositedAmount) {
		this.depositedAmount = depositedAmount;
	}

	public Double getAdjustPayAmount() {
		return adjustPayAmount;
	}

	public void setAdjustPayAmount(Double adjustPayAmount) {
		this.adjustPayAmount = adjustPayAmount;
	}

	public String getTransactonType() {
		return transactonType;
	}

	public void setTransactonType(String transactonType) {
		this.transactonType = transactonType;
	}

	public Long getRefactor() {
		return this.refactor;
	}

	public void setRefactor(Long refactor) {
		this.refactor = refactor;
	}

	public Set getSplDepModeTbls() {
		return this.splDepModeTbls;
	}

	public void setSplDepModeTbls(Set splDepModeTbls) {
		this.splDepModeTbls = splDepModeTbls;
	}

	public MasterBankTbl getMasterBankTbl() {
		return masterBankTbl;
	}

	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
	}

	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return masterPaymentModeTbl;
	}

	public void setMasterPaymentModeTbl(MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
	}

	public Double getUsedAmount() {
		return usedAmount;
	}

	public void setUsedAmount(Double usedAmount) {
		this.usedAmount = usedAmount;
	}

	public Double getAvailableAmount() {
		return availableAmount;
	}

	public void setAvailableAmount(Double availableAmount) {
		this.availableAmount = availableAmount;
	}

	public Double getRefundedAmount() {
		return refundedAmount;
	}

	public void setRefundedAmount(Double refundedAmount) {
		this.refundedAmount = refundedAmount;
	}

	public Integer getPrintCount() {
		return printCount;
	}

	public void setPrintCount(Integer printCount) {
		this.printCount = printCount;
	}
	
	
	
	
}