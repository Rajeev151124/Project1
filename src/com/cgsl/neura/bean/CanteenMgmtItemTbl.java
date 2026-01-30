package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class CanteenMgmtItemTbl extends ActionForm {
	
	//fields
	private Integer itemLineNumber;
	private CanteenMgmtHeaderTbl   canteenMgmtHeaderTbl;
	private MasterItemCreationTbl    masterItemCreationTbl;
	private String itemDesc;
	private Integer qty;
	private Integer returnQty;
	private Double price;
	private Double sgstAmt;
	private Double cgstAmt;
	private Double itemWiseDiscountAmt;
	private Double itemWiseRetDiscountAmt;
	private Byte refundFlag;
	private Double cgstPercentage;
	private Double sgstPercentage;
	private Byte availableForSaleFlag;
	
	
	//setters and getters
	public Integer getItemLineNumber() {
		return itemLineNumber;
	}
	public void setItemLineNumber(Integer itemLineNumber) {
		this.itemLineNumber = itemLineNumber;
	}
	public CanteenMgmtHeaderTbl getCanteenMgmtHeaderTbl() {
		return canteenMgmtHeaderTbl;
	}
	public void setCanteenMgmtHeaderTbl(CanteenMgmtHeaderTbl canteenMgmtHeaderTbl) {
		this.canteenMgmtHeaderTbl = canteenMgmtHeaderTbl;
	}
	
	public MasterItemCreationTbl getMasterItemCreationTbl() {
		return masterItemCreationTbl;
	}
	public void setMasterItemCreationTbl(MasterItemCreationTbl masterItemCreationTbl) {
		this.masterItemCreationTbl = masterItemCreationTbl;
	}
	public String getItemDesc() {
		return itemDesc;
	}
	public void setItemDesc(String itemDesc) {
		this.itemDesc = itemDesc;
	}
	public Integer getQty() {
		return qty;
	}
	public void setQty(Integer qty) {
		this.qty = qty;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public Double getSgstAmt() {
		return sgstAmt;
	}
	public void setSgstAmt(Double sgstAmt) {
		this.sgstAmt = sgstAmt;
	}
	public Double getCgstAmt() {
		return cgstAmt;
	}
	public void setCgstAmt(Double cgstAmt) {
		this.cgstAmt = cgstAmt;
	}
	public Byte getRefundFlag() {
		return refundFlag;
	}
	public void setRefundFlag(Byte refundFlag) {
		this.refundFlag = refundFlag;
	}
	public Double getCgstPercentage() {
		return cgstPercentage;
	}
	public void setCgstPercentage(Double cgstPercentage) {
		this.cgstPercentage = cgstPercentage;
	}
	public Double getSgstPercentage() {
		return sgstPercentage;
	}
	public void setSgstPercentage(Double sgstPercentage) {
		this.sgstPercentage = sgstPercentage;
	}
	public Double getItemWiseDiscountAmt() {
		return itemWiseDiscountAmt;
	}
	public void setItemWiseDiscountAmt(Double itemWiseDiscountAmt) {
		this.itemWiseDiscountAmt = itemWiseDiscountAmt;
	}
	public Byte getAvailableForSaleFlag() {
		return availableForSaleFlag;
	}
	public void setAvailableForSaleFlag(Byte availableForSaleFlag) {
		this.availableForSaleFlag = availableForSaleFlag;
	}
	public Integer getReturnQty() {
		return returnQty;
	}
	public void setReturnQty(Integer returnQty) {
		this.returnQty = returnQty;
	}
	public Double getItemWiseRetDiscountAmt() {
		return itemWiseRetDiscountAmt;
	}
	public void setItemWiseRetDiscountAmt(Double itemWiseRetDiscountAmt) {
		this.itemWiseRetDiscountAmt = itemWiseRetDiscountAmt;
	}

}
