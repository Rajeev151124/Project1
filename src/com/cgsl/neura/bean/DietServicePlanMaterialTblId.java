package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * DietServicePlanMaterialTblId entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DietServicePlanMaterialTblId  extends ActionForm implements java.io.Serializable {

	// Fields

	private DietPlanTbl dietPlanTbl;
	private MasterDietItemTbl masterDietItemTbl;

	// Constructors

	/** default constructor */
	public DietServicePlanMaterialTblId() {
	}

	/** full constructor */
	public DietServicePlanMaterialTblId(DietPlanTbl dietPlanTbl,
			MasterDietItemTbl masterDietItemTbl) {
		this.dietPlanTbl = dietPlanTbl;
		this.masterDietItemTbl = masterDietItemTbl;
	}

	// Property accessors

	public DietPlanTbl getDietPlanTbl() {
		return this.dietPlanTbl;
	}

	public void setDietPlanTbl(DietPlanTbl dietPlanTbl) {
		this.dietPlanTbl = dietPlanTbl;
	}

	public MasterDietItemTbl getMasterDietItemTbl() {
		return this.masterDietItemTbl;
	}

	public void setMasterDietItemTbl(MasterDietItemTbl masterDietItemTbl) {
		this.masterDietItemTbl = masterDietItemTbl;
	}

	

	

}