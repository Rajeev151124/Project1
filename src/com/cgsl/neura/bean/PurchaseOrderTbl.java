package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * PurchaseOrderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PurchaseOrderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String poId; 
	private MasterBuyingGroupTbl masterBuyingGroupTbl;
	private MasterPaymentTermsHeaderTbl masterPaymentTermsHeaderTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterVendorTbl masterVendorTbl;
	private MasterPurchaseUnitTbl masterPurchaseUnitTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	private MasterAccountAssignmentTbl masterAccountAssignmentTbl;
	private MasterItemCategoryTbl masterItemCategoryTbl;

	private Double billwiseDisAmount;
	private Double amtAfterDisc;
	private Date documentDate;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	private Set poitemConditionTbls = new HashSet(0);
	private Set purchaseOrderItemTbls = new HashSet(0);
	private Set poitemAccountAssignmentTbls = new HashSet(0);
    private String termsAndConditions;
	private Double grandTotal;
	private Double disPerc;
	private Double disAmt;
	private Double totalAmount;
	private Double vatAmount;
	private Double serviceAmount;
	private Double handlingCharges;
	private Double otherCharges;
	private Double Amount;
	//added properties for saving cgst,igst and sgst totamts By Ravi		
	private Double sgSTAmt;		
	private Double cgSTAmt;		
	private Double igSTAmt;
 
    //kapil
  	private String ipAddress;
	// Constructors

	/** default constructor */
	public PurchaseOrderTbl() {
	}
	// Property accessors
	public String getPoId() {
		return this.poId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public MasterMaterialGroupSpTbl getMasterMaterialGroupSpTbl() {
		return masterMaterialGroupSpTbl;
	}

	public void setMasterMaterialGroupSpTbl(
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl) {
		this.masterMaterialGroupSpTbl = masterMaterialGroupSpTbl;
	}

	public void setPoId(String poId) {
		this.poId = poId;
	}

	public MasterBuyingGroupTbl getMasterBuyingGroupTbl() {
		return this.masterBuyingGroupTbl;
	}

	public void setMasterBuyingGroupTbl(
			MasterBuyingGroupTbl masterBuyingGroupTbl) {
		this.masterBuyingGroupTbl = masterBuyingGroupTbl;
	}

	public MasterPaymentTermsHeaderTbl getMasterPaymentTermsHeaderTbl() {
		return this.masterPaymentTermsHeaderTbl;
	}

	public void setMasterPaymentTermsHeaderTbl(
			MasterPaymentTermsHeaderTbl masterPaymentTermsHeaderTbl) {
		this.masterPaymentTermsHeaderTbl = masterPaymentTermsHeaderTbl;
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

	public Date getDocumentDate() {
		return this.documentDate;
	}

	public void setDocumentDate(Date documentDate) {
		this.documentDate = documentDate;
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

	public Set getPoitemConditionTbls() {
		return this.poitemConditionTbls;
	}

	public void setPoitemConditionTbls(Set poitemConditionTbls) {
		this.poitemConditionTbls = poitemConditionTbls;
	}

	public Set getPurchaseOrderItemTbls() {
		return this.purchaseOrderItemTbls;
	}

	public void setPurchaseOrderItemTbls(Set purchaseOrderItemTbls) {
		this.purchaseOrderItemTbls = purchaseOrderItemTbls;
	}

	public Set getPoitemAccountAssignmentTbls() {
		return this.poitemAccountAssignmentTbls;
	}

	public void setPoitemAccountAssignmentTbls(Set poitemAccountAssignmentTbls) {
		this.poitemAccountAssignmentTbls = poitemAccountAssignmentTbls;
	}
	public Double getOtherCharges() {
		return otherCharges;
	}
	public void setOtherCharges(Double otherCharges) {
		this.otherCharges = otherCharges;
	}
	public Double getGrandTotal() {
		return grandTotal;
	}
	public void setGrandTotal(Double grandTotal) {
		this.grandTotal = grandTotal;
	}
	public Double getVatAmount() {
		return vatAmount;
	}
	public void setVatAmount(Double vatAmount) {
		this.vatAmount = vatAmount;
	}
	public Double getAmount() {
		return Amount;
	}
	public void setAmount(Double amount) {
		Amount = amount;
	}

	public String getTermsAndConditions() {
		return termsAndConditions;
	}

	public void setTermsAndConditions(String termsAndConditions) {
		this.termsAndConditions = termsAndConditions;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public Double getDisPerc() {
		return disPerc;
	}

	public void setDisPerc(Double disPerc) {
		this.disPerc = disPerc;
	}

	public Double getDisAmt() {
		return disAmt;
	}

	public void setDisAmt(Double disAmt) {
		this.disAmt = disAmt;
	}

	public Double getAmtAfterDisc() {
		return amtAfterDisc;
	}

	public void setAmtAfterDisc(Double amtAfterDisc) {
		this.amtAfterDisc = amtAfterDisc;
	}

	public MasterAccountAssignmentTbl getMasterAccountAssignmentTbl() {
		return masterAccountAssignmentTbl;
	}

	public void setMasterAccountAssignmentTbl(
			MasterAccountAssignmentTbl masterAccountAssignmentTbl) {
		this.masterAccountAssignmentTbl = masterAccountAssignmentTbl;
	}

	public MasterItemCategoryTbl getMasterItemCategoryTbl() {
		return masterItemCategoryTbl;
	}

	public void setMasterItemCategoryTbl(MasterItemCategoryTbl masterItemCategoryTbl) {
		this.masterItemCategoryTbl = masterItemCategoryTbl;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Double getBillwiseDisAmount() {
		return billwiseDisAmount;
	}
	public void setBillwiseDisAmount(Double billwiseDisAmount) {
		this.billwiseDisAmount = billwiseDisAmount;
	}
	public Double getHandlingCharges() {
		return handlingCharges;
	}
	public void setHandlingCharges(Double handlingCharges) {
		this.handlingCharges = handlingCharges;
	}
	public Double getServiceAmount() {
		return serviceAmount;
	}
	public void setServiceAmount(Double serviceAmount) {
		this.serviceAmount = serviceAmount;
	}
	//added setter and getter methods for saving cgst,igst and sgst totamts By Ravi		
				
	public Double getSgSTAmt() {		
		return sgSTAmt;		
	}		
	public void setSgSTAmt(Double sgSTAmt) {		
		this.sgSTAmt = sgSTAmt;		
	}		
	public Double getCgSTAmt() {		
		return cgSTAmt;		
	}		
	public void setCgSTAmt(Double cgSTAmt) {		
		this.cgSTAmt = cgSTAmt;		
	}		
	public Double getIgSTAmt() {		
		return igSTAmt;		
	}		
	public void setIgSTAmt(Double igSTAmt) {		
		this.igSTAmt = igSTAmt;		
	}
}