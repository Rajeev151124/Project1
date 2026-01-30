package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterPayerPlanTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPayerPlanTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer payerPlanId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterVendorTbl masterVendorTbl;
	private MasterPricingTypeTbl masterPricingTypeTbl;
	private MasterCustomerTbl masterCustomerTbl;
	private MasterCustomerGroupTbl masterCustomerGroupTbl;
	private MasterPurchaseUnitTbl masterPurchaseUnitTbl;
	private String payerPlan;
	private Date validFrom;
	private Date validTo;
	private String generatedBy;
	private Set episodePayerPlanTbls = new HashSet(0);
	private Set episodeServiceRenderedTbls = new HashSet(0);
	private Set dietServicePlanMaterialTbls = new HashSet(0);
	private Set conditionRecordsServiceTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterPayerPlanTbl() {
	}

	/** full constructor */
	public MasterPayerPlanTbl(MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl,
			MasterVendorTbl masterVendorTbl,
			MasterPricingTypeTbl masterPricingTypeTbl,
			MasterCustomerTbl masterCustomerTbl,
			MasterCustomerGroupTbl masterCustomerGroupTbl,
			MasterPurchaseUnitTbl masterPurchaseUnitTbl, String payerPlan,
			Date validFrom, Date validTo, Set episodePayerPlanTbls,
			Set episodeServiceRenderedTbls, Set dietServicePlanMaterialTbls,
			Set conditionRecordsServiceTbls) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterVendorTbl = masterVendorTbl;
		this.masterPricingTypeTbl = masterPricingTypeTbl;
		this.masterCustomerTbl = masterCustomerTbl;
		this.masterCustomerGroupTbl = masterCustomerGroupTbl;
		this.masterPurchaseUnitTbl = masterPurchaseUnitTbl;
		this.payerPlan = payerPlan;
		this.validFrom = validFrom;
		this.validTo = validTo;
		this.episodePayerPlanTbls = episodePayerPlanTbls;
		this.episodeServiceRenderedTbls = episodeServiceRenderedTbls;
		this.dietServicePlanMaterialTbls = dietServicePlanMaterialTbls;
		this.conditionRecordsServiceTbls = conditionRecordsServiceTbls;
	}

	// Property accessors

	public Integer getPayerPlanId() {
		return this.payerPlanId;
	}

	public void setPayerPlanId(Integer payerPlanId) {
		this.payerPlanId = payerPlanId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterVendorTbl getMasterVendorTbl() {
		return this.masterVendorTbl;
	}

	public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
		this.masterVendorTbl = masterVendorTbl;
	}

	public MasterPricingTypeTbl getMasterPricingTypeTbl() {
		return this.masterPricingTypeTbl;
	}

	public void setMasterPricingTypeTbl(
			MasterPricingTypeTbl masterPricingTypeTbl) {
		this.masterPricingTypeTbl = masterPricingTypeTbl;
	}

	public MasterCustomerTbl getMasterCustomerTbl() {
		return this.masterCustomerTbl;
	}

	public void setMasterCustomerTbl(MasterCustomerTbl masterCustomerTbl) {
		this.masterCustomerTbl = masterCustomerTbl;
	}

	public MasterCustomerGroupTbl getMasterCustomerGroupTbl() {
		return this.masterCustomerGroupTbl;
	}

	public void setMasterCustomerGroupTbl(
			MasterCustomerGroupTbl masterCustomerGroupTbl) {
		this.masterCustomerGroupTbl = masterCustomerGroupTbl;
	}

	public MasterPurchaseUnitTbl getMasterPurchaseUnitTbl() {
		return this.masterPurchaseUnitTbl;
	}

	public void setMasterPurchaseUnitTbl(
			MasterPurchaseUnitTbl masterPurchaseUnitTbl) {
		this.masterPurchaseUnitTbl = masterPurchaseUnitTbl;
	}

	public String getPayerPlan() {
		return this.payerPlan;
	}

	public void setPayerPlan(String payerPlan) {
		this.payerPlan = payerPlan;
	}

	public Date getValidFrom() {
		return this.validFrom;
	}

	public void setValidFrom(Date validFrom) {
		this.validFrom = validFrom;
	}

	public Date getValidTo() {
		return this.validTo;
	}

	public void setValidTo(Date validTo) {
		this.validTo = validTo;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Set getEpisodePayerPlanTbls() {
		return this.episodePayerPlanTbls;
	}

	public void setEpisodePayerPlanTbls(Set episodePayerPlanTbls) {
		this.episodePayerPlanTbls = episodePayerPlanTbls;
	}

	public Set getEpisodeServiceRenderedTbls() {
		return this.episodeServiceRenderedTbls;
	}

	public void setEpisodeServiceRenderedTbls(Set episodeServiceRenderedTbls) {
		this.episodeServiceRenderedTbls = episodeServiceRenderedTbls;
	}

	public Set getDietServicePlanMaterialTbls() {
		return this.dietServicePlanMaterialTbls;
	}

	public void setDietServicePlanMaterialTbls(Set dietServicePlanMaterialTbls) {
		this.dietServicePlanMaterialTbls = dietServicePlanMaterialTbls;
	}

	public Set getConditionRecordsServiceTbls() {
		return this.conditionRecordsServiceTbls;
	}

	public void setConditionRecordsServiceTbls(Set conditionRecordsServiceTbls) {
		this.conditionRecordsServiceTbls = conditionRecordsServiceTbls;
	}

}