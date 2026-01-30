package com.cgsl.neura.bean;

public class autoPoIndentVO {
	private String materialServiceSpId;
	private String materialDesc;
	private String uomDesc;
	private String storeId;
	private String storeDesc;
	private String totInventoryQty;
	private String minQtyInReOrder;
	private Integer reqQtyCalu;
	private String locationId;
	private String materialGroupSpId;
	
	
	public String getLocationId() {
		return locationId;
	}
	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}
	public Integer getReqQtyCalu() {
		return reqQtyCalu;
	}
	public void setReqQtyCalu(Integer reqQtyCalu) {
		this.reqQtyCalu = reqQtyCalu;
	}
	public String getMaterialServiceSpId() {
		return materialServiceSpId;
	}
	public void setMaterialServiceSpId(String materialServiceSpId) {
		this.materialServiceSpId = materialServiceSpId;
	}
	public String getMaterialDesc() {
		return materialDesc;
	}
	public void setMaterialDesc(String materialDesc) {
		this.materialDesc = materialDesc;
	}
	public String getUomDesc() {
		return uomDesc;
	}
	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}
	public String getStoreId() {
		return storeId;
	}
	public void setStoreId(String storeId) {
		this.storeId = storeId;
	}
	public String getStoreDesc() {
		return storeDesc;
	}
	public void setStoreDesc(String storeDesc) {
		this.storeDesc = storeDesc;
	}
	public String getTotInventoryQty() {
		return totInventoryQty;
	}
	public void setTotInventoryQty(String totInventoryQty) {
		this.totInventoryQty = totInventoryQty;
	}
	public String getMinQtyInReOrder() {
		return minQtyInReOrder;
	}
	public void setMinQtyInReOrder(String minQtyInReOrder) {
		this.minQtyInReOrder = minQtyInReOrder;
	}
	public String getMaterialGroupSpId() {
		return materialGroupSpId;
	}
	public void setMaterialGroupSpId(String materialGroupSpId) {
		this.materialGroupSpId = materialGroupSpId;
	}	
}
