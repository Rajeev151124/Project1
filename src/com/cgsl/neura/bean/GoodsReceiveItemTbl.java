package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * GoodsReceiveItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class GoodsReceiveItemTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private GoodsReceiveHeaderTbl goodsReceiveHeaderTbl;
	private Integer lineItemNo;
	/*private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;*/
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	
	private MasterStockTypeTbl masterStockTypeTbl;
	private MasterValuationClassTbl masterValuationClassTbl;
	private MasterUomTbl masterUomTbl;
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterVendorTbl masterVendorTbl;
	private MasterStoreTbl masterStoreTbl;
	/*private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl;*/
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	private Double qtyUEntrySkuDeliver;
	private Double qtyReceived;
	private Double qtyDeliverd;
	private Double freeQuantity;
	private Double acctualQty;
	private String batchNo;
	private String materialServiceDesc;
	private Double poQuantity;
	private String status;
	private Date dateOfProduction;
	private boolean invoiceStatus;
	private Double mrp;
	private Double vatPrice;
	private Double discountAmt;
	private Double frieght;
	private MsProfitCenterSpTbl msProfitCenterSpTbl;
	private Double vatPercentage;
	private Double amount;
	private Integer centerId;
	private Date expiryDate;
	private Double	discountPercentage;
	private Double	serviceTaxPercentage;
	private Double	serviceTaxAmt;
	private Double	saleRate;
	private Integer pack;
	private Double	totQtyReceived;
	private Double	poAmount;
	private Double	purcRate;
	private Byte 	returnFlag;
	private Double	returnQty;

	private Byte 	isDeleted;
	private Byte 	isApproved;
	private Byte 	isDisApproved;
	private Date approvedDateTime;
	private String approvedBy;
	private Integer randomApprovedNo;
	public Date getDisApprovedDateTime() {
		return disApprovedDateTime;
	}
	public void setDisApprovedDateTime(Date disApprovedDateTime) {
		this.disApprovedDateTime = disApprovedDateTime;
	}
	public String getDisApprovedBy() {
		return disApprovedBy;
	}
	public void setDisApprovedBy(String disApprovedBy) {
		this.disApprovedBy = disApprovedBy;
	}
	private Date disApprovedDateTime;
	private String disApprovedBy;
	
	public Byte getIsDeleted() {
		return isDeleted;
	}
	public void setIsDeleted(Byte isDeleted) {
		this.isDeleted = isDeleted;
	}
	public Byte getIsApproved() {
		return isApproved;
	}
	public void setIsApproved(Byte isApproved) {
		this.isApproved = isApproved;
	}
	public Byte getIsDisApproved() {
		return isDisApproved;
	}
	public void setIsDisApproved(Byte isDisApproved) {
		this.isDisApproved = isDisApproved;
	}
	private MasterGstTaxTbl  Sgstpercentage;		
	private Double Sgstamount;		
	private MasterGstTaxTbl Cgstpercentage;		
	private Double Cgstamount;		
	private MasterGstTaxTbl Igstpercentage;		
	private Double Igstamount;
	
	public Double getSgstamount() {		
		return Sgstamount;		
	}		
	public void setSgstamount(Double sgstamount) {		
		Sgstamount = sgstamount;		
	}		
			
	public Double getCgstamount() {		
		return Cgstamount;		
	}		
	public void setCgstamount(Double cgstamount) {		
		Cgstamount = cgstamount;		
	}		
			
	public Double getIgstamount() {		
		return Igstamount;		
	}		
			
	public void setIgstamount(Double igstamount) {		
		Igstamount = igstamount;		
	}
	public MasterGstTaxTbl getSgstpercentage() {		
		return Sgstpercentage;		
	}		
	public void setSgstpercentage(MasterGstTaxTbl sgstpercentage) {		
		Sgstpercentage = sgstpercentage;		
	}		
	public MasterGstTaxTbl getCgstpercentage() {		
		return Cgstpercentage;		
	}		
	public void setCgstpercentage(MasterGstTaxTbl cgstpercentage) {		
		Cgstpercentage = cgstpercentage;		
	}		
	public MasterGstTaxTbl getIgstpercentage() {		
		return Igstpercentage;		
	}		
	public void setIgstpercentage(MasterGstTaxTbl igstpercentage) {		
		Igstpercentage = igstpercentage;		
	}
	
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public Integer getCenterId() {
		return centerId;
	}
	public void setCenterId(Integer centerId) {
		this.centerId = centerId;
	}

	public Double getVatPercentage() {
		return vatPercentage;
	}
	public void setVatPercentage(Double vatPercentage) {
		this.vatPercentage = vatPercentage;
	}
	public MsProfitCenterSpTbl getMsProfitCenterSpTbl() {
		return msProfitCenterSpTbl;
	}
	public void setMsProfitCenterSpTbl(MsProfitCenterSpTbl msProfitCenterSpTbl) {
		this.msProfitCenterSpTbl = msProfitCenterSpTbl;
	}
	public Double getDiscountAmt() {
		return discountAmt;
	}
	public void setDiscountAmt(Double discountAmt) {
		this.discountAmt = discountAmt;
	}
	public Double getFrieght() {
		return frieght;
	}
	public void setFrieght(Double frieght) {
		this.frieght = frieght;
	}
	public Double getMrp() {
		return mrp;
	}
	public void setMrp(Double mrp) {
		this.mrp = mrp;
	}
	public Double getVatPrice() {
		return vatPrice;
	}
	public void setVatPrice(Double vatPrice) {
		this.vatPrice = vatPrice;
	}
	// Constructors

	/** default constructor */
	public GoodsReceiveItemTbl() {
	}

	

	// Property accessors

	/*public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}*/

	public MasterStockTypeTbl getMasterStockTypeTbl() {
		return this.masterStockTypeTbl;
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



	public void setMasterStockTypeTbl(MasterStockTypeTbl masterStockTypeTbl) {
		this.masterStockTypeTbl = masterStockTypeTbl;
	}

	public MasterValuationClassTbl getMasterValuationClassTbl() {
		return this.masterValuationClassTbl;
	}

	public void setMasterValuationClassTbl(
			MasterValuationClassTbl masterValuationClassTbl) {
		this.masterValuationClassTbl = masterValuationClassTbl;
	}

	public MasterUomTbl getMasterUomTbl() {
		return this.masterUomTbl;
	}

	public void setMasterUomTbl(MasterUomTbl masterUomTbl) {
		this.masterUomTbl = masterUomTbl;
	}

	public MasterProfitCenterTbl getMasterProfitCenterTbl() {
		return this.masterProfitCenterTbl;
	}

	public void setMasterProfitCenterTbl(
			MasterProfitCenterTbl masterProfitCenterTbl) {
		this.masterProfitCenterTbl = masterProfitCenterTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterVendorTbl getMasterVendorTbl() {
		return this.masterVendorTbl;
	}

	public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
		this.masterVendorTbl = masterVendorTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	public Double getQtyUEntrySkuDeliver() {
		return qtyUEntrySkuDeliver;
	}
	public void setQtyUEntrySkuDeliver(Double qtyUEntrySkuDeliver) {
		this.qtyUEntrySkuDeliver = qtyUEntrySkuDeliver;
	}
	public Double getQtyReceived() {
		return qtyReceived;
	}
	public void setQtyReceived(Double qtyReceived) {
		this.qtyReceived = qtyReceived;
	}
	public Double getQtyDeliverd() {
		return qtyDeliverd;
	}
	public void setQtyDeliverd(Double qtyDeliverd) {
		this.qtyDeliverd = qtyDeliverd;
	}
	public Double getFreeQuantity() {
		return freeQuantity;
	}
	public void setFreeQuantity(Double freeQuantity) {
		this.freeQuantity = freeQuantity;
	}
	public Double getAcctualQty() {
		return acctualQty;
	}
	public void setAcctualQty(Double acctualQty) {
		this.acctualQty = acctualQty;
	}
	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public String getMaterialServiceDesc() {
		return this.materialServiceDesc;
	}

	public void setMaterialServiceDesc(String materialServiceDesc) {
		this.materialServiceDesc = materialServiceDesc;
	}

	public Double getPoQuantity() {
		return this.poQuantity;
	}

	public void setPoQuantity(Double poQuantity) {
		this.poQuantity = poQuantity;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getDateOfProduction() {
		return this.dateOfProduction;
	}

	public void setDateOfProduction(Date dateOfProduction) {
		this.dateOfProduction = dateOfProduction;
	}

	public boolean isInvoiceStatus() {
		return invoiceStatus;
	}

	public void setInvoiceStatus(boolean invoiceStatus) {
		this.invoiceStatus = invoiceStatus;
	}

	public GoodsReceiveHeaderTbl getGoodsReceiveHeaderTbl() {
		return goodsReceiveHeaderTbl;
	}

	public void setGoodsReceiveHeaderTbl(GoodsReceiveHeaderTbl goodsReceiveHeaderTbl) {
		this.goodsReceiveHeaderTbl = goodsReceiveHeaderTbl;
	}

	public Integer getLineItemNo() {
		return lineItemNo;
	}

	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}
	public Double getDiscountPercentage() {
		return discountPercentage;
	}
	public void setDiscountPercentage(Double discountPercentage) {
		this.discountPercentage = discountPercentage;
	}
	public Double getServiceTaxPercentage() {
		return serviceTaxPercentage;
	}
	public void setServiceTaxPercentage(Double serviceTaxPercentage) {
		this.serviceTaxPercentage = serviceTaxPercentage;
	}
	public Double getServiceTaxAmt() {
		return serviceTaxAmt;
	}
	public void setServiceTaxAmt(Double serviceTaxAmt) {
		this.serviceTaxAmt = serviceTaxAmt;
	}
	public Double getSaleRate() {
		return saleRate;
	}
	public void setSaleRate(Double saleRate) {
		this.saleRate = saleRate;
	}
	public Integer getPack() {
		return pack;
	}
	public void setPack(Integer pack) {
		this.pack = pack;
	}
	public Double getTotQtyReceived() {
		return totQtyReceived;
	}
	public void setTotQtyReceived(Double totQtyReceived) {
		this.totQtyReceived = totQtyReceived;
	}
	public Double getPoAmount() {
		return poAmount;
	}
	public void setPoAmount(Double poAmount) {
		this.poAmount = poAmount;
	}
	public Double getPurcRate() {
		return purcRate;
	}
	public void setPurcRate(Double purcRate) {
		this.purcRate = purcRate;
	}
	public Byte getReturnFlag() {
		
		return returnFlag;
	}
	public void setReturnFlag(Byte returnFlag) {
		this.returnFlag = returnFlag;
	}
	public Double getReturnQty() {
		return returnQty;
	}
	public void setReturnQty(Double returnQty) {
		this.returnQty = returnQty;
	}
	public Date getApprovedDateTime() {
		return approvedDateTime;
	}
	public void setApprovedDateTime(Date approvedDateTime) {
		this.approvedDateTime = approvedDateTime;
	}
	public String getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	public Integer getRandomApprovedNo() {
		return randomApprovedNo;
	}
	public void setRandomApprovedNo(Integer randomApprovedNo) {
		this.randomApprovedNo = randomApprovedNo;
	}
}