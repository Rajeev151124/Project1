package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterCompanyFyAssgnmtTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCompanyFyAssgnmtTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer companyFyAssgnmtId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterFyVariantTbl masterFyVariantTbl;

	// Constructors

	/** default constructor */
	public MasterCompanyFyAssgnmtTbl() {
	}

	/** full constructor */
	public MasterCompanyFyAssgnmtTbl(
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterFyVariantTbl masterFyVariantTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterFyVariantTbl = masterFyVariantTbl;
	}

	// Property accessors

	public Integer getCompanyFyAssgnmtId() {
		return this.companyFyAssgnmtId;
	}

	public void setCompanyFyAssgnmtId(Integer companyFyAssgnmtId) {
		this.companyFyAssgnmtId = companyFyAssgnmtId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterFyVariantTbl getMasterFyVariantTbl() {
		return this.masterFyVariantTbl;
	}

	public void setMasterFyVariantTbl(MasterFyVariantTbl masterFyVariantTbl) {
		this.masterFyVariantTbl = masterFyVariantTbl;
	}

}