package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.apache.struts.action.ActionForm;
/**
 * CustomerAdvanceHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CustomerAdvanceHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String customerAdvanceHeaderId;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
	private MasterReversibleReasonTbl masterReversibleReasonTbl;
	private Date documentDate;
	private Date postingDate;
	private Integer period;
	private Integer fiscalYear;
	private String reference;
	private Date generatedDate;
	private String generatedBy;
	//private String account;
	private Double amount;
	private Double bankCharges;
	private Date valueDate;
	private String text;
	private String businessArea;
	private Double lcAmount;
	private Double lcBankCharges;
	private String profitCenter;
	private String assignment;
	private boolean deleteCust;
	private boolean reversibleFlag;
	//private Integer reversibleReasonId;
	private String specialGlAccountIndicator;
	private Set customerAdvanceLineItemsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public CustomerAdvanceHeaderTbl() {
	}

	/** minimal constructor */
	public CustomerAdvanceHeaderTbl(MasterCurrencyTbl masterCurrencyTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterTransactionTypesTbl masterTransactionTypesTbl,
			Date generatedDate, String generatedBy) {
		this.masterCurrencyTbl = masterCurrencyTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
	}

	/** full constructor */
	public CustomerAdvanceHeaderTbl(MasterCurrencyTbl masterCurrencyTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterTransactionTypesTbl masterTransactionTypesTbl,
			Date documentDate, Date postingDate, Integer period,
			Integer fiscalYear, String reference, Date generatedDate,
			String generatedBy, String account, Double amount,
			Double bankCharges, Date valueDate, String text,
			String businessArea, Double lcAmount, Double lcBankCharges,
			String profitCenter, String assignment,
			Set customerAdvanceLineItemsTbls) {
		this.masterCurrencyTbl = masterCurrencyTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
		this.documentDate = documentDate;
		this.postingDate = postingDate;
		this.period = period;
		this.fiscalYear = fiscalYear;
		this.reference = reference;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		//this.account = account;
		this.amount = amount;
		this.bankCharges = bankCharges;
		this.valueDate = valueDate;
		this.text = text;
		this.businessArea = businessArea;
		this.lcAmount = lcAmount;
		this.lcBankCharges = lcBankCharges;
		this.profitCenter = profitCenter;
		this.assignment = assignment;
		this.customerAdvanceLineItemsTbls = customerAdvanceLineItemsTbls;
	}

	// Property accessors

	public String getCustomerAdvanceHeaderId() {
		return this.customerAdvanceHeaderId;
	}

	public void setCustomerAdvanceHeaderId(String customerAdvanceHeaderId) {
		this.customerAdvanceHeaderId = customerAdvanceHeaderId;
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

	/*public String getAccount() {
		return this.account;
	}

	public void setAccount(String account) {
		this.account = account;
	}*/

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

	public Set getCustomerAdvanceLineItemsTbls() {
		return this.customerAdvanceLineItemsTbls;
	}

	public void setCustomerAdvanceLineItemsTbls(Set customerAdvanceLineItemsTbls) {
		this.customerAdvanceLineItemsTbls = customerAdvanceLineItemsTbls;
	}

	public String getSpecialGlAccountIndicator() {
		return specialGlAccountIndicator;
	}

	public void setSpecialGlAccountIndicator(String specialGlAccountIndicator) {
		this.specialGlAccountIndicator = specialGlAccountIndicator;
	}

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	public boolean isDeleteCust() {
		return deleteCust;
	}

	public void setDeleteCust(boolean deleteCust) {
		this.deleteCust = deleteCust;
	}

	public boolean isReversibleFlag() {
		return reversibleFlag;
	}

	public void setReversibleFlag(boolean reversibleFlag) {
		this.reversibleFlag = reversibleFlag;
	}

	/*public Integer getReversibleReasonId() {
		return reversibleReasonId;
	}

	public void setReversibleReasonId(Integer reversibleReasonId) {
		this.reversibleReasonId = reversibleReasonId;
	}*/

	public MasterReversibleReasonTbl getMasterReversibleReasonTbl() {
		return masterReversibleReasonTbl;
	}

	public void setMasterReversibleReasonTbl(
			MasterReversibleReasonTbl masterReversibleReasonTbl) {
		this.masterReversibleReasonTbl = masterReversibleReasonTbl;
	}
	
}