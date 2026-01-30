package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterLotsizeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterLotsizeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer lotSizeId;
	private String lotSizeDesc;
	private Set masterMaterialMrpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterLotsizeTbl() {
	}

	/** full constructor */
	public MasterLotsizeTbl(String lotSizeDesc, Set masterMaterialMrpTbls) {
		this.lotSizeDesc = lotSizeDesc;
		this.masterMaterialMrpTbls = masterMaterialMrpTbls;
	}

	// Property accessors

	public Integer getLotSizeId() {
		return this.lotSizeId;
	}

	public void setLotSizeId(Integer lotSizeId) {
		this.lotSizeId = lotSizeId;
	}

	public String getLotSizeDesc() {
		return this.lotSizeDesc;
	}

	public void setLotSizeDesc(String lotSizeDesc) {
		this.lotSizeDesc = lotSizeDesc;
	}

	public Set getMasterMaterialMrpTbls() {
		return this.masterMaterialMrpTbls;
	}

	public void setMasterMaterialMrpTbls(Set masterMaterialMrpTbls) {
		this.masterMaterialMrpTbls = masterMaterialMrpTbls;
	}

}