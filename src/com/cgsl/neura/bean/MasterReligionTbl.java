package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterReligionTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterReligionTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer religionId;
	private String religionDesc;
	private Set empDetailsTbls = new HashSet(0);
	private Set patientDetailsTbls = new HashSet(0);
	private Set donorDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterReligionTbl() {
	}

	/** full constructor */
	public MasterReligionTbl(String religionDesc, Set empDetailsTbls,
			Set patientDetailsTbls, Set donorDetailsTbls) {
		this.religionDesc = religionDesc;
		this.empDetailsTbls = empDetailsTbls;
		this.patientDetailsTbls = patientDetailsTbls;
		this.donorDetailsTbls = donorDetailsTbls;
	}

	// Property accessors

	public Integer getReligionId() {
		return this.religionId;
	}

	public void setReligionId(Integer religionId) {
		this.religionId = religionId;
	}

	public String getReligionDesc() {
		return this.religionDesc;
	}

	public void setReligionDesc(String religionDesc) {
		this.religionDesc = religionDesc;
	}

	public Set getEmpDetailsTbls() {
		return this.empDetailsTbls;
	}

	public void setEmpDetailsTbls(Set empDetailsTbls) {
		this.empDetailsTbls = empDetailsTbls;
	}

	public Set getPatientDetailsTbls() {
		return this.patientDetailsTbls;
	}

	public void setPatientDetailsTbls(Set patientDetailsTbls) {
		this.patientDetailsTbls = patientDetailsTbls;
	}

	public Set getDonorDetailsTbls() {
		return this.donorDetailsTbls;
	}

	public void setDonorDetailsTbls(Set donorDetailsTbls) {
		this.donorDetailsTbls = donorDetailsTbls;
	}

}