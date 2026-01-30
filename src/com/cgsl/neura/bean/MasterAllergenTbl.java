package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterAllergenTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAllergenTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer allergenId;
	private MasterAllergyCategoryTbl masterAllergyCategoryTbl;
	private String allergenDesc;
	private Set masterAllergyReactionsTbls = new HashSet(0);
	private Set allergyDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterAllergenTbl() {
	}

	/** full constructor */
	public MasterAllergenTbl(MasterAllergyCategoryTbl masterAllergyCategoryTbl,
			String allergenDesc, Set masterAllergyReactionsTbls,
			Set allergyDetailsTbls) {
		this.masterAllergyCategoryTbl = masterAllergyCategoryTbl;
		this.allergenDesc = allergenDesc;
		this.masterAllergyReactionsTbls = masterAllergyReactionsTbls;
		this.allergyDetailsTbls = allergyDetailsTbls;
	}

	// Property accessors

	public Integer getAllergenId() {
		return this.allergenId;
	}

	public void setAllergenId(Integer allergenId) {
		this.allergenId = allergenId;
	}

	public MasterAllergyCategoryTbl getMasterAllergyCategoryTbl() {
		return this.masterAllergyCategoryTbl;
	}

	public void setMasterAllergyCategoryTbl(
			MasterAllergyCategoryTbl masterAllergyCategoryTbl) {
		this.masterAllergyCategoryTbl = masterAllergyCategoryTbl;
	}

	public String getAllergenDesc() {
		return this.allergenDesc;
	}

	public void setAllergenDesc(String allergenDesc) {
		this.allergenDesc = allergenDesc;
	}

	public Set getMasterAllergyReactionsTbls() {
		return this.masterAllergyReactionsTbls;
	}

	public void setMasterAllergyReactionsTbls(Set masterAllergyReactionsTbls) {
		this.masterAllergyReactionsTbls = masterAllergyReactionsTbls;
	}

	public Set getAllergyDetailsTbls() {
		return this.allergyDetailsTbls;
	}

	public void setAllergyDetailsTbls(Set allergyDetailsTbls) {
		this.allergyDetailsTbls = allergyDetailsTbls;
	}

}