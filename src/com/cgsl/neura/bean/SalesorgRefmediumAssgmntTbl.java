package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * SalesorgRefmediumAssgmntTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class SalesorgRefmediumAssgmntTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer salesorgRefmediumAssgmntId;
	private MasterReferenceMediumTbl masterReferenceMediumTbl;
	private SalesOrganizationTbl salesOrganizationTbl;

	// Constructors

	/** default constructor */
	public SalesorgRefmediumAssgmntTbl() {
	}

	/** full constructor */
	public SalesorgRefmediumAssgmntTbl(
			MasterReferenceMediumTbl masterReferenceMediumTbl,
			SalesOrganizationTbl salesOrganizationTbl) {
		this.masterReferenceMediumTbl = masterReferenceMediumTbl;
		this.salesOrganizationTbl = salesOrganizationTbl;
	}

	// Property accessors

	public Integer getSalesorgRefmediumAssgmntId() {
		return this.salesorgRefmediumAssgmntId;
	}

	public void setSalesorgRefmediumAssgmntId(Integer salesorgRefmediumAssgmntId) {
		this.salesorgRefmediumAssgmntId = salesorgRefmediumAssgmntId;
	}

	public MasterReferenceMediumTbl getMasterReferenceMediumTbl() {
		return this.masterReferenceMediumTbl;
	}

	public void setMasterReferenceMediumTbl(
			MasterReferenceMediumTbl masterReferenceMediumTbl) {
		this.masterReferenceMediumTbl = masterReferenceMediumTbl;
	}

	public SalesOrganizationTbl getSalesOrganizationTbl() {
		return this.salesOrganizationTbl;
	}

	public void setSalesOrganizationTbl(
			SalesOrganizationTbl salesOrganizationTbl) {
		this.salesOrganizationTbl = salesOrganizationTbl;
	}

}