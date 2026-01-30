package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterSchemeDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterSchemeDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer schemeDetailsId;
	private MasterRateTypeTbl masterRateTypeTbl;
	private MasterSchemeTbl masterSchemeTbl;
	private MasterApplicabilityTbl masterApplicabilityTbl;
	private MasterCardTbl masterCardTbl;
	private Date validityFrom;
	private Date validityTo;

	// Constructors

	/** default constructor */
	public MasterSchemeDetailsTbl() {
	}

	/** minimal constructor */
	public MasterSchemeDetailsTbl(Integer schemeDetailsId) {
		this.schemeDetailsId = schemeDetailsId;
	}

	/** full constructor */
	public MasterSchemeDetailsTbl(Integer schemeDetailsId,
			MasterRateTypeTbl masterRateTypeTbl,
			MasterSchemeTbl masterSchemeTbl,
			MasterApplicabilityTbl masterApplicabilityTbl,
			MasterCardTbl masterCardTbl, Date validityFrom, Date validityTo) {
		this.schemeDetailsId = schemeDetailsId;
		this.masterRateTypeTbl = masterRateTypeTbl;
		this.masterSchemeTbl = masterSchemeTbl;
		this.masterApplicabilityTbl = masterApplicabilityTbl;
		this.masterCardTbl = masterCardTbl;
		this.validityFrom = validityFrom;
		this.validityTo = validityTo;
	}

	// Property accessors

	public Integer getSchemeDetailsId() {
		return this.schemeDetailsId;
	}

	public void setSchemeDetailsId(Integer schemeDetailsId) {
		this.schemeDetailsId = schemeDetailsId;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return this.masterRateTypeTbl;
	}

	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
	}

	public MasterSchemeTbl getMasterSchemeTbl() {
		return this.masterSchemeTbl;
	}

	public void setMasterSchemeTbl(MasterSchemeTbl masterSchemeTbl) {
		this.masterSchemeTbl = masterSchemeTbl;
	}

	public MasterApplicabilityTbl getMasterApplicabilityTbl() {
		return this.masterApplicabilityTbl;
	}

	public void setMasterApplicabilityTbl(
			MasterApplicabilityTbl masterApplicabilityTbl) {
		this.masterApplicabilityTbl = masterApplicabilityTbl;
	}

	public MasterCardTbl getMasterCardTbl() {
		return this.masterCardTbl;
	}

	public void setMasterCardTbl(MasterCardTbl masterCardTbl) {
		this.masterCardTbl = masterCardTbl;
	}

	public Date getValidityFrom() {
		return this.validityFrom;
	}

	public void setValidityFrom(Date validityFrom) {
		this.validityFrom = validityFrom;
	}

	public Date getValidityTo() {
		return this.validityTo;
	}

	public void setValidityTo(Date validityTo) {
		this.validityTo = validityTo;
	}

}