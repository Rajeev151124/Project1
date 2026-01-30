package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * TransactionItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class TransactionItemTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private TransactionHeaderTbl transactionHeaderTbl;
	private Integer lineItemNo;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterGlAccountTbl masterGlAccountTblByDebitGlAccountId;
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private MasterGlAccountTbl masterGlAccountTblByCreditGlAccountId;
	private String debitPostingKey;
	private Double debitAmount;
	private String creditPostingKey;
	private Double creditAmount;

	// Constructors

	/** default constructor */
	public TransactionItemTbl() {
	}

	

	/** full constructor */
	public TransactionItemTbl(
			MasterCostCenterTbl masterCostCenterTbl,
			MasterGlAccountTbl masterGlAccountTblByDebitGlAccountId,
			MasterProfitCenterTbl masterProfitCenterTbl,
			MasterGlAccountTbl masterGlAccountTblByCreditGlAccountId,
			String debitPostingKey, Double debitAmount,
			String creditPostingKey, Double creditAmount) {
		
		this.masterCostCenterTbl = masterCostCenterTbl;
		this.masterGlAccountTblByDebitGlAccountId = masterGlAccountTblByDebitGlAccountId;
		this.masterProfitCenterTbl = masterProfitCenterTbl;
		this.masterGlAccountTblByCreditGlAccountId = masterGlAccountTblByCreditGlAccountId;
		this.debitPostingKey = debitPostingKey;
		this.debitAmount = debitAmount;
		this.creditPostingKey = creditPostingKey;
		this.creditAmount = creditAmount;
	}

	// Property accessors

	
	public TransactionHeaderTbl getTransactionHeaderTbl() {
		return transactionHeaderTbl;
	}

	public void setTransactionHeaderTbl(TransactionHeaderTbl transactionHeaderTbl) {
		this.transactionHeaderTbl = transactionHeaderTbl;
	}
	
	public Integer getLineItemNo() {
		return lineItemNo;
	}
	
	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

	public MasterGlAccountTbl getMasterGlAccountTblByDebitGlAccountId() {
		return this.masterGlAccountTblByDebitGlAccountId;
	}

	public void setMasterGlAccountTblByDebitGlAccountId(
			MasterGlAccountTbl masterGlAccountTblByDebitGlAccountId) {
		this.masterGlAccountTblByDebitGlAccountId = masterGlAccountTblByDebitGlAccountId;
	}

	public MasterProfitCenterTbl getMasterProfitCenterTbl() {
		return this.masterProfitCenterTbl;
	}

	public void setMasterProfitCenterTbl(
			MasterProfitCenterTbl masterProfitCenterTbl) {
		this.masterProfitCenterTbl = masterProfitCenterTbl;
	}

	public MasterGlAccountTbl getMasterGlAccountTblByCreditGlAccountId() {
		return this.masterGlAccountTblByCreditGlAccountId;
	}

	public void setMasterGlAccountTblByCreditGlAccountId(
			MasterGlAccountTbl masterGlAccountTblByCreditGlAccountId) {
		this.masterGlAccountTblByCreditGlAccountId = masterGlAccountTblByCreditGlAccountId;
	}

	public String getDebitPostingKey() {
		return this.debitPostingKey;
	}

	public void setDebitPostingKey(String debitPostingKey) {
		this.debitPostingKey = debitPostingKey;
	}

	public Double getDebitAmount() {
		return this.debitAmount;
	}

	public void setDebitAmount(Double debitAmount) {
		this.debitAmount = debitAmount;
	}

	public String getCreditPostingKey() {
		return this.creditPostingKey;
	}

	public void setCreditPostingKey(String creditPostingKey) {
		this.creditPostingKey = creditPostingKey;
	}

	public Double getCreditAmount() {
		return this.creditAmount;
	}

	public void setCreditAmount(Double creditAmount) {
		this.creditAmount = creditAmount;
	}

}