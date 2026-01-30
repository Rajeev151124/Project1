package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * VendorContractHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class VendorContractHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String contractId;
	private MasterBuyingGroupTbl masterBuyingGroupTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterVendorTbl masterVendorTbl;
	private MasterPurchaseUnitTbl masterPurchaseUnitTbl;
	private MsMatServiceHeaderSpTbl	msMatServiceHeaderSpTbl;
	private String documentId;
	private String transactionId;
	private String contractType;
	private Date agreementDate;
	private Date validityStartDate;
	private Date validityEndDate;
	private Integer targetValue;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	private Set vendorContractConditionDetailsTbls = new HashSet(0);
	private Set vendorContractItemTbls = new HashSet(0);
	
	//Extra variables
	 private String radio;

	// Constructors

	public String getRadio() {
		return radio;
	}

	public void setRadio(String radio) {
		this.radio = radio;
	}

	/** default constructor */
	public VendorContractHeaderTbl() {
	}

	/** full constructor */
	public VendorContractHeaderTbl(MasterBuyingGroupTbl masterBuyingGroupTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterVendorTbl masterVendorTbl,
			MasterPurchaseUnitTbl masterPurchaseUnitTbl, String documentId,
			MsMatServiceHeaderSpTbl	msMatServiceHeaderSpTbl,
			String transactionId, String contractType, Date agreementDate,
			Date validityStartDate, Date validityEndDate, Integer targetValue,
			Date generatedDate, String generatedBy, Date generatedTime,
			Set vendorContractConditionDetailsTbls, Set vendorContractItemTbls) {
		this.masterBuyingGroupTbl = masterBuyingGroupTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterVendorTbl = masterVendorTbl;
		this.masterPurchaseUnitTbl = masterPurchaseUnitTbl;
		this.msMatServiceHeaderSpTbl=	msMatServiceHeaderSpTbl;
		this.documentId = documentId;
		this.transactionId = transactionId;
		this.contractType = contractType;
		this.agreementDate = agreementDate;
		this.validityStartDate = validityStartDate;
		this.validityEndDate = validityEndDate;
		this.targetValue = targetValue;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
		this.vendorContractConditionDetailsTbls = vendorContractConditionDetailsTbls;
		this.vendorContractItemTbls = vendorContractItemTbls;
	}

	// Property accessors

	public String getContractId() {
		return this.contractId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public void setContractId(String contractId) {
		this.contractId = contractId;
	}

	public MasterBuyingGroupTbl getMasterBuyingGroupTbl() {
		return this.masterBuyingGroupTbl;
	}

	public void setMasterBuyingGroupTbl(
			MasterBuyingGroupTbl masterBuyingGroupTbl) {
		this.masterBuyingGroupTbl = masterBuyingGroupTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterVendorTbl getMasterVendorTbl() {
		return this.masterVendorTbl;
	}

	public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
		this.masterVendorTbl = masterVendorTbl;
	}

	public MasterPurchaseUnitTbl getMasterPurchaseUnitTbl() {
		return this.masterPurchaseUnitTbl;
	}

	public void setMasterPurchaseUnitTbl(
			MasterPurchaseUnitTbl masterPurchaseUnitTbl) {
		this.masterPurchaseUnitTbl = masterPurchaseUnitTbl;
	}

	public String getDocumentId() {
		return this.documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public String getTransactionId() {
		return this.transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getContractType() {
		return this.contractType;
	}

	public void setContractType(String contractType) {
		this.contractType = contractType;
	}

	public Date getAgreementDate() {
		return this.agreementDate;
	}

	public void setAgreementDate(Date agreementDate) {
		this.agreementDate = agreementDate;
	}

	public Date getValidityStartDate() {
		return this.validityStartDate;
	}

	public void setValidityStartDate(Date validityStartDate) {
		this.validityStartDate = validityStartDate;
	}

	public Date getValidityEndDate() {
		return this.validityEndDate;
	}

	public void setValidityEndDate(Date validityEndDate) {
		this.validityEndDate = validityEndDate;
	}

	public Integer getTargetValue() {
		return this.targetValue;
	}

	public void setTargetValue(Integer targetValue) {
		this.targetValue = targetValue;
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

	public Set getVendorContractConditionDetailsTbls() {
		return this.vendorContractConditionDetailsTbls;
	}

	public void setVendorContractConditionDetailsTbls(
			Set vendorContractConditionDetailsTbls) {
		this.vendorContractConditionDetailsTbls = vendorContractConditionDetailsTbls;
	}

	public Set getVendorContractItemTbls() {
		return this.vendorContractItemTbls;
	}

	public void setVendorContractItemTbls(Set vendorContractItemTbls) {
		this.vendorContractItemTbls = vendorContractItemTbls;
	}

}