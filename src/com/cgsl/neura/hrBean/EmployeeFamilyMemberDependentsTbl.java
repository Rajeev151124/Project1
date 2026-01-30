package com.cgsl.neura.hrBean;

import java.sql.Timestamp;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import com.cgsl.neura.bean.MasterBloodGroupTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterRelationTbl;



/**
 * EmployeeFamilyMemberDependentsTbl entity. @author MyEclipse Persistence Tools
 */

public class EmployeeFamilyMemberDependentsTbl implements java.io.Serializable {

	// Fields

	private Integer employeeFamilyMemberId;
	private EmployeeFamilyMemberTbl employeeFamilyMemberTbl;
	private MasterGenderTbl masterGenderTbl;
	private MasterBloodGroupTbl masterBloodGroupTbl;
	private MasterRelationTbl masterRelationTbl;
	private EmployeePersonalDetailsTbl employeePersonalDetailsTbl;
	private String familyMemberName;
	private Date dob;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Set employeePersonalDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public EmployeeFamilyMemberDependentsTbl() {
	}

	/** minimal constructor */
	public EmployeeFamilyMemberDependentsTbl(Integer employeeFamilyMemberId) {
		this.employeeFamilyMemberId = employeeFamilyMemberId;
	}

	/** full constructor */
	public EmployeeFamilyMemberDependentsTbl(Integer employeeFamilyMemberId,
			EmployeeFamilyMemberTbl employeeFamilyMemberTbl,
			MasterGenderTbl masterGenderTbl,
			MasterRelationTbl masterRelationTbl,
			MasterBloodGroupTbl masterBloodGroupTbl,
			EmployeePersonalDetailsTbl employeePersonalDetailsTbl,
			String familyMemberName, Date dob, String generatedBy,
			Date generatedDate, Timestamp generatedTime,
			Set employeePersonalDetailsTbls) {
		this.employeeFamilyMemberId = employeeFamilyMemberId;
		this.employeeFamilyMemberTbl = employeeFamilyMemberTbl;
		this.masterGenderTbl = masterGenderTbl;
		this.masterRelationTbl = masterRelationTbl;
		this.masterBloodGroupTbl = masterBloodGroupTbl;
		this.employeePersonalDetailsTbl = employeePersonalDetailsTbl;
		this.familyMemberName = familyMemberName;
		this.dob = dob;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.employeePersonalDetailsTbls = employeePersonalDetailsTbls;
	}

	// Property accessors

	public Integer getEmployeeFamilyMemberId() {
		return this.employeeFamilyMemberId;
	}

	public void setEmployeeFamilyMemberId(Integer employeeFamilyMemberId) {
		this.employeeFamilyMemberId = employeeFamilyMemberId;
	}

	public EmployeeFamilyMemberTbl getEmployeeFamilyMemberTbl() {
		return this.employeeFamilyMemberTbl;
	}

	public void setEmployeeFamilyMemberTbl(
			EmployeeFamilyMemberTbl employeeFamilyMemberTbl) {
		this.employeeFamilyMemberTbl = employeeFamilyMemberTbl;
	}

	public MasterGenderTbl getMasterGenderTbl() {
		return this.masterGenderTbl;
	}

	public void setMasterGenderTbl(MasterGenderTbl masterGenderTbl) {
		this.masterGenderTbl = masterGenderTbl;
	}

	public MasterBloodGroupTbl getMasterBloodGroupTbl() {
		return this.masterBloodGroupTbl;
	}

	public void setMasterBloodGroupTbl(MasterBloodGroupTbl masterBloodGroupTbl) {
		this.masterBloodGroupTbl = masterBloodGroupTbl;
	}

	public EmployeePersonalDetailsTbl getEmployeePersonalDetailsTbl() {
		return this.employeePersonalDetailsTbl;
	}

	public void setEmployeePersonalDetailsTbl(
			EmployeePersonalDetailsTbl employeePersonalDetailsTbl) {
		this.employeePersonalDetailsTbl = employeePersonalDetailsTbl;
	}

	public String getFamilyMemberName() {
		return this.familyMemberName;
	}

	public void setFamilyMemberName(String familyMemberName) {
		this.familyMemberName = familyMemberName;
	}

	public Date getDob() {
		return this.dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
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

	public Set getEmployeePersonalDetailsTbls() {
		return this.employeePersonalDetailsTbls;
	}

	public void setEmployeePersonalDetailsTbls(Set employeePersonalDetailsTbls) {
		this.employeePersonalDetailsTbls = employeePersonalDetailsTbls;
	}

	public MasterRelationTbl getMasterRelationTbl() {
		return masterRelationTbl;
	}

	public void setMasterRelationTbl(MasterRelationTbl masterRelationTbl) {
		this.masterRelationTbl = masterRelationTbl;
	}
	

}