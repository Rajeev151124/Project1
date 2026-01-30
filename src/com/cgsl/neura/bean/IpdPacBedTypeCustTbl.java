package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * IpdPacBedTypeCustTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpdPacBedTypeCustTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer ipdPacBedTypeCustId;
	private IpdPackageHdrCustTbl ipdPackageHdrCustTbl;
	//private MasterCategoryTbl masterCategoryTbl;
	private MasterRateTypeTbl masterRateTypeTbl;
	private Integer quantity;


	// Property accessors

	public Integer getIpdPacBedTypeCustId() {
		return this.ipdPacBedTypeCustId;
	}

	public void setIpdPacBedTypeCustId(Integer ipdPacBedTypeCustId) {
		this.ipdPacBedTypeCustId = ipdPacBedTypeCustId;
	}

	public IpdPackageHdrCustTbl getIpdPackageHdrCustTbl() {
		return this.ipdPackageHdrCustTbl;
	}

	public void setIpdPackageHdrCustTbl(
			IpdPackageHdrCustTbl ipdPackageHdrCustTbl) {
		this.ipdPackageHdrCustTbl = ipdPackageHdrCustTbl;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return masterRateTypeTbl;
	}

	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

}