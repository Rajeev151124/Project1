package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PurchaseRequistionTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PurchaseRequistionTbl implements java.io.Serializable {

	// Fields

	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private String prId;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String requisitionerName;
	//kapil
	private String ipAddress;

	// Constructors

	/** default constructor */
	public PurchaseRequistionTbl() {
	}

	/** full constructor */
	public PurchaseRequistionTbl(String generatedBy, Date generatedDate,
			Date generatedTime, String requisitionerName,
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.requisitionerName = requisitionerName;
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	// Property accessors

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public String getPrId() {
		return this.prId;
	}

	public void setPrId(String prId) {
		this.prId = prId;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getRequisitionerName() {
		return this.requisitionerName;
	}

	public void setRequisitionerName(String requisitionerName) {
		this.requisitionerName = requisitionerName;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

}