package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class AmbulanceServiceManagementTbl extends ActionForm {
	

	private Integer asmId;
	private String vehicleNumber;
	private String itemName;
	public Integer getAsmId() {
		return asmId;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	public void setAsmId(Integer asmId) {
		this.asmId = asmId;
	}
	public String getVehicleNumber() {
		return vehicleNumber;
	}
	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getServiceProviderNo() {
		return serviceProviderNo;
	}
	public void setServiceProviderNo(String serviceProviderNo) {
		this.serviceProviderNo = serviceProviderNo;
	}
	public Date getInsuranceUpto() {
		return insuranceUpto;
	}
	public void setInsuranceUpto(Date insuranceUpto) {
		this.insuranceUpto = insuranceUpto;
	}
	public Date getFcUpto() {
		return fcUpto;
	}
	public void setFcUpto(Date fcUpto) {
		this.fcUpto = fcUpto;
	}
	public Date getServicedOn() {
		return servicedOn;
	}
	public void setServicedOn(Date servicedOn) {
		this.servicedOn = servicedOn;
	}
	public Date getNextServiceDue() {
		return nextServiceDue;
	}
	public void setNextServiceDue(Date nextServiceDue) {
		this.nextServiceDue = nextServiceDue;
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
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	private MasterLocationTbl masterLocationTbl;
	private String model;
	private String company;
	private String serviceProviderNo;
	private Date insuranceUpto;
	private Date fcUpto;
	private Date servicedOn;
	private Date nextServiceDue;
	private String remarks;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;

	
}
