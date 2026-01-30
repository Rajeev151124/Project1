package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * StockReservationItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class StockReservationItemTbl  extends ActionForm implements java.io.Serializable {

	// Fields

	private	StockReservationHeaderTbl stockReservationHeaderTbl;
	private Integer lineItemNo;
	/*private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;*/
	private MsMatServiceHeaderSpTbl MsMatServiceHeaderSpTbl;
	private Integer orderedQuantity;
	private Integer availableQuantity;
	private Integer requestedQuantity;
	public StockReservationHeaderTbl getStockReservationHeaderTbl() {
		return stockReservationHeaderTbl;
	}
	public void setStockReservationHeaderTbl(
			StockReservationHeaderTbl stockReservationHeaderTbl) {
		this.stockReservationHeaderTbl = stockReservationHeaderTbl;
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
	public Integer getOrderedQuantity() {
		return orderedQuantity;
	}
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return MsMatServiceHeaderSpTbl;
	}
	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		MsMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
	public void setOrderedQuantity(Integer orderedQuantity) {
		this.orderedQuantity = orderedQuantity;
	}
	public Integer getAvailableQuantity() {
		return availableQuantity;
	}
	public void setAvailableQuantity(Integer availableQuantity) {
		this.availableQuantity = availableQuantity;
	}
	public Integer getRequestedQuantity() {
		return requestedQuantity;
	}
	public void setRequestedQuantity(Integer requestedQuantity) {
		this.requestedQuantity = requestedQuantity;
	}

	

}