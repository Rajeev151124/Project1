package com.cgsl.neura.bean;

/**
 * PoitemAccountAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PoitemAccountAssignmentTbl implements java.io.Serializable {

	// Fields

	private Integer poitemAccountAssignmentId;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterAccountAssignmentTbl masterAccountAssignmentTbl;
	/*private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;*/
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private PurchaseOrderTbl purchaseOrderTbl;
	private MasterUomTbl masterUomTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
	private Integer lineItemNo;
	private String coArea;
	private Double grossPrice;
	private Integer quantity;
	
	//Extra Parameters
	private int poLine;

	// Constructors

	public int getPoLine() {
		return poLine;
	}

	public void setPoLine(int poLine) {
		this.poLine = poLine;
	}

	/** default constructor */
	public PoitemAccountAssignmentTbl() {
	}

	/** full constructor */
	public PoitemAccountAssignmentTbl(MasterCostCenterTbl masterCostCenterTbl,
			MasterAccountAssignmentTbl masterAccountAssignmentTbl,
			/*MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,*/
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl,
			PurchaseOrderTbl purchaseOrderTbl, MasterUomTbl masterUomTbl,
			MasterGlAccountTbl masterGlAccountTbl, Integer lineItemNo,
			String coArea, Double grossPrice, Integer quantity) {
		this.masterCostCenterTbl = masterCostCenterTbl;
		this.masterAccountAssignmentTbl = masterAccountAssignmentTbl;
		/*this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;*/
		this.msMatServiceHeaderSpTbl=msMatServiceHeaderSpTbl;
		this.purchaseOrderTbl = purchaseOrderTbl;
		this.masterUomTbl = masterUomTbl;
		this.masterGlAccountTbl = masterGlAccountTbl;
		this.lineItemNo = lineItemNo;
		this.coArea = coArea;
		this.grossPrice = grossPrice;
		this.quantity = quantity;
	}

	// Property accessors

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public Integer getPoitemAccountAssignmentId() {
		return this.poitemAccountAssignmentId;
	}

	public void setPoitemAccountAssignmentId(Integer poitemAccountAssignmentId) {
		this.poitemAccountAssignmentId = poitemAccountAssignmentId;
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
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

	public PurchaseOrderTbl getPurchaseOrderTbl() {
		return this.purchaseOrderTbl;
	}

	public void setPurchaseOrderTbl(PurchaseOrderTbl purchaseOrderTbl) {
		this.purchaseOrderTbl = purchaseOrderTbl;
	}

	public MasterUomTbl getMasterUomTbl() {
		return this.masterUomTbl;
	}

	public void setMasterUomTbl(MasterUomTbl masterUomTbl) {
		this.masterUomTbl = masterUomTbl;
	}

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	public Integer getLineItemNo() {
		return this.lineItemNo;
	}

	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}

	public String getCoArea() {
		return this.coArea;
	}

	public void setCoArea(String coArea) {
		this.coArea = coArea;
	}

	public Double getGrossPrice() {
		return this.grossPrice;
	}

	public void setGrossPrice(Double grossPrice) {
		this.grossPrice = grossPrice;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

}