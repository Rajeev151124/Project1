package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterAllergyCategoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAllergyCategoryTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer allergyCategoryId;
	private String allergyCategoryDesc;
	private Set allergyDetailsTbls = new HashSet(0);
	private Set masterAllergyReactionsTbls = new HashSet(0);
	private Set masterAllergenTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterAllergyCategoryTbl() {
	}

	/** full constructor */
	public MasterAllergyCategoryTbl(String allergyCategoryDesc,
			Set allergyDetailsTbls, Set masterAllergyReactionsTbls,
			Set masterAllergenTbls) {
		this.allergyCategoryDesc = allergyCategoryDesc;
		this.allergyDetailsTbls = allergyDetailsTbls;
		this.masterAllergyReactionsTbls = masterAllergyReactionsTbls;
		this.masterAllergenTbls = masterAllergenTbls;
	}

	// Property accessors

	public Integer getAllergyCategoryId() {
		return this.allergyCategoryId;
	}

	public void setAllergyCategoryId(Integer allergyCategoryId) {
		this.allergyCategoryId = allergyCategoryId;
	}

	public String getAllergyCategoryDesc() {
		return this.allergyCategoryDesc;
	}

	public void setAllergyCategoryDesc(String allergyCategoryDesc) {
		this.allergyCategoryDesc = allergyCategoryDesc;
	}

	public Set getAllergyDetailsTbls() {
		return this.allergyDetailsTbls;
	}

	public void setAllergyDetailsTbls(Set allergyDetailsTbls) {
		this.allergyDetailsTbls = allergyDetailsTbls;
	}

	public Set getMasterAllergyReactionsTbls() {
		return this.masterAllergyReactionsTbls;
	}

	public void setMasterAllergyReactionsTbls(Set masterAllergyReactionsTbls) {
		this.masterAllergyReactionsTbls = masterAllergyReactionsTbls;
	}

	public Set getMasterAllergenTbls() {
		return this.masterAllergenTbls;
	}

	public void setMasterAllergenTbls(Set masterAllergenTbls) {
		this.masterAllergenTbls = masterAllergenTbls;
	}

}