package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class CisfFormDetailsTbl extends ActionForm{

	private Integer cvdFormId;
	private String name;
	private String gender;
	private String age;
	private String empType;
	private String idNo;
	private String mobile;
	private Date cvdTestDateOn;
	private String vaccineDetails;
	public String getVaccineDetails() {
		return vaccineDetails;
	}
	public void setVaccineDetails(String vaccineDetails) {
		this.vaccineDetails = vaccineDetails;
	}
	private String cvdTestStatus;
	private Date quarFrom;
	public String getEmpType() {
		return empType;
	}
	public void setEmpType(String empType) {
		this.empType = empType;
	}
	public Date getLeaveFrom() {
		return leaveFrom;
	}
	public void setLeaveFrom(Date leaveFrom) {
		this.leaveFrom = leaveFrom;
	}
	public Date getLeaveTo() {
		return leaveTo;
	}
	public void setLeaveTo(Date leaveTo) {
		this.leaveTo = leaveTo;
	}
	private Date quarTo;
	private Date testPositiveOn;
	private String testStatus;
	private Date retestOn;
	private String reTest;
	private Date quarPeriod;
	private Date leaveFrom;
	private Date leaveTo;
	private String temp;
	private String spo2;
	private String pr;
	private String asympto;
	private String travelHistory;
	public String getTravelHistory() {
		return travelHistory;
	}
	public void setTravelHistory(String travelHistory) {
		this.travelHistory = travelHistory;
	}
	private String fitDuty;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String signOff;
	private String employeeId;
	private Integer locationId;
	
	
	
	public Integer getLocationId() {
		return locationId;
	}
	public void setLocationId(Integer locationId) {
		this.locationId = locationId;
	}
	public String getSignOff() {
		return signOff;
	}
	public String getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	public String getTestStatus() {
		return testStatus;
	}
	public void setTestStatus(String testStatus) {
		this.testStatus = testStatus;
	}
	
	public Integer getCvdFormId() {
		return cvdFormId;
	}
	public void setCvdFormId(Integer cvdFormId) {
		this.cvdFormId = cvdFormId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getIdNo() {
		return idNo;
	}
	public void setIdNo(String idNo) {
		this.idNo = idNo;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public Date getCvdTestDateOn() {
		return cvdTestDateOn;
	}
	public void setCvdTestDateOn(Date cvdTestDateOn) {
		this.cvdTestDateOn = cvdTestDateOn;
	}
	public String getCvdTestStatus() {
		return cvdTestStatus;
	}
	public void setCvdTestStatus(String cvdTestStatus) {
		this.cvdTestStatus = cvdTestStatus;
	}
	public Date getQuarFrom() {
		return quarFrom;
	}
	public void setQuarFrom(Date quarFrom) {
		this.quarFrom = quarFrom;
	}
	public Date getQuarTo() {
		return quarTo;
	}
	public void setQuarTo(Date quarTo) {
		this.quarTo = quarTo;
	}
	public Date getTestPositiveOn() {
		return testPositiveOn;
	}
	public void setTestPositiveOn(Date testPositiveOn) {
		this.testPositiveOn = testPositiveOn;
	}
	
	
	public Date getRetestOn() {
		return retestOn;
	}
	public void setRetestOn(Date retestOn) {
		this.retestOn = retestOn;
	}
	public String getReTest() {
		return reTest;
	}
	public void setReTest(String reTest) {
		this.reTest = reTest;
	}
	public Date getQuarPeriod() {
		return quarPeriod;
	}
	public void setQuarPeriod(Date quarPeriod) {
		this.quarPeriod = quarPeriod;
	}
	public String getTemp() {
		return temp;
	}
	public void setTemp(String temp) {
		this.temp = temp;
	}
	public String getSpo2() {
		return spo2;
	}
	public void setSpo2(String spo2) {
		this.spo2 = spo2;
	}
	public String getPr() {
		return pr;
	}
	public void setPr(String pr) {
		this.pr = pr;
	}
	public String getAsympto() {
		return asympto;
	}
	public void setAsympto(String asympto) {
		this.asympto = asympto;
	}
	
	public String getFitDuty() {
		return fitDuty;
	}
	public void setFitDuty(String fitDuty) {
		this.fitDuty = fitDuty;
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
