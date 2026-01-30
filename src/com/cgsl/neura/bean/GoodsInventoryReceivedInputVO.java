package com.cgsl.neura.bean;


import java.util.Date;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;


public class GoodsInventoryReceivedInputVO extends ActionForm{
	private String materialId="";
	private String materialDesc="";
	private String poid="";
	private long lineId=0;
	private Double quantityOrdered=0.0;
	private String uom="";
	private String uomdesc="";
	private String materialGroup="";
	private String materialGroupDesc="";
	private String store="";
	private String location="";
	
	private String vendor="";
	private Double qtyUoE=0.00;
	private Double qtyDelivered=0.00;
	private Double qtyReceived=0.00;
	private Double freeQuantity=0.00;
	private String batchNo="";
	private String vendorid="";
	private String storeid="";
	private String locationid="";
	
	private String rec_store_id="";
	private String rec_store="";
	private String rec_location_id="";
	private String rec_location="";
	
	private String valuationClass="";
	private String valuationClassDesc="";
	private String profitCenter="";
	private String profitCenterDesc="";
	private String movementTypeId="";
	private String movementTypeDesc="";
	private String stocktype="";
	private String stocktypeDesc="";
	private String costcenterid="";
	private String costcenterdesc="";
	private String glaccountid="";
	private String glaccoungdesc="";
	private String transaction="";
	private String transactionId="";
	private long batchQty=0;
	private String materialdocid="";
	private String expDate;
	private String refDocumentId="";
	private String mrp="";
	private Double vatPrice;
	private Double discountAmt;
	private Double vatPercentage;
	private Double amount;
	private Double discountPercentage;
	private Integer valuationClassId;
	private Double serviceTaxPercentage;
	private Double serviceTaxAmt;
	private Date dateOfProduction;
	private Double purchasePrice;
	private Double poAmount;
	private Integer pack;
	private Double alreadyReturnQty;
	private String grnId;//for approval
	private Double freeQty;
	private Integer totalQtyRec;
	private Double saleRate;
	private Double salePrice;
	private Double saleMrp;
	private Double purcRate;
	private Date documentDate;
	private String invoiceNo;
	private String remarks;
	private String modeOfPayment;
	private Date grnExpireDate;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private String challanNo;
	
	private Double Sgstpercentage;
    private Double Sgstamount;
    private Long currentAvailStock;
    private String invoiceDate; //added by saipriya
    public FormFile getFile() {
		return file;
	}

	public void setFile(FormFile file) {
		this.file = file;
	}

	private FormFile file;
    
    public Integer getCgstid() {
        return cgstid;
    }
 
    public void setCgstid(Integer cgstid) {
        this.cgstid = cgstid;
    }
 
    public Integer getSgstid() {
        return sgstid;
    }
 
    public void setSgstid(Integer sgstid) {
        this.sgstid = sgstid;
    }
 
    public Integer getIgstid() {
        return igstid;
    }
 
    public void setIgstid(Integer igstid) {
        this.igstid = igstid;
    }
 
    private Double Cgstpercentage;
    private Double Cgstamount;
    private Double Igstpercentage;
    private Double Igstamount;
    private String hsnCode;
    
    private Integer cgstid;
    private Integer sgstid;
    private Integer igstid;
	
	
	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public Double getVatPercentage() {
		return vatPercentage;
	}

	public void setVatPercentage(Double vatPercentage) {
		this.vatPercentage = vatPercentage;
	}

	public Double getDiscountAmt() {
		return discountAmt;
	}

	public void setDiscountAmt(Double discountAmt) {
		this.discountAmt = discountAmt;
	}
	public Double getVatPrice() {
		return vatPrice;
	}

	public void setVatPrice(Double vatPrice) {
		this.vatPrice = vatPrice;
	}
	public String getMrp() {
		return mrp;
	}

	public void setMrp(String mrp) {
		this.mrp = mrp;
	}
	/**
	 * @return
	 */
	public String getBatchNo() {
		return batchNo;
	}

	/**
	 * @return
	 */
	public long getBatchQty() {
		return batchQty;
	}

	/**
	 * @return
	 */
	public String getCostcenterdesc() {
		return costcenterdesc;
	}

