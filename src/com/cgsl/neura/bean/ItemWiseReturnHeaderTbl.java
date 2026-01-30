package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * ItemWiseReturnHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ItemWiseReturnHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String returnHeaderId ;
	private MasterVendorTbl masterVendorTbl;
	private Date documentDate;
	private Date postingDate;
	private String reasonForReturn;
	private String paymentMode;
	private String generatedBy;
	private Double totalAmt;
	private Double totalVatAmt;
	private Double totalReturnAmount;
	private Date generatedTime;
	private Date generatedDate;
	private Double gstTotAmt;
	private String gstFlag;
	
	public String getReturnHeaderId() {
		return returnHeaderId;
	}
	public void setReturnHeaderId(String returnHeaderId) {
		this.returnHeaderId = returnHeaderId;
	}
	public MasterVendorTbl getMasterVendorTbl() {
		return masterVendorTbl;
	}
	public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
		this.masterVendorTbl = masterVendorTbl;
	}
	public Date getDocumentDate() {
		return documentDate;
	}
	public void setDocumentDate(Date documentDate) {
		this.documentDate = documentDate;
	}
	public Date getPostingDate() {
		return postingDate;
	}
	public void setPostingDate(Date postingDate) {
		this.postingDate = postingDate;
	}
	public String getReasonForReturn() {
		return reasonForReturn;
	}
	public void setReasonForReturn(String reasonForReturn) {
		this.reasonForReturn = reasonForReturn;
	}
	public Double getTotalAmt() {
		return totalAmt;
	}
	public void setTotalAmt(Double totalAmt) {
		this.totalAmt = totalAmt;
	}
	public Double getTotalVatAmt() {
		return totalVatAmt;
	}
	public void setTotalVatAmt(Double totalVatAmt) {
		this.totalVatAmt = totalVatAmt;
	}
	public Double getTotalReturnAmount() {
		return totalReturnAmount;
	}
	public void setTotalReturnAmount(Double totalReturnAmount) {
		this.totalReturnAmount = totalReturnAmount;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	public Double getGstTotAmt() {
		return gstTotAmt;
	}
	public String getGstFlag() {
		return gstFlag;
	}
	public void setGstTotAmt(Double gstTotAmt) {
		this.gstTotAmt = gstTotAmt;
	}
	public void setGstFlag(String gstFlag) {
		this.gstFlag = gstFlag;
	}
	
	
	
}