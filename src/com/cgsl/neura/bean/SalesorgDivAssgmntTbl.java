package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * SalesorgDivAssgmntTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class SalesorgDivAssgmntTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer salesorgDivAssgmntId;
	private SalesOrganizationTbl salesOrganizationTbl;
	private MasterDivisionTbl masterDivisionTbl;

	// Constructors

	/** default constructor */
	public SalesorgDivAssgmntTbl() {
	}

	/** full constructor */
	public SalesorgDivAssgmntTbl(SalesOrganizationTbl salesOrganizationTbl,
			MasterDivisionTbl masterDivisionTbl) {
		this.salesOrganizationTbl = salesOrganizationTbl;
		this.masterDivisionTbl = masterDivisionTbl;
	}

	// Property accessors

	public Integer getSalesorgDivAssgmntId() {
		return this.salesorgDivAssgmntId;
	}

	public void setSalesorgDivAssgmntId(Integer salesorgDivAssgmntId) {
		this.salesorgDivAssgmntId = salesorgDivAssgmntId;
	}

	public SalesOrganizationTbl getSalesOrganizationTbl() {
		return this.salesOrganizationTbl;
	}

	public void setSalesOrganizationTbl(
			SalesOrganizationTbl salesOrganizationTbl) {
		this.salesOrganizationTbl = salesOrganizationTbl;
	}

	public MasterDivisionTbl getMasterDivisionTbl() {
		return this.masterDivisionTbl;
	}

	public void setMasterDivisionTbl(MasterDivisionTbl masterDivisionTbl) {
		this.masterDivisionTbl = masterDivisionTbl;
	}

}