package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterMrpTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMrpTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer mrpTypeId;
	private String mrpTypeDesc;
	private Set masterMaterialMrpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterMrpTypeTbl() {
	}

	/** full constructor */
	public MasterMrpTypeTbl(String mrpTypeDesc, Set masterMaterialMrpTbls) {
		this.mrpTypeDesc = mrpTypeDesc;
		this.masterMaterialMrpTbls = masterMaterialMrpTbls;
	}

	// Property accessors

	public Integer getMrpTypeId() {
		return this.mrpTypeId;
	}

	public void setMrpTypeId(Integer mrpTypeId) {
		this.mrpTypeId = mrpTypeId;
	}

	public String getMrpTypeDesc() {
		return this.mrpTypeDesc;
	}

	public void setMrpTypeDesc(String mrpTypeDesc) {
		this.mrpTypeDesc = mrpTypeDesc;
	}

	public Set getMasterMaterialMrpTbls() {
		return this.masterMaterialMrpTbls;
	}

	public void setMasterMaterialMrpTbls(Set masterMaterialMrpTbls) {
		this.masterMaterialMrpTbls = masterMaterialMrpTbls;
	}

}