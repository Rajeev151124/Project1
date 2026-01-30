package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * InvoiceHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class InvoiceHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String invoiceHeaderId;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private Date documentDate;
	private Date postingDate;
	private Integer period;
	private Integer fiscalYear;
	private String reference;
	private Set invoiceLineItemsTbls = new HashSet(0);
	private String generatedBy;
	private Date generatedDate;
	private MasterReversibleReasonTbl masterReversibleReasonTbl;
	private boolean reversibleFlag;

	// Constructors

	public boolean isReversibleFlag() {
		return reversibleFlag;
	}

	public void setReversibleFlag(boolean reversibleFlag) {
		this.reversibleFlag = reversibleFlag;
	}

	public MasterReversibleReasonTbl getMasterReversibleReasonTbl() {
		return masterReversibleReasonTbl;
	}

	public void setMasterReversibleReasonTbl(
			MasterReversibleReasonTbl masterReversibleReasonTbl) {
		this.masterReversibleReasonTbl = masterReversibleReasonTbl;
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

	/** default constructor */
	public InvoiceHeaderTbl() {
	}

	/** minimal constructor */
	public InvoiceHeaderTbl(MasterCurrencyTbl masterCurrencyTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterTransactionTypesTbl masterTransactionTypesTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
	}

	/** full constructor */
	public InvoiceHeaderTbl(MasterCurrencyTbl masterCurrencyTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterTransactionTypesTbl masterTransactionTypesTbl,
			Date documentDate, Date postingDate, Integer period,
			Integer fiscalYear, String reference, Set invoiceLineItemsTbls) {
		this.masterCurrencyTbl = masterCurrencyTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
		this.documentDate = documentDate;
		this.postingDate = postingDate;
		this.period = period;
		this.fiscalYear = fiscalYear;
		this.reference = reference;
		this.invoiceLineItemsTbls = invoiceLineItemsTbls;
	}

	// Property accessors

	public String getInvoiceHeaderId() {
		return this.invoiceHeaderId;
	}

	public void setInvoiceHeaderId(String invoiceHeaderId) {
		this.invoiceHeaderId = invoiceHeaderId;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return this.masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterTransactionTypesTbl getMasterTransactionTypesTbl() {
		return this.masterTransactionTypesTbl;
	}

	public void setMasterTransactionTypesTbl(
			MasterTransactionTypesTbl masterTransactionTypesTbl) {
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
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

	public Set getInvoiceLineItemsTbls() {
		return this.invoiceLineItemsTbls;
	}

	public void setInvoiceLineItemsTbls(Set invoiceLineItemsTbls) {
		this.invoiceLineItemsTbls = invoiceLineItemsTbls;
	}

}