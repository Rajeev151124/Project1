package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterGenderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterGenderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer genderId;
	private String genderDesc;
	private Set donorDetailsTbls = new HashSet(0);
	private Set empDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterGenderTbl() {
	}

	/** full constructor */
	public MasterGenderTbl(String genderDesc, Set donorDetailsTbls,
			Set empDetailsTbls) {
		this.genderDesc = genderDesc;
		this.donorDetailsTbls = donorDetailsTbls;
		this.empDetailsTbls = empDetailsTbls;
	}

	// Property accessors

	public Integer getGenderId() {
		return this.genderId;
	}

	public void setGenderId(Integer genderId) {
		this.genderId = genderId;
	}

	public String getGenderDesc() {
		return this.genderDesc;
	}

	public void setGenderDesc(String genderDesc) {
		this.genderDesc = genderDesc;
	}

	public Set getDonorDetailsTbls() {
		return this.donorDetailsTbls;
	}

	public void setDonorDetailsTbls(Set donorDetailsTbls) {
		this.donorDetailsTbls = donorDetailsTbls;
	}

	public Set getEmpDetailsTbls() {
		return this.empDetailsTbls;
	}

	public void setEmpDetailsTbls(Set empDetailsTbls) {
		this.empDetailsTbls = empDetailsTbls;
	}

}