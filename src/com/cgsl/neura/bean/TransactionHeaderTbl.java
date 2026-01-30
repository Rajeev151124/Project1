package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * TransactionHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class TransactionHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String documentNo;
	private ChartOfAccountsTbl chartOfAccountsTbl;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterDocumentTypeTbl masterDocumentTypeTbl;
	private MasterGroupTbl masterGroupTbl;
	private Date documentDate;
	private Date postingDate;
	private Integer period;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	private String captureFrom;
	private Integer fiscalYear;
	private String reference;

	// Constructors

	/** default constructor */
	public TransactionHeaderTbl() {
	}

	/** full constructor */
	public TransactionHeaderTbl(ChartOfAccountsTbl chartOfAccountsTbl,
			MasterCurrencyTbl masterCurrencyTbl,
			MasterTransactionTypesTbl masterTransactionTypesTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl,
			MasterDocumentTypeTbl masterDocumentTypeTbl,
			MasterGroupTbl masterGroupTbl,
			Date documentDate, Date postingDate, Integer period,
			Date generatedDate, String generatedBy, Date generatedTime,
			String captureFrom, Integer fiscalYear, String reference) {
		this.chartOfAccountsTbl = chartOfAccountsTbl;
		this.masterCurrencyTbl = masterCurrencyTbl;
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterDocumentTypeTbl = masterDocumentTypeTbl;
		this.masterGroupTbl = masterGroupTbl;
		this.documentDate = documentDate;
		this.postingDate = postingDate;
		this.period = period;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
		this.captureFrom = captureFrom;
		this.fiscalYear = fiscalYear;
		this.reference = reference;
	}

	// Property accessors

	public String getDocumentNo() {
		return this.documentNo;
	}

	public void setDocumentNo(String documentNo) {
		this.documentNo = documentNo;
	}

	public ChartOfAccountsTbl getChartOfAccountsTbl() {
		return this.chartOfAccountsTbl;
	}

	public void setChartOfAccountsTbl(ChartOfAccountsTbl chartOfAccountsTbl) {
		this.chartOfAccountsTbl = chartOfAccountsTbl;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return this.masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

	public MasterTransactionTypesTbl getMasterTransactionTypesTbl() {
		return this.masterTransactionTypesTbl;
	}

	public void setMasterTransactionTypesTbl(
			MasterTransactionTypesTbl masterTransactionTypesTbl) {
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterDocumentTypeTbl getMasterDocumentTypeTbl() {
		return this.masterDocumentTypeTbl;
	}

	public void setMasterDocumentTypeTbl(
			MasterDocumentTypeTbl masterDocumentTypeTbl) {
		this.masterDocumentTypeTbl = masterDocumentTypeTbl;
	}

	public MasterGroupTbl getMasterGroupTbl() {
		return this.masterGroupTbl;
	}

	public void setMasterGroupTbl(MasterGroupTbl masterGroupTbl) {
		this.masterGroupTbl = masterGroupTbl;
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

	public Integer getPeriod() {
		return this.period;
	}

	public void setPeriod(Integer period) {
		this.period = period;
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

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getCaptureFrom() {
		return this.captureFrom;
	}

	public void setCaptureFrom(String captureFrom) {
		this.captureFrom = captureFrom;
	}

	public Integer getFiscalYear() {
		return this.fiscalYear;
	}

	public void setFiscalYear(Integer fiscalYear) {
		this.fiscalYear = fiscalYear;
	}

	public String getReference() {
		return this.reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

}