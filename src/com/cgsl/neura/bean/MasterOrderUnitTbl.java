package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterOrderUnitTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterOrderUnitTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer orderUnitId;
	private String orderUnitDesc;
	private Set masterMaterialServiceHeaderTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterOrderUnitTbl() {
	}

	/** full constructor */
	public MasterOrderUnitTbl(String orderUnitDesc,
			Set masterMaterialServiceHeaderTbls) {
		this.orderUnitDesc = orderUnitDesc;
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
	}

	// Property accessors

	public Integer getOrderUnitId() {
		return this.orderUnitId;
	}

	public void setOrderUnitId(Integer orderUnitId) {
		this.orderUnitId = orderUnitId;
	}

	public String getOrderUnitDesc() {
		return this.orderUnitDesc;
	}

	public void setOrderUnitDesc(String orderUnitDesc) {
		this.orderUnitDesc = orderUnitDesc;
	}

	public Set getMasterMaterialServiceHeaderTbls() {
		return this.masterMaterialServiceHeaderTbls;
	}

	public void setMasterMaterialServiceHeaderTbls(
			Set masterMaterialServiceHeaderTbls) {
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
	}

}