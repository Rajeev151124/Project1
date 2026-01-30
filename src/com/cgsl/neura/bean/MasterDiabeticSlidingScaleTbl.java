package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterDiabeticSlidingScaleTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDiabeticSlidingScaleTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer id;
	private String diabeticScaleDesc;
	private Integer lowerLimit;
	private Integer upperLimit;
	private String doseOrdered;

	// Constructors

	/** default constructor */
	public MasterDiabeticSlidingScaleTbl() {
	}

	/** full constructor */
	public MasterDiabeticSlidingScaleTbl(String diabeticScaleDesc,
			Integer lowerLimit, Integer upperLimit, String doseOrdered) {
		this.diabeticScaleDesc = diabeticScaleDesc;
		this.lowerLimit = lowerLimit;
		this.upperLimit = upperLimit;
		this.doseOrdered = doseOrdered;
	}

	// Property accessors

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getDiabeticScaleDesc() {
		return this.diabeticScaleDesc;
	}

	public void setDiabeticScaleDesc(String diabeticScaleDesc) {
		this.diabeticScaleDesc = diabeticScaleDesc;
	}

	public Integer getLowerLimit() {
		return this.lowerLimit;
	}

	public void setLowerLimit(Integer lowerLimit) {
		this.lowerLimit = lowerLimit;
	}

	public Integer getUpperLimit() {
		return this.upperLimit;
	}

	public void setUpperLimit(Integer upperLimit) {
		this.upperLimit = upperLimit;
	}

	public String getDoseOrdered() {
		return this.doseOrdered;
	}

	public void setDoseOrdered(String doseOrdered) {
		this.doseOrdered = doseOrdered;
	}

}