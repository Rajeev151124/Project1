package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PurchaseOrderItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PurchaseOrderItemTbl implements java.io.Serializable {

	// Fields

	private PurchaseOrderTbl purchaseOrderTbl;
	private String documentId;
	private String transactionId;
	private Integer lineItemNo;
	private MasterAccountAssignmentTbl masterAccountAssignmentTbl;
	/*private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;*/
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterBuyingGroupTbl masterBuyingGroupTbl;
	private MasterUomTbl masterUomTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterStoreTbl masterStoreTbl;
	/*private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl;*/
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	private MasterItemCategoryTbl masterItemCategoryTbl;
	private MasterTaxTbl masterTaxTbl;
	private MasterServiceTaxTbl masterServiceTaxTbl;
	private String materialServiceDesc;
	private Double quantity;
	private Double price;
	private Double VatPrice;
	private Double amount;
	private Date deliveryDate;
	private boolean isGrReceived;
	private boolean isItemUpdated;
	private Double subTotal;
	private Double serviceVatPrice;
	private Double serviceSubTotal;
	private Double discountPercentage;
	private Double discountAmount; 
	private Double freeQuantity;
	private Integer pack;
	private Double totQty;
	private Double	poAmount; //quantity*price
	//added by varshini 
	private byte isDelete;
	private Date cancelledDate;
	private String cancelledBy;
	private String cancelReason;
	
	//added properties to save gst values and percentages for purchase order process By Ravi		
		private Double cgstServiceAmt;		
		private Double sgstServiceAmt;		
		private Double igstServiceAmt;		
		private MasterGstTaxTbl cgstTaxId;		
		private MasterGstTaxTbl sgstTaxId;		
		private MasterGstTaxTbl IgstTaxId;		
		private String hsncode;
	public Double getFreeQuantity() {
		return freeQuantity;
	}
	public void setFreeQuantity(Double freeQuantity) {
		this.freeQuantity = freeQuantity;
	}
	public Double getDiscountPercentage() {
		return discountPercentage;
	}
	public void setDiscountPercentage(Double discountPercentage) {
		this.discountPercentage = discountPercentage;
	}
	public Double getDiscountAmount() {
		return discountAmount;
	}
	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}
	// Constructors

	public Double getSubTotal() {
		return subTotal;
	}

	public void setSubTotal(Double subTotal) {
		this.subTotal = subTotal;
	}

	/** default constructor */
	public PurchaseOrderItemTbl() {
	}

	// Property accessors

	public PurchaseOrderTbl getPurchaseOrderTbl() {
		return this.purchaseOrderTbl;
	}
	public void setPurchaseOrderTbl(PurchaseOrderTbl purchaseOrderTbl) {
		this.purchaseOrderTbl = purchaseOrderTbl;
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
	public Integer getLineItemNo() {
		return this.lineItemNo;
	}
	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}
	public MasterAccountAssignmentTbl getMasterAccountAssignmentTbl() {
		return this.masterAccountAssignmentTbl;
	}
	public void setMasterAccountAssignmentTbl(
			MasterAccountAssignmentTbl masterAccountAssignmentTbl) {
		this.masterAccountAssignmentTbl = masterAccountAssignmentTbl;
	}
	/*public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}
	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}*/
	public MasterBuyingGroupTbl getMasterBuyingGroupTbl() {
		return this.masterBuyingGroupTbl;
	}
	public void setMasterBuyingGroupTbl(
			MasterBuyingGroupTbl masterBuyingGroupTbl) {
		this.masterBuyingGroupTbl = masterBuyingGroupTbl;
	}
	public MasterUomTbl getMasterUomTbl() {
		return this.masterUomTbl;
	}

	public void setMasterUomTbl(MasterUomTbl masterUomTbl) {
		this.masterUomTbl = masterUomTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	/*public MasterServiceMaterialGroupTbl getMasterServiceMaterialGroupTbl() {
		return this.masterServiceMaterialGroupTbl;
	}

	public void setMasterServiceMaterialGroupTbl(
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl) {
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
	}*/

	public MasterItemCategoryTbl getMasterItemCategoryTbl() {
		return this.masterItemCategoryTbl;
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



	public void setMasterItemCategoryTbl(
			MasterItemCategoryTbl masterItemCategoryTbl) {
		this.masterItemCategoryTbl = masterItemCategoryTbl;
	}

	public String getMaterialServiceDesc() {
		return this.materialServiceDesc;
	}

	public void setMaterialServiceDesc(String materialServiceDesc) {
		this.materialServiceDesc = materialServiceDesc;
	}

	public Double getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Double quantity) {
		this.quantity = quantity;
	}

	public Double getPrice() {
		return this.price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Date getDeliveryDate() {
		return this.deliveryDate;
	}

	public void setDeliveryDate(Date deliveryDate) {
		this.deliveryDate = deliveryDate;
	}

	public boolean getIsGrReceived() {
		return isGrReceived;
	}

	public void setIsGrReceived(boolean isGrReceived) {
		this.isGrReceived = isGrReceived;
	}

	public boolean getIsItemUpdated() {
		return isItemUpdated;
	}

	public void setIsItemUpdated(boolean isItemUpdated) {
		this.isItemUpdated = isItemUpdated;
	}
	public Double getVatPrice() {
		return VatPrice;
	}

	public void setVatPrice(Double vatPrice) {
		VatPrice = vatPrice;
	}
	public MasterTaxTbl getMasterTaxTbl() {
		return masterTaxTbl;
	}
	public void setMasterTaxTbl(MasterTaxTbl masterTaxTbl) {
		this.masterTaxTbl = masterTaxTbl;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public MasterServiceTaxTbl getMasterServiceTaxTbl() {
		return masterServiceTaxTbl;
	}
	public void setMasterServiceTaxTbl(MasterServiceTaxTbl masterServiceTaxTbl) {
		this.masterServiceTaxTbl = masterServiceTaxTbl;
	}
	public Double getServiceSubTotal() {
		return serviceSubTotal;
	}
	public void setServiceSubTotal(Double serviceSubTotal) {
		this.serviceSubTotal = serviceSubTotal;
	}
	public Double getServiceVatPrice() {
		return serviceVatPrice;
	}
	public void setServiceVatPrice(Double serviceVatPrice) {
		this.serviceVatPrice = serviceVatPrice;
	}
	public Integer getPack() {
		return pack;
	}
	public void setPack(Integer pack) {
		this.pack = pack;
	}
	public Double getTotQty() {
		return totQty;
	}
	public void setTotQty(Double totQty) {
		this.totQty = totQty;
	}
	public Double getPoAmount() {
		return poAmount;
	}
	public void setPoAmount(Double poAmount) {
		this.poAmount = poAmount;
	}
	public byte getIsDelete() {
		return isDelete;
	}
	public void setIsDelete(byte isDelete) {
		this.isDelete = isDelete;
	}
	public Date getCancelledDate() {
		return cancelledDate;
	}
	public void setCancelledDate(Date cancelledDate) {
		this.cancelledDate = cancelledDate;
	}
	public String getCancelledBy() {
		return cancelledBy;
	}
	public void setCancelledBy(String cancelledBy) {
		this.cancelledBy = cancelledBy;
	}
	public String getCancelReason() {
		return cancelReason;
	}
	public void setCancelReason(String cancelReason) {
		this.cancelReason = cancelReason;
	}
	/*added properties to save gst values and percentages for purchase order process By Ravi*/		
		public Double getCgstServiceAmt() {		
			return cgstServiceAmt;		
		}		
		public void setCgstServiceAmt(Double cgstServiceAmt) {		
			this.cgstServiceAmt = cgstServiceAmt;		
		}		
		public Double getSgstServiceAmt() {		
			return sgstServiceAmt;		
		}		
		public void setSgstServiceAmt(Double sgstServiceAmt) {		
			this.sgstServiceAmt = sgstServiceAmt;		
		}		
		public Double getIgstServiceAmt() {		
			return igstServiceAmt;		
		}		
		public void setIgstServiceAmt(Double igstServiceAmt) {		
			this.igstServiceAmt = igstServiceAmt;		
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
			return IgstTaxId;		
		}		
		public void setIgstTaxId(MasterGstTaxTbl igstTaxId) {		
			IgstTaxId = igstTaxId;		
		}		
		public String getHsncode() {		
			return hsncode;		
		}		
		public void setHsncode(String hsncode) {		
			this.hsncode = hsncode;		
		}
	
	
	}