package com.cgsl.neura.bean;

import java.util.Date;

/**
 * BloodBagTestTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class BloodBagTestTbl implements java.io.Serializable {

	// Fields

	private Integer bloodBagTestId;
	private DonorDetailsTbl donorDetailsTbl;
	//private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private BloodBagDetailsTbl bloodBagDetailsTbl;
	private MasterBloodbagTypeTbl masterBloodbagTypeTbl;
	//private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl;
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private Date collectedDate;
	private String testResult;
	private Byte isSampleGenerated;
	private Byte serviceAvail;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;

	// Property accessors

	public Integer getBloodBagTestId() {
		return bloodBagTestId;
	}

	public void setBloodBagTestId(Integer bloodBagTestId) {
		this.bloodBagTestId = bloodBagTestId;
	}

	public DonorDetailsTbl getDonorDetailsTbl() {
		return donorDetailsTbl;
	}

	public void setDonorDetailsTbl(DonorDetailsTbl donorDetailsTbl) {
		this.donorDetailsTbl = donorDetailsTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public BloodBagDetailsTbl getBloodBagDetailsTbl() {
		return bloodBagDetailsTbl;
	}

	public void setBloodBagDetailsTbl(BloodBagDetailsTbl bloodBagDetailsTbl) {
		this.bloodBagDetailsTbl = bloodBagDetailsTbl;
	}

	public MasterBloodbagTypeTbl getMasterBloodbagTypeTbl() {
		return masterBloodbagTypeTbl;
	}

	public void setMasterBloodbagTypeTbl(MasterBloodbagTypeTbl masterBloodbagTypeTbl) {
		this.masterBloodbagTypeTbl = masterBloodbagTypeTbl;
	}

	public MasterMaterialGroupSpTbl getMasterMaterialGroupSpTbl() {
		return masterMaterialGroupSpTbl;
	}

	public void setMasterMaterialGroupSpTbl(
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl) {
		this.masterMaterialGroupSpTbl = masterMaterialGroupSpTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public Date getCollectedDate() {
		return collectedDate;
	}

	public void setCollectedDate(Date collectedDate) {
		this.collectedDate = collectedDate;
	}

	public String getTestResult() {
		return testResult;
	}

	public void setTestResult(String testResult) {
		this.testResult = testResult;
	}

	public Byte getIsSampleGenerated() {
		return isSampleGenerated;
	}

	public void setIsSampleGenerated(Byte isSampleGenerated) {
		this.isSampleGenerated = isSampleGenerated;
	}

	public Byte getServiceAvail() {
		return serviceAvail;
	}

	public void setServiceAvail(Byte serviceAvail) {
		this.serviceAvail = serviceAvail;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

}