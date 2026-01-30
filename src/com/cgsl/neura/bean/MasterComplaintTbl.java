package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class MasterComplaintTbl extends ActionForm implements java.io.Serializable{
	private Long equipmentId;
	private Integer equipmentCode;
	private String equipmentClass;
	private String equipmentDesc;
	private String manufacturer;
	private MasterDepartmentTbl deptId;
	private String locationId;
	private String model;
	private String ceId;
	private String serialNo;
	private String status;
	private String insurance;
	private Double insuranceCost;
	private String insuranceCompany;
	private String maintainBy;
	
	public Long getEquipmentId() {
		return equipmentId;
	}
	public void setEquipmentId(Long equipmentId) {
		this.equipmentId = equipmentId;
	}
	public Integer getEquipmentCode() {
		return equipmentCode;
	}
	public void setEquipmentCode(Integer equipmentCode) {
		this.equipmentCode = equipmentCode;
	}
	public String getEquipmentClass() {
		return equipmentClass;
	}
	public void setEquipmentClass(String equipmentClass) {
		this.equipmentClass = equipmentClass;
	}
	public String getEquipmentDesc() {
		return equipmentDesc;
	}
	public void setEquipmentDesc(String equipmentDesc) {
		this.equipmentDesc = equipmentDesc;
	}
	public String getManufacturer() {
		return manufacturer;
	}
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	public MasterDepartmentTbl getDeptId() {
		return deptId;
	}
	public void setDeptId(MasterDepartmentTbl deptId) {
		this.deptId = deptId;
	}
	public String getLocationId() {
		return locationId;
	}
	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getCeId() {
		return ceId;
	}
	public void setCeId(String ceId) {
		this.ceId = ceId;
	}
	public String getSerialNo() {
		return serialNo;
	}
	public void setSerialNo(String serialNo) {
		this.serialNo = serialNo;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getInsurance() {
		return insurance;
	}
	public void setInsurance(String insurance) {
		this.insurance = insurance;
	}
	public Double getInsuranceCost() {
		return insuranceCost;
	}
	public void setInsuranceCost(Double insuranceCost) {
		this.insuranceCost = insuranceCost;
	}
	public String getInsuranceCompany() {
		return insuranceCompany;
	}
	public void setInsuranceCompany(String insuranceCompany) {
		this.insuranceCompany = insuranceCompany;
	}
	public String getMaintainBy() {
		return maintainBy;
	}
	public void setMaintainBy(String maintainBy) {
		this.maintainBy = maintainBy;
	}

	


}
