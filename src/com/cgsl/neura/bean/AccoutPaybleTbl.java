package com.cgsl.neura.bean;

import java.util.Date;
import org.apache.struts.action.ActionForm;
/**
 * AccoutPaybleTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AccoutPaybleTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer accountPaybleId;
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterVendorTbl masterVendorTbl;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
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
	private boolean clearFlag;


	// Property accessors


	public boolean isClearFlag() {
		return clearFlag;
	}

	public void setClearFlag(boolean clearFlag) {
		this.clearFlag = clearFlag;
	}

	public Integer getAccountPaybleId() {
		return this.accountPaybleId;
	}

	public void setAccountPaybleId(Integer accountPaybleId) {
		this.accountPaybleId = accountPaybleId;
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

	public MasterVendorTbl getMasterVendorTbl() {
		return masterVendorTbl;
	}

	public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
		this.masterVendorTbl = masterVendorTbl;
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
		return reconAccountId;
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

}