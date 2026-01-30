package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterOrganTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterOrganTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organTypeId;
	private String organTypeDesc;
	private Set donorDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterOrganTypeTbl() {
	}

	/** full constructor */
	public MasterOrganTypeTbl(String organTypeDesc, Set donorDetailsTbls) {
		this.organTypeDesc = organTypeDesc;
		this.donorDetailsTbls = donorDetailsTbls;
	}

	// Property accessors

	public Integer getOrganTypeId() {
		return this.organTypeId;
	}

	public void setOrganTypeId(Integer organTypeId) {
		this.organTypeId = organTypeId;
	}

	public String getOrganTypeDesc() {
		return this.organTypeDesc;
	}

	public void setOrganTypeDesc(String organTypeDesc) {
		this.organTypeDesc = organTypeDesc;
	}

	public Set getDonorDetailsTbls() {
		return this.donorDetailsTbls;
	}

	public void setDonorDetailsTbls(Set donorDetailsTbls) {
		this.donorDetailsTbls = donorDetailsTbls;
	}

}