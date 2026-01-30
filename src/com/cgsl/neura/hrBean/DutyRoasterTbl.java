package com.cgsl.neura.hrBean;


import java.util.Date;

/**
 * DutyRoasterTbl entity. @author MyEclipse Persistence Tools
 */

public class DutyRoasterTbl implements java.io.Serializable {

	// Fields

	private int roasterId;
	private EmployeeProfDetailsTbl employeeProfDetailsTbl;
	private String employeeName;
	private Date startDate;
	private Date endDate;
	private String roaster;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String department;
	private String updatedBy;
	private Date updatedDate;
	private Date updatedTime;

	

	public int getRoasterId() {
		return roasterId;
	}

	public void setRoasterId(int roasterId) {
		this.roasterId = roasterId;
	}

	public EmployeeProfDetailsTbl getEmployeeProfDetailsTbl() {
		return this.employeeProfDetailsTbl;
	}

	public void setEmployeeProfDetailsTbl(
			EmployeeProfDetailsTbl employeeProfDetailsTbl) {
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
	}

	public String getEmployeeName() {
		return this.employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public Date getStartDate() {
		return this.startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return this.endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getRoaster() {
		return this.roaster;
	}

	public void setRoaster(String roaster) {
		this.roaster = roaster;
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

	public String getDepartment() {
		return this.department;
	}

	public void setDepartment(String department) {
		this.department = department;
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