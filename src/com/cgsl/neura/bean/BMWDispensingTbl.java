package com.cgsl.neura.bean;

import java.util.Date;

public class BMWDispensingTbl  implements java.io.Serializable{
	
	private Integer bmwDispensingId;
	private String color;
	private Integer quantity;
	private Integer weight;
	private String collectedBy;
	private String collectedFrom;
	private Date collectedDateTime;
	private Byte properlyLabeledFlag;
	private Byte tiedProperlyFlag;
	private Byte wasteSegregatedFlag;
	private Integer dispencePick;
	private Date dispenceDate;
	
	public Date getDispenceDate() {
		return dispenceDate;
	}
	public void setDispenceDate(Date dispenceDate) {
		this.dispenceDate = dispenceDate;
	}
	public Integer getBmwDispensingId() {
		return bmwDispensingId;
	}
	public void setBmwDispensingId(Integer bmwDispensingId) {
		this.bmwDispensingId = bmwDispensingId;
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
	public Integer getWeight() {
		return weight;
	}
	public void setWeight(Integer weight) {
		this.weight = weight;
	}
	public String getCollectedBy() {
		return collectedBy;
	}
	public void setCollectedBy(String collectedBy) {
		this.collectedBy = collectedBy;
	}
	public String getCollectedFrom() {
		return collectedFrom;
	}
	public void setCollectedFrom(String collectedFrom) {
		this.collectedFrom = collectedFrom;
	}
	public Date getCollectedDateTime() {
		return collectedDateTime;
	}
	public void setCollectedDateTime(Date collectedDateTime) {
		this.collectedDateTime = collectedDateTime;
	}
	public Byte getProperlyLabeledFlag() {
		return properlyLabeledFlag;
	}
	public void setProperlyLabeledFlag(Byte properlyLabeledFlag) {
		this.properlyLabeledFlag = properlyLabeledFlag;
	}
	public Byte getTiedProperlyFlag() {
		return tiedProperlyFlag;
	}
	public void setTiedProperlyFlag(Byte tiedProperlyFlag) {
		this.tiedProperlyFlag = tiedProperlyFlag;
	}
	public Byte getWasteSegregatedFlag() {
		return wasteSegregatedFlag;
	}
	public void setWasteSegregatedFlag(Byte wasteSegregatedFlag) {
		this.wasteSegregatedFlag = wasteSegregatedFlag;
	}
	public Integer getDispencePick() {
		return dispencePick;
	}
	public void setDispencePick(Integer dispencePick) {
		this.dispencePick = dispencePick;
	}

}
