package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * RequestForQuotationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class RequestForQuotationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String rfqId;
	private MasterBuyingGroupTbl masterBuyingGroupTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterVendorTbl masterVendorTbl;
	private MasterPurchaseUnitTbl masterPurchaseUnitTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private String documentId;
	private String transactionId;
	private Date deadlineDate;
	private String collectiveNo;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Set requestForQuotationItemTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public RequestForQuotationTbl() {
	}

	/** full constructor */
	public RequestForQuotationTbl(MasterBuyingGroupTbl masterBuyingGroupTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterVendorTbl masterVendorTbl,
			MasterPurchaseUnitTbl masterPurchaseUnitTbl,
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl,
			String documentId,
			String transactionId, Date deadlineDate, String collectiveNo,
			String generatedBy, Date generatedDate, Date generatedTime,
			Set requestForQuotationItemTbls) {
		this.masterBuyingGroupTbl = masterBuyingGroupTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterVendorTbl = masterVendorTbl;
		this.masterPurchaseUnitTbl = masterPurchaseUnitTbl;
		this.msMatServiceHeaderSpTbl	=	msMatServiceHeaderSpTbl;
		this.documentId = documentId;
		this.transactionId = transactionId;
		this.deadlineDate = deadlineDate;
		this.collectiveNo = collectiveNo;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.requestForQuotationItemTbls = requestForQuotationItemTbls;
	}

	// Property accessors

	public String getRfqId() {
		return this.rfqId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public void setRfqId(String rfqId) {
		this.rfqId = rfqId;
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

	public Date getDeadlineDate() {
		return this.deadlineDate;
	}

	public void setDeadlineDate(Date deadlineDate) {
		this.deadlineDate = deadlineDate;
	}

	public String getCollectiveNo() {
		return this.collectiveNo;
	}

	public void setCollectiveNo(String collectiveNo) {
		this.collectiveNo = collectiveNo;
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

	public Set getRequestForQuotationItemTbls() {
		return this.requestForQuotationItemTbls;
	}

	public void setRequestForQuotationItemTbls(Set requestForQuotationItemTbls) {
		this.requestForQuotationItemTbls = requestForQuotationItemTbls;
	}

}