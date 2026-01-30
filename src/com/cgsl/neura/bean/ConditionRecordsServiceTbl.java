package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * ConditionRecordsServiceTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ConditionRecordsServiceTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer conditionRecordsServiceId;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private MasterAccountKeyTbl masterAccountKeyTbl;
	private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl;
	private MasterPricingTypeTbl masterPricingTypeTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterConditionTypesTbl masterConditionTypesTbl;
	private MasterPayerPlanTbl masterPayerPlanTbl;
	private MasterCategoryTbl masterCategoryTbl;
	private Integer CFrom;
	private Integer CTo;
	private Double price;
	private Double rate;
	private Double rateAmount;
	private Double minAmount;
	private Double baseAmount;

	// Constructors

	/** default constructor */
	public ConditionRecordsServiceTbl() {
	}

	/** minimal constructor */
	public ConditionRecordsServiceTbl(
			MasterPricingTypeTbl masterPricingTypeTbl,
			MasterConditionTypesTbl masterConditionTypesTbl,
			MasterPayerPlanTbl masterPayerPlanTbl) {
		this.masterPricingTypeTbl = masterPricingTypeTbl;
		this.masterConditionTypesTbl = masterConditionTypesTbl;
		this.masterPayerPlanTbl = masterPayerPlanTbl;
	}

	/** full constructor */
	public ConditionRecordsServiceTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			MasterAccountKeyTbl masterAccountKeyTbl,
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl,
			MasterPricingTypeTbl masterPricingTypeTbl,
			MasterDepartmentTbl masterDepartmentTbl,
			MasterConditionTypesTbl masterConditionTypesTbl,
			MasterPayerPlanTbl masterPayerPlanTbl, Integer CFrom, Integer CTo,
			Double price, Double rate, Double rateAmount, Double minAmount,
			Double baseAmount) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.masterAccountKeyTbl = masterAccountKeyTbl;
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
		this.masterPricingTypeTbl = masterPricingTypeTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.masterConditionTypesTbl = masterConditionTypesTbl;
		this.masterPayerPlanTbl = masterPayerPlanTbl;
		this.CFrom = CFrom;
		this.CTo = CTo;
		this.price = price;
		this.rate = rate;
		this.rateAmount = rateAmount;
		this.minAmount = minAmount;
		this.baseAmount = baseAmount;
	}

	// Property accessors

	public Integer getConditionRecordsServiceId() {
		return this.conditionRecordsServiceId;
	}

	public void setConditionRecordsServiceId(Integer conditionRecordsServiceId) {
		this.conditionRecordsServiceId = conditionRecordsServiceId;
	}

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}

	public MasterAccountKeyTbl getMasterAccountKeyTbl() {
		return this.masterAccountKeyTbl;
	}

	public void setMasterAccountKeyTbl(MasterAccountKeyTbl masterAccountKeyTbl) {
		this.masterAccountKeyTbl = masterAccountKeyTbl;
	}

	public MasterServiceMaterialGroupTbl getMasterServiceMaterialGroupTbl() {
		return this.masterServiceMaterialGroupTbl;
	}

	public void setMasterServiceMaterialGroupTbl(
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl) {
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
	}

	public MasterPricingTypeTbl getMasterPricingTypeTbl() {
		return this.masterPricingTypeTbl;
	}

	public void setMasterPricingTypeTbl(
			MasterPricingTypeTbl masterPricingTypeTbl) {
		this.masterPricingTypeTbl = masterPricingTypeTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public MasterConditionTypesTbl getMasterConditionTypesTbl() {
		return this.masterConditionTypesTbl;
	}

	public void setMasterConditionTypesTbl(
			MasterConditionTypesTbl masterConditionTypesTbl) {
		this.masterConditionTypesTbl = masterConditionTypesTbl;
	}

	public MasterPayerPlanTbl getMasterPayerPlanTbl() {
		return this.masterPayerPlanTbl;
	}

	public void setMasterPayerPlanTbl(MasterPayerPlanTbl masterPayerPlanTbl) {
		this.masterPayerPlanTbl = masterPayerPlanTbl;
	}

	public MasterCategoryTbl getMasterCategoryTbl() {
		return masterCategoryTbl;
	}

	public void setMasterCategoryTbl(MasterCategoryTbl masterCategoryTbl) {
		this.masterCategoryTbl = masterCategoryTbl;
	}

	public Integer getCFrom() {
		return this.CFrom;
	}

	public void setCFrom(Integer CFrom) {
		this.CFrom = CFrom;
	}

	public Integer getCTo() {
		return this.CTo;
	}

	public void setCTo(Integer CTo) {
		this.CTo = CTo;
	}

	public Double getPrice() {
		return this.price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Double getRate() {
		return this.rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
	}

	public Double getRateAmount() {
		return this.rateAmount;
	}

	public void setRateAmount(Double rateAmount) {
		this.rateAmount = rateAmount;
	}

	public Double getMinAmount() {
		return this.minAmount;
	}

	public void setMinAmount(Double minAmount) {
		this.minAmount = minAmount;
	}

	public Double getBaseAmount() {
		return this.baseAmount;
	}

	public void setBaseAmount(Double baseAmount) {
		this.baseAmount = baseAmount;
	}

}