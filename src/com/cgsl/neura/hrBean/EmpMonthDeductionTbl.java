package com.cgsl.neura.hrBean;

import java.sql.Timestamp;
import java.util.Date;

/**
 * EmpMonthDeductionTbl entity. @author MyEclipse Persistence Tools
 */

public class EmpMonthDeductionTbl implements java.io.Serializable {

	// Fields

	private Integer empDeductionId;
	private EmployeeProfDetailsTbl employeeProfDetailsTbl;
	private MasterHrDepartmentTbl masterHrDepartmentTbl;
	private MasterPositionTbl masterPositionTbl;
	private String firstName;
	private String middleName;
	private String lastName;
	private Date startDate;
	private Date endDate;
	private Long mobileDeduction;
	private Long canteenDeduction;
	private Long otherDeduction;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private Long totalDeduction;
	private String updatedBy;
	private Date updatedDate;
	private Date updatedTime;

	// Constructors

	/** default constructor */
	public EmpMonthDeductionTbl() {
	}

	/** minimal constructor */
	public EmpMonthDeductionTbl(Integer empDeductionId) {
		this.empDeductionId = empDeductionId;
	}

	/** full constructor */
	public EmpMonthDeductionTbl(Integer empDeductionId,
			EmployeeProfDetailsTbl employeeProfDetailsTbl,
			MasterHrDepartmentTbl masterHrDepartmentTbl,
			MasterPositionTbl masterPositionTbl, String firstName,
			String middleName, String lastName, Date startDate, Date endDate,
			Long mobileDeduction, Long canteenDeduction, Long otherDeduction,
			Date generatedDate, Date generatedTime, String generatedBy,
			Long totalDeduction) {
		this.empDeductionId = empDeductionId;
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
		this.masterHrDepartmentTbl = masterHrDepartmentTbl;
		this.masterPositionTbl = masterPositionTbl;
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.mobileDeduction = mobileDeduction;
		this.canteenDeduction = canteenDeduction;
		this.otherDeduction = otherDeduction;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.generatedBy = generatedBy;
		this.totalDeduction = totalDeduction;
	}

	// Property accessors

	public Integer getEmpDeductionId() {
		return this.empDeductionId;
	}

	public void setEmpDeductionId(Integer empDeductionId) {
		this.empDeductionId = empDeductionId;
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

	public void setMasterHrDepartmentTbl(
			MasterHrDepartmentTbl masterHrDepartmentTbl) {
		this.masterHrDepartmentTbl = masterHrDepartmentTbl;
	}

	public MasterPositionTbl getMasterPositionTbl() {
		return this.masterPositionTbl;
	}

	public void setMasterPositionTbl(MasterPositionTbl masterPositionTbl) {
		this.masterPositionTbl = masterPositionTbl;
	}

	public String getFirstName() {
		return this.firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return this.middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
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

	public Long getMobileDeduction() {
		return this.mobileDeduction;
	}

	public void setMobileDeduction(Long mobileDeduction) {
		this.mobileDeduction = mobileDeduction;
	}

	public Long getCanteenDeduction() {
		return this.canteenDeduction;
	}

	public void setCanteenDeduction(Long canteenDeduction) {
		this.canteenDeduction = canteenDeduction;
	}

	public Long getOtherDeduction() {
		return this.otherDeduction;
	}

	public void setOtherDeduction(Long otherDeduction) {
		this.otherDeduction = otherDeduction;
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

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Long getTotalDeduction() {
		return this.totalDeduction;
	}

	public void setTotalDeduction(Long totalDeduction) {
		this.totalDeduction = totalDeduction;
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