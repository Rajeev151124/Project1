package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterMaterialPharmacyTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMaterialPharmacyTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private static final long serialVersionUID = 1L;
	private Long materialPharmacyId;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterDrugCategoryTbl masterDrugCategoryTbl;
	private String manufacturerName;
	private String manufacturerPrefix;
	private String scheduled;
	private String dosage;
	private String drugName;
	private boolean adult;
	private boolean paediatric;
	private Long brandId;
	private Long genericId;


	// Property accessors

	public Long getMaterialPharmacyId() {
		return this.materialPharmacyId;
	}

	public void setMaterialPharmacyId(Long materialPharmacyId) {
		this.materialPharmacyId = materialPharmacyId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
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

	public MasterDrugCategoryTbl getMasterDrugCategoryTbl() {
		return this.masterDrugCategoryTbl;
	}

	public void setMasterDrugCategoryTbl(
			MasterDrugCategoryTbl masterDrugCategoryTbl) {
		this.masterDrugCategoryTbl = masterDrugCategoryTbl;
	}
	
	public String getManufacturerName() {
		return this.manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	public String getManufacturerPrefix() {
		return this.manufacturerPrefix;
	}

	public void setManufacturerPrefix(String manufacturerPrefix) {
		this.manufacturerPrefix = manufacturerPrefix;
	}

	public String getScheduled() {
		return this.scheduled;
	}

	public void setScheduled(String scheduled) {
		this.scheduled = scheduled;
	}

	public String getDosage() {
		return this.dosage;
	}

	public void setDosage(String dosage) {
		this.dosage = dosage;
	}

	public String getDrugName() {
		return this.drugName;
	}

	public void setDrugName(String drugName) {
		this.drugName = drugName;
	}

	public boolean isAdult() {
		return adult;
	}

	public void setAdult(boolean adult) {
		this.adult = adult;
	}

	public boolean isPaediatric() {
		return paediatric;
	}

	public void setPaediatric(boolean paediatric) {
		this.paediatric = paediatric;
	}

	public Long getBrandId() {
		return brandId;
	}

	public void setBrandId(Long brandId) {
		this.brandId = brandId;
	}

	public Long getGenericId() {
		return genericId;
	}

	public void setGenericId(Long genericId) {
		this.genericId = genericId;
	}

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}
	
}