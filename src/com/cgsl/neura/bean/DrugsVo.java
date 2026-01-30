package com.cgsl.neura.bean;

import java.util.Date;

public class DrugsVo {

	private String patientId;
	private String materialDocumentId;
	private String materialDocumentYear;
	private String movementType;
	private String materialNo;//DrugsId
	private String materialName;//DrugsName for OPD(PharmacyWorkList) in pharmacyStockIssue
	private String genericName;//genericName for OPD(PharmacyWorkList) in pharmacyStockIssue newly added
	private String description;//description for OPD(PharmacyWorkList) in pharmacyStockIssue newly added
	private String dosageDetails;//dosage Description for OPD(PharmacyWorkList) in pharmacyStockIssue newly added for getting the dosage description
	private String dosage;
	private String plant;
	private String StorageLoc;
	private String batchNo;
	private Double quantity;
	private String uom;
	private String companyCode;
	private String price;
	private String mfgDate;
	private String expDate;
	private String costCenter;
	private String profitCenter;
	private Integer QuantityOrdered;
	private Integer changedQty;
	private Integer confirmQty;
	private String date;
	private String reasonForChange;
	private Integer serviceRenderId;
	private String message;
	private String vatPer;
	private String vatAmt;
	private String discPer;
	private String discAmt;
	private Date generatedDate;
	private Double itemAmount;
	private Double itemTotalAmount;
	private String materialDesc;
	private String rowColor;
	private String generatedBy;
	private String episodeId;
	private String stockReductionRefNo;
	private String location;
	//added field
	private String generics; // added for Store Trasfer Issue 
	
