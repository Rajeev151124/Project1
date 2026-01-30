package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * IpdPackageHdrCustTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpdPackageHdrCustTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer ipdPackageHdrCustId;
	private MasterRateTypeTbl masterRateTypeTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private IpdPackageHdrTbl ipdPackageHdrTbl;
	private Double packageAmount;
	private Date validityFrom;
	private Date validityTo;
	private String packageAlias;
	private String packageCode;
	private Integer noOfDaysStay;
	private Set ipdPacBillHeadsCustTbls = new HashSet(0);
	private Set ipdPacServicePackCustTbls = new HashSet(0);
	private Set ipdPacBedTypeCustTbls = new HashSet(0);

	
	// Property accessors

	public Integer getIpdPackageHdrCustId() {
		return this.ipdPackageHdrCustId;
	}

	public void setIpdPackageHdrCustId(Integer ipdPackageHdrCustId) {
		this.ipdPackageHdrCustId = ipdPackageHdrCustId;
	}

	public Double getPackageAmount() {
		return this.packageAmount;
	}

	public void setPackageAmount(Double packageAmount) {
		this.packageAmount = packageAmount;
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

	public Integer getNoOfDaysStay() {
		return this.noOfDaysStay;
	}

	public void setNoOfDaysStay(Integer noOfDaysStay) {
		this.noOfDaysStay = noOfDaysStay;
	}

	public String getPackageAlias() {
		return packageAlias;
	}

	public void setPackageAlias(String packageAlias) {
		this.packageAlias = packageAlias;
	}

	public String getPackageCode() {
		return packageCode;
	}

	public void setPackageCode(String packageCode) {
		this.packageCode = packageCode;
	}

	public Set getIpdPacBillHeadsCustTbls() {
		return this.ipdPacBillHeadsCustTbls;
	}

	public void setIpdPacBillHeadsCustTbls(Set ipdPacBillHeadsCustTbls) {
		this.ipdPacBillHeadsCustTbls = ipdPacBillHeadsCustTbls;
	}

	public Set getIpdPacServicePackCustTbls() {
		return this.ipdPacServicePackCustTbls;
	}

	public void setIpdPacServicePackCustTbls(Set ipdPacServicePackCustTbls) {
		this.ipdPacServicePackCustTbls = ipdPacServicePackCustTbls;
	}

	public Set getIpdPacBedTypeCustTbls() {
		return this.ipdPacBedTypeCustTbls;
	}

	public void setIpdPacBedTypeCustTbls(Set ipdPacBedTypeCustTbls) {
		this.ipdPacBedTypeCustTbls = ipdPacBedTypeCustTbls;
	}

	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}

	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}

	public IpdPackageHdrTbl getIpdPackageHdrTbl() {
		return ipdPackageHdrTbl;
	}

	public void setIpdPackageHdrTbl(IpdPackageHdrTbl ipdPackageHdrTbl) {
		this.ipdPackageHdrTbl = ipdPackageHdrTbl;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return masterRateTypeTbl;
	}

	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
	}

}