	/**
	 * @return
	 */
	public String getCostcenterid() {
		return costcenterid;
	}

	/**
	 * @return
	 */
	public String getGlaccoungdesc() {
		return glaccoungdesc;
	}

	/**
	 * @return
	 */
	public String getGlaccountid() {
		return glaccountid;
	}

	/**
	 * @return
	 */
	public long getLineId() {
		return lineId;
	}

	/**
	 * @return
	 */
	public String getLocation() {
		return location;
	}

	/**
	 * @return
	 */
	public String getLocationid() {
		return locationid;
	}

	/**
	 * @return
	 */
	public String getMaterialDesc() {
		return materialDesc;
	}

	/**
	 * @return
	 */
	public String getMaterialdocid() {
		return materialdocid;
	}

	/**
	 * @return
	 */
	public String getMaterialGroup() {
		return materialGroup;
	}

	/**
	 * @return
	 */
	public String getMaterialGroupDesc() {
		return materialGroupDesc;
	}

	/**
	 * @return
	 */
	public String getMaterialId() {
		return materialId;
	}

	/**
	 * @return
	 */
	public String getMovementTypeDesc() {
		return movementTypeDesc;
	}

	/**
	 * @return
	 */
	public String getMovementTypeId() {
		return movementTypeId;
	}

	/**
	 * @return
	 */
	public String getPoid() {
		return poid;
	}

	/**
	 * @return
	 */
	public String getProfitCenter() {
		return profitCenter;
	}

	/**
	 * @return
	 */
	public String getProfitCenterDesc() {
		return profitCenterDesc;
	}

	/**
	 * @return
	 */
	public Double getQtyDelivered() {
		return qtyDelivered;
	}

	/**
	 * @return
	 */
	public Double getQtyReceived() {
		return qtyReceived;
	}

	/**
	 * @return
	 */
	public Double getQtyUoE() {
		return qtyUoE;
	}

	/**
	 * @return
	 */
	public Double getQuantityOrdered() {
		return quantityOrdered;
	}

	/**
	 * @return
	 */
	public String getRec_location() {
		return rec_location;
	}

	/**
	 * @return
	 */
	public String getRec_location_id() {
		return rec_location_id;
	}

	/**
	 * @return
	 */
	public String getRec_store() {
		return rec_store;
	}

	/**
	 * @return
	 */
	public String getRec_store_id() {
		return rec_store_id;
	}

	/**
	 * @return
	 */
	public String getStocktype() {
		return stocktype;
	}

	/**
	 * @return
	 */
	public String getStocktypeDesc() {
		return stocktypeDesc;
	}

	/**
	 * @return
	 */
	public String getStore() {
		return store;
	}

	/**
	 * @return
	 */
	public String getStoreid() {
		return storeid;
	}

	/**
	 * @return
	 */
	public String getTransaction() {
		return transaction;
	}

	/**
	 * @return
	 */
	public String getUom() {
		return uom;
	}

	/**
	 * @return
	 */
	public String getUomdesc() {
		return uomdesc;
	}

	/**
	 * @return
	 */
	public String getValuationClass() {
		return valuationClass;
	}

	/**
	 * @return
	 */
	public String getValuationClassDesc() {
		return valuationClassDesc;
	}

	/**
	 * @return
	 */
	public String getVendor() {
		return vendor;
	}

	/**
	 * @return
	 */
	public String getVendorid() {
		return vendorid;
	}

	/**
	 * @param string
	 */
	public void setBatchNo(String string) {
		batchNo = string;
	}

	/**
	 * @param l
	 */
	public void setBatchQty(long l) {
		batchQty = l;
	}

	/**
	 * @param string
	 */
	public void setCostcenterdesc(String string) {
		costcenterdesc = string;
	}

	/**
	 * @param string
	 */
	public void setCostcenterid(String string) {
		costcenterid = string;
	}

	/**
	 * @param string
	 */
	public void setGlaccoungdesc(String string) {
		glaccoungdesc = string;
	}

	/**
	 * @param string
	 */
	public void setGlaccountid(String string) {
		glaccountid = string;
	}

	/**
	 * @param l
	 */
	public void setLineId(long l) {
		lineId = l;
	}

	/**
	 * @param string
	 */
	public void setLocation(String string) {
		location = string;
	}

