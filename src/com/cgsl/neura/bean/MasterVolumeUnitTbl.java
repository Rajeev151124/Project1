package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterVolumeUnitTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterVolumeUnitTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer volumeUnitId;
	private String volumeUnitDesc;
	private Set masterMaterialGeneralTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterVolumeUnitTbl() {
	}

	/** full constructor */
	public MasterVolumeUnitTbl(String volumeUnitDesc,
			Set masterMaterialGeneralTbls) {
		this.volumeUnitDesc = volumeUnitDesc;
		this.masterMaterialGeneralTbls = masterMaterialGeneralTbls;
	}

	// Property accessors

	public Integer getVolumeUnitId() {
		return this.volumeUnitId;
	}

	public void setVolumeUnitId(Integer volumeUnitId) {
		this.volumeUnitId = volumeUnitId;
	}

	public String getVolumeUnitDesc() {
		return this.volumeUnitDesc;
	}

	public void setVolumeUnitDesc(String volumeUnitDesc) {
		this.volumeUnitDesc = volumeUnitDesc;
	}

	public Set getMasterMaterialGeneralTbls() {
		return this.masterMaterialGeneralTbls;
	}

	public void setMasterMaterialGeneralTbls(Set masterMaterialGeneralTbls) {
		this.masterMaterialGeneralTbls = masterMaterialGeneralTbls;
	}

}