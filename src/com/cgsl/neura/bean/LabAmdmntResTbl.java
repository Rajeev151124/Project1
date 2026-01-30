package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * LabAmdmntResTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class LabAmdmntResTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer amdmntResCode;
	private String amdmntReason;

	// Constructors

	/** default constructor */
	public LabAmdmntResTbl() {
	}
	// Property accessors
	public Integer getAmdmntResCode() {
		return this.amdmntResCode;
	}

	public void setAmdmntResCode(Integer amdmntResCode) {
		this.amdmntResCode = amdmntResCode;
	}

	public String getAmdmntReason() {
		return this.amdmntReason;
	}

	public void setAmdmntReason(String amdmntReason) {
		this.amdmntReason = amdmntReason;
	}

}