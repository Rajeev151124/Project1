package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterMaterialStoreTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMaterialStoreTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long materialStoreId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterStoreTbl masterStoreTbl;
	private String storeMrpIndicator;
	private Integer storeReorderLevel;
	private Integer replenishmentQuality;
	private Integer componentScrap;
	private Integer minimumRemainingSelfLife;
	private Integer totalSelfLife;
	private Integer periodIndicator;
	private Integer maxStock;
	private Integer totalStock;
	private Double totalPrice;
	private Integer storeStockInUnrestricted;
	private Integer storeStockInQuality;
	private Integer storeStockInConsignmentUnrestricted;
	private Integer storeStockInConsignmentQuality;

	// Constructors

	/** default constructor */
	public MasterMaterialStoreTbl() {
	}

	/** full constructor */
	public MasterMaterialStoreTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl,
			MasterLocationTbl masterLocationTbl, MasterStoreTbl masterStoreTbl,
			String storeMrpIndicator, Integer storeReorderLevel,
			Integer replenishmentQuality, Integer componentScrap,
			Integer minimumRemainingSelfLife, Integer totalSelfLife,
			Integer periodIndicator, Integer maxStock, Integer totalStock,
			Double totalPrice, Integer storeStockInUnrestricted,
			Integer storeStockInQuality,
			Integer storeStockInConsignmentUnrestricted,
			Integer storeStockInConsignmentQuality) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterStoreTbl = masterStoreTbl;
		this.storeMrpIndicator = storeMrpIndicator;
		this.storeReorderLevel = storeReorderLevel;
		this.replenishmentQuality = replenishmentQuality;
		this.componentScrap = componentScrap;
		this.minimumRemainingSelfLife = minimumRemainingSelfLife;
		this.totalSelfLife = totalSelfLife;
		this.periodIndicator = periodIndicator;
		this.maxStock = maxStock;
		this.totalStock = totalStock;
		this.totalPrice = totalPrice;
		this.storeStockInUnrestricted = storeStockInUnrestricted;
		this.storeStockInQuality = storeStockInQuality;
		this.storeStockInConsignmentUnrestricted = storeStockInConsignmentUnrestricted;
		this.storeStockInConsignmentQuality = storeStockInConsignmentQuality;
	}

	// Property accessors

	public Long getMaterialStoreId() {
		return this.materialStoreId;
	}

	public void setMaterialStoreId(Long materialStoreId) {
		this.materialStoreId = materialStoreId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	public String getStoreMrpIndicator() {
		return this.storeMrpIndicator;
	}

	public void setStoreMrpIndicator(String storeMrpIndicator) {
		this.storeMrpIndicator = storeMrpIndicator;
	}

	public Integer getStoreReorderLevel() {
		return this.storeReorderLevel;
	}

	public void setStoreReorderLevel(Integer storeReorderLevel) {
		this.storeReorderLevel = storeReorderLevel;
	}

	public Integer getReplenishmentQuality() {
		return this.replenishmentQuality;
	}

	public void setReplenishmentQuality(Integer replenishmentQuality) {
		this.replenishmentQuality = replenishmentQuality;
	}

	public Integer getComponentScrap() {
		return this.componentScrap;
	}

	public void setComponentScrap(Integer componentScrap) {
		this.componentScrap = componentScrap;
	}

	public Integer getMinimumRemainingSelfLife() {
		return this.minimumRemainingSelfLife;
	}

	public void setMinimumRemainingSelfLife(Integer minimumRemainingSelfLife) {
		this.minimumRemainingSelfLife = minimumRemainingSelfLife;
	}

	public Integer getTotalSelfLife() {
		return this.totalSelfLife;
	}

	public void setTotalSelfLife(Integer totalSelfLife) {
		this.totalSelfLife = totalSelfLife;
	}

	public Integer getPeriodIndicator() {
		return this.periodIndicator;
	}

	public void setPeriodIndicator(Integer periodIndicator) {
		this.periodIndicator = periodIndicator;
	}

	public Integer getMaxStock() {
		return this.maxStock;
	}

	public void setMaxStock(Integer maxStock) {
		this.maxStock = maxStock;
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

}