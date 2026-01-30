package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * ReturnedServiceDrugsItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ReturnedServiceDrugsItemTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private ReturnedServiceDrugsHeaderTbl returnedServiceDrugsHeaderTbl;
	private Integer lineItemId;
	private MasterReasonReturnTbl masterReasonReturnTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;	
//	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private MasterStoreTbl masterStoreTbl;
	private MasterLocationTbl masterLocationTbl;
	/*private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl*///MasterMaterialGroupSpTbl;
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	
	private MasterDepartmentTbl masterDepartmentTbl;
	
	private String unitMeasure;
	private Date deliveryDate;
	private String deliveryTime;
	private String batchNo;
	private Date expDate;
	private Double unitPrice;
	private Integer orderedQuantity;
	private Integer returnedQuantity;
	private Integer confirmedQty;
	// extra Fields
	private Integer dosage;
	private Double minAmount;


	// Property accessors

	public ReturnedServiceDrugsHeaderTbl getReturnedServiceDrugsHeaderTbl() {
		return this.returnedServiceDrugsHeaderTbl;
	}

	public void setReturnedServiceDrugsHeaderTbl(
			ReturnedServiceDrugsHeaderTbl returnedServiceDrugsHeaderTbl) {
		this.returnedServiceDrugsHeaderTbl = returnedServiceDrugsHeaderTbl;
	}

	public Integer getLineItemId() {
		return this.lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}
	
	public MasterReasonReturnTbl getMasterReasonReturnTbl() {
		return this.masterReasonReturnTbl;
	}

	public void setMasterReasonReturnTbl(
			MasterReasonReturnTbl masterReasonReturnTbl) {
		this.masterReasonReturnTbl = masterReasonReturnTbl;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

//	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
//		return this.masterMaterialServiceHeaderTbl;
//	}
//
//	public void setMasterMaterialServiceHeaderTbl(
//			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
//		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
//	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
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

	/*public MasterServiceMaterialGroupTbl getMasterServiceMaterialGroupTbl() {
		return this.masterServiceMaterialGroupTbl;
	}

	public void setMasterServiceMaterialGroupTbl(
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl) {
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
	}
*/
	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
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

	public Double getUnitPrice() {
		return this.unitPrice;
	}

	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public Integer getOrderedQuantity() {
		return this.orderedQuantity;
	}

	public void setOrderedQuantity(Integer orderedQuantity) {
		this.orderedQuantity = orderedQuantity;
	}

	public Integer getReturnedQuantity() {
		return this.returnedQuantity;
	}

	public void setReturnedQuantity(Integer returnedQuantity) {
		this.returnedQuantity = returnedQuantity;
	}

	public Integer getConfirmedQty() {
		return this.confirmedQty;
	}

	public void setConfirmedQty(Integer confirmedQty) {
		this.confirmedQty = confirmedQty;
	}

	public Integer getDosage() {
		return dosage;
	}

	public void setDosage(Integer dosage) {
		this.dosage = dosage;
	}

	public Double getMinAmount() {
		return minAmount;
	}

	public void setMinAmount(Double minAmount) {
		this.minAmount = minAmount;
	}
	public MasterMaterialGroupSpTbl getMasterMaterialGroupSpTbl() {
		return masterMaterialGroupSpTbl;
	}

	public void setMasterMaterialGroupSpTbl(
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl) {
		this.masterMaterialGroupSpTbl = masterMaterialGroupSpTbl;
	}

}