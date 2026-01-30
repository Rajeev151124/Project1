package com.cgsl.neura.hrBean;

import java.sql.Timestamp;
import java.util.Date;

/**
 * EmpSalaryDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class EmpSalaryDetailsTbl implements java.io.Serializable {

	// Fields

	private Integer empSalaryId;
	private EmployeeProfDetailsTbl employeeProfDetailsTbl;
	private MasterHrDepartmentTbl masterHrDepartmentTbl;
	private MasterPositionTbl masterPositionTbl;
	private String firstName;
	private String middleName;
	private String lastName;
	private Date startDate;
	private Date endDate;
	private Long monCtc;
	private Long basicSalary;
	private Double basicSalaryPerc;
	private Long houseRent;
	private Double houseRentPerc;
	private Long convAllowance;
	private Long eduAllowance;
	private Long medicalAllowance;
	private Long transportAllowance;
	private Long mealCoupon;
	private Long otherAllowance;
	private Long pf;
	private Long splAllowance;
	private Long grandTotal;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
    private Double pfPerc;
	// Constructors

	/** default constructor */
	public EmpSalaryDetailsTbl() {
	}

	/** minimal constructor */
	public EmpSalaryDetailsTbl(Integer empSalaryId) {
		this.empSalaryId = empSalaryId;
	}

	/** full constructor */
	public EmpSalaryDetailsTbl(Integer empSalaryId,
			EmployeeProfDetailsTbl employeeProfDetailsTbl,
			MasterHrDepartmentTbl masterHrDepartmentTbl,
			MasterPositionTbl masterPositionTbl, String firstName,
			String middleName, String lastName, Date startDate, Date endDate,
			Long monCtc, Long basicSalary, Long houseRent, Long convAllowance,
			Long eduAllowance, Long medicalAllowance, Long otherAllowance,
			Long pf, Long splAllowance, Long grandTotal, Date generatedDate,
			Date generatedTime, String generatedBy) {
		this.empSalaryId = empSalaryId;
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
		this.masterHrDepartmentTbl = masterHrDepartmentTbl;
		this.masterPositionTbl = masterPositionTbl;
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.monCtc = monCtc;
		this.basicSalary = basicSalary;
		this.houseRent = houseRent;
		this.convAllowance = convAllowance;
		this.eduAllowance = eduAllowance;
		this.medicalAllowance = medicalAllowance;
		this.otherAllowance = otherAllowance;
		this.pf = pf;
		this.splAllowance = splAllowance;
		this.grandTotal = grandTotal;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.generatedBy = generatedBy;
	}

	// Property accessors

	public Integer getEmpSalaryId() {
		return this.empSalaryId;
	}

	public void setEmpSalaryId(Integer empSalaryId) {
		this.empSalaryId = empSalaryId;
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

	public Long getMonCtc() {
		return this.monCtc;
	}

	public void setMonCtc(Long monCtc) {
		this.monCtc = monCtc;
	}

	public Long getBasicSalary() {
		return this.basicSalary;
	}

	public void setBasicSalary(Long basicSalary) {
		this.basicSalary = basicSalary;
	}

	public Long getHouseRent() {
		return this.houseRent;
	}

	public void setHouseRent(Long houseRent) {
		this.houseRent = houseRent;
	}

	public Long getConvAllowance() {
		return this.convAllowance;
	}

	public void setConvAllowance(Long convAllowance) {
		this.convAllowance = convAllowance;
	}

	public Long getEduAllowance() {
		return this.eduAllowance;
	}

	public void setEduAllowance(Long eduAllowance) {
		this.eduAllowance = eduAllowance;
	}

	public Long getMedicalAllowance() {
		return this.medicalAllowance;
	}

	public void setMedicalAllowance(Long medicalAllowance) {
		this.medicalAllowance = medicalAllowance;
	}

	public Long getTransportAllowance() {
		return transportAllowance;
	}

	public void setTransportAllowance(Long transportAllowance) {
		this.transportAllowance = transportAllowance;
	}

	public Long getMealCoupon() {
		return mealCoupon;
	}

	public void setMealCoupon(Long mealCoupon) {
		this.mealCoupon = mealCoupon;
	}

	public Long getOtherAllowance() {
		return this.otherAllowance;
	}

	public void setOtherAllowance(Long otherAllowance) {
		this.otherAllowance = otherAllowance;
	}

	public Long getPf() {
		return this.pf;
	}

	public void setPf(Long pf) {
		this.pf = pf;
	}

	public Long getSplAllowance() {
		return this.splAllowance;
	}

	public void setSplAllowance(Long splAllowance) {
		this.splAllowance = splAllowance;
	}

	public Long getGrandTotal() {
		return this.grandTotal;
	}

	public void setGrandTotal(Long grandTotal) {
		this.grandTotal = grandTotal;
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

	public Double getBasicSalaryPerc() {
		return basicSalaryPerc;
	}

	public void setBasicSalaryPerc(Double basicSalaryPerc) {
		this.basicSalaryPerc = basicSalaryPerc;
	}

	public Double getHouseRentPerc() {
		return houseRentPerc;
	}

	public void setHouseRentPerc(Double houseRentPerc) {
		this.houseRentPerc = houseRentPerc;
	}

	public Double getPfPerc() {
		return pfPerc;
	}

	public void setPfPerc(Double pfPerc) {
		this.pfPerc = pfPerc;
	}

}