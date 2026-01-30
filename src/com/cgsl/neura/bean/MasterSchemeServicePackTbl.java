package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterSchemeServicePackTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterSchemeServicePackTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer schemeServicePackId;
	private MasterSchemeDetailsTbl masterSchemeDetailsTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private MasterPayerCategoryTbl masterPayerCategoryTbl;
	private Date validityFrom;
	private Date validityTo;
	private Set masterSchemeSpDtlsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterSchemeServicePackTbl() {
	}

	/** minimal constructor */
	public MasterSchemeServicePackTbl(Integer schemeServicePackId) {
		this.schemeServicePackId = schemeServicePackId;
	}

	/** full constructor */
	public MasterSchemeServicePackTbl(Integer schemeServicePackId,
			MasterSchemeDetailsTbl masterSchemeDetailsTbl,
			MsCustomerSpTbl msCustomerSpTbl,
			MasterPayerCategoryTbl masterPayerCategoryTbl, Date validityFrom,
			Date validityTo, Set masterSchemeSpDtlsTbls) {
		this.schemeServicePackId = schemeServicePackId;
		this.masterSchemeDetailsTbl = masterSchemeDetailsTbl;
		this.msCustomerSpTbl = msCustomerSpTbl;
		this.masterPayerCategoryTbl = masterPayerCategoryTbl;
		this.validityFrom = validityFrom;
		this.validityTo = validityTo;
		this.masterSchemeSpDtlsTbls = masterSchemeSpDtlsTbls;
	}

	// Property accessors

	public Integer getSchemeServicePackId() {
		return this.schemeServicePackId;
	}

	public void setSchemeServicePackId(Integer schemeServicePackId) {
		this.schemeServicePackId = schemeServicePackId;
	}

	public MasterSchemeDetailsTbl getMasterSchemeDetailsTbl() {
		return this.masterSchemeDetailsTbl;
	}

	public void setMasterSchemeDetailsTbl(
			MasterSchemeDetailsTbl masterSchemeDetailsTbl) {
		this.masterSchemeDetailsTbl = masterSchemeDetailsTbl;
	}

	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}

	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}

	public MasterPayerCategoryTbl getMasterPayerCategoryTbl() {
		return this.masterPayerCategoryTbl;
	}

	public void setMasterPayerCategoryTbl(
			MasterPayerCategoryTbl masterPayerCategoryTbl) {
		this.masterPayerCategoryTbl = masterPayerCategoryTbl;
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

	public Set getMasterSchemeSpDtlsTbls() {
		return this.masterSchemeSpDtlsTbls;
	}

	public void setMasterSchemeSpDtlsTbls(Set masterSchemeSpDtlsTbls) {
		this.masterSchemeSpDtlsTbls = masterSchemeSpDtlsTbls;
	}

}