package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterMaterialMrpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMaterialMrpTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long materialServiceMrpId;
	private MasterAbcIndicatorTbl masterAbcIndicatorTbl;
	private MasterMrpTypeTbl masterMrpTypeTbl;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private MasterAvailabilityCheckTbl masterAvailabilityCheckTbl;
	private MasterLotsizeTbl masterLotsizeTbl;
	private MasterLocationTbl masterLocationTbl;
	private EmpDetailsTbl empDetailsTbl;
	private Integer maxStockLevel;
	private Integer minLotSize;
	private Integer maxLotSize;
	private Integer roundingValue;
	private Integer safetyStock;
	private Integer grProcessingTime;
	private Integer plannedDeliveryTime;
	private Integer purchaseProcessingTime;
	private Integer recorderPoint;

	// Constructors

	/** default constructor */
	public MasterMaterialMrpTbl() {
	}

	/** full constructor */
	public MasterMaterialMrpTbl(MasterAbcIndicatorTbl masterAbcIndicatorTbl,
			MasterMrpTypeTbl masterMrpTypeTbl,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			MasterAvailabilityCheckTbl masterAvailabilityCheckTbl,
			MasterLotsizeTbl masterLotsizeTbl,
			MasterLocationTbl masterLocationTbl, EmpDetailsTbl empDetailsTbl,
			Integer maxStockLevel, Integer minLotSize, Integer maxLotSize,
			Integer roundingValue, Integer safetyStock,
			Integer grProcessingTime, Integer plannedDeliveryTime,
			Integer purchaseProcessingTime, Integer recorderPoint) {
		this.masterAbcIndicatorTbl = masterAbcIndicatorTbl;
		this.masterMrpTypeTbl = masterMrpTypeTbl;
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.masterAvailabilityCheckTbl = masterAvailabilityCheckTbl;
		this.masterLotsizeTbl = masterLotsizeTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.empDetailsTbl = empDetailsTbl;
		this.maxStockLevel = maxStockLevel;
		this.minLotSize = minLotSize;
		this.maxLotSize = maxLotSize;
		this.roundingValue = roundingValue;
		this.safetyStock = safetyStock;
		this.grProcessingTime = grProcessingTime;
		this.plannedDeliveryTime = plannedDeliveryTime;
		this.purchaseProcessingTime = purchaseProcessingTime;
		this.recorderPoint = recorderPoint;
	}

	// Property accessors

	public Long getMaterialServiceMrpId() {
		return this.materialServiceMrpId;
	}

	public void setMaterialServiceMrpId(Long materialServiceMrpId) {
		this.materialServiceMrpId = materialServiceMrpId;
	}

	public MasterAbcIndicatorTbl getMasterAbcIndicatorTbl() {
		return this.masterAbcIndicatorTbl;
	}

	public void setMasterAbcIndicatorTbl(
			MasterAbcIndicatorTbl masterAbcIndicatorTbl) {
		this.masterAbcIndicatorTbl = masterAbcIndicatorTbl;
	}

	public MasterMrpTypeTbl getMasterMrpTypeTbl() {
		return this.masterMrpTypeTbl;
	}

	public void setMasterMrpTypeTbl(MasterMrpTypeTbl masterMrpTypeTbl) {
		this.masterMrpTypeTbl = masterMrpTypeTbl;
	}

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}

	public MasterAvailabilityCheckTbl getMasterAvailabilityCheckTbl() {
		return this.masterAvailabilityCheckTbl;
	}

	public void setMasterAvailabilityCheckTbl(
			MasterAvailabilityCheckTbl masterAvailabilityCheckTbl) {
		this.masterAvailabilityCheckTbl = masterAvailabilityCheckTbl;
	}

	public MasterLotsizeTbl getMasterLotsizeTbl() {
		return this.masterLotsizeTbl;
	}

	public void setMasterLotsizeTbl(MasterLotsizeTbl masterLotsizeTbl) {
		this.masterLotsizeTbl = masterLotsizeTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public Integer getMaxStockLevel() {
		return this.maxStockLevel;
	}

	public void setMaxStockLevel(Integer maxStockLevel) {
		this.maxStockLevel = maxStockLevel;
	}

	public Integer getMinLotSize() {
		return this.minLotSize;
	}

	public void setMinLotSize(Integer minLotSize) {
		this.minLotSize = minLotSize;
	}

	public Integer getMaxLotSize() {
		return this.maxLotSize;
	}

	public void setMaxLotSize(Integer maxLotSize) {
		this.maxLotSize = maxLotSize;
	}

	public Integer getRoundingValue() {
		return this.roundingValue;
	}

	public void setRoundingValue(Integer roundingValue) {
		this.roundingValue = roundingValue;
	}

	public Integer getSafetyStock() {
		return this.safetyStock;
	}

	public void setSafetyStock(Integer safetyStock) {
		this.safetyStock = safetyStock;
	}

	public Integer getGrProcessingTime() {
		return this.grProcessingTime;
	}

	public void setGrProcessingTime(Integer grProcessingTime) {
		this.grProcessingTime = grProcessingTime;
	}

	public Integer getPlannedDeliveryTime() {
		return this.plannedDeliveryTime;
	}

	public void setPlannedDeliveryTime(Integer plannedDeliveryTime) {
		this.plannedDeliveryTime = plannedDeliveryTime;
	}

	public Integer getPurchaseProcessingTime() {
		return this.purchaseProcessingTime;
	}

	public void setPurchaseProcessingTime(Integer purchaseProcessingTime) {
		this.purchaseProcessingTime = purchaseProcessingTime;
	}

	public Integer getRecorderPoint() {
		return this.recorderPoint;
	}

	public void setRecorderPoint(Integer recorderPoint) {
		this.recorderPoint = recorderPoint;
	}

}