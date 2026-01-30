package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterDietTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDietTypeTbl extends ActionForm  {

	// Fields

	private Integer dietTypeId;
	private String dietTypeDesc;
	private String dietTypeCode;
	private Byte	isBreakFast;
	private Byte	activeStatus;
	public Byte getActiveStatus() {
		return activeStatus;
	}

	public void setActiveStatus(Byte activeStatus) {
		this.activeStatus = activeStatus;
	}

	private Set dietPlanTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterDietTypeTbl() {
	}

	/** full constructor */
	public MasterDietTypeTbl(String dietTypeDesc, Set dietPlanTbls) {
		this.dietTypeDesc = dietTypeDesc;
		this.dietPlanTbls = dietPlanTbls;
	}

	// Property accessors

	public Integer getDietTypeId() {
		return this.dietTypeId;
	}

	public void setDietTypeId(Integer dietTypeId) {
		this.dietTypeId = dietTypeId;
	}

	public String getDietTypeDesc() {
		return this.dietTypeDesc;
	}

	public void setDietTypeDesc(String dietTypeDesc) {
		this.dietTypeDesc = dietTypeDesc;
	}
	
	
	public String getDietTypeCode() {
		return dietTypeCode;
	}

	public void setDietTypeCode(String dietTypeCode) {
		this.dietTypeCode = dietTypeCode;
	}

	public Byte getIsBreakFast() {
		return isBreakFast;
	}

	public void setIsBreakFast(Byte isBreakFast) {
		this.isBreakFast = isBreakFast;
	}

	public Set getDietPlanTbls() {
		return this.dietPlanTbls;
	}

	public void setDietPlanTbls(Set dietPlanTbls) {
		this.dietPlanTbls = dietPlanTbls;
	}

}