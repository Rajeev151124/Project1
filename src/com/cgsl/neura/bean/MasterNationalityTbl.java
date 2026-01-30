package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterNationalityTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterNationalityTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer nationalityId;
	private String nationalityDesc;
	private Byte nationalityFlag;
	private Set donorDetailsTbls = new HashSet(0);
	private Set patientDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterNationalityTbl() {
	}

	/** full constructor */
	public MasterNationalityTbl(String nationalityDesc, Byte nationalityFlag,
			Set donorDetailsTbls, Set patientDetailsTbls) {
		this.nationalityDesc = nationalityDesc;
		this.nationalityFlag = nationalityFlag;
		this.donorDetailsTbls = donorDetailsTbls;
		this.patientDetailsTbls = patientDetailsTbls;
	}

	// Property accessors

	public Integer getNationalityId() {
		return this.nationalityId;
	}

	public void setNationalityId(Integer nationalityId) {
		this.nationalityId = nationalityId;
	}

	public String getNationalityDesc() {
		return this.nationalityDesc;
	}

	public void setNationalityDesc(String nationalityDesc) {
		this.nationalityDesc = nationalityDesc;
	}

	public Byte getNationalityFlag() {
		return this.nationalityFlag;
	}

	public void setNationalityFlag(Byte nationalityFlag) {
		this.nationalityFlag = nationalityFlag;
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

}