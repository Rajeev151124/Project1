package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterMaterialGroupPackingTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMaterialGroupPackingTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer materialGroupPackingId;
	private String materialGroupPackingDesc;
	private Set masterMaterialGeneralTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterMaterialGroupPackingTbl() {
	}

	/** full constructor */
	public MasterMaterialGroupPackingTbl(String materialGroupPackingDesc,
			Set masterMaterialGeneralTbls) {
		this.materialGroupPackingDesc = materialGroupPackingDesc;
		this.masterMaterialGeneralTbls = masterMaterialGeneralTbls;
	}

	// Property accessors

	public Integer getMaterialGroupPackingId() {
		return this.materialGroupPackingId;
	}

	public void setMaterialGroupPackingId(Integer materialGroupPackingId) {
		this.materialGroupPackingId = materialGroupPackingId;
	}

	public String getMaterialGroupPackingDesc() {
		return this.materialGroupPackingDesc;
	}

	public void setMaterialGroupPackingDesc(String materialGroupPackingDesc) {
		this.materialGroupPackingDesc = materialGroupPackingDesc;
	}

	public Set getMasterMaterialGeneralTbls() {
		return this.masterMaterialGeneralTbls;
	}

	public void setMasterMaterialGeneralTbls(Set masterMaterialGeneralTbls) {
		this.masterMaterialGeneralTbls = masterMaterialGeneralTbls;
	}

}