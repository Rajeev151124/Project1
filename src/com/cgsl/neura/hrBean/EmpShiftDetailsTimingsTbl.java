package com.cgsl.neura.hrBean;

import java.sql.Timestamp;
import java.util.Date;

import com.cgsl.neura.bean.MasterDepartmentTbl;

/**
 * EmpShiftDetailsTimingsTbl entity. @author MyEclipse Persistence Tools
 */

public class EmpShiftDetailsTimingsTbl implements java.io.Serializable {

	// Fields

	private Integer empShiftDetailsId;
	private MasterShiftTimingTbl masterShiftTimingTbl;
	private EmployeeProfDetailsTbl employeeProfDetailsTbl;
	private MasterHrDepartmentTbl masterHrDepartmentTbl;
	private MasterPositionTbl masterPositionTbl;
	private String empFirstName;
	private String empLastName;
	private String empMiddleName;
	private Date shiftStartDate;
	private Date shiftEndDate;
	private Long weeklyWorkingDays;
	private Long dailyWorkingHours;
	private Long weeklyWorkingHours;
	private Long monthlyWorkingHours;
	private Long monthlyWorkingDays;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedDate;
	private Date updatedTime;

	// Constructors

	/** default constructor */
	public EmpShiftDetailsTimingsTbl() {
	}

	/** minimal constructor */
	public EmpShiftDetailsTimingsTbl(Integer empShiftDetailsId) {
		this.empShiftDetailsId = empShiftDetailsId;
	}

	/** full constructor */
	public EmpShiftDetailsTimingsTbl(Integer empShiftDetailsId,
			MasterShiftTimingTbl masterShiftTimingTbl,
			EmployeeProfDetailsTbl employeeProfDetailsTbl,
			MasterHrDepartmentTbl masterHrDepartmentTbl,
			MasterPositionTbl masterPositionTbl, String empFirstName,
			String empLastName, String empMiddleName, Date shiftStartDate,
			Date shiftEndDate, Long weeklyWorkingDays, Long dailyWorkingHours,
			Long weeklyWorkingHours, Long monthlyWorkingHours,Long monthlyWorkingDays,
			String generatedBy, Date generatedDate, Date generatedTime,
			String updatedBy, Date updatedDate, Date updatedTime) {
		this.empShiftDetailsId = empShiftDetailsId;
		this.masterShiftTimingTbl = masterShiftTimingTbl;
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
		this.masterHrDepartmentTbl = masterHrDepartmentTbl;
		this.masterPositionTbl = masterPositionTbl;
		this.empFirstName = empFirstName;
		this.empLastName = empLastName;
		this.empMiddleName = empMiddleName;
		this.shiftStartDate = shiftStartDate;
		this.shiftEndDate = shiftEndDate;
		this.weeklyWorkingDays = weeklyWorkingDays;
		this.dailyWorkingHours = dailyWorkingHours;
		this.weeklyWorkingHours = weeklyWorkingHours;
		this.monthlyWorkingHours = monthlyWorkingHours;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.updatedBy = updatedBy;
		this.updatedDate = updatedDate;
		this.updatedTime = updatedTime;
	}

	// Property accessors

	public Integer getEmpShiftDetailsId() {
		return this.empShiftDetailsId;
	}

	public void setEmpShiftDetailsId(Integer empShiftDetailsId) {
		this.empShiftDetailsId = empShiftDetailsId;
	}

	public MasterShiftTimingTbl getMasterShiftTimingTbl() {
		return this.masterShiftTimingTbl;
	}

	public void setMasterShiftTimingTbl(
			MasterShiftTimingTbl masterShiftTimingTbl) {
		this.masterShiftTimingTbl = masterShiftTimingTbl;
	}

	public EmployeeProfDetailsTbl getEmployeeProfDetailsTbl() {
		return this.employeeProfDetailsTbl;
	}

	public void setEmployeeProfDetailsTbl(
			EmployeeProfDetailsTbl employeeProfDetailsTbl) {
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
	}

	public MasterHrDepartmentTbl getMasterHrDepartmentTbl() {
		return this.masterHrDepartmentTbl;
	}

	public void setMasterHrDepartmentTbl(MasterHrDepartmentTbl masterHrDepartmentTbl) {
		this.masterHrDepartmentTbl = masterHrDepartmentTbl;
	}

	public MasterPositionTbl getMasterPositionTbl() {
		return this.masterPositionTbl;
	}

	public void setMasterPositionTbl(MasterPositionTbl masterPositionTbl) {
		this.masterPositionTbl = masterPositionTbl;
	}

	public String getEmpFirstName() {
		return this.empFirstName;
	}

	public void setEmpFirstName(String empFirstName) {
		this.empFirstName = empFirstName;
	}

	public String getEmpLastName() {
		return this.empLastName;
	}

	public void setEmpLastName(String empLastName) {
		this.empLastName = empLastName;
	}

	public String getEmpMiddleName() {
		return this.empMiddleName;
	}

	public void setEmpMiddleName(String empMiddleName) {
		this.empMiddleName = empMiddleName;
	}

	public Date getShiftStartDate() {
		return this.shiftStartDate;
	}

	public void setShiftStartDate(Date shiftStartDate) {
		this.shiftStartDate = shiftStartDate;
	}

	public Date getShiftEndDate() {
		return this.shiftEndDate;
	}

	public void setShiftEndDate(Date shiftEndDate) {
		this.shiftEndDate = shiftEndDate;
	}

	public Long getWeeklyWorkingDays() {
		return this.weeklyWorkingDays;
	}

	public void setWeeklyWorkingDays(Long weeklyWorkingDays) {
		this.weeklyWorkingDays = weeklyWorkingDays;
	}

	public Long getDailyWorkingHours() {
		return this.dailyWorkingHours;
	}

	public void setDailyWorkingHours(Long dailyWorkingHours) {
		this.dailyWorkingHours = dailyWorkingHours;
	}

	public Long getWeeklyWorkingHours() {
		return this.weeklyWorkingHours;
	}

	public void setWeeklyWorkingHours(Long weeklyWorkingHours) {
		this.weeklyWorkingHours = weeklyWorkingHours;
	}

	public Long getMonthlyWorkingHours() {
		return this.monthlyWorkingHours;
	}

	public void setMonthlyWorkingHours(Long monthlyWorkingHours) {
		this.monthlyWorkingHours = monthlyWorkingHours;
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

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public Date getUpdatedTime() {
		return this.updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}

	public Long getMonthlyWorkingDays() {
		return monthlyWorkingDays;
	}

	public void setMonthlyWorkingDays(Long monthlyWorkingDays) {
		this.monthlyWorkingDays = monthlyWorkingDays;
	}
	
}