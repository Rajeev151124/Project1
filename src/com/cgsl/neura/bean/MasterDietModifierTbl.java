package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterDietModifierTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDietModifierTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer dietModifierId;
	private String dietModifierDesc;
	private Set dietPlanTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterDietModifierTbl() {
	}

	/** full constructor */
	public MasterDietModifierTbl(String dietModifierDesc, Set dietPlanTbls) {
		this.dietModifierDesc = dietModifierDesc;
		this.dietPlanTbls = dietPlanTbls;
	}

	// Property accessors

	public Integer getDietModifierId() {
		return this.dietModifierId;
	}

	public void setDietModifierId(Integer dietModifierId) {
		this.dietModifierId = dietModifierId;
	}

	public String getDietModifierDesc() {
		return this.dietModifierDesc;
	}

	public void setDietModifierDesc(String dietModifierDesc) {
		this.dietModifierDesc = dietModifierDesc;
	}

	public Set getDietPlanTbls() {
		return this.dietPlanTbls;
	}

	public void setDietPlanTbls(Set dietPlanTbls) {
		this.dietPlanTbls = dietPlanTbls;
	}

}