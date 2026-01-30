package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterFilmTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterFilmTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer filmTypeId;
	private String filmTypeDesc;
	private Set masterMaterialServiceRadiologyTbls = new HashSet(0);
	private Set masterFilmSizeTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterFilmTypeTbl() {
	}

	/** full constructor */
	public MasterFilmTypeTbl(String filmTypeDesc,
			Set masterMaterialServiceRadiologyTbls, Set masterFilmSizeTbls) {
		this.filmTypeDesc = filmTypeDesc;
		this.masterMaterialServiceRadiologyTbls = masterMaterialServiceRadiologyTbls;
		this.masterFilmSizeTbls = masterFilmSizeTbls;
	}

	// Property accessors

	public Integer getFilmTypeId() {
		return this.filmTypeId;
	}

	public void setFilmTypeId(Integer filmTypeId) {
		this.filmTypeId = filmTypeId;
	}

	public String getFilmTypeDesc() {
		return this.filmTypeDesc;
	}

	public void setFilmTypeDesc(String filmTypeDesc) {
		this.filmTypeDesc = filmTypeDesc;
	}

	public Set getMasterMaterialServiceRadiologyTbls() {
		return this.masterMaterialServiceRadiologyTbls;
	}

	public void setMasterMaterialServiceRadiologyTbls(
			Set masterMaterialServiceRadiologyTbls) {
		this.masterMaterialServiceRadiologyTbls = masterMaterialServiceRadiologyTbls;
	}

	public Set getMasterFilmSizeTbls() {
		return this.masterFilmSizeTbls;
	}

	public void setMasterFilmSizeTbls(Set masterFilmSizeTbls) {
		this.masterFilmSizeTbls = masterFilmSizeTbls;
	}

}