	/**
	 * @param string
	 */
	public void setLocationid(String string) {
		locationid = string;
	}

	/**
	 * @param string
	 */
	public void setMaterialDesc(String string) {
		materialDesc = string;
	}

	/**
	 * @param string
	 */
	public void setMaterialdocid(String string) {
		materialdocid = string;
	}

	/**
	 * @param string
	 */
	public void setMaterialGroup(String string) {
		materialGroup = string;
	}

	/**
	 * @param string
	 */
	public void setMaterialGroupDesc(String string) {
		materialGroupDesc = string;
	}

	/**
	 * @param string
	 */
	public void setMaterialId(String string) {
		materialId = string;
	}

	/**
	 * @param string
	 */
	public void setMovementTypeDesc(String string) {
		movementTypeDesc = string;
	}

	/**
	 * @param string
	 */
	public void setMovementTypeId(String string) {
		movementTypeId = string;
	}

	/**
	 * @param string
	 */
	public void setPoid(String string) {
		poid = string;
	}

	/**
	 * @param string
	 */
	public void setProfitCenter(String string) {
		profitCenter = string;
	}

	/**
	 * @param string
	 */
	public void setProfitCenterDesc(String string) {
		profitCenterDesc = string;
	}

	/**
	 * @param l
	 */
	public void setQtyDelivered(Double l) {
		qtyDelivered = l;
	}

	/**
	 * @param l
	 */
	public void setQtyReceived(Double l) {
		qtyReceived = l;
	}

	/**
	 * @param l
	 */
	public void setQtyUoE(Double l) {
		qtyUoE = l;
	}

	/**
	 * @param l
	 */
	public void setQuantityOrdered(Double l) {
		quantityOrdered = l;
	}

	/**
	 * @param string
	 */
	public void setRec_location(String string) {
		rec_location = string;
	}

	/**
	 * @param string
	 */
	public void setRec_location_id(String string) {
		rec_location_id = string;
	}

	/**
	 * @param string
	 */
	public void setRec_store(String string) {
		rec_store = string;
	}

	/**
	 * @param string
	 */
	public void setRec_store_id(String string) {
		rec_store_id = string;
	}

	/**
	 * @param string
	 */
	public void setStocktype(String string) {
		stocktype = string;
	}

	/**
	 * @param string
	 */
	public void setStocktypeDesc(String string) {
		stocktypeDesc = string;
	}

	/**
	 * @param string
	 */
	public void setStore(String string) {
		store = string;
	}

	/**
	 * @param string
	 */
	public void setStoreid(String string) {
		storeid = string;
	}

	/**
	 * @param string
	 */
	public void setTransaction(String string) {
		transaction = string;
	}

	/**
	 * @param string
	 */
	public void setUom(String string) {
		uom = string;
	}

	/**
	 * @param string
	 */
	public void setUomdesc(String string) {
		uomdesc = string;
	}

	/**
	 * @param string
	 */
	public void setValuationClass(String string) {
		valuationClass = string;
	}

	/**
	 * @param string
	 */
	public void setValuationClassDesc(String string) {
		valuationClassDesc = string;
	}

	/**
	 * @param string
	 */
	public void setVendor(String string) {
		vendor = string;
	}

	/**
	 * @param string
	 */
	public void setVendorid(String string) {
		vendorid = string;
	}

	/**
	 * @return
	 */
	public String getExpDate() {
		return expDate;
	}

	/**
	 * @param string
	 */
	public void setExpDate(String string) {
		expDate = string;
	}

	public String getRefDocumentId() {
		return refDocumentId;
	}

	public void setRefDocumentId(String refDocumentId) {
		this.refDocumentId = refDocumentId;
	}

	public Double getDiscountPercentage() {
		return discountPercentage;
	}

	public void setDiscountPercentage(Double discountPercentage) {
		this.discountPercentage = discountPercentage;
	}

	public Integer getValuationClassId() {
		return valuationClassId;
	}

