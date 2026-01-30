package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * ConditionRecordsPurchaseTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ConditionRecordsPurchaseTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer conditionRecordsPurchaseId;
	private MasterConditionTypesTbl masterConditionTypesTbl;
	private MasterPricingTypeTbl masterPricingTypeTbl;
	private MasterPayerPlanTbl masterPayerPlanTbl;
	private Integer CFrom;
	private Integer CTo;

	// Constructors

	/** default constructor */
	public ConditionRecordsPurchaseTbl() {
	}

	/** minimal constructor */
	public ConditionRecordsPurchaseTbl(
			MasterConditionTypesTbl masterConditionTypesTbl,
			MasterPricingTypeTbl masterPricingTypeTbl,
			MasterPayerPlanTbl masterPayerPlanTbl) {
		this.masterConditionTypesTbl = masterConditionTypesTbl;
		this.masterPricingTypeTbl = masterPricingTypeTbl;
		this.masterPayerPlanTbl = masterPayerPlanTbl;
	}

	/** full constructor */
	public ConditionRecordsPurchaseTbl(
			MasterConditionTypesTbl masterConditionTypesTbl,
			MasterPricingTypeTbl masterPricingTypeTbl,
			MasterPayerPlanTbl masterPayerPlanTbl, Integer CFrom, Integer CTo) {
		this.masterConditionTypesTbl = masterConditionTypesTbl;
		this.masterPricingTypeTbl = masterPricingTypeTbl;
		this.masterPayerPlanTbl = masterPayerPlanTbl;
		this.CFrom = CFrom;
		this.CTo = CTo;
	}

	// Property accessors

	public Integer getConditionRecordsPurchaseId() {
		return this.conditionRecordsPurchaseId;
	}

	public void setConditionRecordsPurchaseId(Integer conditionRecordsPurchaseId) {
		this.conditionRecordsPurchaseId = conditionRecordsPurchaseId;
	}

	public MasterConditionTypesTbl getMasterConditionTypesTbl() {
		return this.masterConditionTypesTbl;
	}

	public void setMasterConditionTypesTbl(
			MasterConditionTypesTbl masterConditionTypesTbl) {
		this.masterConditionTypesTbl = masterConditionTypesTbl;
	}

	public MasterPricingTypeTbl getMasterPricingTypeTbl() {
		return this.masterPricingTypeTbl;
	}

	public void setMasterPricingTypeTbl(
			MasterPricingTypeTbl masterPricingTypeTbl) {
		this.masterPricingTypeTbl = masterPricingTypeTbl;
	}

	public MasterPayerPlanTbl getMasterPayerPlanTbl() {
		return this.masterPayerPlanTbl;
	}

	public void setMasterPayerPlanTbl(MasterPayerPlanTbl masterPayerPlanTbl) {
		this.masterPayerPlanTbl = masterPayerPlanTbl;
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

}