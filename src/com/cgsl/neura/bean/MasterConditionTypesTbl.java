package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterConditionTypesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterConditionTypesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer conditionTypesId;
	private MasterPricingTypeTbl masterPricingTypeTbl;
	private String conditionTypesName;
	private Set conditionRecordsPurchaseTbls = new HashSet(0);
	private Set conditionRecordsServiceTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterConditionTypesTbl() {
	}

	/** full constructor */
	public MasterConditionTypesTbl(MasterPricingTypeTbl masterPricingTypeTbl,
			String conditionTypesName, Set conditionRecordsPurchaseTbls,
			Set conditionRecordsServiceTbls) {
		this.masterPricingTypeTbl = masterPricingTypeTbl;
		this.conditionTypesName = conditionTypesName;
		this.conditionRecordsPurchaseTbls = conditionRecordsPurchaseTbls;
		this.conditionRecordsServiceTbls = conditionRecordsServiceTbls;
	}

	// Property accessors

	public Integer getConditionTypesId() {
		return this.conditionTypesId;
	}

	public void setConditionTypesId(Integer conditionTypesId) {
		this.conditionTypesId = conditionTypesId;
	}

	public MasterPricingTypeTbl getMasterPricingTypeTbl() {
		return this.masterPricingTypeTbl;
	}

	public void setMasterPricingTypeTbl(
			MasterPricingTypeTbl masterPricingTypeTbl) {
		this.masterPricingTypeTbl = masterPricingTypeTbl;
	}

	public String getConditionTypesName() {
		return this.conditionTypesName;
	}

	public void setConditionTypesName(String conditionTypesName) {
		this.conditionTypesName = conditionTypesName;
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

}