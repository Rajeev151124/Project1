package com.cgsl.neura.hrBean;

import java.sql.Timestamp;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * EmployeeFamilyMemberTbl entity. @author MyEclipse Persistence Tools
 */

public class EmployeeFamilyMemberTbl implements java.io.Serializable {

	// Fields

	private Long memberId;
	private String familyMember;
	private String memberDesc;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Set employeeFamilyMemberDependentsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public EmployeeFamilyMemberTbl() {
	}

	/** minimal constructor */
	public EmployeeFamilyMemberTbl(Long memberId) {
		this.memberId = memberId;
	}

	/** full constructor */
	public EmployeeFamilyMemberTbl(Long memberId, String familyMember,
			String memberDesc, String generatedBy, Date generatedDate,
			Timestamp generatedTime, Set employeeFamilyMemberDependentsTbls) {
		this.memberId = memberId;
		this.familyMember = familyMember;
		this.memberDesc = memberDesc;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.employeeFamilyMemberDependentsTbls = employeeFamilyMemberDependentsTbls;
	}

	// Property accessors

	public Long getMemberId() {
		return this.memberId;
	}

	public void setMemberId(Long memberId) {
		this.memberId = memberId;
	}

	public String getFamilyMember() {
		return this.familyMember;
	}

	public void setFamilyMember(String familyMember) {
		this.familyMember = familyMember;
	}

	public String getMemberDesc() {
		return this.memberDesc;
	}

	public void setMemberDesc(String memberDesc) {
		this.memberDesc = memberDesc;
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

	public Set getEmployeeFamilyMemberDependentsTbls() {
		return this.employeeFamilyMemberDependentsTbls;
	}

	public void setEmployeeFamilyMemberDependentsTbls(
			Set employeeFamilyMemberDependentsTbls) {
		this.employeeFamilyMemberDependentsTbls = employeeFamilyMemberDependentsTbls;
	}

}