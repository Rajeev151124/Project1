package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * SeSalesorgAssgmntTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class SeSalesorgAssgmntTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer seSalesorgAssgmntId;
	private SalesOrganizationTbl salesOrganizationTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;

	// Constructors

	/** default constructor */
	public SeSalesorgAssgmntTbl() {
	}

	/** full constructor */
	public SeSalesorgAssgmntTbl(SalesOrganizationTbl salesOrganizationTbl,
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.salesOrganizationTbl = salesOrganizationTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	// Property accessors

	public Integer getSeSalesorgAssgmntId() {
		return this.seSalesorgAssgmntId;
	}

	public void setSeSalesorgAssgmntId(Integer seSalesorgAssgmntId) {
		this.seSalesorgAssgmntId = seSalesorgAssgmntId;
	}

	public SalesOrganizationTbl getSalesOrganizationTbl() {
		return this.salesOrganizationTbl;
	}

	public void setSalesOrganizationTbl(
			SalesOrganizationTbl salesOrganizationTbl) {
		this.salesOrganizationTbl = salesOrganizationTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}
	
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

}