package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterAvailabilityCheckTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAvailabilityCheckTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer availabilityCheckId;
	private String availabilityCheckDesc;
	private Set masterMaterialMrpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterAvailabilityCheckTbl() {
	}

	/** full constructor */
	public MasterAvailabilityCheckTbl(String availabilityCheckDesc,
			Set masterMaterialMrpTbls) {
		this.availabilityCheckDesc = availabilityCheckDesc;
		this.masterMaterialMrpTbls = masterMaterialMrpTbls;
	}

	// Property accessors

	public Integer getAvailabilityCheckId() {
		return this.availabilityCheckId;
	}

	public void setAvailabilityCheckId(Integer availabilityCheckId) {
		this.availabilityCheckId = availabilityCheckId;
	}

	public String getAvailabilityCheckDesc() {
		return this.availabilityCheckDesc;
	}

	public void setAvailabilityCheckDesc(String availabilityCheckDesc) {
		this.availabilityCheckDesc = availabilityCheckDesc;
	}

	public Set getMasterMaterialMrpTbls() {
		return this.masterMaterialMrpTbls;
	}

	public void setMasterMaterialMrpTbls(Set masterMaterialMrpTbls) {
		this.masterMaterialMrpTbls = masterMaterialMrpTbls;
	}

}