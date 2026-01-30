package com.cgsl.neura.bean;

import java.util.Date;

public class DrugsReturnVO {

	private String patientId;
	private String EpisodeId;
	private String materialDocumentId;
	private String movementType;
	private String materialNo;
	private String drugsId;
	private String drugsName;
	private Integer quantity;
	private String plant;
	private String StorageLoc;
	private String ServiceGroup;
	private String Department;
	private String Service;
	private String DeliveryDate;
//	private String StorageLocation;
	private String BatchNo;
	private String ExpDate;
	private String costCenter;
	private Double amount;
	private Double Price;
	private Double mrp;
	private Double Currency;
	private Integer OrderedQuantity;
	private Integer ConfirmedQuantity;
	private Integer ReturnedQuantity;
	private Integer ReturningQuantity;
	private String UOM;
	private Integer QuantityToReturn;
	private String ReasonForReturn;
	private String discPer;
	private String discAmt;
	private Double itemAmount;
	private Double itemTotalAmount;
	private Double netAmount;
	private Double totlLineItemRetDiscAmt;
	private Double totlLineItemRetVatAmt;
	private String vatPer;
	private String vatAmt;	
	private String companyCode;	
	private Date generatedDate;
	private String materialDesc;
	private String profitCenter;
	private int QuantityOrdered;
	private String generatedBy;
	private String stockReductionRefNo;
	private String billingNo;
	private String locationCode;
	
