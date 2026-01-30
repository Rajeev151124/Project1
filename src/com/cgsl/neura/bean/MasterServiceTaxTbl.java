package com.cgsl.neura.bean;

import java.util.Date;

/**
 * MasterServiceTaxTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterServiceTaxTbl implements java.io.Serializable {

	// Fields

	private Integer serviceTaxId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private String serviceTaxName;
	private Double serviceTaxRate;
	private Long serviceTaxExemptionLimit;
	private Date fromDate;
	private Date toDate;
	private String serviceTaxType;

	// Constructors

	/** default constructor */
	public MasterServiceTaxTbl() {
	}

	/** full constructor */
	public MasterServiceTaxTbl(MasterServiceEntityTbl masterServiceEntityTbl,
			String serviceTaxName, Double serviceTaxRate,
			Long serviceTaxExemptionLimit, Date fromDate, Date toDate,
			String serviceTaxType) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.serviceTaxName = serviceTaxName;
		this.serviceTaxRate = serviceTaxRate;
		this.serviceTaxExemptionLimit = serviceTaxExemptionLimit;
		this.fromDate = fromDate;
		this.toDate = toDate;
		this.serviceTaxType = serviceTaxType;
	}

	// Property accessors

	public Integer getServiceTaxId() {
		return this.serviceTaxId;
	}

	public void setServiceTaxId(Integer serviceTaxId) {
		this.serviceTaxId = serviceTaxId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public String getServiceTaxName() {
		return this.serviceTaxName;
	}

	public void setServiceTaxName(String serviceTaxName) {
		this.serviceTaxName = serviceTaxName;
	}

	public Double getServiceTaxRate() {
		return this.serviceTaxRate;
	}

	public void setServiceTaxRate(Double serviceTaxRate) {
		this.serviceTaxRate = serviceTaxRate;
	}

	public Long getServiceTaxExemptionLimit() {
		return this.serviceTaxExemptionLimit;
	}

	public void setServiceTaxExemptionLimit(Long serviceTaxExemptionLimit) {
		this.serviceTaxExemptionLimit = serviceTaxExemptionLimit;
	}

	public Date getFromDate() {
		return this.fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return this.toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	public String getServiceTaxType() {
		return this.serviceTaxType;
	}

	public void setServiceTaxType(String serviceTaxType) {
		this.serviceTaxType = serviceTaxType;
	}

}