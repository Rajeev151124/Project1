package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterDietConfTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDietConfTbl extends ActionForm {

	// Fields

	private Integer dietConfId;
	//private MasterDietItemTbl masterDietItemTbl;
	private MasterItemDietTbl masterItemDietTbl;
	private MasterDietTypeTbl masterDietTypeTbl;
	private Integer defaultFlag;

	// Constructors

	/** default constructor */
	public MasterDietConfTbl() {
	}

	/** minimal constructor */
	public MasterDietConfTbl(Integer dietConfId) {
		this.dietConfId = dietConfId;
	}

	/** full constructor */
	public MasterDietConfTbl(Integer dietConfId,
			MasterDietItemTbl masterDietItemTbl,
			MasterDietTypeTbl masterDietTypeTbl, Integer defaultFlag) {
		this.dietConfId = dietConfId;
		this.masterDietTypeTbl = masterDietTypeTbl;
		this.defaultFlag = defaultFlag;
	}

	// Property accessors

	public Integer getDietConfId() {
		return this.dietConfId;
	}

	public void setDietConfId(Integer dietConfId) {
		this.dietConfId = dietConfId;
	}
	public MasterDietTypeTbl getMasterDietTypeTbl() {
		return this.masterDietTypeTbl;
	}

	public void setMasterDietTypeTbl(MasterDietTypeTbl masterDietTypeTbl) {
		this.masterDietTypeTbl = masterDietTypeTbl;
	}

	public Integer getDefaultFlag() {
		return this.defaultFlag;
	}

	public void setDefaultFlag(Integer defaultFlag) {
		this.defaultFlag = defaultFlag;
	}

	public MasterItemDietTbl getMasterItemDietTbl() {
		return masterItemDietTbl;
	}

	public void setMasterItemDietTbl(MasterItemDietTbl masterItemDietTbl) {
		this.masterItemDietTbl = masterItemDietTbl;
	}
	

}