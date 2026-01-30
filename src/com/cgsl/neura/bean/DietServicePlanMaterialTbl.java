package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * DietServicePlanMaterialTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DietServicePlanMaterialTbl   extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer dietServicePlanMaterialId;
	private DietPlanTbl dietPlanTbl;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private MasterDietServiceTimeTbl masterDietServiceTimeTbl;
	private MasterPayerPlanTbl masterPayerPlanTbl;
	private Integer quantity;
	private Integer calories;
	private Byte isServiceGiven;
	private Double minAmount;
	private Double serviceAmount;

	// Constructors

	public DietPlanTbl getDietPlanTbl() {
		return dietPlanTbl;
	}

	public void setDietPlanTbl(DietPlanTbl dietPlanTbl) {
		this.dietPlanTbl = dietPlanTbl;
	}
	public Integer getDietServicePlanMaterialId() {
		return dietServicePlanMaterialId;
	}

	public void setDietServicePlanMaterialId(Integer dietServicePlanMaterialId) {
		this.dietServicePlanMaterialId = dietServicePlanMaterialId;
	}

	/*public MasterDietItemTbl getMasterDietItemTbl() {
		return masterDietItemTbl;
	}*/

	/*public void setMasterDietItemTbl(MasterDietItemTbl masterDietItemTbl) {
		this.masterDietItemTbl = masterDietItemTbl;
	}*/

	/** default constructor */
	public DietServicePlanMaterialTbl() {
	}

	public MasterDietServiceTimeTbl getMasterDietServiceTimeTbl() {
		return this.masterDietServiceTimeTbl;
	}

	public void setMasterDietServiceTimeTbl(
			MasterDietServiceTimeTbl masterDietServiceTimeTbl) {
		this.masterDietServiceTimeTbl = masterDietServiceTimeTbl;
	}

	public MasterPayerPlanTbl getMasterPayerPlanTbl() {
		return this.masterPayerPlanTbl;
	}

	public void setMasterPayerPlanTbl(MasterPayerPlanTbl masterPayerPlanTbl) {
		this.masterPayerPlanTbl = masterPayerPlanTbl;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Integer getCalories() {
		return this.calories;
	}

	public void setCalories(Integer calories) {
		this.calories = calories;
	}

	public Byte getIsServiceGiven() {
		return this.isServiceGiven;
	}

	public void setIsServiceGiven(Byte isServiceGiven) {
		this.isServiceGiven = isServiceGiven;
	}

	public Double getMinAmount() {
		return minAmount;
	}

	public void setMinAmount(Double minAmount) {
		this.minAmount = minAmount;
	}

	public Double getServiceAmount() {
		return this.serviceAmount;
	}

	public void setServiceAmount(Double serviceAmount) {
		this.serviceAmount = serviceAmount;
	}
	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}
}