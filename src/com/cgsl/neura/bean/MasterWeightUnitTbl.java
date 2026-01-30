package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterWeightUnitTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterWeightUnitTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer weightUnitId;
	private String weightUnitDesc;
	private Set masterMaterialGeneralTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterWeightUnitTbl() {
	}

	/** full constructor */
	public MasterWeightUnitTbl(String weightUnitDesc,
			Set masterMaterialGeneralTbls) {
		this.weightUnitDesc = weightUnitDesc;
		this.masterMaterialGeneralTbls = masterMaterialGeneralTbls;
	}

	// Property accessors

	public Integer getWeightUnitId() {
		return this.weightUnitId;
	}

	public void setWeightUnitId(Integer weightUnitId) {
		this.weightUnitId = weightUnitId;
	}

	public String getWeightUnitDesc() {
		return this.weightUnitDesc;
	}

	public void setWeightUnitDesc(String weightUnitDesc) {
		this.weightUnitDesc = weightUnitDesc;
	}

	public Set getMasterMaterialGeneralTbls() {
		return this.masterMaterialGeneralTbls;
	}

	public void setMasterMaterialGeneralTbls(Set masterMaterialGeneralTbls) {
		this.masterMaterialGeneralTbls = masterMaterialGeneralTbls;
	}

}