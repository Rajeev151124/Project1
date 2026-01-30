package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class cisfRefLetterEmpTbl extends ActionForm{
	
	

	private Integer empReferId;
	private Date referDate;
	private String hospital;
	private Integer locationId;
	
	
	public Integer getLocationId() {
		return locationId;
	}
	public void setLocationId(Integer locationId) {
		this.locationId = locationId;
	}
	public Integer getEmpReferId() {
		return empReferId;
	}
	public void setEmpReferId(Integer empReferId) {
		this.empReferId = empReferId;
	}
	
	public Date getReferDate() {
		return referDate;
	}
	public void setReferDate(Date referDate) {
		this.referDate = referDate;
	}
	public String getHospital() {
		return hospital;
	}
	public void setHospital(String hospital) {
		this.hospital = hospital;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getPatName() {
		return patName;
	}
	public void setPatName(String patName) {
		this.patName = patName;
	}
	public String getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	public String getReferLetter() {
		return referLetter;
	}
	public void setReferLetter(String referLetter) {
		this.referLetter = referLetter;
	}
	public String getDetails1() {
		return details1;
	}
	public void setDetails1(String details1) {
		this.details1 = details1;
	}
	public String getDetails2() {
		return details2;
	}
	public void setDetails2(String details2) {
		this.details2 = details2;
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
	private String department;
	private String title;
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	private String patName;
	private String employeeId;
	private String depndEmployeeId;
	
	public String getDepndEmployeeId() {
		return depndEmployeeId;
	}
	public void setDepndEmployeeId(String depndEmployeeId) {
		this.depndEmployeeId = depndEmployeeId;
	}
	private String referLetter;
	private String details1;
	private String details2;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	
}
