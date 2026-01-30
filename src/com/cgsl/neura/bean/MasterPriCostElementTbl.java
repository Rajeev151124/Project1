package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterPriCostElementTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPriCostElementTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer priCostEltId;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterCostEltCategoryTbl masterCostEltCategoryTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
	private MasterControlAreaTbl masterControlAreaTbl;
	private String priCostEltDesc;
	private Date validFrom;
	private Date validTo;

	// Constructors

	/** default constructor */
	public MasterPriCostElementTbl() {
	}

	/** full constructor */
	public MasterPriCostElementTbl(MasterCostCenterTbl masterCostCenterTbl,
			MasterCostEltCategoryTbl masterCostEltCategoryTbl,
			MasterGlAccountTbl masterGlAccountTbl,
			MasterControlAreaTbl masterControlAreaTbl, String priCostEltDesc,
			Date validFrom, Date validTo) {
		this.masterCostCenterTbl = masterCostCenterTbl;
		this.masterCostEltCategoryTbl = masterCostEltCategoryTbl;
		this.masterGlAccountTbl = masterGlAccountTbl;
		this.masterControlAreaTbl = masterControlAreaTbl;
		this.priCostEltDesc = priCostEltDesc;
		this.validFrom = validFrom;
		this.validTo = validTo;
	}

	// Property accessors

	public Integer getPriCostEltId() {
		return this.priCostEltId;
	}

	public void setPriCostEltId(Integer priCostEltId) {
		this.priCostEltId = priCostEltId;
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

	public MasterCostEltCategoryTbl getMasterCostEltCategoryTbl() {
		return this.masterCostEltCategoryTbl;
	}

	public void setMasterCostEltCategoryTbl(
			MasterCostEltCategoryTbl masterCostEltCategoryTbl) {
		this.masterCostEltCategoryTbl = masterCostEltCategoryTbl;
	}

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	public MasterControlAreaTbl getMasterControlAreaTbl() {
		return this.masterControlAreaTbl;
	}

	public void setMasterControlAreaTbl(
			MasterControlAreaTbl masterControlAreaTbl) {
		this.masterControlAreaTbl = masterControlAreaTbl;
	}

	public String getPriCostEltDesc() {
		return this.priCostEltDesc;
	}

	public void setPriCostEltDesc(String priCostEltDesc) {
		this.priCostEltDesc = priCostEltDesc;
	}

	public Date getValidFrom() {
		return this.validFrom;
	}

	public void setValidFrom(Date validFrom) {
		this.validFrom = validFrom;
	}

	public Date getValidTo() {
		return this.validTo;
	}

	public void setValidTo(Date validTo) {
		this.validTo = validTo;
	}

}