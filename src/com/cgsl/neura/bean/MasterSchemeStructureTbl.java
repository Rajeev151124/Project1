package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

public class MasterSchemeStructureTbl  extends ActionForm implements java.io.Serializable {

	private Integer schemeStructureId;
	private MasterSchemeDetailsTbl masterSchemeDetailsTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private MasterPayerCategoryTbl masterPayerCategoryTbl;
	private Double serviceCharge;
	private Date validityFrom;
	private Date validityTo;
	private Double lowerLimit;
	private Double upperLimit;
	private Double point;
	private Integer discPer;
	private Set masterSchemeStrucBillsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterSchemeStructureTbl() {
	}


	

	/** minimal constructor */
	public MasterSchemeStructureTbl(Integer schemeStructureId) {
		this.schemeStructureId = schemeStructureId;
	}

	/** full constructor */
	public MasterSchemeStructureTbl(Integer schemeStructureId,
			MasterSchemeDetailsTbl masterSchemeDetailsTbl,
			MsCustomerSpTbl msCustomerSpTbl,
			MasterPayerCategoryTbl masterPayerCategoryTbl, Double serviceCharge,
			 Double lowerLimit,	Double upperLimit, Double point,
			Date validityFrom, Date validityTo, Integer discPer, Set masterSchemeStrucBillsTbls) {
		this.schemeStructureId = schemeStructureId;
		this.masterSchemeDetailsTbl = masterSchemeDetailsTbl;
		this.msCustomerSpTbl = msCustomerSpTbl;
		this.masterPayerCategoryTbl = masterPayerCategoryTbl;
		this.serviceCharge = serviceCharge;
		this.validityFrom = validityFrom;
		this.validityTo = validityTo;
		this.lowerLimit = lowerLimit;
		this.upperLimit = upperLimit;
		this.point = point;
		this.discPer = discPer;
		this.masterSchemeStrucBillsTbls = masterSchemeStrucBillsTbls;
	}


	// Property accessors

	public Integer getSchemeStructureId() {
		return this.schemeStructureId;
	}

	public void setSchemeStructureId(Integer schemeStructureId) {
		this.schemeStructureId = schemeStructureId;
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

	public Double getServiceCharge() {
		return this.serviceCharge;
	}

	public void setServiceCharge(Double serviceCharge) {
		this.serviceCharge = serviceCharge;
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

	public Double getLowerLimit() {
		return this.lowerLimit;
	}

	public void setLowerLimit(Double lowerLimit) {
		this.lowerLimit = lowerLimit;
	}

	public Double getUpperLimit() {
		return this.upperLimit;
	}

	public void setUpperLimit(Double upperLimit) {
		this.upperLimit = upperLimit;
	}

	public Double getPoint() {
		return this.point;
	}

	public void setPoint(Double point) {
		this.point = point;
	}

	public Integer getDiscPer() {
		return discPer;
	}

	public void setDiscPer(Integer discPer) {
		this.discPer = discPer;
	}
	
	public Set getMasterSchemeStrucBillsTbls() {
		return this.masterSchemeStrucBillsTbls;
	}

	public void setMasterSchemeStrucBillsTbls(Set masterSchemeStrucBillsTbls) {
		this.masterSchemeStrucBillsTbls = masterSchemeStrucBillsTbls;
	}
}
