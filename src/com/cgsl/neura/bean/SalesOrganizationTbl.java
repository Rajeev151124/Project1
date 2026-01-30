package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * SalesOrganizationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class SalesOrganizationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer salesOrganizationId;
	private MasterCurrencyTbl masterCurrencyTbl;
	private String salesOrganizationCode;
	private String salesOrganizationDesc;
	private String address;
	private Set salesorgDivAssgmntTbls = new HashSet(0);
	private Set salesorgRefmediumAssgmntTbls = new HashSet(0);
	private Set seSalesorgAssgmntTbls = new HashSet(0);

	//new code
	
		private String updatedBy;
		private Date generatedDate;
		private Date updatedDateTime;
		private Date generatedTime;
		
	// Constructors

	/** default constructor */
	public SalesOrganizationTbl() {
	}

	/** full constructor */
	public SalesOrganizationTbl(MasterCurrencyTbl masterCurrencyTbl,
			String salesOrganizationCode, String salesOrganizationDesc,
			String address, Set salesorgDivAssgmntTbls,
			Set salesorgRefmediumAssgmntTbls, Set seSalesorgAssgmntTbls) {
		this.masterCurrencyTbl = masterCurrencyTbl;
		this.salesOrganizationCode = salesOrganizationCode;
		this.salesOrganizationDesc = salesOrganizationDesc;
		this.address = address;
		this.salesorgDivAssgmntTbls = salesorgDivAssgmntTbls;
		this.salesorgRefmediumAssgmntTbls = salesorgRefmediumAssgmntTbls;
		this.seSalesorgAssgmntTbls = seSalesorgAssgmntTbls;
	}

	// Property accessors

	public Integer getSalesOrganizationId() {
		return this.salesOrganizationId;
	}

	public void setSalesOrganizationId(Integer salesOrganizationId) {
		this.salesOrganizationId = salesOrganizationId;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return this.masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

	public String getSalesOrganizationCode() {
		return this.salesOrganizationCode;
	}

	public void setSalesOrganizationCode(String salesOrganizationCode) {
		this.salesOrganizationCode = salesOrganizationCode;
	}

	public String getSalesOrganizationDesc() {
		return this.salesOrganizationDesc;
	}

	public void setSalesOrganizationDesc(String salesOrganizationDesc) {
		this.salesOrganizationDesc = salesOrganizationDesc;
	}

	public String getAddress() {
		return this.address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Set getSalesorgDivAssgmntTbls() {
		return this.salesorgDivAssgmntTbls;
	}

	public void setSalesorgDivAssgmntTbls(Set salesorgDivAssgmntTbls) {
		this.salesorgDivAssgmntTbls = salesorgDivAssgmntTbls;
	}

	public Set getSalesorgRefmediumAssgmntTbls() {
		return this.salesorgRefmediumAssgmntTbls;
	}

	public void setSalesorgRefmediumAssgmntTbls(Set salesorgRefmediumAssgmntTbls) {
		this.salesorgRefmediumAssgmntTbls = salesorgRefmediumAssgmntTbls;
	}

	public Set getSeSalesorgAssgmntTbls() {
		return this.seSalesorgAssgmntTbls;
	}

	public void setSeSalesorgAssgmntTbls(Set seSalesorgAssgmntTbls) {
		this.seSalesorgAssgmntTbls = seSalesorgAssgmntTbls;
	}

	private String generatedBy;
	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}

	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}


}