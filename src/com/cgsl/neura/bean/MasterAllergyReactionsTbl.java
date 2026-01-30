package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterAllergyReactionsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAllergyReactionsTbl implements java.io.Serializable {

	// Fields

	private Integer reactionId;
	private MasterAllergenTbl masterAllergenTbl;
	private MasterAllergyCategoryTbl masterAllergyCategoryTbl;
	private String reactionDesc;
	private Set allergyDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterAllergyReactionsTbl() {
	}

	/** full constructor */
	public MasterAllergyReactionsTbl(MasterAllergenTbl masterAllergenTbl,
			MasterAllergyCategoryTbl masterAllergyCategoryTbl,
			String reactionDesc, Set allergyDetailsTbls) {
		this.masterAllergenTbl = masterAllergenTbl;
		this.masterAllergyCategoryTbl = masterAllergyCategoryTbl;
		this.reactionDesc = reactionDesc;
		this.allergyDetailsTbls = allergyDetailsTbls;
	}

	// Property accessors

	public Integer getReactionId() {
		return this.reactionId;
	}

	public void setReactionId(Integer reactionId) {
		this.reactionId = reactionId;
	}

	public MasterAllergenTbl getMasterAllergenTbl() {
		return this.masterAllergenTbl;
	}

	public void setMasterAllergenTbl(MasterAllergenTbl masterAllergenTbl) {
		this.masterAllergenTbl = masterAllergenTbl;
	}

	public MasterAllergyCategoryTbl getMasterAllergyCategoryTbl() {
		return this.masterAllergyCategoryTbl;
	}

	public void setMasterAllergyCategoryTbl(
			MasterAllergyCategoryTbl masterAllergyCategoryTbl) {
		this.masterAllergyCategoryTbl = masterAllergyCategoryTbl;
	}

	public String getReactionDesc() {
		return this.reactionDesc;
	}

	public void setReactionDesc(String reactionDesc) {
		this.reactionDesc = reactionDesc;
	}

	public Set getAllergyDetailsTbls() {
		return this.allergyDetailsTbls;
	}

	public void setAllergyDetailsTbls(Set allergyDetailsTbls) {
		this.allergyDetailsTbls = allergyDetailsTbls;
	}

}