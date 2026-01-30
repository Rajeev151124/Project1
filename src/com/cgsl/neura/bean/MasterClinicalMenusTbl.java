package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterClinicalMenusTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterClinicalMenusTbl implements java.io.Serializable {

	// Fields

	private Integer clinicalMenusId;
	private String clinicalMenusDesc;
	private Set clinicalMenusUserAssgnTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterClinicalMenusTbl() {
	}

	/** minimal constructor */
	public MasterClinicalMenusTbl(Integer clinicalMenusId) {
		this.clinicalMenusId = clinicalMenusId;
	}

	/** full constructor */
	public MasterClinicalMenusTbl(Integer clinicalMenusId,
			String clinicalMenusDesc, Set clinicalMenusUserAssgnTbls) {
		this.clinicalMenusId = clinicalMenusId;
		this.clinicalMenusDesc = clinicalMenusDesc;
		this.clinicalMenusUserAssgnTbls = clinicalMenusUserAssgnTbls;
	}

	// Property accessors

	public Integer getClinicalMenusId() {
		return this.clinicalMenusId;
	}

	public void setClinicalMenusId(Integer clinicalMenusId) {
		this.clinicalMenusId = clinicalMenusId;
	}

	public String getClinicalMenusDesc() {
		return this.clinicalMenusDesc;
	}

	public void setClinicalMenusDesc(String clinicalMenusDesc) {
		this.clinicalMenusDesc = clinicalMenusDesc;
	}

	public Set getClinicalMenusUserAssgnTbls() {
		return this.clinicalMenusUserAssgnTbls;
	}

	public void setClinicalMenusUserAssgnTbls(Set clinicalMenusUserAssgnTbls) {
		this.clinicalMenusUserAssgnTbls = clinicalMenusUserAssgnTbls;
	}

}