package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterBaseUnitTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterBaseUnitTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer baseUnitId;
	private String baseUnitDesc;
	private Set masterMaterialServiceHeaderTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterBaseUnitTbl() {
	}

	/** full constructor */
	public MasterBaseUnitTbl(String baseUnitDesc,
			Set masterMaterialServiceHeaderTbls) {
		this.baseUnitDesc = baseUnitDesc;
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
	}

	// Property accessors

	public Integer getBaseUnitId() {
		return this.baseUnitId;
	}

	public void setBaseUnitId(Integer baseUnitId) {
		this.baseUnitId = baseUnitId;
	}

	public String getBaseUnitDesc() {
		return this.baseUnitDesc;
	}

	public void setBaseUnitDesc(String baseUnitDesc) {
		this.baseUnitDesc = baseUnitDesc;
	}

	public Set getMasterMaterialServiceHeaderTbls() {
		return this.masterMaterialServiceHeaderTbls;
	}

	public void setMasterMaterialServiceHeaderTbls(
			Set masterMaterialServiceHeaderTbls) {
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
	}

}