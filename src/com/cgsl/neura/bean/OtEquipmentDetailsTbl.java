package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * OtEquipmentDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OtEquipmentDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long id;
	private OtShedulingTbl otShedulingTbl;
	private EquipmentDetailsTbl equipmentDetailsTbl;

	// Constructors

	/** default constructor */
	public OtEquipmentDetailsTbl() {
	}

	/** full constructor */
	public OtEquipmentDetailsTbl(OtShedulingTbl otShedulingTbl,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.otShedulingTbl = otShedulingTbl;
	}

	// Property accessors

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public OtShedulingTbl getOtShedulingTbl() {
		return this.otShedulingTbl;
	}

	public void setOtShedulingTbl(OtShedulingTbl otShedulingTbl) {
		this.otShedulingTbl = otShedulingTbl;
	}

	public EquipmentDetailsTbl getEquipmentDetailsTbl() {
		return equipmentDetailsTbl;
	}

	public void setEquipmentDetailsTbl(EquipmentDetailsTbl equipmentDetailsTbl) {
		this.equipmentDetailsTbl = equipmentDetailsTbl;
	}
	
}