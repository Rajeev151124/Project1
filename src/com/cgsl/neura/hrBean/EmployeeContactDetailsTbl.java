package com.cgsl.neura.hrBean;


import java.util.Date;

import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterDistrictTbl;
import com.cgsl.neura.bean.MasterStateTbl;

/**
 * EmployeeContactDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class EmployeeContactDetailsTbl implements java.io.Serializable {

	// Fields

	private Long employeeContId;
	private EmployeeProfDetailsTbl employeeProfDetailsTbl;
	private MasterCountryTbl masterCountryTbl;
	private MasterStateTbl masterStateTbl;
	private MasterDistrictTbl masterDistrictTbl;
	private String employeeName;
	private Long addressTypeId;
	private String street;
	private String houseNo;
	private String pincode;
	private String city;
	private Long primaryNo;
	private Long secoundryNo;
	private Long emergencyNo;
	private String mailId;
	private String passportNo;
	private Long aadharNo;
	private String drivinglicense;
	private String pancardNo;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String emergencyName;
	private String tempHouseNo;
	private String tempStreet;
	private String tempCity;
	private String tempDistrict;
	private String tempState;
	private String tempCountry;
	private String tempPincode;
	private String updatedBy;
	private Date updatedDate;
	private Date updatedTime;
	


	public Long getEmployeeContId() {
		return this.employeeContId;
	}

	public void setEmployeeContId(Long employeeContId) {
		this.employeeContId = employeeContId;
	}

	public EmployeeProfDetailsTbl getEmployeeProfDetailsTbl() {
		return this.employeeProfDetailsTbl;
	}

	public void setEmployeeProfDetailsTbl(
			EmployeeProfDetailsTbl employeeProfDetailsTbl) {
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return this.masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public MasterDistrictTbl getMasterDistrictTbl() {
		return this.masterDistrictTbl;
	}

	public void setMasterDistrictTbl(MasterDistrictTbl masterDistrictTbl) {
		this.masterDistrictTbl = masterDistrictTbl;
	}

	public String getEmployeeName() {
		return this.employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public Long getAddressTypeId() {
		return this.addressTypeId;
	}

	public void setAddressTypeId(Long addressTypeId) {
		this.addressTypeId = addressTypeId;
	}

	public String getStreet() {
		return this.street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getHouseNo() {
		return this.houseNo;
	}

	public void setHouseNo(String houseNo) {
		this.houseNo = houseNo;
	}

	public String getPincode() {
		return this.pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getCity() {
		return this.city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Long getPrimaryNo() {
		return this.primaryNo;
	}

	public void setPrimaryNo(Long primaryNo) {
		this.primaryNo = primaryNo;
	}

	public Long getSecoundryNo() {
		return this.secoundryNo;
	}

	public void setSecoundryNo(Long secoundryNo) {
		this.secoundryNo = secoundryNo;
	}

	public Long getEmergencyNo() {
		return this.emergencyNo;
	}

	public void setEmergencyNo(Long emergencyNo) {
		this.emergencyNo = emergencyNo;
	}

	public String getMailId() {
		return this.mailId;
	}

	public void setMailId(String mailId) {
		this.mailId = mailId;
	}

	public String getPassportNo() {
		return this.passportNo;
	}

	public void setPassportNo(String passportNo) {
		this.passportNo = passportNo;
	}

	public Long getAadharNo() {
		return this.aadharNo;
	}

	public void setAadharNo(Long aadharNo) {
		this.aadharNo = aadharNo;
	}

	public String getDrivinglicense() {
		return this.drivinglicense;
	}

	public void setDrivinglicense(String drivinglicense) {
		this.drivinglicense = drivinglicense;
	}

	public String getPancardNo() {
		return this.pancardNo;
	}

	public void setPancardNo(String pancardNo) {
		this.pancardNo = pancardNo;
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

	public String getEmergencyName() {
		return this.emergencyName;
	}

	public void setEmergencyName(String emergencyName) {
		this.emergencyName = emergencyName;
	}

	public String getTempHouseNo() {
		return this.tempHouseNo;
	}

	public void setTempHouseNo(String tempHouseNo) {
		this.tempHouseNo = tempHouseNo;
	}

	public String getTempStreet() {
		return this.tempStreet;
	}

	public void setTempStreet(String tempStreet) {
		this.tempStreet = tempStreet;
	}

	public String getTempCity() {
		return this.tempCity;
	}

	public void setTempCity(String tempCity) {
		this.tempCity = tempCity;
	}

	public String getTempDistrict() {
		return this.tempDistrict;
	}

	public void setTempDistrict(String tempDistrict) {
		this.tempDistrict = tempDistrict;
	}

	public String getTempState() {
		return this.tempState;
	}

	public void setTempState(String tempState) {
		this.tempState = tempState;
	}

	public String getTempCountry() {
		return this.tempCountry;
	}

	public void setTempCountry(String tempCountry) {
		this.tempCountry = tempCountry;
	}

	public String getTempPincode() {
		return this.tempPincode;
	}

	public void setTempPincode(String tempPincode) {
		this.tempPincode = tempPincode;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public Date getUpdatedTime() {
		return updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}

}