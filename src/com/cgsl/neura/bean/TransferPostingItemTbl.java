package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * TransferPostingItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class TransferPostingItemTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private TransferPostingHeaderTbl transferPostingHeaderTbl;
	private Integer lineItemNo;
	private String batchNo;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterStoreTbl masterStoreTblByToStoreId;
	private MasterStockTypeTbl masterStockTypeTbl;
	private MasterLocationTbl masterLocationTblByFromLocationId;
	private MasterUomTbl masterUomTbl;
	private MasterStoreTbl masterStoreTblByFromStoreId;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterLocationTbl masterLocationTblByToLocationId;
	private String materialServiceDesc;
	private Integer quantity;
	private String valuationType;
	private String status;
	private Integer destinationBatchNo;
	private Integer issuedQuantity;
	private String refDocumentId;
	private MasterCostCenterTbl masterCostCenterTbl;
	private Double amount;

	// Constructors



	/** default constructor */
	public TransferPostingItemTbl() {
	}

	/** full constructor */
	public TransferPostingItemTbl(TransferPostingHeaderTbl transferPostingHeaderTbl,
			Integer lineItemNo,String batchNo,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl,
			MasterStoreTbl masterStoreTblByToStoreId,
			MasterStockTypeTbl masterStockTypeTbl,
			MasterLocationTbl masterLocationTblByFromLocationId,
			MasterUomTbl masterUomTbl,
			MasterStoreTbl masterStoreTblByFromStoreId,
			PatientDetailsTbl patientDetailsTbl,
			MasterLocationTbl masterLocationTblByToLocationId,
			String materialServiceDesc, Integer quantity, String valuationType,
			String status, Integer destinationBatchNo, Integer issuedQuantity) {
		this.transferPostingHeaderTbl = transferPostingHeaderTbl;
		this.lineItemNo = lineItemNo;
		this.batchNo = batchNo;
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
		this.masterStoreTblByToStoreId = masterStoreTblByToStoreId;
		this.masterStockTypeTbl = masterStockTypeTbl;
		this.masterLocationTblByFromLocationId = masterLocationTblByFromLocationId;
		this.masterUomTbl = masterUomTbl;
		this.masterStoreTblByFromStoreId = masterStoreTblByFromStoreId;
		this.patientDetailsTbl = patientDetailsTbl;
		this.masterLocationTblByToLocationId = masterLocationTblByToLocationId;
		this.materialServiceDesc = materialServiceDesc;
		this.quantity = quantity;
		this.valuationType = valuationType;
		this.status = status;
		this.destinationBatchNo = destinationBatchNo;
		this.issuedQuantity = issuedQuantity;
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

	// Property accessors

	public TransferPostingHeaderTbl getTransferPostingHeaderTbl() {
		return this.transferPostingHeaderTbl;
	}

	public void setTransferPostingHeaderTbl(
			TransferPostingHeaderTbl transferPostingHeaderTbl) {
		this.transferPostingHeaderTbl = transferPostingHeaderTbl;
	}

	public Integer getLineItemNo() {
		return this.lineItemNo;
	}

	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}

	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}

	public MasterStoreTbl getMasterStoreTblByToStoreId() {
		return this.masterStoreTblByToStoreId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public void setMasterStoreTblByToStoreId(
			MasterStoreTbl masterStoreTblByToStoreId) {
		this.masterStoreTblByToStoreId = masterStoreTblByToStoreId;
	}

	public MasterStockTypeTbl getMasterStockTypeTbl() {
		return this.masterStockTypeTbl;
	}

	public void setMasterStockTypeTbl(MasterStockTypeTbl masterStockTypeTbl) {
		this.masterStockTypeTbl = masterStockTypeTbl;
	}

	public MasterLocationTbl getMasterLocationTblByFromLocationId() {
		return this.masterLocationTblByFromLocationId;
	}

	public void setMasterLocationTblByFromLocationId(
			MasterLocationTbl masterLocationTblByFromLocationId) {
		this.masterLocationTblByFromLocationId = masterLocationTblByFromLocationId;
	}

	public MasterUomTbl getMasterUomTbl() {
		return this.masterUomTbl;
	}

	public void setMasterUomTbl(MasterUomTbl masterUomTbl) {
		this.masterUomTbl = masterUomTbl;
	}

	public MasterStoreTbl getMasterStoreTblByFromStoreId() {
		return this.masterStoreTblByFromStoreId;
	}

	public void setMasterStoreTblByFromStoreId(
			MasterStoreTbl masterStoreTblByFromStoreId) {
		this.masterStoreTblByFromStoreId = masterStoreTblByFromStoreId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterLocationTbl getMasterLocationTblByToLocationId() {
		return this.masterLocationTblByToLocationId;
	}

	public void setMasterLocationTblByToLocationId(
			MasterLocationTbl masterLocationTblByToLocationId) {
		this.masterLocationTblByToLocationId = masterLocationTblByToLocationId;
	}

	public String getMaterialServiceDesc() {
		return this.materialServiceDesc;
	}

	public void setMaterialServiceDesc(String materialServiceDesc) {
		this.materialServiceDesc = materialServiceDesc;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public String getValuationType() {
		return this.valuationType;
	}

	public void setValuationType(String valuationType) {
		this.valuationType = valuationType;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Integer getDestinationBatchNo() {
		return this.destinationBatchNo;
	}

	public void setDestinationBatchNo(Integer destinationBatchNo) {
		this.destinationBatchNo = destinationBatchNo;
	}

	public Integer getIssuedQuantity() {
		return this.issuedQuantity;
	}

	public void setIssuedQuantity(Integer issuedQuantity) {
		this.issuedQuantity = issuedQuantity;
	}

	public String getRefDocumentId() {
		return refDocumentId;
	}

	public void setRefDocumentId(String refDocumentId) {
		this.refDocumentId = refDocumentId;
	}
	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}
}