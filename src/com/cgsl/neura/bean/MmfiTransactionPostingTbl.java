package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MmfiTransactionPostingTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MmfiTransactionPostingTbl  extends ActionForm implements java.io.Serializable {

	// Fields

	private Long accountPostingId;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterGlAccountTbl masterGlAccountTblByDebitGlAccountId;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private MasterAccountKeyTbl masterAccountKeyTbl;
	private MasterMovementTypeTbl masterMovementTypeTbl;
	private ChartOfAccountsTbl chartOfAccountsTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterValuationClassTbl masterValuationClassTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterGlAccountTbl masterGlAccountTblByCreditGlAccountId;
	private MasterGroupTbl masterGroupTbl;
	private String documentId;
	private String debitPostingKey;
	private Double debitAmount;
	private String creditPostingKey;
	private Double creditAmount;
	private Date generatedDate;
	private String generatedBy;
	private Date documentDate;
	private Date postingDate;
	private Integer fiscalYear;
	private Integer period;
	private MasterCurrencyTbl masterCurrencyTbl;
	
	// Constructors

	//Extra Parameters used in service worklist
	private String priceType;
	private double standardPrice;
	private double movingPrice;
	private Integer accountType;
	public Integer getAccountType() {
		return accountType;
	}

	public void setAccountType(Integer accountType) {
		this.accountType = accountType;
	}

	public String getPriceType() {
		return priceType;
	}

	public void setPriceType(String priceType) {
		this.priceType = priceType;
	}

	public double getStandardPrice() {
		return standardPrice;
	}

	public void setStandardPrice(double standardPrice) {
		this.standardPrice = standardPrice;
	}

	public double getMovingPrice() {
		return movingPrice;
	}

	public void setMovingPrice(double movingPrice) {
		this.movingPrice = movingPrice;
	}

	/** default constructor */
	public MmfiTransactionPostingTbl() {
	}

	/** full constructor */
	public MmfiTransactionPostingTbl(MasterCostCenterTbl masterCostCenterTbl,
			MasterGlAccountTbl masterGlAccountTblByDebitGlAccountId,
			MasterTransactionTypesTbl masterTransactionTypesTbl,
			MasterAccountKeyTbl masterAccountKeyTbl,
			MasterMovementTypeTbl masterMovementTypeTbl,
			ChartOfAccountsTbl chartOfAccountsTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterValuationClassTbl masterValuationClassTbl,
			MasterLocationTbl masterLocationTbl,
			MasterGlAccountTbl masterGlAccountTblByCreditGlAccountId,
			MasterGroupTbl masterGroupTbl, String documentId,
			String debitPostingKey, Double debitAmount,
			String creditPostingKey, Double creditAmount, Date generatedDate,
			String generatedBy, Date documentDate, Date postingDate,
			Integer fiscalYear, Integer period) {
		this.masterCostCenterTbl = masterCostCenterTbl;
		this.masterGlAccountTblByDebitGlAccountId = masterGlAccountTblByDebitGlAccountId;
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
		this.masterAccountKeyTbl = masterAccountKeyTbl;
		this.masterMovementTypeTbl = masterMovementTypeTbl;
		this.chartOfAccountsTbl = chartOfAccountsTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterValuationClassTbl = masterValuationClassTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterGlAccountTblByCreditGlAccountId = masterGlAccountTblByCreditGlAccountId;
		this.masterGroupTbl = masterGroupTbl;
		this.documentId = documentId;
		this.debitPostingKey = debitPostingKey;
		this.debitAmount = debitAmount;
		this.creditPostingKey = creditPostingKey;
		this.creditAmount = creditAmount;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.documentDate = documentDate;
		this.postingDate = postingDate;
		this.fiscalYear = fiscalYear;
		this.period = period;
		
	}

	// Property accessors

	public Long getAccountPostingId() {
		return this.accountPostingId;
	}

	public void setAccountPostingId(Long accountPostingId) {
		this.accountPostingId = accountPostingId;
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

	public MasterTransactionTypesTbl getMasterTransactionTypesTbl() {
		return this.masterTransactionTypesTbl;
	}

	public void setMasterTransactionTypesTbl(
			MasterTransactionTypesTbl masterTransactionTypesTbl) {
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
	}

	public MasterAccountKeyTbl getMasterAccountKeyTbl() {
		return this.masterAccountKeyTbl;
	}

	public void setMasterAccountKeyTbl(MasterAccountKeyTbl masterAccountKeyTbl) {
		this.masterAccountKeyTbl = masterAccountKeyTbl;
	}

	public MasterMovementTypeTbl getMasterMovementTypeTbl() {
		return this.masterMovementTypeTbl;
	}

	public void setMasterMovementTypeTbl(
			MasterMovementTypeTbl masterMovementTypeTbl) {
		this.masterMovementTypeTbl = masterMovementTypeTbl;
	}

	public ChartOfAccountsTbl getChartOfAccountsTbl() {
		return this.chartOfAccountsTbl;
	}

	public void setChartOfAccountsTbl(ChartOfAccountsTbl chartOfAccountsTbl) {
		this.chartOfAccountsTbl = chartOfAccountsTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterValuationClassTbl getMasterValuationClassTbl() {
		return this.masterValuationClassTbl;
	}

	public void setMasterValuationClassTbl(
			MasterValuationClassTbl masterValuationClassTbl) {
		this.masterValuationClassTbl = masterValuationClassTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterGlAccountTbl getMasterGlAccountTblByCreditGlAccountId() {
		return this.masterGlAccountTblByCreditGlAccountId;
	}

	public void setMasterGlAccountTblByCreditGlAccountId(
			MasterGlAccountTbl masterGlAccountTblByCreditGlAccountId) {
		this.masterGlAccountTblByCreditGlAccountId = masterGlAccountTblByCreditGlAccountId;
	}

	public MasterGroupTbl getMasterGroupTbl() {
		return this.masterGroupTbl;
	}

	public void setMasterGroupTbl(MasterGroupTbl masterGroupTbl) {
		this.masterGroupTbl = masterGroupTbl;
	}

	public String getDocumentId() {
		return this.documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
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

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getDocumentDate() {
		return this.documentDate;
	}

	public void setDocumentDate(Date documentDate) {
		this.documentDate = documentDate;
	}

	public Date getPostingDate() {
		return this.postingDate;
	}

	public void setPostingDate(Date postingDate) {
		this.postingDate = postingDate;
	}

	public Integer getFiscalYear() {
		return this.fiscalYear;
	}

	public void setFiscalYear(Integer fiscalYear) {
		this.fiscalYear = fiscalYear;
	}

	public Integer getPeriod() {
		return this.period;
	}

	public void setPeriod(Integer period) {
		this.period = period;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

}