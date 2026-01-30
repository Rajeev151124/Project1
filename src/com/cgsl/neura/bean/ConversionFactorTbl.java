package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * ConversionFactorTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ConversionFactorTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer id;
	//private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterOrderUnitTbl masterOrderUnitTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterBaseUnitTbl masterBaseUnitTbl;
	private String orderUnitQuantity;
	private String baseUnitQuantity;


	// Property accessors

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public MasterOrderUnitTbl getMasterOrderUnitTbl() {
		return this.masterOrderUnitTbl;
	}

	public void setMasterOrderUnitTbl(MasterOrderUnitTbl masterOrderUnitTbl) {
		this.masterOrderUnitTbl = masterOrderUnitTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterBaseUnitTbl getMasterBaseUnitTbl() {
		return this.masterBaseUnitTbl;
	}

	public void setMasterBaseUnitTbl(MasterBaseUnitTbl masterBaseUnitTbl) {
		this.masterBaseUnitTbl = masterBaseUnitTbl;
	}

	public String getOrderUnitQuantity() {
		return this.orderUnitQuantity;
	}

	public void setOrderUnitQuantity(String orderUnitQuantity) {
		this.orderUnitQuantity = orderUnitQuantity;
	}

	public String getBaseUnitQuantity() {
		return this.baseUnitQuantity;
	}

	public void setBaseUnitQuantity(String baseUnitQuantity) {
		this.baseUnitQuantity = baseUnitQuantity;
	}

}