	public String getLocationCode() {
		return locationCode;
	}
	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}
	public String getProfitCenter() {
		return profitCenter;
	}
	public void setProfitCenter(String profitCenter) {
		this.profitCenter = profitCenter;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getServiceGroup() {
		return ServiceGroup;
	}
	public void setServiceGroup(String serviceGroup) {
		ServiceGroup = serviceGroup;
	}
	public String getDepartment() {
		return Department;
	}
	public void setDepartment(String department) {
		Department = department;
	}
	public String getService() {
		return Service;
	}
	public void setService(String service) {
		Service = service;
	}
	public String getDeliveryDate() {
		return DeliveryDate;
	}
	public void setDeliveryDate(String deliveryDate) {
		DeliveryDate = deliveryDate;
	}
	/*public String getStorageLocation() {
		return StorageLocation;
	}
	public void setStorageLocation(String storageLocation) {
		StorageLocation = storageLocation;
	}*/
	public String getBatchNo() {
		return BatchNo;
	}
	public void setBatchNo(String batchNo) {
		BatchNo = batchNo;
	}
	public String getExpDate() {
		return ExpDate;
	}
	public void setExpDate(String expDate) {
		ExpDate = expDate;
	}
//	public String getPrice() {
//		return Price;
//	}
//	public void setPrice(String price) {
//		Price = price;
//	}
//	public String getCurrency() {
//		return Currency;
//	}
//	public void setCurrency(String currency) {
//		Currency = currency;
//	}
//	
//	public String getConfirmedQuantity() {
//		return ConfirmedQuantity;
//	}
//	public void setConfirmedQuantity(String confirmedQuantity) {
//		ConfirmedQuantity = confirmedQuantity;
//	}
//	public String getReturnedQuantity() {
//		return ReturnedQuantity;
//	}
//	public void setReturnedQuantity(String returnedQuantity) {
//		ReturnedQuantity = returnedQuantity;
//	}
	public String getUOM() {
		return UOM;
	}
	public void setUOM(String uOM) {
		UOM = uOM;
	}
//	public String getQuantityToReturn() {
//		return QuantityToReturn;
//	}
//	public void setQuantityToReturn(String quantityToReturn) {
//		QuantityToReturn = quantityToReturn;
//	}
	public String getReasonForReturn() {
		return ReasonForReturn;
	}
	public void setReasonForReturn(String reasonForReturn) {
		ReasonForReturn = reasonForReturn;
	}
	public String getEpisodeId() {
		return EpisodeId;
	}
	public void setEpisodeId(String episodeId) {
		EpisodeId = episodeId;
	}
	public String getMaterialDocumentId() {
		return materialDocumentId;
	}
	public void setMaterialDocumentId(String materialDocumentId) {
		this.materialDocumentId = materialDocumentId;
	}
	public String getMovementType() {
		return movementType;
	}
	public void setMovementType(String movementType) {
		this.movementType = movementType;
	}
	public String getMaterialNo() {
		return materialNo;
	}
	public void setMaterialNo(String materialNo) {
		this.materialNo = materialNo;
	}
//	public Double getQuantity() {
//		return quantity;
//	}
//	public void setQuantity(Double quantity) {
//		this.quantity = quantity;
//	}
//	public Double getOrderedQuantity() {
//		return OrderedQuantity;
//	}
//	public void setOrderedQuantity(Double orderedQuantity) {
//		OrderedQuantity = orderedQuantity;
//	}
	public String getPlant() {
		return plant;
	}
	public void setPlant(String plant) {
		this.plant = plant;
	}
	public String getStorageLoc() {
		return StorageLoc;
	}
	public void setStorageLoc(String storageLoc) {
		StorageLoc = storageLoc;
	}
	public String getDrugsId() {
		return drugsId;
	}
	public void setDrugsId(String drugsId) {
		this.drugsId = drugsId;
	}
	public String getDrugsName() {
		return drugsName;
	}
	public void setDrugsName(String drugsName) {
		this.drugsName = drugsName;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public Double getPrice() {
		return Price;
	}
	public void setPrice(Double price) {
		Price = price;
	}
	public Double getMrp() {
		return mrp;
	}
	public void setMrp(Double mrp) {
		this.mrp = mrp;
	}
	public Double getCurrency() {
		return Currency;
	}
	public void setCurrency(Double currency) {
		Currency = currency;
	}
	public Integer getOrderedQuantity() {
		return OrderedQuantity;
	}
	public void setOrderedQuantity(Integer orderedQuantity) {
		OrderedQuantity = orderedQuantity;
	}
	public Integer getConfirmedQuantity() {
		return ConfirmedQuantity;
	}
	public void setConfirmedQuantity(Integer confirmedQuantity) {
		ConfirmedQuantity = confirmedQuantity;
	}
	public Integer getReturnedQuantity() {
		return ReturnedQuantity;
	}
	public void setReturnedQuantity(Integer returnedQuantity) {
		ReturnedQuantity = returnedQuantity;
	}
	public Integer getQuantityToReturn() {
		return QuantityToReturn;
	}
	public void setQuantityToReturn(Integer quantityToReturn) {
		QuantityToReturn = quantityToReturn;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getCostCenter() {
		return costCenter;
	}
	public void setCostCenter(String costCenter) {
		this.costCenter = costCenter;
	}
	public Integer getReturningQuantity() {
		return ReturningQuantity;
	}
	public void setReturningQuantity(Integer returningQuantity) {
		ReturningQuantity = returningQuantity;
	}
	public String getDiscPer() {
		return discPer;
	}
	public void setDiscPer(String discPer) {
		this.discPer = discPer;
	}
	public String getDiscAmt() {
		return discAmt;
	}
	public void setDiscAmt(String discAmt) {
		this.discAmt = discAmt;
	}
	public Double getItemAmount() {
		return itemAmount;
	}
	public void setItemAmount(Double itemAmount) {
		this.itemAmount = itemAmount;
	}
	public Double getItemTotalAmount() {
		return itemTotalAmount;
	}
	public void setItemTotalAmount(Double itemTotalAmount) {
		this.itemTotalAmount = itemTotalAmount;
	}
	public Double getNetAmount() {
		return netAmount;
	}
	public void setNetAmount(Double netAmount) {
		this.netAmount = netAmount;
	}
	public String getVatAmt() {
		return vatAmt;
	}
	public void setVatAmt(String vatAmt) {
		this.vatAmt = vatAmt;
	}
	public String getVatPer() {
		return vatPer;
	}
	public void setVatPer(String vatPer) {
		this.vatPer = vatPer;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getMaterialDesc() {
		return materialDesc;
	}
	public void setMaterialDesc(String materialDesc) {
		this.materialDesc = materialDesc;
	}
	public Double getTotlLineItemRetDiscAmt() {
		return totlLineItemRetDiscAmt;
	}
	public void setTotlLineItemRetDiscAmt(Double totlLineItemRetDiscAmt) {
		this.totlLineItemRetDiscAmt = totlLineItemRetDiscAmt;
	}
	public Double getTotlLineItemRetVatAmt() {
		return totlLineItemRetVatAmt;
	}
	public void setTotlLineItemRetVatAmt(Double totlLineItemRetVatAmt) {
		this.totlLineItemRetVatAmt = totlLineItemRetVatAmt;
	}
	public int getQuantityOrdered() {
		return QuantityOrdered;
	}
	public void setQuantityOrdered(int quantityOrdered) {
		QuantityOrdered = quantityOrdered;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getStockReductionRefNo() {
		return stockReductionRefNo;
	}
	public void setStockReductionRefNo(String stockReductionRefNo) {
		this.stockReductionRefNo = stockReductionRefNo;
	}
	public String getBillingNo() {
		return billingNo;
	}
	public void setBillingNo(String billingNo) {
		this.billingNo = billingNo;
	}
	
	 
}

