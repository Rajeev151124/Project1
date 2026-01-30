package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterDonorTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDonorTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer donorTypeId;
	private String donorTypeDesc;
	private Set donorDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterDonorTypeTbl() {
	}

	/** full constructor */
	public MasterDonorTypeTbl(String donorTypeDesc, Set donorDetailsTbls) {
		this.donorTypeDesc = donorTypeDesc;
		this.donorDetailsTbls = donorDetailsTbls;
	}

	// Property accessors

	public Integer getDonorTypeId() {
		return this.donorTypeId;
	}

	public void setDonorTypeId(Integer donorTypeId) {
		this.donorTypeId = donorTypeId;
	}

	public String getDonorTypeDesc() {
		return this.donorTypeDesc;
	}

	public void setDonorTypeDesc(String donorTypeDesc) {
		this.donorTypeDesc = donorTypeDesc;
	}

	public Set getDonorDetailsTbls() {
		return this.donorDetailsTbls;
	}

	public void setDonorDetailsTbls(Set donorDetailsTbls) {
		this.donorDetailsTbls = donorDetailsTbls;
	}

}