package com.cgsl.neura.bean;

/**
 * MasterPincodeTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterPincodeTbl implements java.io.Serializable {

	// Fields

	private Long pinId;
	private MasterDistrictTbl masterDistrictTbl;
	private MasterStateTbl masterStateTbl;
	private MasterCountryTbl masterCountryTbl;
	private String officeName;
	private Long pincode;
	private String officeType;
	private String deliveryStatus;
	private String divisionName;
	private String regionName;
	private String circleName;
	private String city;
	private Short activeFlag;

	// Constructors

	/** default constructor */
	public MasterPincodeTbl() {
	}

	/** full constructor */
	public MasterPincodeTbl(MasterDistrictTbl masterDistrictTbl,
			MasterStateTbl masterStateTbl, MasterCountryTbl masterCountryTbl,
			String officeName, Long pincode, String officeType,
			String deliveryStatus, String divisionName, String regionName,
			String circleName, String city) {
		this.masterDistrictTbl = masterDistrictTbl;
		this.masterStateTbl = masterStateTbl;
		this.masterCountryTbl = masterCountryTbl;
		this.officeName = officeName;
		this.pincode = pincode;
		this.officeType = officeType;
		this.deliveryStatus = deliveryStatus;
		this.divisionName = divisionName;
		this.regionName = regionName;
		this.circleName = circleName;
		this.city = city;
	}

	// Property accessors

	public Long getPinId() {
		return this.pinId;
	}

	public void setPinId(Long pinId) {
		this.pinId = pinId;
	}

	public MasterDistrictTbl getMasterDistrictTbl() {
		return this.masterDistrictTbl;
	}

	public void setMasterDistrictTbl(MasterDistrictTbl masterDistrictTbl) {
		this.masterDistrictTbl = masterDistrictTbl;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return this.masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}

	public String getOfficeName() {
		return this.officeName;
	}

	public void setOfficeName(String officeName) {
		this.officeName = officeName;
	}

	public Long getPincode() {
		return this.pincode;
	}

	public void setPincode(Long pincode) {
		this.pincode = pincode;
	}

	public String getOfficeType() {
		return this.officeType;
	}

	public void setOfficeType(String officeType) {
		this.officeType = officeType;
	}

	public String getDeliveryStatus() {
		return this.deliveryStatus;
	}

	public void setDeliveryStatus(String deliveryStatus) {
		this.deliveryStatus = deliveryStatus;
	}

	public String getDivisionName() {
		return this.divisionName;
	}

	public void setDivisionName(String divisionName) {
		this.divisionName = divisionName;
	}

	public String getRegionName() {
		return this.regionName;
	}

	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}

	public String getCircleName() {
		return this.circleName;
	}

	public void setCircleName(String circleName) {
		this.circleName = circleName;
	}

	public String getCity() {
		return this.city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Short getActiveFlag() {
		return activeFlag;
	}

	public void setActiveFlag(Short activeFlag) {
		this.activeFlag = activeFlag;
	}

}