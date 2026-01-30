package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;



@SuppressWarnings("serial")
public class AmbulanceFuelRefillingTbl extends ActionForm implements java.io.Serializable {

	
	private Integer fuelRefillId;
	private Date refillDate;
	private String vehicleNo;
	private String openingKms;
	private String closingKms;
	private String totalKms;
	private Double fuelRefilled;
	public String getVehicleNo() {
		return vehicleNo.toUpperCase();
	}
	public void setVehicleNo(String vehicleNo) {
		this.vehicleNo = vehicleNo;
	}
	private String remarks;
	private String generatedBy;
	private Date generatedDateTime;
	private String updatedBy;
	private Date updatedDateTime;
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}
	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}
	public Integer getFuelRefillId() {
		return fuelRefillId;
	}
	public void setFuelRefillId(Integer fuelRefillId) {
		this.fuelRefillId = fuelRefillId;
	}
	public Date getRefillDate() {
		return refillDate;
	}
	public void setRefillDate(Date refillDate) {
		this.refillDate = refillDate;
	}
	public String getOpeningKms() {
		return openingKms;
	}
	public void setOpeningKms(String openingKms) {
		this.openingKms = openingKms;
	}
	public String getClosingKms() {
		return closingKms;
	}
	public void setClosingKms(String closingKms) {
		this.closingKms = closingKms;
	}
	public String getTotalKms() {
		return totalKms;
	}
	public void setTotalKms(String totalKms) {
		this.totalKms = totalKms;
	}
	public Double getFuelRefilled() {
		return fuelRefilled;
	}
	public void setFuelRefilled(Double fuelRefilled) {
		this.fuelRefilled = fuelRefilled;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDateTime() {
		return generatedDateTime;
	}
	public void setGeneratedDateTime(Date generatedDateTime) {
		this.generatedDateTime = generatedDateTime;
	}
	
	
	
}