package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PharmacyStockIssueItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PharmacyStockIssueItemTbl extends ActionForm implements java.io.Serializable {

	// Fields
	//private PharmacyStockIssueHeaderTbl pharmacyStockIssueHeaderTbl;
	private PharStockIssueHeaderTbl pharStockIssueHeaderTbl;
	private Integer lineItemNo;
	//private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private PatientPrescribeDrugsTbl patientPrescribeDrugsTbl;
	private String manufacturerPrefix;
	private String scheduled;
	private String batchNo;
	private Integer totalStock;
	private Double mrp;
	private Date expDate;
	private Double price;
	private Integer reqQuantity;
	private Integer confirmQuantity;
	private Double amount;
	private Integer returnQuantity;
	private Byte returnFlag; 
	private String cancellationDocumentNo;
	private String uomCode;
	// extra Fields
	private String documentId;
	private String locationId;
	private String storeId;
	private String manufacturerName;
	private Long id;
	private Double vatPer;
	private Double vatAmt;
	private Double discPer;
	private Double discAmt;
	//newly created for omega
	private Date returnDrugTime;
	private Double cgstItemAmt;		
	private Double sgstItemAmt;		
	private Double igstItemAmt;		
	private MasterGstTaxTbl cgstTaxId;		
	private MasterGstTaxTbl sgstTaxId;		
	private MasterGstTaxTbl igstTaxId;		
	private Double rateWiseAmt;
	private Byte totalReturnFlag ;
	private Integer remainingQuantity;
	
	
	// Constructors

	
	// Property accessors

	/*public PharmacyStockIssueHeaderTbl getPharmacyStockIssueHeaderTbl() {
		return pharmacyStockIssueHeaderTbl;
	}

	public void setPharmacyStockIssueHeaderTbl(
			PharmacyStockIssueHeaderTbl pharmacyStockIssueHeaderTbl) {
		this.pharmacyStockIssueHeaderTbl = pharmacyStockIssueHeaderTbl;
	}*/
	
	public Byte getTotalReturnFlag() {
		return totalReturnFlag;
	}

	public void setTotalReturnFlag(Byte totalReturnFlag) {
		this.totalReturnFlag = totalReturnFlag;
	}

	public Integer getRemainingQuantity() {
		return remainingQuantity;
	}

	public void setRemainingQuantity(Integer remainingQuantity) {
		this.remainingQuantity = remainingQuantity;
	}

	public PharStockIssueHeaderTbl getPharStockIssueHeaderTbl() {
		return pharStockIssueHeaderTbl;
	}

	public void setPharStockIssueHeaderTbl(
			PharStockIssueHeaderTbl pharStockIssueHeaderTbl) {
		this.pharStockIssueHeaderTbl = pharStockIssueHeaderTbl;
	}
	
	public Integer getLineItemNo() {
		return lineItemNo;
	}

	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}

	/*public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}*/

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}	
	
	public String getManufacturerPrefix() {
		return manufacturerPrefix;
	}

	public void setManufacturerPrefix(String manufacturerPrefix) {
		this.manufacturerPrefix = manufacturerPrefix;
	}

	public String getScheduled() {
		return scheduled;
	}

	public void setScheduled(String scheduled) {
		this.scheduled = scheduled;
	}

	public String getBatchNo() {
		return batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public Integer getTotalStock() {
		return totalStock;
	}

	public void setTotalStock(Integer totalStock) {
		this.totalStock = totalStock;
	}

	public Double getMrp() {
		return mrp;
	}

	public void setMrp(Double mrp) {
		this.mrp = mrp;
	}

	public Date getExpDate() {
		return expDate;
	}

	public void setExpDate(Date expDate) {
		this.expDate = expDate;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Integer getReqQuantity() {
		return reqQuantity;
	}

	public void setReqQuantity(Integer reqQuantity) {
		this.reqQuantity = reqQuantity;
	}

	public Integer getConfirmQuantity() {
		return confirmQuantity;
	}

	public void setConfirmQuantity(Integer confirmQuantity) {
		this.confirmQuantity = confirmQuantity;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getDocumentId() {
		return documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	
	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Double getVatPer() {
		return vatPer;
	}

	public void setVatPer(Double vatPer) {
		this.vatPer = vatPer;
	}

	public String getStoreId() {
		return storeId;
	}

	public void setStoreId(String storeId) {
		this.storeId = storeId;
	}

	public String getLocationId() {
		return locationId;
	}

	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	public Integer getReturnQuantity() {
		return returnQuantity;
	}

	public void setReturnQuantity(Integer returnQuantity) {
		this.returnQuantity = returnQuantity;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public Double getVatAmt() {
		return vatAmt;
	}

	public void setVatAmt(Double vatAmt) {
		this.vatAmt = vatAmt;
	}

	public Double getDiscPer() {
		return discPer;
	}

	public void setDiscPer(Double discPer) {
		this.discPer = discPer;
	}

	public Double getDiscAmt() {
		return discAmt;
	}

	public void setDiscAmt(Double discAmt) {
		this.discAmt = discAmt;
	}

	public Byte getReturnFlag() {
		return returnFlag;
	}

	public void setReturnFlag(Byte returnFlag) {
		this.returnFlag = returnFlag;
	}

	public String getCancellationDocumentNo() {
		return cancellationDocumentNo;
	}

	public void setCancellationDocumentNo(String cancellationDocumentNo) {
		this.cancellationDocumentNo = cancellationDocumentNo;
	}

	public String getUomCode() {
		return uomCode;
	}

	public void setUomCode(String uomCode) {
		this.uomCode = uomCode;
	}

	public Date getReturnDrugTime() {
		return returnDrugTime;
	}

	public void setReturnDrugTime(Date returnDrugTime) {
		this.returnDrugTime = returnDrugTime;
	}

	public PatientPrescribeDrugsTbl getPatientPrescribeDrugsTbl() {
		return patientPrescribeDrugsTbl;
	}

	public void setPatientPrescribeDrugsTbl(
			PatientPrescribeDrugsTbl patientPrescribeDrugsTbl) {
		this.patientPrescribeDrugsTbl = patientPrescribeDrugsTbl;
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

	public Double getRateWiseAmt() {
		return rateWiseAmt;
	}

	public void setRateWiseAmt(Double rateWiseAmt) {
		this.rateWiseAmt = rateWiseAmt;
	}
	
	/*public Double getReturnQuantity() {
		return returnQuantity;
	}

	public void setReturnQuantity(Double returnQuantity) {
		this.returnQuantity = returnQuantity;
	}	*/

	
}