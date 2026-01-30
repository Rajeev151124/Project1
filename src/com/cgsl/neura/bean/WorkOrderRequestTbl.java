package com.cgsl.neura.bean;

import java.util.Date;





public class WorkOrderRequestTbl  {

	
	// Fields

	private Integer workOrderRequestId;
	private String workOrderName;
	private String description;
	private String requestedBy;
	private String generatedBy;
	private String updatedBy;
	private Date genDate;
	private Date upDate;
	private Date createdDate;
	private Double costEstimation;
	private MasterLocationTbl masterLocationTbl;
	private MasterFloorTbl masterFloorTbl;
	//private NursingCategoryAssgnTbl nursingCategoryAssgnTbl;
	private MasterNursingStationTbl masterNursingStationTbl;
	private MasterCompanyTbl masterCompanyTbl;
	private MasterPriorityTbl masterPriorityTbl;
	private EmpDetailsTbl empDetailsTbl;
	private MasterStatusTbl masterStatusTbl;
	private MasterWorkOrderNameTbl masterWorkOrderNameTbl;
	private MasterBuildingTbl masterBuildingTbl;
	
	
	public Integer getWorkOrderRequestId() {
		return workOrderRequestId;
	}
	public void setWorkOrderRequestId(Integer workOrderRequestId) {
		this.workOrderRequestId = workOrderRequestId;
	}
	public String getWorkOrderName() {
		return workOrderName;
	}
	public void setWorkOrderName(String workOrderName) {
		this.workOrderName = workOrderName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getRequestedBy() {
		return requestedBy;
	}
	public void setRequestedBy(String requestedBy) {
		this.requestedBy = requestedBy;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getGenDate() {
		return genDate;
	}
	public void setGenDate(Date genDate) {
		this.genDate = genDate;
	}
	public Date getUpDate() {
		return upDate;
	}
	public void setUpDate(Date upDate) {
		this.upDate = upDate;
	}
	public Date getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	public Double getCostEstimation() {
		return costEstimation;
	}
	public void setCostEstimation(Double costEstimation) {
		this.costEstimation = costEstimation;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	
	/*public NursingCategoryAssgnTbl getNursingCategoryAssgnTbl() {
		return nursingCategoryAssgnTbl;
	}
	public void setNursingCategoryAssgnTbl(
			NursingCategoryAssgnTbl nursingCategoryAssgnTbl) {
		this.nursingCategoryAssgnTbl = nursingCategoryAssgnTbl;
	}*/
	public MasterCompanyTbl getMasterCompanyTbl() {
		return masterCompanyTbl;
	}
	public void setMasterCompanyTbl(MasterCompanyTbl masterCompanyTbl) {
		this.masterCompanyTbl = masterCompanyTbl;
	}
	public MasterPriorityTbl getMasterPriorityTbl() {
		return masterPriorityTbl;
	}
	public void setMasterPriorityTbl(MasterPriorityTbl masterPriorityTbl) {
		this.masterPriorityTbl = masterPriorityTbl;
	}
	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}
	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}
	public MasterStatusTbl getMasterStatusTbl() {
		return masterStatusTbl;
	}
	public void setMasterStatusTbl(MasterStatusTbl masterStatusTbl) {
		this.masterStatusTbl = masterStatusTbl;
	}
	public MasterWorkOrderNameTbl getMasterWorkOrderNameTbl() {
		return masterWorkOrderNameTbl;
	}
	public void setMasterWorkOrderNameTbl(
			MasterWorkOrderNameTbl masterWorkOrderNameTbl) {
		this.masterWorkOrderNameTbl = masterWorkOrderNameTbl;
	}
	
	public MasterFloorTbl getMasterFloorTbl() {
		return masterFloorTbl;
	}
	public void setMasterFloorTbl(MasterFloorTbl masterFloorTbl) {
		this.masterFloorTbl = masterFloorTbl;
	}
	public MasterBuildingTbl getMasterBuildingTbl() {
		return masterBuildingTbl;
	}
	public void setMasterBuildingTbl(MasterBuildingTbl masterBuildingTbl) {
		this.masterBuildingTbl = masterBuildingTbl;
	}
	public MasterNursingStationTbl getMasterNursingStationTbl() {
		return masterNursingStationTbl;
	}
	public void setMasterNursingStationTbl(
			MasterNursingStationTbl masterNursingStationTbl) {
		this.masterNursingStationTbl = masterNursingStationTbl;
	}
	
	

}
