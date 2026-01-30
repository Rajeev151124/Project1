package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;

import java.sql.Timestamp;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * RtdPackageHdrCustTbl entity. @author MyEclipse Persistence Tools
 */

public class RtdPackageHdrCustTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long rtdPackageHdrCustId;
	private RtdPackageHdrTbl rtdPackageHdrTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private MasterRateTypeTbl masterRateTypeTbl;
	private Double packageAmount;
	private Date validityFrom;
	private Date validityTo;
	private Long noOfDaysStay;
	private String packageAlias;
	private String packageCode;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Timestamp generatedTime;
	private Timestamp updatedDatetime;
	private Set rtdPackageHdrPatientTbls = new HashSet(0);
	private Set rtdPacBillHeadsCustTbls = new HashSet(0);
	private Set rtdPacServicePackCustTbls = new HashSet(0);

	

	// Property accessors

	public Long getRtdPackageHdrCustId() {
		return this.rtdPackageHdrCustId;
	}

	public void setRtdPackageHdrCustId(Long rtdPackageHdrCustId) {
		this.rtdPackageHdrCustId = rtdPackageHdrCustId;
	}

	public RtdPackageHdrTbl getRtdPackageHdrTbl() {
		return this.rtdPackageHdrTbl;
	}

	public void setRtdPackageHdrTbl(RtdPackageHdrTbl rtdPackageHdrTbl) {
		this.rtdPackageHdrTbl = rtdPackageHdrTbl;
	}

	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return this.msCustomerSpTbl;
	}

	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return this.masterRateTypeTbl;
	}

	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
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

	public Long getNoOfDaysStay() {
		return this.noOfDaysStay;
	}

	public void setNoOfDaysStay(Long noOfDaysStay) {
		this.noOfDaysStay = noOfDaysStay;
	}

	public String getPackageAlias() {
		return this.packageAlias;
	}

	public void setPackageAlias(String packageAlias) {
		this.packageAlias = packageAlias;
	}

	public String getPackageCode() {
		return this.packageCode;
	}

	public void setPackageCode(String packageCode) {
		this.packageCode = packageCode;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Timestamp getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Timestamp generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Timestamp getUpdatedDatetime() {
		return this.updatedDatetime;
	}

	public void setUpdatedDatetime(Timestamp updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}

	public Set getRtdPackageHdrPatientTbls() {
		return this.rtdPackageHdrPatientTbls;
	}

	public void setRtdPackageHdrPatientTbls(Set rtdPackageHdrPatientTbls) {
		this.rtdPackageHdrPatientTbls = rtdPackageHdrPatientTbls;
	}

	public Set getRtdPacBillHeadsCustTbls() {
		return this.rtdPacBillHeadsCustTbls;
	}

	public void setRtdPacBillHeadsCustTbls(Set rtdPacBillHeadsCustTbls) {
		this.rtdPacBillHeadsCustTbls = rtdPacBillHeadsCustTbls;
	}

	public Set getRtdPacServicePackCustTbls() {
		return this.rtdPacServicePackCustTbls;
	}

	public void setRtdPacServicePackCustTbls(Set rtdPacServicePackCustTbls) {
		this.rtdPacServicePackCustTbls = rtdPacServicePackCustTbls;
	}

}