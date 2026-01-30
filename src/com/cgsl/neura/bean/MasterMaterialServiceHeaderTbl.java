package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterMaterialServiceHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMaterialServiceHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer materialServiceId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterOrderUnitTbl masterOrderUnitTbl;
	private MasterValuationClassTbl masterValuationClassTbl;
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterStoreTbl masterStoreTbl;
	private MasterServiceMaterialTypeTbl masterServiceMaterialTypeTbl;
	private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterBaseUnitTbl masterBaseUnitTbl;
	private String materialServiceDesc;
	private String priceControl;
	private Double movingPrice;
	private Double standaredPrice;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Set masterMaterialPharmacyMoleculeTbls = new HashSet(0);
	private Set conditionRecordsServiceTbls = new HashSet(0);
	private Set masterMaterialPharmacyTbls = new HashSet(0);
	private Set masterMaterialMrpTbls = new HashSet(0);
	private Set masterTestgroupTbls = new HashSet(0);
	private Set masterDietItemTbls = new HashSet(0);
	private Set masterCssdsetTbls = new HashSet(0);
	private Set masterMaterialServiceRadiologyTbls = new HashSet(0);
	private Set masterMaterialStoreTbls = new HashSet(0);
	private Set masterTestTbls = new HashSet(0);
	private Set episodeServiceRenderedTbls = new HashSet(0);
	private Set masterMaterialGeneralTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterMaterialServiceHeaderTbl() {
	}

	/** minimal constructor */
	public MasterMaterialServiceHeaderTbl(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	/** full constructor */
	public MasterMaterialServiceHeaderTbl(
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterOrderUnitTbl masterOrderUnitTbl,
			MasterValuationClassTbl masterValuationClassTbl,
			MasterProfitCenterTbl masterProfitCenterTbl,
			MasterLocationTbl masterLocationTbl, MasterStoreTbl masterStoreTbl,
			MasterServiceMaterialTypeTbl masterServiceMaterialTypeTbl,
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl,
			MasterDepartmentTbl masterDepartmentTbl,
			MasterBaseUnitTbl masterBaseUnitTbl, String materialServiceDesc,
			String priceControl, Double movingPrice, Double standaredPrice,
			String generatedBy, Date generatedDate, Date generatedTime,
			Set masterMaterialPharmacyMoleculeTbls,
			Set conditionRecordsServiceTbls, Set masterMaterialPharmacyTbls,
			Set masterMaterialMrpTbls, Set masterTestgroupTbls,
			Set masterDietItemTbls, Set masterCssdsetTbls,
			Set masterMaterialServiceRadiologyTbls,
			Set masterMaterialStoreTbls, Set masterTestTbls,
			Set episodeServiceRenderedTbls, Set masterMaterialGeneralTbls) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterOrderUnitTbl = masterOrderUnitTbl;
		this.masterValuationClassTbl = masterValuationClassTbl;
		this.masterProfitCenterTbl = masterProfitCenterTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterStoreTbl = masterStoreTbl;
		this.masterServiceMaterialTypeTbl = masterServiceMaterialTypeTbl;
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.masterBaseUnitTbl = masterBaseUnitTbl;
		this.materialServiceDesc = materialServiceDesc;
		this.priceControl = priceControl;
		this.movingPrice = movingPrice;
		this.standaredPrice = standaredPrice;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.masterMaterialPharmacyMoleculeTbls = masterMaterialPharmacyMoleculeTbls;
		this.conditionRecordsServiceTbls = conditionRecordsServiceTbls;
		this.masterMaterialPharmacyTbls = masterMaterialPharmacyTbls;
		this.masterMaterialMrpTbls = masterMaterialMrpTbls;
		this.masterTestgroupTbls = masterTestgroupTbls;
		this.masterDietItemTbls = masterDietItemTbls;
		this.masterCssdsetTbls = masterCssdsetTbls;
		this.masterMaterialServiceRadiologyTbls = masterMaterialServiceRadiologyTbls;
		this.masterMaterialStoreTbls = masterMaterialStoreTbls;
		this.masterTestTbls = masterTestTbls;
		this.episodeServiceRenderedTbls = episodeServiceRenderedTbls;
		this.masterMaterialGeneralTbls = masterMaterialGeneralTbls;
	}

	// Property accessors

	public Integer getMaterialServiceId() {
		return this.materialServiceId;
	}

	public void setMaterialServiceId(Integer materialServiceId) {
		this.materialServiceId = materialServiceId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterOrderUnitTbl getMasterOrderUnitTbl() {
		return this.masterOrderUnitTbl;
	}

	public void setMasterOrderUnitTbl(MasterOrderUnitTbl masterOrderUnitTbl) {
		this.masterOrderUnitTbl = masterOrderUnitTbl;
	}

	public MasterValuationClassTbl getMasterValuationClassTbl() {
		return this.masterValuationClassTbl;
	}

	public void setMasterValuationClassTbl(
			MasterValuationClassTbl masterValuationClassTbl) {
		this.masterValuationClassTbl = masterValuationClassTbl;
	}

	public MasterProfitCenterTbl getMasterProfitCenterTbl() {
		return this.masterProfitCenterTbl;
	}

	public void setMasterProfitCenterTbl(
			MasterProfitCenterTbl masterProfitCenterTbl) {
		this.masterProfitCenterTbl = masterProfitCenterTbl;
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

	public MasterServiceMaterialTypeTbl getMasterServiceMaterialTypeTbl() {
		return this.masterServiceMaterialTypeTbl;
	}

	public void setMasterServiceMaterialTypeTbl(
			MasterServiceMaterialTypeTbl masterServiceMaterialTypeTbl) {
		this.masterServiceMaterialTypeTbl = masterServiceMaterialTypeTbl;
	}

	public MasterServiceMaterialGroupTbl getMasterServiceMaterialGroupTbl() {
		return this.masterServiceMaterialGroupTbl;
	}

	public void setMasterServiceMaterialGroupTbl(
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl) {
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public MasterBaseUnitTbl getMasterBaseUnitTbl() {
		return this.masterBaseUnitTbl;
	}

	public void setMasterBaseUnitTbl(MasterBaseUnitTbl masterBaseUnitTbl) {
		this.masterBaseUnitTbl = masterBaseUnitTbl;
	}

	public String getMaterialServiceDesc() {
		return this.materialServiceDesc;
	}

	public void setMaterialServiceDesc(String materialServiceDesc) {
		this.materialServiceDesc = materialServiceDesc;
	}

	public String getPriceControl() {
		return this.priceControl;
	}

	public void setPriceControl(String priceControl) {
		this.priceControl = priceControl;
	}

	public Double getMovingPrice() {
		return this.movingPrice;
	}

	public void setMovingPrice(Double movingPrice) {
		this.movingPrice = movingPrice;
	}

	public Double getStandaredPrice() {
		return this.standaredPrice;
	}

	public void setStandaredPrice(Double standaredPrice) {
		this.standaredPrice = standaredPrice;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Set getMasterMaterialPharmacyMoleculeTbls() {
		return this.masterMaterialPharmacyMoleculeTbls;
	}

	public void setMasterMaterialPharmacyMoleculeTbls(
			Set masterMaterialPharmacyMoleculeTbls) {
		this.masterMaterialPharmacyMoleculeTbls = masterMaterialPharmacyMoleculeTbls;
	}

	public Set getConditionRecordsServiceTbls() {
		return this.conditionRecordsServiceTbls;
	}

	public void setConditionRecordsServiceTbls(Set conditionRecordsServiceTbls) {
		this.conditionRecordsServiceTbls = conditionRecordsServiceTbls;
	}

	public Set getMasterMaterialPharmacyTbls() {
		return this.masterMaterialPharmacyTbls;
	}

	public void setMasterMaterialPharmacyTbls(Set masterMaterialPharmacyTbls) {
		this.masterMaterialPharmacyTbls = masterMaterialPharmacyTbls;
	}

	public Set getMasterMaterialMrpTbls() {
		return this.masterMaterialMrpTbls;
	}

	public void setMasterMaterialMrpTbls(Set masterMaterialMrpTbls) {
		this.masterMaterialMrpTbls = masterMaterialMrpTbls;
	}

	public Set getMasterTestgroupTbls() {
		return this.masterTestgroupTbls;
	}

	public void setMasterTestgroupTbls(Set masterTestgroupTbls) {
		this.masterTestgroupTbls = masterTestgroupTbls;
	}

	public Set getMasterDietItemTbls() {
		return this.masterDietItemTbls;
	}

	public void setMasterDietItemTbls(Set masterDietItemTbls) {
		this.masterDietItemTbls = masterDietItemTbls;
	}

	public Set getMasterCssdsetTbls() {
		return this.masterCssdsetTbls;
	}

	public void setMasterCssdsetTbls(Set masterCssdsetTbls) {
		this.masterCssdsetTbls = masterCssdsetTbls;
	}

	public Set getMasterMaterialServiceRadiologyTbls() {
		return this.masterMaterialServiceRadiologyTbls;
	}

	public void setMasterMaterialServiceRadiologyTbls(
			Set masterMaterialServiceRadiologyTbls) {
		this.masterMaterialServiceRadiologyTbls = masterMaterialServiceRadiologyTbls;
	}

	public Set getMasterMaterialStoreTbls() {
		return this.masterMaterialStoreTbls;
	}

	public void setMasterMaterialStoreTbls(Set masterMaterialStoreTbls) {
		this.masterMaterialStoreTbls = masterMaterialStoreTbls;
	}

	public Set getMasterTestTbls() {
		return this.masterTestTbls;
	}

	public void setMasterTestTbls(Set masterTestTbls) {
		this.masterTestTbls = masterTestTbls;
	}

	public Set getEpisodeServiceRenderedTbls() {
		return this.episodeServiceRenderedTbls;
	}

	public void setEpisodeServiceRenderedTbls(Set episodeServiceRenderedTbls) {
		this.episodeServiceRenderedTbls = episodeServiceRenderedTbls;
	}

	public Set getMasterMaterialGeneralTbls() {
		return this.masterMaterialGeneralTbls;
	}

	public void setMasterMaterialGeneralTbls(Set masterMaterialGeneralTbls) {
		this.masterMaterialGeneralTbls = masterMaterialGeneralTbls;
	}

}