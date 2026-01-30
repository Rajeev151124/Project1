package com.cgsl.neura.hrBean;

import java.sql.Timestamp;
import java.util.Date;

/**
 * EmpSalaryAddPaymentTbl entity. @author MyEclipse Persistence Tools
 */

public class EmpSalaryAddPaymentTbl implements java.io.Serializable {

	// Fields

	private Integer addPaymentId;
	private EmployeeProfDetailsTbl employeeProfDetailsTbl;
	private MasterHrDepartmentTbl masterHrDepartmentTbl;
	private MasterPositionTbl masterPositionTbl;
	private Long empSalaryId;
	private String firstName;
	private String middleName;
	private String lastName;
	private Date startDate;
	private Date endDate;
	private Long arrears;
	private Long otherAllowance;
	private Long extraHourAllowance;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private Long totalAmount;
	private String updatedBy;
	private Date updatedDate;
	private Date updatedTime;

	// Constructors

	/** default constructor */
	public EmpSalaryAddPaymentTbl() {
	}

	/** minimal constructor */
	public EmpSalaryAddPaymentTbl(Integer addPaymentId) {
		this.addPaymentId = addPaymentId;
	}

	/** full constructor */
	public EmpSalaryAddPaymentTbl(Integer addPaymentId,
			EmployeeProfDetailsTbl employeeProfDetailsTbl,
			MasterHrDepartmentTbl masterHrDepartmentTbl,
			MasterPositionTbl masterPositionTbl, Long empSalaryId,
			String firstName, String middleName, String lastName,
			Date startDate, Date endDate, Long arrears, Long otherAllowance,
			Long extraHourAllowance, Date generatedDate,
			Date generatedTime, String generatedBy, Long totalAmount) {
		this.addPaymentId = addPaymentId;
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
		this.masterHrDepartmentTbl = masterHrDepartmentTbl;
		this.masterPositionTbl = masterPositionTbl;
		this.empSalaryId = empSalaryId;
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.arrears = arrears;
		this.otherAllowance = otherAllowance;
		this.extraHourAllowance = extraHourAllowance;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.generatedBy = generatedBy;
		this.totalAmount = totalAmount;
	}

	// Property accessors

	public Integer getAddPaymentId() {
		return this.addPaymentId;
	}

	public void setAddPaymentId(Integer addPaymentId) {
		this.addPaymentId = addPaymentId;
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

	public Long getEmpSalaryId() {
		return this.empSalaryId;
	}

	public void setEmpSalaryId(Long empSalaryId) {
		this.empSalaryId = empSalaryId;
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

	public Long getArrears() {
		return this.arrears;
	}

	public void setArrears(Long arrears) {
		this.arrears = arrears;
	}

	public Long getOtherAllowance() {
		return this.otherAllowance;
	}

	public void setOtherAllowance(Long otherAllowance) {
		this.otherAllowance = otherAllowance;
	}

	public Long getExtraHourAllowance() {
		return this.extraHourAllowance;
	}

	public void setExtraHourAllowance(Long extraHourAllowance) {
		this.extraHourAllowance = extraHourAllowance;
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

	public Long getTotalAmount() {
		return this.totalAmount;
	}

	public void setTotalAmount(Long totalAmount) {
		this.totalAmount = totalAmount;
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