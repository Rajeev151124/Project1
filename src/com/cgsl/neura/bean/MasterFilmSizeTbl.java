package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterFilmSizeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterFilmSizeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer filmSizeId;
	private MasterFilmTypeTbl masterFilmTypeTbl;
	private String filmSizeDesc;
	private Set masterMaterialServiceRadiologyTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterFilmSizeTbl() {
	}

	/** full constructor */
	public MasterFilmSizeTbl(MasterFilmTypeTbl masterFilmTypeTbl,
			String filmSizeDesc, Set masterMaterialServiceRadiologyTbls) {
		this.masterFilmTypeTbl = masterFilmTypeTbl;
		this.filmSizeDesc = filmSizeDesc;
		this.masterMaterialServiceRadiologyTbls = masterMaterialServiceRadiologyTbls;
	}

	// Property accessors

	public Integer getFilmSizeId() {
		return this.filmSizeId;
	}

	public void setFilmSizeId(Integer filmSizeId) {
		this.filmSizeId = filmSizeId;
	}

	public MasterFilmTypeTbl getMasterFilmTypeTbl() {
		return this.masterFilmTypeTbl;
	}

	public void setMasterFilmTypeTbl(MasterFilmTypeTbl masterFilmTypeTbl) {
		this.masterFilmTypeTbl = masterFilmTypeTbl;
	}

	public String getFilmSizeDesc() {
		return this.filmSizeDesc;
	}

	public void setFilmSizeDesc(String filmSizeDesc) {
		this.filmSizeDesc = filmSizeDesc;
	}

	public Set getMasterMaterialServiceRadiologyTbls() {
		return this.masterMaterialServiceRadiologyTbls;
	}

	public void setMasterMaterialServiceRadiologyTbls(
			Set masterMaterialServiceRadiologyTbls) {
		this.masterMaterialServiceRadiologyTbls = masterMaterialServiceRadiologyTbls;
	}

}