package com.cgsl.neura.bean;

/**
 * PoitemConditionTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PoitemConditionTbl implements java.io.Serializable {

	// Fields

	private Integer poitemConditionId;
	private MasterConditionTypesTbl masterConditionTypesTbl;
	private PurchaseOrderTbl purchaseOrderTbl;
	private Integer lineItemNo;
	private Double amount;
	private Double conditionValue;
	private int quantity;

	// Constructors

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	/** default constructor */
	public PoitemConditionTbl() {
	}

	/** full constructor */
	public PoitemConditionTbl(MasterConditionTypesTbl masterConditionTypesTbl,
			PurchaseOrderTbl purchaseOrderTbl, Integer lineItemNo,
			Double amount, Double conditionValue) {
		this.masterConditionTypesTbl = masterConditionTypesTbl;
		this.purchaseOrderTbl = purchaseOrderTbl;
		this.lineItemNo = lineItemNo;
		this.amount = amount;
		this.conditionValue = conditionValue;
	}

	// Property accessors

	public Integer getPoitemConditionId() {
		return this.poitemConditionId;
	}

	public void setPoitemConditionId(Integer poitemConditionId) {
		this.poitemConditionId = poitemConditionId;
	}

	public MasterConditionTypesTbl getMasterConditionTypesTbl() {
		return this.masterConditionTypesTbl;
	}

	public void setMasterConditionTypesTbl(
			MasterConditionTypesTbl masterConditionTypesTbl) {
		this.masterConditionTypesTbl = masterConditionTypesTbl;
	}

	public PurchaseOrderTbl getPurchaseOrderTbl() {
		return this.purchaseOrderTbl;
	}

	public void setPurchaseOrderTbl(PurchaseOrderTbl purchaseOrderTbl) {
		this.purchaseOrderTbl = purchaseOrderTbl;
	}

	public Integer getLineItemNo() {
		return this.lineItemNo;
	}

	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}

	public Double getAmount() {
		return this.amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public Double getConditionValue() {
		return this.conditionValue;
	}

	public void setConditionValue(Double conditionValue) {
		this.conditionValue = conditionValue;
	}

}