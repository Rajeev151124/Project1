package com.cgsl.neura.bean;

import java.util.Date;

/**
 * ClinicalMenusUserAssgnTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ClinicalMenusUserAssgnTbl implements java.io.Serializable {

	// Fields

	private Integer clinicalMenusUserAssgnId;
	private UserProfilesTbl userProfilesTbl;
	private MasterClinicalMenusTbl masterClinicalMenusTbl;
	private String generatedBy;
	private Date generatedDate;
	private String updatedBy;
	private Date udpatedDate;
	private String isActive;

	// Constructors

	/** default constructor */
	public ClinicalMenusUserAssgnTbl() {
	}

	/** minimal constructor */
	public ClinicalMenusUserAssgnTbl(Integer clinicalMenusUserAssgnId) {
		this.clinicalMenusUserAssgnId = clinicalMenusUserAssgnId;
	}

	/** full constructor */
	public ClinicalMenusUserAssgnTbl(Integer clinicalMenusUserAssgnId,
			UserProfilesTbl userProfilesTbl,
			MasterClinicalMenusTbl masterClinicalMenusTbl, String generatedBy,
			Date generatedDate, String updatedBy, Date udpatedDate,
			String isActive) {
		this.clinicalMenusUserAssgnId = clinicalMenusUserAssgnId;
		this.userProfilesTbl = userProfilesTbl;
		this.masterClinicalMenusTbl = masterClinicalMenusTbl;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.updatedBy = updatedBy;
		this.udpatedDate = udpatedDate;
		this.isActive = isActive;
	}

	// Property accessors

	public Integer getClinicalMenusUserAssgnId() {
		return this.clinicalMenusUserAssgnId;
	}

	public void setClinicalMenusUserAssgnId(Integer clinicalMenusUserAssgnId) {
		this.clinicalMenusUserAssgnId = clinicalMenusUserAssgnId;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return this.userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public MasterClinicalMenusTbl getMasterClinicalMenusTbl() {
		return this.masterClinicalMenusTbl;
	}

	public void setMasterClinicalMenusTbl(
			MasterClinicalMenusTbl masterClinicalMenusTbl) {
		this.masterClinicalMenusTbl = masterClinicalMenusTbl;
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

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUdpatedDate() {
		return this.udpatedDate;
	}

	public void setUdpatedDate(Date udpatedDate) {
		this.udpatedDate = udpatedDate;
	}

	public String getIsActive() {
		return this.isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

}