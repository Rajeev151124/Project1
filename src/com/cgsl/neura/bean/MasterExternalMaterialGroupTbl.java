package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterExternalMaterialGroupTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterExternalMaterialGroupTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer externalMaterialGroupId;
	private String externalMaterialGroupDesc;
	private Set masterMaterialGeneralTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterExternalMaterialGroupTbl() {
	}

	/** full constructor */
	public MasterExternalMaterialGroupTbl(String externalMaterialGroupDesc,
			Set masterMaterialGeneralTbls) {
		this.externalMaterialGroupDesc = externalMaterialGroupDesc;
		this.masterMaterialGeneralTbls = masterMaterialGeneralTbls;
	}

	// Property accessors

	public Integer getExternalMaterialGroupId() {
		return this.externalMaterialGroupId;
	}

	public void setExternalMaterialGroupId(Integer externalMaterialGroupId) {
		this.externalMaterialGroupId = externalMaterialGroupId;
	}

	public String getExternalMaterialGroupDesc() {
		return this.externalMaterialGroupDesc;
	}

	public void setExternalMaterialGroupDesc(String externalMaterialGroupDesc) {
		this.externalMaterialGroupDesc = externalMaterialGroupDesc;
	}

	public Set getMasterMaterialGeneralTbls() {
		return this.masterMaterialGeneralTbls;
	}

	public void setMasterMaterialGeneralTbls(Set masterMaterialGeneralTbls) {
		this.masterMaterialGeneralTbls = masterMaterialGeneralTbls;
	}

}