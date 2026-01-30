package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterAnticoagulantSlidingScaleTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAnticoagulantSlidingScaleTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer anticoagulantSlidingScaleId;
	private String anticoagulantSlidingScaleDesc;
	private Double lowerLimit;
	private Double upperLimit;
	private String doseOrdered;

	// Constructors

	/** default constructor */
	public MasterAnticoagulantSlidingScaleTbl() {
	}

	/** full constructor */
	public MasterAnticoagulantSlidingScaleTbl(
			String anticoagulantSlidingScaleDesc, Double lowerLimit,
			Double upperLimit, String doseOrdered) {
		this.anticoagulantSlidingScaleDesc = anticoagulantSlidingScaleDesc;
		this.lowerLimit = lowerLimit;
		this.upperLimit = upperLimit;
		this.doseOrdered = doseOrdered;
	}

	// Property accessors

	public Integer getAnticoagulantSlidingScaleId() {
		return this.anticoagulantSlidingScaleId;
	}

	public void setAnticoagulantSlidingScaleId(
			Integer anticoagulantSlidingScaleId) {
		this.anticoagulantSlidingScaleId = anticoagulantSlidingScaleId;
	}

	public String getAnticoagulantSlidingScaleDesc() {
		return this.anticoagulantSlidingScaleDesc;
	}

	public void setAnticoagulantSlidingScaleDesc(
			String anticoagulantSlidingScaleDesc) {
		this.anticoagulantSlidingScaleDesc = anticoagulantSlidingScaleDesc;
	}

	public Double getLowerLimit() {
		return this.lowerLimit;
	}

	public void setLowerLimit(Double lowerLimit) {
		this.lowerLimit = lowerLimit;
	}

	public Double getUpperLimit() {
		return this.upperLimit;
	}

	public void setUpperLimit(Double upperLimit) {
		this.upperLimit = upperLimit;
	}

	public String getDoseOrdered() {
		return this.doseOrdered;
	}

	public void setDoseOrdered(String doseOrdered) {
		this.doseOrdered = doseOrdered;
	}

}