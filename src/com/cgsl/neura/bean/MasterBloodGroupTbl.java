package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterBloodGroupTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterBloodGroupTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer bloodGroupId;
	private String bloodGroupDesc;
	private Set donorDetailsTbls = new HashSet(0);
	private Set patientDetailsTbls = new HashSet(0);
	private Set empDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterBloodGroupTbl() {
	}

	/** full constructor */
	public MasterBloodGroupTbl(String bloodGroupDesc, Set donorDetailsTbls,
			Set patientDetailsTbls, Set empDetailsTbls) {
		this.bloodGroupDesc = bloodGroupDesc;
		this.donorDetailsTbls = donorDetailsTbls;
		this.patientDetailsTbls = patientDetailsTbls;
		this.empDetailsTbls = empDetailsTbls;
	}

	// Property accessors

	public Integer getBloodGroupId() {
		return this.bloodGroupId;
	}

	public void setBloodGroupId(Integer bloodGroupId) {
		this.bloodGroupId = bloodGroupId;
	}

	public String getBloodGroupDesc() {
		return this.bloodGroupDesc;
	}

	public void setBloodGroupDesc(String bloodGroupDesc) {
		this.bloodGroupDesc = bloodGroupDesc;
	}

	public Set getDonorDetailsTbls() {
		return this.donorDetailsTbls;
	}

	public void setDonorDetailsTbls(Set donorDetailsTbls) {
		this.donorDetailsTbls = donorDetailsTbls;
	}

	public Set getPatientDetailsTbls() {
		return this.patientDetailsTbls;
	}

	public void setPatientDetailsTbls(Set patientDetailsTbls) {
		this.patientDetailsTbls = patientDetailsTbls;
	}

	public Set getEmpDetailsTbls() {
		return this.empDetailsTbls;
	}

	public void setEmpDetailsTbls(Set empDetailsTbls) {
		this.empDetailsTbls = empDetailsTbls;
	}

}