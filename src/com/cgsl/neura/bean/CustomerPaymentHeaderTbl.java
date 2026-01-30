package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.apache.struts.action.ActionForm;
/**
 * CustomerPaymentHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CustomerPaymentHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String customerPaymentId;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterGlAccountTbl masterGlAccountTblByCrGlAccountId;
	private MasterGlAccountTbl masterGlAccountTblByDrGlAccountId;
	private MasterCustomerTbl masterCustomerTbl;
	//private String transactionType;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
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
	private Integer fiscalYear;
	private Set customerPaymentDetailTbls = new HashSet(0);

	// Property accessors

	public String getCustomerPaymentId() {
		return this.customerPaymentId;
	}

	public void setCustomerPaymentId(String customerPaymentId) {
		this.customerPaymentId = customerPaymentId;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return this.masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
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

	public MasterCustomerTbl getMasterCustomerTbl() {
		return this.masterCustomerTbl;
	}

	public void setMasterCustomerTbl(MasterCustomerTbl masterCustomerTbl) {
		this.masterCustomerTbl = masterCustomerTbl;
	}

	/*public String getTransactionType() {
		return this.transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	} */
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

	public Integer getFiscalYear() {
		return this.fiscalYear;
	}

	public void setFiscalYear(Integer fiscalYear) {
		this.fiscalYear = fiscalYear;
	}

	public Set getCustomerPaymentDetailTbls() {
		return this.customerPaymentDetailTbls;
	}

	public void setCustomerPaymentDetailTbls(Set customerPaymentDetailTbls) {
		this.customerPaymentDetailTbls = customerPaymentDetailTbls;
	}

	public MasterTransactionTypesTbl getMasterTransactionTypesTbl() {
		return masterTransactionTypesTbl;
	}

	public void setMasterTransactionTypesTbl(
			MasterTransactionTypesTbl masterTransactionTypesTbl) {
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
	}

}