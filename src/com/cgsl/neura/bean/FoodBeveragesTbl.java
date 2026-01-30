package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * FoodBeveragesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class FoodBeveragesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer foodBeveragesId;
	private DieticianWorklistTbl dieticianWorklistTbl;
	private String status;
	private String extraOrderAtt;

	// Constructors

	/** default constructor */
	public FoodBeveragesTbl() {
	}

	/** minimal constructor */
	public FoodBeveragesTbl(Integer foodBeveragesId) {
		this.foodBeveragesId = foodBeveragesId;
	}

	/** full constructor */
	public FoodBeveragesTbl(Integer foodBeveragesId,
			DieticianWorklistTbl dieticianWorklistTbl, String status,
			String extraOrderAtt) {
		this.foodBeveragesId = foodBeveragesId;
		this.dieticianWorklistTbl = dieticianWorklistTbl;
		this.status = status;
		this.extraOrderAtt = extraOrderAtt;
	}

	// Property accessors

	public Integer getFoodBeveragesId() {
		return this.foodBeveragesId;
	}

	public void setFoodBeveragesId(Integer foodBeveragesId) {
		this.foodBeveragesId = foodBeveragesId;
	}

	public DieticianWorklistTbl getDieticianWorklistTbl() {
		return this.dieticianWorklistTbl;
	}

	public void setDieticianWorklistTbl(
			DieticianWorklistTbl dieticianWorklistTbl) {
		this.dieticianWorklistTbl = dieticianWorklistTbl;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getExtraOrderAtt() {
		return this.extraOrderAtt;
	}

	public void setExtraOrderAtt(String extraOrderAtt) {
		this.extraOrderAtt = extraOrderAtt;
	}

}