package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterDietItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDietItemTbl extends ActionForm {

	// Fields

	private Integer dietItemId;
	private MasterDietGrpTbl masterDietGrpTbl;
	private String serviceMaterialId;
	//private String serviceMaterialDesc;
	//private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private Set masterDietConfTbls = new HashSet(0);


	// Property accessors

	public Integer getDietItemId() {
		return this.dietItemId;
	}

	public void setDietItemId(Integer dietItemId) {
		this.dietItemId = dietItemId;
	}

	public MasterDietGrpTbl getMasterDietGrpTbl() {
		return this.masterDietGrpTbl;
	}

	public void setMasterDietGrpTbl(MasterDietGrpTbl masterDietGrpTbl) {
		this.masterDietGrpTbl = masterDietGrpTbl;
	}

	public String getServiceMaterialId() {
		return this.serviceMaterialId;
	}

	public void setServiceMaterialId(String serviceMaterialId) {
		this.serviceMaterialId = serviceMaterialId;
	}

	/*public String getServiceMaterialDesc() {
		return this.serviceMaterialDesc;
	}

	public void setServiceMaterialDesc(String serviceMaterialDesc) {
		this.serviceMaterialDesc = serviceMaterialDesc;
	}*/

	public Set getMasterDietConfTbls() {
		return this.masterDietConfTbls;
	}

	public void setMasterDietConfTbls(Set masterDietConfTbls) {
		this.masterDietConfTbls = masterDietConfTbls;
	}

	
	
	
}