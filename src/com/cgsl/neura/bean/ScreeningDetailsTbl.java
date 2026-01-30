package com.cgsl.neura.bean;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * ScreeningDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class ScreeningDetailsTbl extends ActionForm {

	// Fields

	private Long screenId;
	private MasterBloodGroupTbl masterBloodGroupTbl;
	private DonationDetailsTbl donationDetailsTbl;
	private String rhType;
	private String hbsag;
	private String hiv;
	private String hcv;
	private String hbs;
	private String vdrl;
	private String mp;
	private String sampleAckStatus;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDatetime;
	private String discardReason;

	// Constructors

	/** default constructor */
	public ScreeningDetailsTbl() {
	}

	/** minimal constructor */
	public ScreeningDetailsTbl(Long screenId) {
		this.screenId = screenId;
	}

	/** full constructor */
	public ScreeningDetailsTbl(Long screenId,
			MasterBloodGroupTbl masterBloodGroupTbl,
			DonationDetailsTbl donationDetailsTbl, String rhType, String hbsag,
			String hiv, String hcv, String hbs, String vdrl, String mp,
			String sampleAckStatus, String generatedBy, String updatedBy,
			Date generatedDate, Timestamp generatedTime,
			Timestamp updatedDatetime) {
		this.screenId = screenId;
		this.masterBloodGroupTbl = masterBloodGroupTbl;
		this.donationDetailsTbl = donationDetailsTbl;
		this.rhType = rhType;
		this.hbsag = hbsag;
		this.hiv = hiv;
		this.hcv = hcv;
		this.hbs = hbs;
		this.vdrl = vdrl;
		this.mp = mp;
		this.sampleAckStatus = sampleAckStatus;
		this.generatedBy = generatedBy;
		this.updatedBy = updatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.updatedDatetime = updatedDatetime;
	}

	// Property accessors

	public Long getScreenId() {
		return this.screenId;
	}

	public void setScreenId(Long screenId) {
		this.screenId = screenId;
	}

	public MasterBloodGroupTbl getMasterBloodGroupTbl() {
		return this.masterBloodGroupTbl;
	}

	public void setMasterBloodGroupTbl(MasterBloodGroupTbl masterBloodGroupTbl) {
		this.masterBloodGroupTbl = masterBloodGroupTbl;
	}

	public DonationDetailsTbl getDonationDetailsTbl() {
		return this.donationDetailsTbl;
	}

	public void setDonationDetailsTbl(DonationDetailsTbl donationDetailsTbl) {
		this.donationDetailsTbl = donationDetailsTbl;
	}

	public String getRhType() {
		return this.rhType;
	}

	public void setRhType(String rhType) {
		this.rhType = rhType;
	}

	public String getHbsag() {
		return this.hbsag;
	}

	public void setHbsag(String hbsag) {
		this.hbsag = hbsag;
	}

	public String getHiv() {
		return this.hiv;
	}

	public void setHiv(String hiv) {
		this.hiv = hiv;
	}

	public String getHcv() {
		return this.hcv;
	}

	public void setHcv(String hcv) {
		this.hcv = hcv;
	}

	public String getHbs() {
		return this.hbs;
	}

	public void setHbs(String hbs) {
		this.hbs = hbs;
	}

	public String getVdrl() {
		return this.vdrl;
	}

	public void setVdrl(String vdrl) {
		this.vdrl = vdrl;
	}

	public String getMp() {
		return this.mp;
	}

	public void setMp(String mp) {
		this.mp = mp;
	}

	public String getSampleAckStatus() {
		return this.sampleAckStatus;
	}

	public void setSampleAckStatus(String sampleAckStatus) {
		this.sampleAckStatus = sampleAckStatus;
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

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getUpdatedDatetime() {
		return this.updatedDatetime;
	}

	public void setUpdatedDatetime(Date updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}
	public String getDiscardReason() {
		return discardReason;
	}

	public void setDiscardReason(String discardReason) {
		this.discardReason = discardReason;
	}

}