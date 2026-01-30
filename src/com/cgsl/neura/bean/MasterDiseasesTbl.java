package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterDiseasesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDiseasesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer diseasesId;
	private String diseasesDesc;
	private Set donorDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterDiseasesTbl() {
	}

	/** full constructor */
	public MasterDiseasesTbl(String diseasesDesc, Set donorDetailsTbls) {
		this.diseasesDesc = diseasesDesc;
		this.donorDetailsTbls = donorDetailsTbls;
	}

	// Property accessors

	public Integer getDiseasesId() {
		return this.diseasesId;
	}

	public void setDiseasesId(Integer diseasesId) {
		this.diseasesId = diseasesId;
	}

	public String getDiseasesDesc() {
		return this.diseasesDesc;
	}

	public void setDiseasesDesc(String diseasesDesc) {
		this.diseasesDesc = diseasesDesc;
	}

	public Set getDonorDetailsTbls() {
		return this.donorDetailsTbls;
	}

	public void setDonorDetailsTbls(Set donorDetailsTbls) {
		this.donorDetailsTbls = donorDetailsTbls;
	}

}