	private String payerName;
	//Added code to display cgst,sgst ad igst values in pharmacy stock issue
		private Double cgstAmt;
		private Double sgstAmt;
		private Double igstAmt;
		private Integer cgstId;
		private Integer sgstId;
		private Integer igstId;
		private Double cgstPer;
		private Double igstPer;
		private Double sgstPer;
		private String hsnCode;
		private Double matRate;
		private String batchExpMrp;
		private Long approveQuantity;
		private Long issueQuantity;
		private Integer pendingQuantity;
		private Integer uomId;
		private Long transferItemId;
		private String storeId;
		
		
		public String getFullYear() {
			return FullYear;
		}
		public void setFullYear(String fullYear) {
			FullYear = fullYear;
		}
		public String getAbhaNumber() {
			return abhaNumber;
		}
		public void setAbhaNumber(String abhaNumber) {
			this.abhaNumber = abhaNumber;
		}
		public String getAbhaAddress() {
			return abhaAddress;
		}
		public void setAbhaAddress(String abhaAddress) {
			this.abhaAddress = abhaAddress;
		}
		public String getGender() {
			return gender;
		}
		public void setGender(String gender) {
			this.gender = gender;
		}
		public String getPhoneNo() {
			return phoneNo;
		}
		public void setPhoneNo(String phoneNo) {
			this.phoneNo = phoneNo;
		}
		private String FullYear;
		private String abhaNumber;
		private String abhaAddress;
		private String gender;
		private String phoneNo;
		
		
		public String getStoreId() {
			return storeId;
		}
		public void setStoreId(String storeId) {
			this.storeId = storeId;
		}
		
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getMaterialDocumentId() {
		return materialDocumentId;
	}
	public void setMaterialDocumentId(String materialDocumentId) {
		this.materialDocumentId = materialDocumentId;
	}
	public String getMaterialDocumentYear() {
		return materialDocumentYear;
	}
	public void setMaterialDocumentYear(String materialDocumentYear) {
		this.materialDocumentYear = materialDocumentYear;
	}
	public String getMaterialNo() {
		return materialNo;
	}
	public void setMaterialNo(String materialNo) {
		this.materialNo = materialNo;
	}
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
	public Double getQuantity() {
		return quantity;
	}
	public void setQuantity(Double quantity) {
		this.quantity = quantity;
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
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	public String getMovementType() {
		return movementType;
	}
	public void setMovementType(String movementType) {
		this.movementType = movementType;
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
	public String getCostCenter() {
		return costCenter;
	}
	public void setCostCenter(String costCenter) {
		this.costCenter = costCenter;
	}
	public Integer getQuantityOrdered() {
		return QuantityOrdered;
	}
	public void setQuantityOrdered(Integer quantityOrdered) {
		QuantityOrdered = quantityOrdered;
	}
	public String getMaterialName() {
		return materialName;
	}
	public void setMaterialName(String materialName) {
		this.materialName = materialName;
	}
	public String getGenericName() {
		return genericName;
	}
	public void setGenericName(String genericName) {
		this.genericName = genericName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getDosageDetails() {
		return dosageDetails;
	}
	public void setDosageDetails(String dosageDetails) {
		this.dosageDetails = dosageDetails;
	}
	public Integer getChangedQty() {
		return changedQty;
	}
	public void setChangedQty(Integer changedQty) {
		this.changedQty = changedQty;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getReasonForChange() {
		return reasonForChange;
	}
	public void setReasonForChange(String reasonForChange) {
		this.reasonForChange = reasonForChange;
	}
	public Integer getServiceRenderId() {
		return serviceRenderId;
	}
	public void setServiceRenderId(Integer serviceRenderId) {
		this.serviceRenderId = serviceRenderId;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getVatPer() {
		return vatPer;
	}
	public void setVatPer(String vatPer) {
		this.vatPer = vatPer;
	}
	public String getVatAmt() {
		return vatAmt;
	}
	public void setVatAmt(String vatAmt) {
		this.vatAmt = vatAmt;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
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
	public String getProfitCenter() {
		return profitCenter;
	}
	public void setProfitCenter(String profitCenter) {
		this.profitCenter = profitCenter;
	}
	public String getMaterialDesc() {
		return materialDesc;
	}
	public void setMaterialDesc(String materialDesc) {
		this.materialDesc = materialDesc;
	}
	public Double getItemTotalAmount() {
		return itemTotalAmount;
	}
	public void setItemTotalAmount(Double itemTotalAmount) {
		this.itemTotalAmount = itemTotalAmount;
	}
	public Integer getConfirmQty() {
		return confirmQty;
	}
	public void setConfirmQty(Integer confirmQty) {
		this.confirmQty = confirmQty;
	}
	public String getDosage() {
		return dosage;
	}
	public void setDosage(String dosage) {
		this.dosage = dosage;
	}
	public String getRowColor() {
		return rowColor;
	}
	public void setRowColor(String rowColor) {
		this.rowColor = rowColor;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getEpisodeId() {
		return episodeId;
	}
	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	public String getStockReductionRefNo() {
		return stockReductionRefNo;
	}
	public void setStockReductionRefNo(String stockReductionRefNo) {
		this.stockReductionRefNo = stockReductionRefNo;
	}
	public Double getCgstAmt() {
		return cgstAmt;
	}
	public Double getSgstAmt() {
		return sgstAmt;
	}
	public Double getIgstAmt() {
		return igstAmt;
	}
	public Integer getCgstId() {
		return cgstId;
	}
	public Integer getSgstId() {
		return sgstId;
	}
	public Integer getIgstId() {
		return igstId;
	}
	public Double getCgstPer() {
		return cgstPer;
	}
	public Double getIgstPer() {
		return igstPer;
	}
	public Double getSgstPer() {
		return sgstPer;
	}
	public String getHsnCode() {
		return hsnCode;
	}
	public Double getMatRate() {
		return matRate;
	}
	public void setCgstAmt(Double cgstAmt) {
		this.cgstAmt = cgstAmt;
	}
	public void setSgstAmt(Double sgstAmt) {
		this.sgstAmt = sgstAmt;
	}
	public void setIgstAmt(Double igstAmt) {
		this.igstAmt = igstAmt;
	}
	public void setCgstId(Integer cgstId) {
		this.cgstId = cgstId;
	}
	public void setSgstId(Integer sgstId) {
		this.sgstId = sgstId;
	}
	public void setIgstId(Integer igstId) {
		this.igstId = igstId;
	}
	public void setCgstPer(Double cgstPer) {
		this.cgstPer = cgstPer;
	}
	public void setIgstPer(Double igstPer) {
		this.igstPer = igstPer;
	}
	public void setSgstPer(Double sgstPer) {
		this.sgstPer = sgstPer;
	}
	public void setHsnCode(String hsnCode) {
		this.hsnCode = hsnCode;
	}
	public void setMatRate(Double matRate) {
		this.matRate = matRate;
	}
	public String getBatchExpMrp() {
		return batchExpMrp;
	}
	public void setBatchExpMrp(String batchExpMrp) {
		this.batchExpMrp = batchExpMrp;
	}
	public Long getApproveQuantity() {
		return approveQuantity;
	}
	public void setApproveQuantity(Long approveQuantity) {
		this.approveQuantity = approveQuantity;
	}
	public Long getIssueQuantity() {
		return issueQuantity;
	}
	public void setIssueQuantity(Long issueQuantity) {
		this.issueQuantity = issueQuantity;
	}
	public Integer getPendingQuantity() {
		return pendingQuantity;
	}
	public void setPendingQuantity(Integer pendingQuantity) {
		this.pendingQuantity = pendingQuantity;
	}
	public Integer getUomId() {
		return uomId;
	}
	public void setUomId(Integer uomId) {
		this.uomId = uomId;
	}
	public Long getTransferItemId() {
		return transferItemId;
	}
	public void setTransferItemId(Long transferItemId) {
		this.transferItemId = transferItemId;
	}
	public String getGenerics() {
		return generics;
	}
	public void setGenerics(String generics) {
		this.generics = generics;
	}
	
	 public String getLocation() {
			return location;
		}
	 public void setLocation(String location) {
			this.location = location;
		}
}
