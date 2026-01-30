package com.cgsl.neura.bean;


public class BMWFloorwiseItemTbl  implements java.io.Serializable{

	private Integer bmwItemId;
	private BMWFloorwiseHeaderTbl bmwFloorwiseHeaderTbl;
	private String color;
	private Integer quantity;
	private String weight;
	private Byte deleteFlag;
	
	public String getWeight() {
		return weight;
	}
	public void setWeight(String weight) {
		this.weight = weight;
	}
	public Integer getBmwItemId() {
		return bmwItemId;
	}
	public void setBmwItemId(Integer bmwItemId) {
		this.bmwItemId = bmwItemId;
	}
	public BMWFloorwiseHeaderTbl getBmwFloorwiseHeaderTbl() {
		return bmwFloorwiseHeaderTbl;
	}
	public void setBmwFloorwiseHeaderTbl(BMWFloorwiseHeaderTbl bmwFloorwiseHeaderTbl) {
		this.bmwFloorwiseHeaderTbl = bmwFloorwiseHeaderTbl;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public Byte getDeleteFlag() {
		return deleteFlag;
	}
	public void setDeleteFlag(Byte deleteFlag) {
		this.deleteFlag = deleteFlag;
	}
	
	
}
