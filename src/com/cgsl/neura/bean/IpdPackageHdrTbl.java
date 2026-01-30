package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * IpdPackageHdrTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpdPackageHdrTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer ipdPackageHdrId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private Double packageAmount;
	private Integer noOfDaysStay;
	private Date validityFrom;
	private Date validityTo;
	
	// Property accessors

	public Integer getIpdPackageHdrId() {
		return this.ipdPackageHdrId;
	}

	public void setIpdPackageHdrId(Integer ipdPackageHdrId) {
		this.ipdPackageHdrId = ipdPackageHdrId;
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

	public Integer getNoOfDaysStay() {
		return noOfDaysStay;
	}

	public void setNoOfDaysStay(Integer noOfDaysStay) {
		this.noOfDaysStay = noOfDaysStay;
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
	
}