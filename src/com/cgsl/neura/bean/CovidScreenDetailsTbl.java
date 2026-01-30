package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class CovidScreenDetailsTbl extends ActionForm {
	

	private Integer covidDetailId;
	private String patName;
	private Date covidDate;
	private String age;
	private String gender;
	private String mobile;
	private String aadharNo;
	private String localAddress;
	private String contractName;
	private String superviserName;
	private String supMobileNo;
	private String newPass;
	private String shutdown;
	private String sympamatic;
	private String travelHistory;
	private String rtpcrDetails;
	private String vaccineDetais;
	private String leaveType;
	private Date leaveFrom;
	private Date leaveTo;
	private Integer locationId;
	
	
	public Integer getLocationId() {
		return locationId;
	}
	public void setLocationId(Integer locationId) {
		this.locationId = locationId;
	}
	public Date getLeaveTo() {
		return leaveTo;
	}
	public void setLeaveTo(Date leaveTo) {
		this.leaveTo = leaveTo;
	}
	private Integer heartRate;
	private Integer spO2;
	private Float temp;
	private String generatedBy;
	private String signOff;
	private String employeeId;
	public String getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	private Date generatedDate;
	private Date generatedTime;
	
	public Integer getCovidDetailId() {
		return covidDetailId;
	}
	public String getLeaveType() {
		return leaveType;
	}
	public void setLeaveType(String leaveType) {
		this.leaveType = leaveType;
	}
	public Date getLeaveFrom() {
		return leaveFrom;
	}
	public void setLeaveFrom(Date leaveFrom) {
		this.leaveFrom = leaveFrom;
	}
	public Integer getHeartRate() {
		return heartRate;
	}
	public void setHeartRate(Integer heartRate) {
		this.heartRate = heartRate;
	}
	
	public Integer getSpO2() {
		return spO2;
	}
	public void setSpO2(Integer spO2) {
		this.spO2 = spO2;
	}
	public Float getTemp() {
		return temp;
	}
	public void setTemp(Float temp) {
		this.temp = temp;
	}
	
	public String getSignOff() {
		return signOff;
	}
	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	public void setCovidDetailId(Integer covidDetailId) {
		this.covidDetailId = covidDetailId;
	}
	public String getPatName() {
		return patName;
	}
	public void setPatName(String patName) {
		this.patName = patName;
	}
	public Date getCovidDate() {
		return covidDate;
	}
	public void setCovidDate(Date covidDate) {
		this.covidDate = covidDate;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getAadharNo() {
		return aadharNo;
	}
	public void setAadharNo(String aadharNo) {
		this.aadharNo = aadharNo;
	}
	public String getLocalAddress() {
		return localAddress;
	}
	public void setLocalAddress(String localAddress) {
		this.localAddress = localAddress;
	}
	public String getContractName() {
		return contractName;
	}
	public void setContractName(String contractName) {
		this.contractName = contractName;
	}
	public String getSuperviserName() {
		return superviserName;
	}
	public void setSuperviserName(String superviserName) {
		this.superviserName = superviserName;
	}
	public String getSupMobileNo() {
		return supMobileNo;
	}
	public void setSupMobileNo(String supMobileNo) {
		this.supMobileNo = supMobileNo;
	}
	public String getNewPass() {
		return newPass;
	}
	public void setNewPass(String newPass) {
		this.newPass = newPass;
	}
	public String getShutdown() {
		return shutdown;
	}
	public void setShutdown(String shutdown) {
		this.shutdown = shutdown;
	}
	public String getSympamatic() {
		return sympamatic;
	}
	public void setSympamatic(String sympamatic) {
		this.sympamatic = sympamatic;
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
	public String getTravelHistory() {
		return travelHistory;
	}
	public void setTravelHistory(String travelHistory) {
		this.travelHistory = travelHistory;
	}
	public String getRtpcrDetails() {
		return rtpcrDetails;
	}
	public void setRtpcrDetails(String rtpcrDetails) {
		this.rtpcrDetails = rtpcrDetails;
	}
	public String getVaccineDetais() {
		return vaccineDetais;
	}
	public void setVaccineDetais(String vaccineDetais) {
		this.vaccineDetais = vaccineDetais;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	
	
	
}
