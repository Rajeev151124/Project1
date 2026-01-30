package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * EquipmentDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class EquipmentDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String equipmentId;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterAbcIndicatorTbl masterAbcIndicatorTbl;
	private MasterEquipmentTypeTbl masterEquipmentTypeTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterUomTbl masterUomTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterActivityAreaTbl masterActivityAreaTbl;
	private String equipmentDesc;
	private Integer weight;
	private String size;
	private String inventoryNo;
	private Integer acquisitionValue;
	private Date acquisitionDate;
	private String manufacturerBy;
	private String modelNo;
	private Byte warranty;
	private Date fromDate;
	private Date toDate;
	private Integer depreciationRates;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;	
	private Set nursingIntraOpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public EquipmentDetailsTbl() {
	}

	/** full constructor */
	public EquipmentDetailsTbl(MasterCostCenterTbl masterCostCenterTbl,
			MasterAbcIndicatorTbl masterAbcIndicatorTbl,
			MasterEquipmentTypeTbl masterEquipmentTypeTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterUomTbl masterUomTbl, MasterLocationTbl masterLocationTbl,
			MasterDepartmentTbl masterDepartmentTbl,
			MasterActivityAreaTbl masterActivityAreaTbl, String equipmentDesc,
			Integer weight, String size, String inventoryNo,
			Integer acquisitionValue, Date acquisitionDate,
			String manufacturerBy, String modelNo, Byte warranty,
			Date fromDate, Date toDate, Date generatedDate, String generatedBy,
			Date generatedTime, Integer depreciationRates,
			Set nursingIntraOpTbls) {
		this.masterCostCenterTbl = masterCostCenterTbl;
		this.masterAbcIndicatorTbl = masterAbcIndicatorTbl;
		this.masterEquipmentTypeTbl = masterEquipmentTypeTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterUomTbl = masterUomTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.masterActivityAreaTbl = masterActivityAreaTbl;
		this.equipmentDesc = equipmentDesc;
		this.weight = weight;
		this.size = size;
		this.inventoryNo = inventoryNo;
		this.acquisitionValue = acquisitionValue;
		this.acquisitionDate = acquisitionDate;
		this.manufacturerBy = manufacturerBy;
		this.modelNo = modelNo;
		this.warranty = warranty;
		this.fromDate = fromDate;
		this.toDate = toDate;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
		this.depreciationRates = depreciationRates;
		this.nursingIntraOpTbls = nursingIntraOpTbls;
	}

	// Property accessors

	public String getEquipmentId() {
		return this.equipmentId;
	}

	public void setEquipmentId(String equipmentId) {
		this.equipmentId = equipmentId;
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

	public MasterAbcIndicatorTbl getMasterAbcIndicatorTbl() {
		return this.masterAbcIndicatorTbl;
	}

	public void setMasterAbcIndicatorTbl(
			MasterAbcIndicatorTbl masterAbcIndicatorTbl) {
		this.masterAbcIndicatorTbl = masterAbcIndicatorTbl;
	}

	public MasterEquipmentTypeTbl getMasterEquipmentTypeTbl() {
		return this.masterEquipmentTypeTbl;
	}

	public void setMasterEquipmentTypeTbl(
			MasterEquipmentTypeTbl masterEquipmentTypeTbl) {
		this.masterEquipmentTypeTbl = masterEquipmentTypeTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterUomTbl getMasterUomTbl() {
		return this.masterUomTbl;
	}

	public void setMasterUomTbl(MasterUomTbl masterUomTbl) {
		this.masterUomTbl = masterUomTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public MasterActivityAreaTbl getMasterActivityAreaTbl() {
		return this.masterActivityAreaTbl;
	}

	public void setMasterActivityAreaTbl(
			MasterActivityAreaTbl masterActivityAreaTbl) {
		this.masterActivityAreaTbl = masterActivityAreaTbl;
	}

	public String getEquipmentDesc() {
		return this.equipmentDesc;
	}

	public void setEquipmentDesc(String equipmentDesc) {
		this.equipmentDesc = equipmentDesc;
	}

	public Integer getWeight() {
		return this.weight;
	}

	public void setWeight(Integer weight) {
		this.weight = weight;
	}

	public String getSize() {
		return this.size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public String getInventoryNo() {
		return this.inventoryNo;
	}

	public void setInventoryNo(String inventoryNo) {
		this.inventoryNo = inventoryNo;
	}

	public Integer getAcquisitionValue() {
		return this.acquisitionValue;
	}

	public void setAcquisitionValue(Integer acquisitionValue) {
		this.acquisitionValue = acquisitionValue;
	}

	public Date getAcquisitionDate() {
		return this.acquisitionDate;
	}

	public void setAcquisitionDate(Date acquisitionDate) {
		this.acquisitionDate = acquisitionDate;
	}

	public String getManufacturerBy() {
		return this.manufacturerBy;
	}

	public void setManufacturerBy(String manufacturerBy) {
		this.manufacturerBy = manufacturerBy;
	}

	public String getModelNo() {
		return this.modelNo;
	}

	public void setModelNo(String modelNo) {
		this.modelNo = modelNo;
	}

	public Byte getWarranty() {
		return this.warranty;
	}

	public void setWarranty(Byte warranty) {
		this.warranty = warranty;
	}

	public Date getFromDate() {
		return this.fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return this.toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	
	public Integer getDepreciationRates() {
		return this.depreciationRates;
	}

	public void setDepreciationRates(Integer depreciationRates) {
		this.depreciationRates = depreciationRates;
	}

	public Set getNursingIntraOpTbls() {
		return this.nursingIntraOpTbls;
	}

	public void setNursingIntraOpTbls(Set nursingIntraOpTbls) {
		this.nursingIntraOpTbls = nursingIntraOpTbls;
	}

}