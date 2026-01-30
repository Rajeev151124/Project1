package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterMaterialGeneralTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMaterialGeneralTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long materialGeneralId;
	//private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterBuyingGroupTbl masterBuyingGroupTbl;
	private MasterMaterialGroupPackingTbl masterMaterialGroupPackingTbl;
	private MasterVolumeUnitTbl masterVolumeUnitTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterWeightUnitTbl masterWeightUnitTbl;
	private MasterExternalMaterialGroupTbl masterExternalMaterialGroupTbl;
	private Integer weight;
	private Integer volume;
	private String dimension;
	private Byte batchManagement;
	private Integer totalStock;
	private Double totalPrice;
	private Integer storeStockInUnrestricted;
	private Integer storeStockInQuality;
	private Integer storeStockInConsignmentUnrestricted;
	private Integer storeStockInConsignmentQuality;
	private String cssdMaterialType;
	private Integer calories;
	private Integer totalSelfLife;
	private Integer minSelfLife;

	// Property accessors

	public Long getMaterialGeneralId() {
		return this.materialGeneralId;
	}

	public void setMaterialGeneralId(Long materialGeneralId) {
		this.materialGeneralId = materialGeneralId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public MasterBuyingGroupTbl getMasterBuyingGroupTbl() {
		return this.masterBuyingGroupTbl;
	}

	public void setMasterBuyingGroupTbl(
			MasterBuyingGroupTbl masterBuyingGroupTbl) {
		this.masterBuyingGroupTbl = masterBuyingGroupTbl;
	}

	public MasterMaterialGroupPackingTbl getMasterMaterialGroupPackingTbl() {
		return this.masterMaterialGroupPackingTbl;
	}

	public void setMasterMaterialGroupPackingTbl(
			MasterMaterialGroupPackingTbl masterMaterialGroupPackingTbl) {
		this.masterMaterialGroupPackingTbl = masterMaterialGroupPackingTbl;
	}

	public MasterVolumeUnitTbl getMasterVolumeUnitTbl() {
		return this.masterVolumeUnitTbl;
	}

	public void setMasterVolumeUnitTbl(MasterVolumeUnitTbl masterVolumeUnitTbl) {
		this.masterVolumeUnitTbl = masterVolumeUnitTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterWeightUnitTbl getMasterWeightUnitTbl() {
		return this.masterWeightUnitTbl;
	}

	public void setMasterWeightUnitTbl(MasterWeightUnitTbl masterWeightUnitTbl) {
		this.masterWeightUnitTbl = masterWeightUnitTbl;
	}

	public MasterExternalMaterialGroupTbl getMasterExternalMaterialGroupTbl() {
		return this.masterExternalMaterialGroupTbl;
	}

	public void setMasterExternalMaterialGroupTbl(
			MasterExternalMaterialGroupTbl masterExternalMaterialGroupTbl) {
		this.masterExternalMaterialGroupTbl = masterExternalMaterialGroupTbl;
	}

	public Integer getWeight() {
		return this.weight;
	}

	public void setWeight(Integer weight) {
		this.weight = weight;
	}

	public Integer getVolume() {
		return this.volume;
	}

	public void setVolume(Integer volume) {
		this.volume = volume;
	}

	public String getDimension() {
		return this.dimension;
	}

	public void setDimension(String dimension) {
		this.dimension = dimension;
	}

	public Byte getBatchManagement() {
		return this.batchManagement;
	}

	public void setBatchManagement(Byte batchManagement) {
		this.batchManagement = batchManagement;
	}

	public Integer getTotalStock() {
		return this.totalStock;
	}

	public void setTotalStock(Integer totalStock) {
		this.totalStock = totalStock;
	}

	public Double getTotalPrice() {
		return this.totalPrice;
	}

	public void setTotalPrice(Double totalPrice) {
		this.totalPrice = totalPrice;
	}

	public Integer getStoreStockInUnrestricted() {
		return this.storeStockInUnrestricted;
	}

	public void setStoreStockInUnrestricted(Integer storeStockInUnrestricted) {
		this.storeStockInUnrestricted = storeStockInUnrestricted;
	}

	public Integer getStoreStockInQuality() {
		return this.storeStockInQuality;
	}

	public void setStoreStockInQuality(Integer storeStockInQuality) {
		this.storeStockInQuality = storeStockInQuality;
	}

	public Integer getStoreStockInConsignmentUnrestricted() {
		return this.storeStockInConsignmentUnrestricted;
	}

	public void setStoreStockInConsignmentUnrestricted(
			Integer storeStockInConsignmentUnrestricted) {
		this.storeStockInConsignmentUnrestricted = storeStockInConsignmentUnrestricted;
	}

	public Integer getStoreStockInConsignmentQuality() {
		return this.storeStockInConsignmentQuality;
	}

	public void setStoreStockInConsignmentQuality(
			Integer storeStockInConsignmentQuality) {
		this.storeStockInConsignmentQuality = storeStockInConsignmentQuality;
	}

	public String getCssdMaterialType() {
		return this.cssdMaterialType;
	}

	public void setCssdMaterialType(String cssdMaterialType) {
		this.cssdMaterialType = cssdMaterialType;
	}

	public Integer getCalories() {
		return this.calories;
	}

	public void setCalories(Integer calories) {
		this.calories = calories;
	}

	public Integer getTotalSelfLife() {
		return this.totalSelfLife;
	}

	public void setTotalSelfLife(Integer totalSelfLife) {
		this.totalSelfLife = totalSelfLife;
	}

	public Integer getMinSelfLife() {
		return this.minSelfLife;
	}

	public void setMinSelfLife(Integer minSelfLife) {
		this.minSelfLife = minSelfLife;
	}

	/*public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}*/

}