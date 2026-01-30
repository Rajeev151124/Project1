package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterSecCostElementTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterSecCostElementTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer secCostEltId;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterCostEltCategoryTbl masterCostEltCategoryTbl;
	private MasterControlAreaTbl masterControlAreaTbl;
	private String secCostEltCode;
	private String secCostEltDesc;
	private Date validFrom;
	private Date validTo;

	// Constructors

	/** default constructor */
	public MasterSecCostElementTbl() {
	}

	/** full constructor */
	public MasterSecCostElementTbl(MasterCostCenterTbl masterCostCenterTbl,
			MasterCostEltCategoryTbl masterCostEltCategoryTbl,
			MasterControlAreaTbl masterControlAreaTbl, String secCostEltCode,
			String secCostEltDesc, Date validFrom, Date validTo) {
		this.masterCostCenterTbl = masterCostCenterTbl;
		this.masterCostEltCategoryTbl = masterCostEltCategoryTbl;
		this.masterControlAreaTbl = masterControlAreaTbl;
		this.secCostEltCode = secCostEltCode;
		this.secCostEltDesc = secCostEltDesc;
		this.validFrom = validFrom;
		this.validTo = validTo;
	}

	// Property accessors

	public Integer getSecCostEltId() {
		return this.secCostEltId;
	}

	public void setSecCostEltId(Integer secCostEltId) {
		this.secCostEltId = secCostEltId;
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

	public MasterControlAreaTbl getMasterControlAreaTbl() {
		return this.masterControlAreaTbl;
	}

	public void setMasterControlAreaTbl(
			MasterControlAreaTbl masterControlAreaTbl) {
		this.masterControlAreaTbl = masterControlAreaTbl;
	}

	public String getSecCostEltCode() {
		return this.secCostEltCode;
	}

	public void setSecCostEltCode(String secCostEltCode) {
		this.secCostEltCode = secCostEltCode;
	}

	public String getSecCostEltDesc() {
		return this.secCostEltDesc;
	}

	public void setSecCostEltDesc(String secCostEltDesc) {
		this.secCostEltDesc = secCostEltDesc;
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