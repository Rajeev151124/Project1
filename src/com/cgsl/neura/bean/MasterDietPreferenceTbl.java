package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterDietPreferenceTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDietPreferenceTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer dietPreferenceId;
	private String dietPreferenceDesc;
	private Set dietPlanTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterDietPreferenceTbl() {
	}

	/** full constructor */
	public MasterDietPreferenceTbl(String dietPreferenceDesc, Set dietPlanTbls) {
		this.dietPreferenceDesc = dietPreferenceDesc;
		this.dietPlanTbls = dietPlanTbls;
	}

	// Property accessors

	public Integer getDietPreferenceId() {
		return this.dietPreferenceId;
	}

	public void setDietPreferenceId(Integer dietPreferenceId) {
		this.dietPreferenceId = dietPreferenceId;
	}

	public String getDietPreferenceDesc() {
		return this.dietPreferenceDesc;
	}

	public void setDietPreferenceDesc(String dietPreferenceDesc) {
		this.dietPreferenceDesc = dietPreferenceDesc;
	}

	public Set getDietPlanTbls() {
		return this.dietPlanTbls;
	}

	public void setDietPlanTbls(Set dietPlanTbls) {
		this.dietPlanTbls = dietPlanTbls;
	}

}