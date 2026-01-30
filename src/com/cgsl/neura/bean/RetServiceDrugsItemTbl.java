package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * RetServiceDrugsItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class RetServiceDrugsItemTbl extends ActionForm implements java.io.Serializable {

	// Fields
	private ReturnedServiceDrugsHeaderTbl returnedServiceDrugsHeaderTbl;
	private Integer lineItemId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private Integer serviceMaterialGroupId;
	private Integer deptId;
	private String unitMeasure;
	private Date deliveryDate;
	private String deliveryTime;
	private MasterStoreTbl masterStoreTbl;
	private MasterLocationTbl masterLocationTbl;
	private String batchNo;
	private Date expDate;
	private Float unitPrice;
	private Integer orderedQuantity;
	private Integer returnedQuantity;
	private MasterReasonReturnTbl masterReasonReturnTbl;
	private Integer confirmedQty;
	private Integer serviceRenderedId;
	private Double returnAmount;
	private Double discountAmount;
	private Double vatAmount;
	//gst		
	private Double cgstItemAmt;		
	private Double sgstItemAmt;		
	private Double igstItemAmt;		
	private MasterGstTaxTbl cgstTaxId;		
	private MasterGstTaxTbl sgstTaxId;		
	private MasterGstTaxTbl igstTaxId;
	//Added By Ashok for Fast Movable item Report
	private Byte returnApprovalFlag;
	private String returnapprovalRemarks;

	// Constructors

	public String getReturnapprovalRemarks() {
		return returnapprovalRemarks;
	}

	public void setReturnapprovalRemarks(String returnapprovalRemarks) {
		this.returnapprovalRemarks = returnapprovalRemarks;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}


	public Integer getServiceMaterialGroupId() {
		return serviceMaterialGroupId;
	}

	public void setServiceMaterialGroupId(Integer serviceMaterialGroupId) {
		this.serviceMaterialGroupId = serviceMaterialGroupId;
	}

	public Integer getDeptId() {
		return deptId;
	}

	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public String getUnitMeasure() {
		return this.unitMeasure;
	}

	public void setUnitMeasure(String unitMeasure) {
		this.unitMeasure = unitMeasure;
	}

	public Date getDeliveryDate() {
		return this.deliveryDate;
	}

	public void setDeliveryDate(Date deliveryDate) {
		this.deliveryDate = deliveryDate;
	}

	public String getDeliveryTime() {
		return this.deliveryTime;
	}

	public void setDeliveryTime(String deliveryTime) {
		this.deliveryTime = deliveryTime;
	}
	
	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public Date getExpDate() {
		return this.expDate;
	}

	public void setExpDate(Date expDate) {
		this.expDate = expDate;
	}

	public Float getUnitPrice() {
		return this.unitPrice;
	}

	public void setUnitPrice(Float unitPrice) {
		this.unitPrice = unitPrice;
	}

	public ReturnedServiceDrugsHeaderTbl getReturnedServiceDrugsHeaderTbl() {
		return returnedServiceDrugsHeaderTbl;
	}

	public void setReturnedServiceDrugsHeaderTbl(
			ReturnedServiceDrugsHeaderTbl returnedServiceDrugsHeaderTbl) {
		this.returnedServiceDrugsHeaderTbl = returnedServiceDrugsHeaderTbl;
	}
	
	public Integer getLineItemId() {
		return lineItemId;
	}

	public Integer getOrderedQuantity() {
		return orderedQuantity;
	}

	public void setOrderedQuantity(Integer orderedQuantity) {
		this.orderedQuantity = orderedQuantity;
	}

	public Integer getReturnedQuantity() {
		return returnedQuantity;
	}

	public void setReturnedQuantity(Integer returnedQuantity) {
		this.returnedQuantity = returnedQuantity;
	}

	public Integer getConfirmedQty() {
		return confirmedQty;
	}

	public void setConfirmedQty(Integer confirmedQty) {
		this.confirmedQty = confirmedQty;
	}

	public Integer getServiceRenderedId() {
		return serviceRenderedId;
	}

	public void setServiceRenderedId(Integer serviceRenderedId) {
		this.serviceRenderedId = serviceRenderedId;
	}

	public MasterReasonReturnTbl getMasterReasonReturnTbl() {
		return masterReasonReturnTbl;
	}

	public void setMasterReasonReturnTbl(MasterReasonReturnTbl masterReasonReturnTbl) {
		this.masterReasonReturnTbl = masterReasonReturnTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public Double getReturnAmount() {
		return returnAmount;
	}

	public void setReturnAmount(Double returnAmount) {
		this.returnAmount = returnAmount;
	}

	public Double getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}

	public Double getVatAmount() {
		return vatAmount;
	}

	public void setVatAmount(Double vatAmount) {
		this.vatAmount = vatAmount;
	}
	public Double getCgstItemAmt() {		
			return cgstItemAmt;		
	}		
		
	public void setCgstItemAmt(Double cgstItemAmt) {		
		this.cgstItemAmt = cgstItemAmt;		
	}		
		
	public Double getSgstItemAmt() {		
		return sgstItemAmt;		
	}		
		
	public void setSgstItemAmt(Double sgstItemAmt) {		
		this.sgstItemAmt = sgstItemAmt;		
	}		
		
	public Double getIgstItemAmt() {		
		return igstItemAmt;		
	}		
		
	public void setIgstItemAmt(Double igstItemAmt) {		
		this.igstItemAmt = igstItemAmt;		
	}		
		
	public MasterGstTaxTbl getCgstTaxId() {		
		return cgstTaxId;		
	}		
		
	public void setCgstTaxId(MasterGstTaxTbl cgstTaxId) {		
		this.cgstTaxId = cgstTaxId;		
	}		
		
	public MasterGstTaxTbl getSgstTaxId() {		
		return sgstTaxId;		
	}		
		
	public void setSgstTaxId(MasterGstTaxTbl sgstTaxId) {		
		this.sgstTaxId = sgstTaxId;		
	}		
		
	public MasterGstTaxTbl getIgstTaxId() {		
		return igstTaxId;		
	}		
		
	public void setIgstTaxId(MasterGstTaxTbl igstTaxId) {		
		this.igstTaxId = igstTaxId;		
	}

	public Byte getReturnApprovalFlag() {
		return returnApprovalFlag;
	}

	public void setReturnApprovalFlag(Byte returnApprovalFlag) {
		this.returnApprovalFlag = returnApprovalFlag;
	}
	
	
}