package com.cgsl.neura.bean;

import java.util.Date;

public class IndentVO {

	private String materialId;
	private String materialName;
	private String batchNo;
	private String uom;
	private String plant;
	private Double quantOnHand;
	private String store;
	private String patientId;
	
	//Used While Creating Indent
	private Integer reqQuant;
	private Date currDate;
	private String issuePlant;
	private String issueStore;
	private String indentedBy;
	
	//Used While Consumption
	private Double price;
	private String mfgDate;
	private String expDate;
	private String profitCntr;
	
	//Used While Invoice
	private String profitCenterByItem;
	private Double totalAmount;
	private Double totalPriceByItem;
	
	//Used While Stock Overview
	private int valueUnrestrictedUseStock=0;
	private String genericName;
	private double valueofTotalValuatedStock=0.00;
	
	//Used While Searching Indent
	private Integer noOfReservation;
	private Double requirementQty;
	private Double qtyWithdrawn;
	private String receivingIssuingPlant;
	private String receivingIssuingStorageLocation;
	private Double netQuantity;
	private String goodsRecipent;
	private Date indentDate;
	private String plantDesc;
	private String recvngStoreLocDesc;
	private String issuingStoreLocDesc;
	private String procedureId;
	private String procedureName;
	private Integer retQuant;
	
	
	//added by anilkumar testing 
	private String billDisply;
	
	
	
	
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getMaterialId() {
		return materialId;
	}
	public void setMaterialId(String materialId) {
		this.materialId = materialId;
	}
	public String getMaterialName() {
		return materialName;
	}
	public void setMaterialName(String materialName) {
		this.materialName = materialName;
	}
	public String getBatchNo() {
		return batchNo;
	}
	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getPlant() {
		return plant;
	}
	public void setPlant(String plant) {
		this.plant = plant;
	}
	public Double getQuantOnHand() {
		return quantOnHand;
	}
	public void setQuantOnHand(Double quantOnHand) {
		this.quantOnHand = quantOnHand;
	}
	
	public String getStore() {
		return store;
	}
	public void setStore(String store) {
		this.store = store;
	}
	public Date getCurrDate() {
		return currDate;
	}
	public void setCurrDate(Date currDate) {
		this.currDate = currDate;
	}
	public String getIssuePlant() {
		return issuePlant;
	}
	public void setIssuePlant(String issuePlant) {
		this.issuePlant = issuePlant;
	}
	public String getIssueStore() {
		return issueStore;
	}
	public void setIssueStore(String issueStore) {
		this.issueStore = issueStore;
	}
	public String getIndentedBy() {
		return indentedBy;
	}
	public void setIndentedBy(String indentedBy) {
		this.indentedBy = indentedBy;
	}
	public Integer getReqQuant() {
		return reqQuant;
	}
	public void setReqQuant(Integer reqQuant) {
		this.reqQuant = reqQuant;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public String getMfgDate() {
		return mfgDate;
	}
	public void setMfgDate(String mfgDate) {
		this.mfgDate = mfgDate;
	}
	public String getExpDate() {
		return expDate;
	}
	public void setExpDate(String expDate) {
		this.expDate = expDate;
	}
	public String getProfitCntr() {
		return profitCntr;
	}
	public void setProfitCntr(String profitCntr) {
		this.profitCntr = profitCntr;
	}
	public String getProfitCenterByItem() {
		return profitCenterByItem;
	}
	public void setProfitCenterByItem(String profitCenterByItem) {
		this.profitCenterByItem = profitCenterByItem;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public Double getTotalPriceByItem() {
		return totalPriceByItem;
	}
	public void setTotalPriceByItem(Double totalPriceByItem) {
		this.totalPriceByItem = totalPriceByItem;
	}
	public int getValueUnrestrictedUseStock() {
		return valueUnrestrictedUseStock;
	}
	public void setValueUnrestrictedUseStock(int valueUnrestrictedUseStock) {
		this.valueUnrestrictedUseStock = valueUnrestrictedUseStock;
	}
	public String getGenericName() {
		return genericName;
	}
	public void setGenericName(String genericName) {
		this.genericName = genericName;
	}
	public double getValueofTotalValuatedStock() {
		return valueofTotalValuatedStock;
	}
	public void setValueofTotalValuatedStock(double valueofTotalValuatedStock) {
		this.valueofTotalValuatedStock = valueofTotalValuatedStock;
	}
	public Integer getNoOfReservation() {
		return noOfReservation;
	}
	public void setNoOfReservation(Integer noOfReservation) {
		this.noOfReservation = noOfReservation;
	}
	
	public String getReceivingIssuingPlant() {
		return receivingIssuingPlant;
	}
	public void setReceivingIssuingPlant(String receivingIssuingPlant) {
		this.receivingIssuingPlant = receivingIssuingPlant;
	}
	public String getReceivingIssuingStorageLocation() {
		return receivingIssuingStorageLocation;
	}
	public void setReceivingIssuingStorageLocation(
			String receivingIssuingStorageLocation) {
		this.receivingIssuingStorageLocation = receivingIssuingStorageLocation;
	}
	public String getGoodsRecipent() {
		return goodsRecipent;
	}
	public void setGoodsRecipent(String goodsRecipent) {
		this.goodsRecipent = goodsRecipent;
	}
	public Double getRequirementQty() {
		return requirementQty;
	}
	public void setRequirementQty(Double requirementQty) {
		this.requirementQty = requirementQty;
	}
	public Double getQtyWithdrawn() {
		return qtyWithdrawn;
	}
	public void setQtyWithdrawn(Double qtyWithdrawn) {
		this.qtyWithdrawn = qtyWithdrawn;
	}
	public Double getNetQuantity() {
		return netQuantity;
	}
	public void setNetQuantity(Double netQuantity) {
		this.netQuantity = netQuantity;
	}
	public Date getIndentDate() {
		return indentDate;
	}
	public void setIndentDate(Date indentDate) {
		this.indentDate = indentDate;
	}
	public String getPlantDesc() {
		return plantDesc;
	}
	public void setPlantDesc(String plantDesc) {
		this.plantDesc = plantDesc;
	}
	public String getRecvngStoreLocDesc() {
		return recvngStoreLocDesc;
	}
	public void setRecvngStoreLocDesc(String recvngStoreLocDesc) {
		this.recvngStoreLocDesc = recvngStoreLocDesc;
	}
	public String getIssuingStoreLocDesc() {
		return issuingStoreLocDesc;
	}
	public void setIssuingStoreLocDesc(String issuingStoreLocDesc) {
		this.issuingStoreLocDesc = issuingStoreLocDesc;
	}
	//Added By Dharani
	public String getProcedureId() {
		return procedureId;
	}
	public void setProcedureId(String procedureId) {
		this.procedureId = procedureId;
	}
	public String getProcedureName() {
		return procedureName;
	}
	public void setProcedureName(String procedureName) {
		this.procedureName = procedureName;
	}
	public Integer getRetQuant() {
		return retQuant;
	}
	public void setRetQuant(Integer retQuant) {
		this.retQuant = retQuant;
	}
	public String getBillDisply() {
		return billDisply;
	}
	public void setBillDisply(String billDisply) {
		this.billDisply = billDisply;
	}
	
	
}
