package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
import java.sql.Timestamp;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * RtdPackageHdrTbl entity. @author MyEclipse Persistence Tools
 */

public class RtdPackageHdrTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long rtdPackageHdrId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private Double packageAmount;
	private Date validityFrom;
	private Date validityTo;
	private Long noOfDaysStay;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Timestamp generatedTime;
	private Timestamp updatedDatetime;
	private Set rtdPackageHdrCustTbls = new HashSet(0);
	private Set rtdPacServicePackageTbls = new HashSet(0);
	private Set rtdPacBedTypeTbls = new HashSet(0);
	private Set rtdPacBillHeadsTbls = new HashSet(0);
	private Set rtdPackageHdrPatientTbls = new HashSet(0);

	

	// Property accessors

	public Long getRtdPackageHdrId() {
		return this.rtdPackageHdrId;
	}

	public void setRtdPackageHdrId(Long rtdPackageHdrId) {
		this.rtdPackageHdrId = rtdPackageHdrId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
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

	public Set getRtdPackageHdrCustTbls() {
		return this.rtdPackageHdrCustTbls;
	}

	public void setRtdPackageHdrCustTbls(Set rtdPackageHdrCustTbls) {
		this.rtdPackageHdrCustTbls = rtdPackageHdrCustTbls;
	}

	public Set getRtdPacServicePackageTbls() {
		return this.rtdPacServicePackageTbls;
	}

	public void setRtdPacServicePackageTbls(Set rtdPacServicePackageTbls) {
		this.rtdPacServicePackageTbls = rtdPacServicePackageTbls;
	}

	public Set getRtdPacBedTypeTbls() {
		return this.rtdPacBedTypeTbls;
	}

	public void setRtdPacBedTypeTbls(Set rtdPacBedTypeTbls) {
		this.rtdPacBedTypeTbls = rtdPacBedTypeTbls;
	}

	public Set getRtdPacBillHeadsTbls() {
		return this.rtdPacBillHeadsTbls;
	}

	public void setRtdPacBillHeadsTbls(Set rtdPacBillHeadsTbls) {
		this.rtdPacBillHeadsTbls = rtdPacBillHeadsTbls;
	}

	public Set getRtdPackageHdrPatientTbls() {
		return this.rtdPackageHdrPatientTbls;
	}

	public void setRtdPackageHdrPatientTbls(Set rtdPackageHdrPatientTbls) {
		this.rtdPackageHdrPatientTbls = rtdPackageHdrPatientTbls;
	}

}