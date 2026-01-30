package com.cgsl.neura.hrBean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * HrEmpRoasterHeaderTbl entity. @author MyEclipse Persistence Tools
 */

public class HrEmpRoasterHeaderTbl implements java.io.Serializable {

	// Fields

	private String rosterId;
	private MasterHrDepartmentTbl masterHrDepartmentTbl;
	private MasterHrEmpTypeTbl masterHrEmpTypeTbl;
	private EmployeeProfDetailsTbl employeeProfDetailsTbl;
	private MasterShiftTimingTbl masterShiftTimingTbl;
	private Date fromDate;
	private Date toDate;
	private Date generatedDate;
	private String generatedBy;
	private Long maxPatients;
	private Date fromTime;
	private Date toTime;
	private Date generatedTime;
	private Date updatedDate;
	private String updatedBy;
	private Date updatedTime;
	private Set hrEmpRoasterDetailTbls = new HashSet(0);
	Date date;
	private String date1;	

	// Constructors

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getDate1() {
		return date1;
	}

	public void setDate1(String date1) {
		this.date1 = date1;
	}
	// Constructors

	/** default constructor */
	public HrEmpRoasterHeaderTbl() {
	}

	/** minimal constructor */
	public HrEmpRoasterHeaderTbl(String rosterId) {
		this.rosterId = rosterId;
	}

	/** full constructor */
	public HrEmpRoasterHeaderTbl(String rosterId,
			MasterHrDepartmentTbl masterHrDepartmentTbl,
			MasterHrEmpTypeTbl masterHrEmpTypeTbl,
			EmployeeProfDetailsTbl employeeProfDetailsTbl, Date fromDate,
			Date toDate, Date generatedDate, String generatedBy,
			Long maxPatients, Date fromTime, Date toTime,
			Date generatedTime, Date updatedDate, String updatedBy,
			Date updatedTime, Set hrEmpRoasterDetailTbls) {
		this.rosterId = rosterId;
		this.masterHrDepartmentTbl = masterHrDepartmentTbl;
		this.masterHrEmpTypeTbl = masterHrEmpTypeTbl;
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
		this.fromDate = fromDate;
		this.toDate = toDate;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.maxPatients = maxPatients;
		this.fromTime = fromTime;
		this.toTime = toTime;
		this.generatedTime = generatedTime;
		this.updatedDate = updatedDate;
		this.updatedBy = updatedBy;
		this.updatedTime = updatedTime;
		this.hrEmpRoasterDetailTbls = hrEmpRoasterDetailTbls;
	}

	// Property accessors

	public String getRosterId() {
		return this.rosterId;
	}

	public void setRosterId(String rosterId) {
		this.rosterId = rosterId;
	}

	public MasterHrDepartmentTbl getMasterHrDepartmentTbl() {
		return this.masterHrDepartmentTbl;
	}

	public void setMasterHrDepartmentTbl(
			MasterHrDepartmentTbl masterHrDepartmentTbl) {
		this.masterHrDepartmentTbl = masterHrDepartmentTbl;
	}

	public MasterHrEmpTypeTbl getMasterHrEmpTypeTbl() {
		return this.masterHrEmpTypeTbl;
	}

	public void setMasterHrEmpTypeTbl(MasterHrEmpTypeTbl masterHrEmpTypeTbl) {
		this.masterHrEmpTypeTbl = masterHrEmpTypeTbl;
	}

	public EmployeeProfDetailsTbl getEmployeeProfDetailsTbl() {
		return this.employeeProfDetailsTbl;
	}

	public void setEmployeeProfDetailsTbl(
			EmployeeProfDetailsTbl employeeProfDetailsTbl) {
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
	}

	public MasterShiftTimingTbl getMasterShiftTimingTbl() {
		return masterShiftTimingTbl;
	}

	public void setMasterShiftTimingTbl(MasterShiftTimingTbl masterShiftTimingTbl) {
		this.masterShiftTimingTbl = masterShiftTimingTbl;
	}

	public Date getFromDate() {
		return this.fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return this.toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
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

	public Long getMaxPatients() {
		return this.maxPatients;
	}

	public void setMaxPatients(Long maxPatients) {
		this.maxPatients = maxPatients;
	}

	public Date getFromTime() {
		return this.fromTime;
	}

	public void setFromTime(Date fromTime) {
		this.fromTime = fromTime;
	}

	public Date getToTime() {
		return this.toTime;
	}

	public void setToTime(Date toTime) {
		this.toTime = toTime;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedTime() {
		return this.updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}

	public Set getHrEmpRoasterDetailTbls() {
		return this.hrEmpRoasterDetailTbls;
	}

	public void setHrEmpRoasterDetailTbls(Set hrEmpRoasterDetailTbls) {
		this.hrEmpRoasterDetailTbls = hrEmpRoasterDetailTbls;
	}

}