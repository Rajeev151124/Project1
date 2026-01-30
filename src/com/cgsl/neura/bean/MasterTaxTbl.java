package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterTaxTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterTaxTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer taxId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private String taxName;
	private Double taxRate;
	private Integer taxExemptionLimit;
	private Date fromDate;
	private Date toDate;
	private String taxType;
	public String getTaxType() {
		return taxType;
	}

	public void setTaxType(String taxType) {
		this.taxType = taxType;
	}
	// Constructors

	/** default constructor */
	public MasterTaxTbl() {
	}

	/** full constructor */
	public MasterTaxTbl(MasterServiceEntityTbl masterServiceEntityTbl,
			String taxName, Double taxRate, Integer taxExemptionLimit,
			Date fromDate, Date toDate) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.taxName = taxName;
		this.taxRate = taxRate;
		this.taxExemptionLimit = taxExemptionLimit;
		this.fromDate = fromDate;
		this.toDate = toDate;
	}

	// Property accessors

	public Integer getTaxId() {
		return this.taxId;
	}

	public void setTaxId(Integer taxId) {
		this.taxId = taxId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public String getTaxName() {
		return this.taxName;
	}

	public void setTaxName(String taxName) {
		this.taxName = taxName;
	}

	public Double getTaxRate() {
		return this.taxRate;
	}

	public void setTaxRate(Double taxRate) {
		this.taxRate = taxRate;
	}

	public Integer getTaxExemptionLimit() {
		return this.taxExemptionLimit;
	}

	public void setTaxExemptionLimit(Integer taxExemptionLimit) {
		this.taxExemptionLimit = taxExemptionLimit;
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

}