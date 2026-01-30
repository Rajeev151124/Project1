package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class AmbulanceLogSheetTbl extends ActionForm implements java.io.Serializable {
	
	private Integer ambulanceId;
	private Date  ambulanceDate;
	private String vehicleNo;
	public String getVehicleNo() {
		return vehicleNo;
	}
	public void setVehicleNo(String vehicleNo) {
		this.vehicleNo = vehicleNo;
	}
	private String  tripDetails;
	private String  OpeningKM;
	private String  closingKM;
	private Date  departedTime;
	private Date  returnTime;
	private String  driversSign;
	private String  nsgOfficerSign;
	private String cmoName;
	private String  remarks;
	private String generatedBy;
	private Date generatedDate;
	private String updatedBy;
	private Date updatedDate;
	private Byte deleteFlag;
	public String getCmoName() {
		return cmoName;
	}
	public void setCmoName(String cmoName) {
		this.cmoName = cmoName;
	}
	
	public Integer getAmbulanceId() {
		return ambulanceId;
	}
	public void setAmbulanceId(Integer ambulanceId) {
		this.ambulanceId = ambulanceId;
	}
	public Date getAmbulanceDate() {
		return ambulanceDate;
	}
	public void setAmbulanceDate(Date ambulanceDate) {
		this.ambulanceDate = ambulanceDate;
	}
	public String getTripDetails() {
		return tripDetails;
	}
	public void setTripDetails(String tripDetails) {
		this.tripDetails = tripDetails;
	}
	public String getOpeningKM() {
		return OpeningKM;
	}
	public void setOpeningKM(String openingKM) {
		OpeningKM = openingKM;
	}
	public String getClosingKM() {
		return closingKM;
	}
	public void setClosingKM(String closingKM) {
		this.closingKM = closingKM;
	}
	public Date getDepartedTime() {
		return departedTime;
	}
	public void setDepartedTime(Date departedTime) {
		this.departedTime = departedTime;
	}
	public Date getReturnTime() {
		return returnTime;
	}
	public void setReturnTime(Date returnTime) {
		this.returnTime = returnTime;
	}
	public String getDriversSign() {
		return driversSign;
	}
	public void setDriversSign(String driversSign) {
		this.driversSign = driversSign;
	}
	public String getNsgOfficerSign() {
		return nsgOfficerSign;
	}
	public void setNsgOfficerSign(String nsgOfficerSign) {
		this.nsgOfficerSign = nsgOfficerSign;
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
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	public Byte getDeleteFlag() {
		return deleteFlag;
	}
	public void setDeleteFlag(Byte deleteFlag) {
		this.deleteFlag = deleteFlag;
	}
	
	
	
	
	
	
	

}
