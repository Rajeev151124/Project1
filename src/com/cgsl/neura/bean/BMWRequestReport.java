package com.cgsl.neura.bean;

import java.util.Date;

public class BMWRequestReport  implements java.io.Serializable{
	
	private Integer bmwDispensingId;
	private BMWFloorwiseHeaderTbl bmwfloorwiseheadertbl;
	private String color;
	private Integer quantity;
	private Integer weight;
	public BMWFloorwiseHeaderTbl getBmwfloorwiseheadertbl() {
		return bmwfloorwiseheadertbl;
	}
	public void setBmwfloorwiseheadertbl(BMWFloorwiseHeaderTbl bmwfloorwiseheadertbl) {
		this.bmwfloorwiseheadertbl = bmwfloorwiseheadertbl;
	}
	
	
	
	public Integer getBmwDispensingId() {
		return bmwDispensingId;
	}
	public void setBmwDispensingId(Integer bmwDispensingId) {
		this.bmwDispensingId = bmwDispensingId;
	}
	private String requestedBy;
	
	private String requestedFrom;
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
	public Integer getWeight() {
		return weight;
	}
	public void setWeight(Integer weight) {
		this.weight = weight;
	}
	public String getRequestedBy() {
		return requestedBy;
	}
	public void setRequestedBy(String requestedBy) {
		this.requestedBy = requestedBy;
	}
	public String getRequestedFrom() {
		return requestedFrom;
	}
	public void setRequestedFrom(String requestedFrom) {
		this.requestedFrom = requestedFrom;
	}
	
	public String getRequestedDateTime() {
		return requestedDateTime;
	}
	public void setRequestedDateTime(String requestedDateTime) {
		this.requestedDateTime = requestedDateTime;
	}
	private String requestedDateTime;
	

}
