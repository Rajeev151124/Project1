package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * InvoicePaymentHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class InvoicePaymentHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String invoicePaymentId;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterGlAccountTbl masterGlAccountTblByCrGlAccountId;
	private MasterGlAccountTbl masterGlAccountTblByDrGlAccountId;
	private Integer fiscalYear;
	private String transactionType;
	private Integer period;
	private Date valueDate;
	private Date documentDate;
	private Date postingDate;
	private Double drAmount;
	private Double drTax;
	private String drText;
	private Double crAmount;
	private Double crTax;
	private String crText;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Set invoicePaymentDetailTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public InvoicePaymentHeaderTbl() {
	}

	

	/** full constructor */
	public InvoicePaymentHeaderTbl(MasterCostCenterTbl masterCostCenterTbl,
			MasterCurrencyTbl masterCurrencyTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterGlAccountTbl masterGlAccountTblByCrGlAccountId,
			MasterGlAccountTbl masterGlAccountTblByDrGlAccountId,
			String transactionType, Integer period, Date valueDate,
			Date documentDate, Date postingDate, Double drAmount, Double drTax,
			String drText, Double crAmount, Double crTax, String crText,
			String generatedBy, Date generatedDate, Date generatedTime,
			Set invoicePaymentDetailTbls) {
		this.masterCostCenterTbl = masterCostCenterTbl;
		this.masterCurrencyTbl = masterCurrencyTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterGlAccountTblByCrGlAccountId = masterGlAccountTblByCrGlAccountId;
		this.masterGlAccountTblByDrGlAccountId = masterGlAccountTblByDrGlAccountId;
		this.transactionType = transactionType;
		this.period = period;
		this.valueDate = valueDate;
		this.documentDate = documentDate;
		this.postingDate = postingDate;
		this.drAmount = drAmount;
		this.drTax = drTax;
		this.drText = drText;
		this.crAmount = crAmount;
		this.crTax = crTax;
		this.crText = crText;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.invoicePaymentDetailTbls = invoicePaymentDetailTbls;
	}

	// Property accessors

	public String getInvoicePaymentId() {
		return this.invoicePaymentId;
	}

	public void setInvoicePaymentId(String invoicePaymentId) {
		this.invoicePaymentId = invoicePaymentId;
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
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

	public MasterGlAccountTbl getMasterGlAccountTblByCrGlAccountId() {
		return this.masterGlAccountTblByCrGlAccountId;
	}

	public void setMasterGlAccountTblByCrGlAccountId(
			MasterGlAccountTbl masterGlAccountTblByCrGlAccountId) {
		this.masterGlAccountTblByCrGlAccountId = masterGlAccountTblByCrGlAccountId;
	}

	public MasterGlAccountTbl getMasterGlAccountTblByDrGlAccountId() {
		return this.masterGlAccountTblByDrGlAccountId;
	}

	public void setMasterGlAccountTblByDrGlAccountId(
			MasterGlAccountTbl masterGlAccountTblByDrGlAccountId) {
		this.masterGlAccountTblByDrGlAccountId = masterGlAccountTblByDrGlAccountId;
	}

	public String getTransactionType() {
		return this.transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public Integer getPeriod() {
		return this.period;
	}

	public void setPeriod(Integer period) {
		this.period = period;
	}

	public Date getValueDate() {
		return this.valueDate;
	}

	public void setValueDate(Date valueDate) {
		this.valueDate = valueDate;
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

	public Double getDrAmount() {
		return this.drAmount;
	}

	public void setDrAmount(Double drAmount) {
		this.drAmount = drAmount;
	}

	public Double getDrTax() {
		return this.drTax;
	}

	public void setDrTax(Double drTax) {
		this.drTax = drTax;
	}

	public String getDrText() {
		return this.drText;
	}

	public void setDrText(String drText) {
		this.drText = drText;
	}

	public Double getCrAmount() {
		return this.crAmount;
	}

	public void setCrAmount(Double crAmount) {
		this.crAmount = crAmount;
	}

	public Double getCrTax() {
		return this.crTax;
	}

	public void setCrTax(Double crTax) {
		this.crTax = crTax;
	}

	public String getCrText() {
		return this.crText;
	}

	public void setCrText(String crText) {
		this.crText = crText;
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

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Set getInvoicePaymentDetailTbls() {
		return this.invoicePaymentDetailTbls;
	}

	public void setInvoicePaymentDetailTbls(Set invoicePaymentDetailTbls) {
		this.invoicePaymentDetailTbls = invoicePaymentDetailTbls;
	}

	public Integer getFiscalYear() {
		return fiscalYear;
	}

	public void setFiscalYear(Integer fiscalYear) {
		this.fiscalYear = fiscalYear;
	}

}