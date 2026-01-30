package com.cgsl.neura.bean;

import java.util.Date;
import org.apache.struts.action.ActionForm;
/**
 * AccountReceivableTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AccountReceivableTbl  extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer accountReceivableId;
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
	private MasterCustomerTbl masterCustomerTbl;
	private String documentNo;
	private Date documentDate;
	private Date postingDate;
	private Integer postingPeriod;
	private Integer fisicalYear;
	private Double totalAmount;
	private String reconAccountId;
	private String specialGlIndicator;
	private String referenceNo;
	private Date generatedDate;
	private String generatedBy;
	private boolean clearanceFlag; 
	
	// Property accessors

	public Integer getAccountReceivableId() {
		return this.accountReceivableId;
	}

	public void setAccountReceivableId(Integer accountReceivableId) {
		this.accountReceivableId = accountReceivableId;
	}

	public MasterProfitCenterTbl getMasterProfitCenterTbl() {
		return this.masterProfitCenterTbl;
	}

	public void setMasterProfitCenterTbl(
			MasterProfitCenterTbl masterProfitCenterTbl) {
		this.masterProfitCenterTbl = masterProfitCenterTbl;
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

	public MasterTransactionTypesTbl getMasterTransactionTypesTbl() {
		return this.masterTransactionTypesTbl;
	}

	public void setMasterTransactionTypesTbl(
			MasterTransactionTypesTbl masterTransactionTypesTbl) {
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
	}

	public String getDocumentNo() {
		return this.documentNo;
	}

	public void setDocumentNo(String documentNo) {
		this.documentNo = documentNo;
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

	public Integer getPostingPeriod() {
		return this.postingPeriod;
	}

	public void setPostingPeriod(Integer postingPeriod) {
		this.postingPeriod = postingPeriod;
	}

	public Integer getFisicalYear() {
		return this.fisicalYear;
	}

	public void setFisicalYear(Integer fisicalYear) {
		this.fisicalYear = fisicalYear;
	}

	public Double getTotalAmount() {
		return this.totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getReconAccountId() {
		return this.reconAccountId;
	}

	public void setReconAccountId(String reconAccountId) {
		this.reconAccountId = reconAccountId;
	}

	public String getSpecialGlIndicator() {
		return this.specialGlIndicator;
	}

	public void setSpecialGlIndicator(String specialGlIndicator) {
		this.specialGlIndicator = specialGlIndicator;
	}

	public String getReferenceNo() {
		return this.referenceNo;
	}

	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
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

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	public boolean isClearanceFlag() {
		return clearanceFlag;
	}

	public void setClearanceFlag(boolean clearanceFlag) {
		this.clearanceFlag = clearanceFlag;
	}

	public MasterCustomerTbl getMasterCustomerTbl() {
		return masterCustomerTbl;
	}

	public void setMasterCustomerTbl(MasterCustomerTbl masterCustomerTbl) {
		this.masterCustomerTbl = masterCustomerTbl;
	}
	
	


}