package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterPricingTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPricingTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer pricingTypeId;
	private String pricingTypeDesc;
	private Integer accountKeyId;
	private Set masterConditionTypesTbls = new HashSet(0);
	private Set conditionRecordsPurchaseTbls = new HashSet(0);
	private Set conditionRecordsServiceTbls = new HashSet(0);
	private Set masterPayerPlanTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterPricingTypeTbl() {
	}

	/** full constructor */
	public MasterPricingTypeTbl(String pricingTypeDesc, Integer accountKeyId,
			Set masterConditionTypesTbls, Set conditionRecordsPurchaseTbls,
			Set conditionRecordsServiceTbls, Set masterPayerPlanTbls) {
		this.pricingTypeDesc = pricingTypeDesc;
		this.accountKeyId = accountKeyId;
		this.masterConditionTypesTbls = masterConditionTypesTbls;
		this.conditionRecordsPurchaseTbls = conditionRecordsPurchaseTbls;
		this.conditionRecordsServiceTbls = conditionRecordsServiceTbls;
		this.masterPayerPlanTbls = masterPayerPlanTbls;
	}

	// Property accessors

	public Integer getPricingTypeId() {
		return this.pricingTypeId;
	}

	public void setPricingTypeId(Integer pricingTypeId) {
		this.pricingTypeId = pricingTypeId;
	}

	public String getPricingTypeDesc() {
		return this.pricingTypeDesc;
	}

	public void setPricingTypeDesc(String pricingTypeDesc) {
		this.pricingTypeDesc = pricingTypeDesc;
	}

	public Integer getAccountKeyId() {
		return this.accountKeyId;
	}

	public void setAccountKeyId(Integer accountKeyId) {
		this.accountKeyId = accountKeyId;
	}

	public Set getMasterConditionTypesTbls() {
		return this.masterConditionTypesTbls;
	}

	public void setMasterConditionTypesTbls(Set masterConditionTypesTbls) {
		this.masterConditionTypesTbls = masterConditionTypesTbls;
	}

	public Set getConditionRecordsPurchaseTbls() {
		return this.conditionRecordsPurchaseTbls;
	}

	public void setConditionRecordsPurchaseTbls(Set conditionRecordsPurchaseTbls) {
		this.conditionRecordsPurchaseTbls = conditionRecordsPurchaseTbls;
	}

	public Set getConditionRecordsServiceTbls() {
		return this.conditionRecordsServiceTbls;
	}

	public void setConditionRecordsServiceTbls(Set conditionRecordsServiceTbls) {
		this.conditionRecordsServiceTbls = conditionRecordsServiceTbls;
	}

	public Set getMasterPayerPlanTbls() {
		return this.masterPayerPlanTbls;
	}

	public void setMasterPayerPlanTbls(Set masterPayerPlanTbls) {
		this.masterPayerPlanTbls = masterPayerPlanTbls;
	}

}