	public void setValuationClassId(Integer valuationClassId) {
		this.valuationClassId = valuationClassId;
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

	public Date getDateOfProduction() {
		return dateOfProduction;
	}

	public void setDateOfProduction(Date dateOfProduction) {
		this.dateOfProduction = dateOfProduction;
	}

	public Double getPurchasePrice() {
		return purchasePrice;
	}

	public void setPurchasePrice(Double purchasePrice) {
		this.purchasePrice = purchasePrice;
	}

	public Double getPoAmount() {
		return poAmount;
	}

	public void setPoAmount(Double poAmount) {
		this.poAmount = poAmount;
	}

	public Integer getPack() {
		return pack;
	}

	public void setPack(Integer pack) {
		this.pack = pack;
	}

	public Double getAlreadyReturnQty() {
		return alreadyReturnQty;
	}

	public void setAlreadyReturnQty(Double alreadyReturnQty) {
		this.alreadyReturnQty = alreadyReturnQty;
	}

	public Double getFreeQuantity() {
		return freeQuantity;
	}

	public void setFreeQuantity(Double freeQuantity) {
		this.freeQuantity = freeQuantity;
	}

	public String getGrnId() {
		return grnId;
	}

	public void setGrnId(String grnId) {
		this.grnId = grnId;
	}

	public Double getFreeQty() {
		return freeQty;
	}

	public void setFreeQty(Double freeQty) {
		this.freeQty = freeQty;
	}

	public Integer getTotalQtyRec() {
		return totalQtyRec;
	}

	public void setTotalQtyRec(Integer totalQtyRec) {
		this.totalQtyRec = totalQtyRec;
	}

	public Double getSaleRate() {
		return saleRate;
	}

	public void setSaleRate(Double saleRate) {
		this.saleRate = saleRate;
	}

	public Double getSalePrice() {
		return salePrice;
	}

	public void setSalePrice(Double salePrice) {
		this.salePrice = salePrice;
	}

	public Double getSaleMrp() {
		return saleMrp;
	}

	public void setSaleMrp(Double saleMrp) {
		this.saleMrp = saleMrp;
	}

	public Double getPurcRate() {
		return purcRate;
	}

	public void setPurcRate(Double purcRate) {
		this.purcRate = purcRate;
	}

	public Date getDocumentDate() {
		return documentDate;
	}

	public void setDocumentDate(Date documentDate) {
		this.documentDate = documentDate;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getModeOfPayment() {
		return modeOfPayment;
	}

	public void setModeOfPayment(String modeOfPayment) {
		this.modeOfPayment = modeOfPayment;
	}

	public Date getGrnExpireDate() {
		return grnExpireDate;
	}

	public void setGrnExpireDate(Date grnExpireDate) {
		this.grnExpireDate = grnExpireDate;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	
	public String getChallanNo() {
		return this.challanNo;
	}

	public void setChallanNo(String challanNo) {
		this.challanNo = challanNo;
	}
	    public Double getSgstamount() {
        return Sgstamount;
    }
 
    public void setSgstamount(Double sgstamount) {
        Sgstamount = sgstamount;
    }
	public Double getSgstpercentage() {
        return Sgstpercentage;
    }
 
    public void setSgstpercentage(Double sgstpercentage) {
        Sgstpercentage = sgstpercentage;
    }
 
    public Double getCgstpercentage() {
        return Cgstpercentage;
    }
 
    public void setCgstpercentage(Double cgstpercentage) {
        Cgstpercentage = cgstpercentage;
    }
 
    public Double getIgstpercentage() {
        return Igstpercentage;
    }
 
    public void setIgstpercentage(Double igstpercentage) {
        Igstpercentage = igstpercentage;
    }
 
    public Double getCgstamount() {
        return Cgstamount;
    }
 
    public void setCgstamount(Double cgstamount) {
        Cgstamount = cgstamount;
    }
 
    
    public String getHsnCode() {
        return hsnCode;
    }
 
    public void setHsnCode(String hsnCode) {
        this.hsnCode = hsnCode;
    }
 
    public Double getIgstamount() {
        return Igstamount;
    }
 
    public void setIgstamount(Double igstamount) {
        Igstamount = igstamount;
    }

	public Long getCurrentAvailStock() {
		return currentAvailStock;
	}

	public void setCurrentAvailStock(Long currentAvailStock) {
		this.currentAvailStock = currentAvailStock;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getInvoiceDate() {//added by sai priya
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
    
}
