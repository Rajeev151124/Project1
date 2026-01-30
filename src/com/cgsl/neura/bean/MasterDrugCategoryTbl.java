package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterDrugCategoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDrugCategoryTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer drugCategoryId;
	private String drugCategoryDesc;
	private Set masterMaterialPharmacyTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterDrugCategoryTbl() {
	}

	/** full constructor */
	public MasterDrugCategoryTbl(String drugCategoryDesc,
			Set masterMaterialPharmacyTbls) {
		this.drugCategoryDesc = drugCategoryDesc;
		this.masterMaterialPharmacyTbls = masterMaterialPharmacyTbls;
	}

	// Property accessors

	public Integer getDrugCategoryId() {
		return this.drugCategoryId;
	}

	public void setDrugCategoryId(Integer drugCategoryId) {
		this.drugCategoryId = drugCategoryId;
	}

	public String getDrugCategoryDesc() {
		return this.drugCategoryDesc;
	}

	public void setDrugCategoryDesc(String drugCategoryDesc) {
		this.drugCategoryDesc = drugCategoryDesc;
	}

	public Set getMasterMaterialPharmacyTbls() {
		return this.masterMaterialPharmacyTbls;
	}

	public void setMasterMaterialPharmacyTbls(Set masterMaterialPharmacyTbls) {
		this.masterMaterialPharmacyTbls = masterMaterialPharmacyTbls;
	}

}