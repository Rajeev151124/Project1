package com.cgsl.neura.hrBean;

import java.sql.Timestamp;
import java.util.Date;

/**
 * EmpYearDeductionTbl entity. @author MyEclipse Persistence Tools
 */

public class EmpYearDeductionTbl implements java.io.Serializable {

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
	private Long employeePf;
	private Long professionalTax;
	private Long insurance;
	private Long tds;
	private Long otherDeduction;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private Long totalDeduction;
	private String updatedBy;
	private Date updatedDate;
	private Date updatedTime;
	private Long canteenDeduction;
	private Long yearlyAdvance;
	private Long yearlyHostel;

	// Constructors

	/** default constructor */
	public EmpYearDeductionTbl() {
	}

	/** minimal constructor */
	public EmpYearDeductionTbl(Integer empDeductionId) {
		this.empDeductionId = empDeductionId;
	}

	/** full constructor */
	public EmpYearDeductionTbl(Integer empDeductionId,
			EmployeeProfDetailsTbl employeeProfDetailsTbl,
			MasterHrDepartmentTbl masterHrDepartmentTbl,
			MasterPositionTbl masterPositionTbl, String firstName,
			String middleName, String lastName, Date startDate, Date endDate,
			Long employeePf, Long professionalTax, Long insurance, Long tds,
			Long otherDeduction, Date generatedDate, Date generatedTime,
			String generatedBy, Long totalDeduction) {
		this.empDeductionId = empDeductionId;
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
		this.masterHrDepartmentTbl = masterHrDepartmentTbl;
		this.masterPositionTbl = masterPositionTbl;
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.employeePf = employeePf;
		this.professionalTax = professionalTax;
		this.insurance = insurance;
		this.tds = tds;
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

	public Long getYearlyAdvance() {
		return yearlyAdvance;
	}

	public void setYearlyAdvance(Long yearlyAdvance) {
		this.yearlyAdvance = yearlyAdvance;
	}

	public Long getYearlyHostel() {
		return yearlyHostel;
	}

	public void setYearlyHostel(Long yearlyHostel) {
		this.yearlyHostel = yearlyHostel;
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

	public Long getEmployeePf() {
		return this.employeePf;
	}

	public void setEmployeePf(Long employeePf) {
		this.employeePf = employeePf;
	}

	public Long getProfessionalTax() {
		return this.professionalTax;
	}

	public void setProfessionalTax(Long professionalTax) {
		this.professionalTax = professionalTax;
	}

	public Long getInsurance() {
		return this.insurance;
	}

	public void setInsurance(Long insurance) {
		this.insurance = insurance;
	}

	public Long getTds() {
		return this.tds;
	}

	public void setTds(Long tds) {
		this.tds = tds;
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

	public Long getCanteenDeduction() {
		return canteenDeduction;
	}

	public void setCanteenDeduction(Long canteenDeduction) {
		this.canteenDeduction = canteenDeduction;
	}

}