package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.apache.struts.action.ActionForm;
/**
 * VendorAdvanceHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class VendorAdvanceHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String vendorAdvanceHeaderId;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private Date documentDate;
	private Date postingDate;
	private Integer period;
	private Integer fiscalYear;
	private String reference;
	private Date generatedDate;
	private String generatedBy;
	//private String account;
	private MasterGlAccountTbl masterGlAccountTbl;
	private String specialGlAccountIndicator;
	private Double amount;
	private Double bankCharges;
	private Date valueDate;
	private String text;
	private String businessArea;
	private Double lcAmount;
	private Double lcBankCharges;
	private String profitCenter;
	private String assignment;
	private MasterReversibleReasonTbl masterReversibleReasonTbl;
	private boolean reversibleFlag;
	private Set vendorAdvanceLineItemsTbls = new HashSet(0);
	
	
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

	// Property accessors

	public String getVendorAdvanceHeaderId() {
		return this.vendorAdvanceHeaderId;
	}

	public void setVendorAdvanceHeaderId(String vendorAdvanceHeaderId) {
		this.vendorAdvanceHeaderId = vendorAdvanceHeaderId;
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

	public Double getAmount() {
		return this.amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public Double getBankCharges() {
		return this.bankCharges;
	}

	public void setBankCharges(Double bankCharges) {
		this.bankCharges = bankCharges;
	}

	public Date getValueDate() {
		return this.valueDate;
	}

	public void setValueDate(Date valueDate) {
		this.valueDate = valueDate;
	}

	public String getText() {
		return this.text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getBusinessArea() {
		return this.businessArea;
	}

	public void setBusinessArea(String businessArea) {
		this.businessArea = businessArea;
	}

	public Double getLcAmount() {
		return this.lcAmount;
	}

	public void setLcAmount(Double lcAmount) {
		this.lcAmount = lcAmount;
	}

	public Double getLcBankCharges() {
		return this.lcBankCharges;
	}

	public void setLcBankCharges(Double lcBankCharges) {
		this.lcBankCharges = lcBankCharges;
	}

	public String getProfitCenter() {
		return this.profitCenter;
	}

	public void setProfitCenter(String profitCenter) {
		this.profitCenter = profitCenter;
	}

	public String getAssignment() {
		return this.assignment;
	}

	public void setAssignment(String assignment) {
		this.assignment = assignment;
	}

	public Set getVendorAdvanceLineItemsTbls() {
		return this.vendorAdvanceLineItemsTbls;
	}

	public void setVendorAdvanceLineItemsTbls(Set vendorAdvanceLineItemsTbls) {
		this.vendorAdvanceLineItemsTbls = vendorAdvanceLineItemsTbls;
	}

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	public String getSpecialGlAccountIndicator() {
		return specialGlAccountIndicator;
	}

	public void setSpecialGlAccountIndicator(String specialGlAccountIndicator) {
		this.specialGlAccountIndicator = specialGlAccountIndicator;
	}

}