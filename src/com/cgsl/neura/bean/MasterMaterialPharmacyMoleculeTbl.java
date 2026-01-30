package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterMaterialPharmacyMoleculeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMaterialPharmacyMoleculeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer materialPharmacyMoleculeId;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterMoleculeTbl masterMoleculeTbl;
	private MasterLocationTbl masterLocationTbl;

	// Property accessors

	public Integer getMaterialPharmacyMoleculeId() {
		return this.materialPharmacyMoleculeId;
	}

	public void setMaterialPharmacyMoleculeId(Integer materialPharmacyMoleculeId) {
		this.materialPharmacyMoleculeId = materialPharmacyMoleculeId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public MasterMoleculeTbl getMasterMoleculeTbl() {
		return this.masterMoleculeTbl;
	}

	public void setMasterMoleculeTbl(MasterMoleculeTbl masterMoleculeTbl) {
		this.masterMoleculeTbl = masterMoleculeTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}

}