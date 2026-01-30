package com.cgsl.neura.bean;


import org.apache.struts.action.ActionForm;

public class MasterSchemeStrucBillsTbl extends ActionForm implements java.io.Serializable  {

	private Integer schemeStrucBillsId;
	private MasterBillHeadsTbl masterBillHeadsTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterSchemeStructureTbl masterSchemeStructureTbl;
	private Double incrementPer;
	private Double discountPer;
	private Double serviceCharge;

	// Constructors

	/** default constructor */
	public MasterSchemeStrucBillsTbl() {
	}

	/** minimal constructor */
	public MasterSchemeStrucBillsTbl(Integer schemeStrucBillsId) {
		this.schemeStrucBillsId = schemeStrucBillsId;
	}

	/** full constructor */
	public MasterSchemeStrucBillsTbl(Integer schemeStrucBillsId,
			MasterBillHeadsTbl masterBillHeadsTbl,
			MasterDepartmentTbl masterDepartmentTbl,
			MasterSchemeStructureTbl masterSchemeStructureTbl,
			Double incrementPer, Double discountPer, Double serviceCharge) {
		this.schemeStrucBillsId = schemeStrucBillsId;
		this.masterBillHeadsTbl = masterBillHeadsTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.masterSchemeStructureTbl = masterSchemeStructureTbl;
		this.incrementPer = incrementPer;
		this.discountPer = discountPer;
		this.serviceCharge = serviceCharge;
	}

	// Property accessors

	public Integer getSchemeStrucBillsId() {
		return this.schemeStrucBillsId;
	}

	public void setSchemeStrucBillsId(Integer schemeStrucBillsId) {
		this.schemeStrucBillsId = schemeStrucBillsId;
	}

	public MasterBillHeadsTbl getMasterBillHeadsTbl() {
		return this.masterBillHeadsTbl;
	}

	public void setMasterBillHeadsTbl(MasterBillHeadsTbl masterBillHeadsTbl) {
		this.masterBillHeadsTbl = masterBillHeadsTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public MasterSchemeStructureTbl getMasterSchemeStructureTbl() {
		return this.masterSchemeStructureTbl;
	}

	public void setMasterSchemeStructureTbl(
			MasterSchemeStructureTbl masterSchemeStructureTbl) {
		this.masterSchemeStructureTbl = masterSchemeStructureTbl;
	}

	public Double getIncrementPer() {
		return this.incrementPer;
	}

	public void setIncrementPer(Double incrementPer) {
		this.incrementPer = incrementPer;
	}

	public Double getDiscountPer() {
		return this.discountPer;
	}

	public void setDiscountPer(Double discountPer) {
		this.discountPer = discountPer;
	}

	public Double getServiceCharge() {
		return serviceCharge;
	}

	public void setServiceCharge(Double serviceCharge) {
		this.serviceCharge = serviceCharge;
	}
	
}
