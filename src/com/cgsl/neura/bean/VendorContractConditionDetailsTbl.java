package com.cgsl.neura.bean;

/**
 * VendorContractConditionDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class VendorContractConditionDetailsTbl implements java.io.Serializable {

	// Fields

	private Integer contractConditionId;
	private MasterUomTbl masterUomTblByUomId1;
	private MasterUomTbl masterUomTblByUomId;
	private VendorContractHeaderTbl vendorContractHeaderTbl;
	private Integer lineItemNo;
	private Integer quantity;
	private Double amount;
	private String unit;
	private Integer per;
	
	//Extra variables
	private int itemLine;

	// Constructors

	public int getItemLine() {
		return itemLine;
	}

	public void setItemLine(int itemLine) {
		this.itemLine = itemLine;
	}

	/** default constructor */
	public VendorContractConditionDetailsTbl() {
	}

	/** full constructor */
	public VendorContractConditionDetailsTbl(MasterUomTbl masterUomTblByUomId1,
			MasterUomTbl masterUomTblByUomId,
			VendorContractHeaderTbl vendorContractHeaderTbl,
			Integer lineItemNo, Integer quantity, Double amount, String unit,
			Integer per) {
		this.masterUomTblByUomId1 = masterUomTblByUomId1;
		this.masterUomTblByUomId = masterUomTblByUomId;
		this.vendorContractHeaderTbl = vendorContractHeaderTbl;
		this.lineItemNo = lineItemNo;
		this.quantity = quantity;
		this.amount = amount;
		this.unit = unit;
		this.per = per;
	}

	// Property accessors

	public Integer getContractConditionId() {
		return this.contractConditionId;
	}

	public void setContractConditionId(Integer contractConditionId) {
		this.contractConditionId = contractConditionId;
	}

	public MasterUomTbl getMasterUomTblByUomId1() {
		return this.masterUomTblByUomId1;
	}

	public void setMasterUomTblByUomId1(MasterUomTbl masterUomTblByUomId1) {
		this.masterUomTblByUomId1 = masterUomTblByUomId1;
	}

	public MasterUomTbl getMasterUomTblByUomId() {
		return this.masterUomTblByUomId;
	}

	public void setMasterUomTblByUomId(MasterUomTbl masterUomTblByUomId) {
		this.masterUomTblByUomId = masterUomTblByUomId;
	}

	public VendorContractHeaderTbl getVendorContractHeaderTbl() {
		return this.vendorContractHeaderTbl;
	}

	public void setVendorContractHeaderTbl(
			VendorContractHeaderTbl vendorContractHeaderTbl) {
		this.vendorContractHeaderTbl = vendorContractHeaderTbl;
	}

	public Integer getLineItemNo() {
		return this.lineItemNo;
	}

	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Double getAmount() {
		return this.amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getUnit() {
		return this.unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}

	public Integer getPer() {
		return this.per;
	}

	public void setPer(Integer per) {
		this.per = per;
	}

}