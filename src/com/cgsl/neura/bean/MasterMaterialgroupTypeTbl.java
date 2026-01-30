package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterMaterialgroupTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMaterialgroupTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer masterMaterialgroupTypeId;
	private String masterMaterialgroupDesc;
	private Set masterServiceMaterialGroupTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterMaterialgroupTypeTbl() {
	}

	/** full constructor */
	public MasterMaterialgroupTypeTbl(String masterMaterialgroupDesc,
			Set masterServiceMaterialGroupTbls) {
		this.masterMaterialgroupDesc = masterMaterialgroupDesc;
		this.masterServiceMaterialGroupTbls = masterServiceMaterialGroupTbls;
	}

	// Property accessors

	public Integer getMasterMaterialgroupTypeId() {
		return this.masterMaterialgroupTypeId;
	}

	public void setMasterMaterialgroupTypeId(Integer masterMaterialgroupTypeId) {
		this.masterMaterialgroupTypeId = masterMaterialgroupTypeId;
	}

	public String getMasterMaterialgroupDesc() {
		return this.masterMaterialgroupDesc;
	}

	public void setMasterMaterialgroupDesc(String masterMaterialgroupDesc) {
		this.masterMaterialgroupDesc = masterMaterialgroupDesc;
	}

	public Set getMasterServiceMaterialGroupTbls() {
		return this.masterServiceMaterialGroupTbls;
	}

	public void setMasterServiceMaterialGroupTbls(
			Set masterServiceMaterialGroupTbls) {
		this.masterServiceMaterialGroupTbls = masterServiceMaterialGroupTbls;
	}

}