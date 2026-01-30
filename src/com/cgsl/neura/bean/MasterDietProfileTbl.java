package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterDietProfileTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDietProfileTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer dietProfileId;
	private String dietProfileDesc;
	private Set dietPlanTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterDietProfileTbl() {
	}

	/** full constructor */
	public MasterDietProfileTbl(String dietProfileDesc, Set dietPlanTbls) {
		this.dietProfileDesc = dietProfileDesc;
		this.dietPlanTbls = dietPlanTbls;
	}

	// Property accessors

	public Integer getDietProfileId() {
		return this.dietProfileId;
	}

	public void setDietProfileId(Integer dietProfileId) {
		this.dietProfileId = dietProfileId;
	}

	public String getDietProfileDesc() {
		return this.dietProfileDesc;
	}

	public void setDietProfileDesc(String dietProfileDesc) {
		this.dietProfileDesc = dietProfileDesc;
	}

	public Set getDietPlanTbls() {
		return this.dietPlanTbls;
	}

	public void setDietPlanTbls(Set dietPlanTbls) {
		this.dietPlanTbls = dietPlanTbls;
	}

}