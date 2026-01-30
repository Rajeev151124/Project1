package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;
public class PmsDetailsTbl extends ActionForm implements java.io.Serializable{
	
private Integer pmsId;
private Long equipmentCode;
private String equipmentDesc;
private String manufacturer;
private String model;
private String serialNo;
private String dealer;
private Double equipmentCost;
private Date installedDate;
private String equipmentLife;
private MasterDepartmentTbl userDept;
private String contract;
private Date fromDate;
private Date toDate;
private Double contractCost;
private String servicedBy;
private String serviceCompany;
private String phoneNum;
private String serviceEngineer;
private String mobileNum;
private String pmsSchedule;
private String serviceToBeDone;
private Date pmsScheduleDate;
private String pmsRemarks;
private String pmsStatus;
private String accessoriesUsed;
private String sparesReplaced;
private String consumablesUsed;
private String downTimeTaken;
private String remarks;
private String serviceDoneBy;
private Date completedDateTime;
private Date generatedDate;
private Date scheduleOpenDateTime;
private String cancelBy;
private String cancelRemarks;
private Date cancelDate;
private String scheduleBy;
private String updatedBy;
private Date pmsDate;
private Date updateDatetime;
private String maintainBy;

public Integer getPmsId() {
	return pmsId;
}
public void setPmsId(Integer pmsId) {
	this.pmsId = pmsId;
}
public Long getEquipmentCode() {
	return equipmentCode;
}
public void setEquipmentCode(Long equipmentCode) {
	this.equipmentCode = equipmentCode;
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
public String getModel() {
	return model;
}
public void setModel(String model) {
	this.model = model;
}
public String getSerialNo() {
	return serialNo;
}
public void setSerialNo(String serialNo) {
	this.serialNo = serialNo;
}
public String getDealer() {
	return dealer;
}
public void setDealer(String dealer) {
	this.dealer = dealer;
}
public Double getEquipmentCost() {
	return equipmentCost;
}
public void setEquipmentCost(Double equipmentCost) {
	this.equipmentCost = equipmentCost;
}
public Date getInstalledDate() {
	return installedDate;
}
public void setInstalledDate(Date installedDate) {
	this.installedDate = installedDate;
}
public String getEquipmentLife() {
	return equipmentLife;
}
public void setEquipmentLife(String equipmentLife) {
	this.equipmentLife = equipmentLife;
}
public MasterDepartmentTbl getUserDept() {
	return userDept;
}
public void setUserDept(MasterDepartmentTbl userDept) {
	this.userDept = userDept;
}
public String getContract() {
	return contract;
}
public void setContract(String contract) {
	this.contract = contract;
}
public Date getFromDate() {
	return fromDate;
}
public void setFromDate(Date fromDate) {
	this.fromDate = fromDate;
}
public Date getToDate() {
	return toDate;
}
public void setToDate(Date toDate) {
	this.toDate = toDate;
}
public Double getContractCost() {
	return contractCost;
}
public void setContractCost(Double contractCost) {
	this.contractCost = contractCost;
}
public String getServicedBy() {
	return servicedBy;
}
public void setServicedBy(String servicedBy) {
	this.servicedBy = servicedBy;
}
public String getServiceCompany() {
	return serviceCompany;
}
public void setServiceCompany(String serviceCompany) {
	this.serviceCompany = serviceCompany;
}
public String getPhoneNum() {
	return phoneNum;
}
public void setPhoneNum(String phoneNum) {
	this.phoneNum = phoneNum;
}
public String getServiceEngineer() {
	return serviceEngineer;
}
public void setServiceEngineer(String serviceEngineer) {
	this.serviceEngineer = serviceEngineer;
}
public String getMobileNum() {
	return mobileNum;
}
public void setMobileNum(String mobileNum) {
	this.mobileNum = mobileNum;
}
public String getPmsSchedule() {
	return pmsSchedule;
}
public void setPmsSchedule(String pmsSchedule) {
	this.pmsSchedule = pmsSchedule;
}
public String getServiceToBeDone() {
	return serviceToBeDone;
}
public void setServiceToBeDone(String serviceToBeDone) {
	this.serviceToBeDone = serviceToBeDone;
}
public Date getPmsScheduleDate() {
	return pmsScheduleDate;
}
public void setPmsScheduleDate(Date pmsScheduleDate) {
	this.pmsScheduleDate = pmsScheduleDate;
}
public String getPmsRemarks() {
	return pmsRemarks;
}
public void setPmsRemarks(String pmsRemarks) {
	this.pmsRemarks = pmsRemarks;
}
public String getPmsStatus() {
	return pmsStatus;
}
public void setPmsStatus(String pmsStatus) {
	this.pmsStatus = pmsStatus;
}
public String getAccessoriesUsed() {
	return accessoriesUsed;
}
public void setAccessoriesUsed(String accessoriesUsed) {
	this.accessoriesUsed = accessoriesUsed;
}
public String getSparesReplaced() {
	return sparesReplaced;
}
public void setSparesReplaced(String sparesReplaced) {
	this.sparesReplaced = sparesReplaced;
}
public String getConsumablesUsed() {
	return consumablesUsed;
}
public void setConsumablesUsed(String consumablesUsed) {
	this.consumablesUsed = consumablesUsed;
}
public String getDownTimeTaken() {
	return downTimeTaken;
}
public void setDownTimeTaken(String downTimeTaken) {
	this.downTimeTaken = downTimeTaken;
}
public String getRemarks() {
	return remarks;
}
public void setRemarks(String remarks) {
	this.remarks = remarks;
}
public String getServiceDoneBy() {
	return serviceDoneBy;
}
public void setServiceDoneBy(String serviceDoneBy) {
	this.serviceDoneBy = serviceDoneBy;
}
public Date getCompletedDateTime() {
	return completedDateTime;
}
public void setCompletedDateTime(Date completedDateTime) {
	this.completedDateTime = completedDateTime;
}
public Date getGeneratedDate() {
	return generatedDate;
}
public void setGeneratedDate(Date generatedDate) {
	this.generatedDate = generatedDate;
}
public Date getScheduleOpenDateTime() {
	return scheduleOpenDateTime;
}
public void setScheduleOpenDateTime(Date scheduleOpenDateTime) {
	this.scheduleOpenDateTime = scheduleOpenDateTime;
}
public String getCancelBy() {
	return cancelBy;
}
public void setCancelBy(String cancelBy) {
	this.cancelBy = cancelBy;
}
public String getCancelRemarks() {
	return cancelRemarks;
}
public void setCancelRemarks(String cancelRemarks) {
	this.cancelRemarks = cancelRemarks;
}
public Date getCancelDate() {
	return cancelDate;
}
public void setCancelDate(Date cancelDate) {
	this.cancelDate = cancelDate;
}
public String getScheduleBy() {
	return scheduleBy;
}
public void setScheduleBy(String scheduleBy) {
	this.scheduleBy = scheduleBy;
}
public String getUpdatedBy() {
	return updatedBy;
}
public void setUpdatedBy(String updatedBy) {
	this.updatedBy = updatedBy;
}
public Date getPmsDate() {
	return pmsDate;
}
public void setPmsDate(Date pmsDate) {
	this.pmsDate = pmsDate;
}
public Date getUpdateDatetime() {
	return updateDatetime;
}
public void setUpdateDatetime(Date updateDatetime) {
	this.updateDatetime = updateDatetime;
}
public String getMaintainBy() {
	return maintainBy;
}
public void setMaintainBy(String maintainBy) {
	this.maintainBy = maintainBy;
}


	
}
