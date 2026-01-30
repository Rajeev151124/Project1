package com.cgsl.neura.hrBean;

import java.util.Date;

/**
 * EmployeeLeaveDetails entity. @author MyEclipse Persistence Tools
 */

public class EmployeeLeaveDetailsTbl implements java.io.Serializable  {

	// Fields

	private Long leaveId;
	private EmployeeAppliedLeaveTbl employeeAppliedLeave;
	private Date leaveDt;
	private String leaveDay;
	private String status;
	private String leaveType;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	private Date updateDate;
	private String updateBy;
	private String updateTime;
	private Date approveLeaveCancelDt;
	private String reason;
	private String approveLeaveCancelBy;
	private EmployeeProfDetailsTbl employeeProfDetailsTbl;
	private String leaveDuration;

	// Property accessors
	
	public Long getLeaveId() {
		return this.leaveId;
	}

	public String getLeaveDuration() {
		return leaveDuration;
	}

	public void setLeaveDuration(String leaveDuration) {
		this.leaveDuration = leaveDuration;
	}

	public void setLeaveId(Long leaveId) {
		this.leaveId = leaveId;
	}

	public EmployeeAppliedLeaveTbl getEmployeeAppliedLeave() {
		return this.employeeAppliedLeave;
	}

	public void setEmployeeAppliedLeave(
			EmployeeAppliedLeaveTbl employeeAppliedLeave) {
		this.employeeAppliedLeave = employeeAppliedLeave;
	}

	public Date getLeaveDt() {
		return this.leaveDt;
	}

	public void setLeaveDt(Date leaveDt) {
		this.leaveDt = leaveDt;
	}

	public String getLeaveDay() {
		return this.leaveDay;
	}

	public void setLeaveDay(String leaveDay) {
		this.leaveDay = leaveDay;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getLeaveType() {
		return leaveType;
	}

	public void setLeaveType(String leaveType) {
		this.leaveType = leaveType;
	}

	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	public String getUpdateBy() {
		return updateBy;
	}

	public void setUpdateBy(String updateBy) {
		this.updateBy = updateBy;
	}

	public String getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(String updateTime) {
		this.updateTime = updateTime;
	}

	public Date getApproveLeaveCancelDt() {
		return approveLeaveCancelDt;
	}

	public void setApproveLeaveCancelDt(Date approveLeaveCancelDt) {
		this.approveLeaveCancelDt = approveLeaveCancelDt;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getApproveLeaveCancelBy() {
		return approveLeaveCancelBy;
	}

	public void setApproveLeaveCancelBy(String approveLeaveCancelBy) {
		this.approveLeaveCancelBy = approveLeaveCancelBy;
	}

	public EmployeeProfDetailsTbl getEmployeeProfDetailsTbl() {
		return employeeProfDetailsTbl;
	}

	public void setEmployeeProfDetailsTbl(
			EmployeeProfDetailsTbl employeeProfDetailsTbl) {
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
	}

}