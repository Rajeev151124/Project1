package com.cgsl.neura.hrBean;

import java.util.Date;



public class EmpLeaveQuotaTbl implements java.io.Serializable {

	// Fields

	private Long leaveId;
	private EmployeeProfDetailsTbl employeeProfDetailsTbl;
	private String employeeName;
	private Double cl;
	private Double sl;
	private Double al;
	private Double compOff;
	private Double optionalLeave;
	private Double generalLeave;
	private Long maternityLeave;
	private Long paternityLeave;
	private Long lop;
	private Long halfDayLeave;
	private String generatedBy;
	private Date generatedDt;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedDate;
	private Date updatedTime;

	// Property accessors

	public Long getLeaveId() {
		return this.leaveId;
	}

	public void setLeaveId(Long leaveId) {
		this.leaveId = leaveId;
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

	public Double getCl() {
		return this.cl;
	}

	public void setCl(Double cl) {
		this.cl = cl;
	}

	public Double getSl() {
		return this.sl;
	}

	public void setSl(Double sl) {
		this.sl = sl;
	}

	public Double getCompOff() {
		return this.compOff;
	}

	public void setCompOff(Double compOff) {
		this.compOff = compOff;
	}

	public Long getMaternityLeave() {
		return this.maternityLeave;
	}

	public void setMaternityLeave(Long maternityLeave) {
		this.maternityLeave = maternityLeave;
	}

	public Long getPaternityLeave() {
		return this.paternityLeave;
	}

	public void setPaternityLeave(Long paternityLeave) {
		this.paternityLeave = paternityLeave;
	}

	public Long getLop() {
		return this.lop;
	}

	public void setLop(Long lop) {
		this.lop = lop;
	}

	public Long getHalfDayLeave() {
		return this.halfDayLeave;
	}

	public void setHalfDayLeave(Long halfDayLeave) {
		this.halfDayLeave = halfDayLeave;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDt() {
		return generatedDt;
	}

	public void setGeneratedDt(Date generatedDt) {
		this.generatedDt = generatedDt;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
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

	public Double getAl() {
		return al;
	}

	public void setAl(Double al) {
		this.al = al;
	}

	public Double getOptionalLeave() {
		return optionalLeave;
	}

	public void setOptionalLeave(Double optionalLeave) {
		this.optionalLeave = optionalLeave;
	}

	public Double getGeneralLeave() {
		return generalLeave;
	}

	public void setGeneralLeave(Double generalLeave) {
		this.generalLeave = generalLeave;
	}
	
}