package com.cgsl.neura.bean;

/**
 * GoodsIssueItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class GoodsIssueItemTbl implements java.io.Serializable {

	// Fields

	private GoodsIssueHeaderTbl goodsIssueHeaderTbl;
	private Integer lineItemNo;
	private String batchNo;
	private MasterCostCenterTbl masterCostCenterTbl;
	/*private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;*/
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterStockTypeTbl masterStockTypeTbl;
	private MasterValuationClassTbl masterValuationClassTbl;
	private MasterUomTbl masterUomTbl;
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterStoreTbl masterStoreTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
	private Integer qtyUEntrySkuDeliver;
	private Integer qtyReceived;
	private Integer qtyDeliverd;
	private String materialServiceDesc;
	private Double quantity;
	private String status;
	private Double amount;
	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}
	// Constructors

	/** default constructor */
	public GoodsIssueItemTbl() {
	}

	/** minimal constructor */
	// Property accessors

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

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

	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	public Integer getQtyUEntrySkuDeliver() {
		return this.qtyUEntrySkuDeliver;
	}

	public void setQtyUEntrySkuDeliver(Integer qtyUEntrySkuDeliver) {
		this.qtyUEntrySkuDeliver = qtyUEntrySkuDeliver;
	}

	public Integer getQtyReceived() {
		return this.qtyReceived;
	}

	public void setQtyReceived(Integer qtyReceived) {
		this.qtyReceived = qtyReceived;
	}

	public Integer getQtyDeliverd() {
		return this.qtyDeliverd;
	}

	public void setQtyDeliverd(Integer qtyDeliverd) {
		this.qtyDeliverd = qtyDeliverd;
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

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public GoodsIssueHeaderTbl getGoodsIssueHeaderTbl() {
		return goodsIssueHeaderTbl;
	}

	public void setGoodsIssueHeaderTbl(GoodsIssueHeaderTbl goodsIssueHeaderTbl) {
		this.goodsIssueHeaderTbl = goodsIssueHeaderTbl;
	}

	public Integer getLineItemNo() {
		return lineItemNo;
	}

	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}

	public String getBatchNo() {
		return batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

}