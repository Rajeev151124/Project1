package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

public class FabStockReport implements Serializable{
	
	String fabNo;
	String fabLocation;
	Integer quantity;
	String materialId;
	String materialDesc;
	String generatedBy;
	String generatedDate;
	String location;
	
	
	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getFabLocation() {
		return fabLocation;
	}

	public String getFabNo() {
		return fabNo;
	}

	public void setFabNo(String fabNo) {
		this.fabNo = fabNo;
	}

	public void setFabLocation(String fabLocation) {
		this.fabLocation = fabLocation;
	}
	
	

	public String getMaterialId() {
		return materialId;
	}
	public void setMaterialId(String materialId) {
		this.materialId = materialId;
	}
	

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public String getMaterialDesc() {
		return materialDesc;
	}
	public void setMaterialDesc(String materialDesc) {
		this.materialDesc = materialDesc;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(String generatedDate) {
		this.generatedDate = generatedDate;
	}
	

}