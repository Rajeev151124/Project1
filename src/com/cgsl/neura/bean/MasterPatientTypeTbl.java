package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterPatientTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPatientTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer patientTypeId;
	private String patientTypeDesc;
	private Set patientDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterPatientTypeTbl() {
	}

	/** full constructor */
	public MasterPatientTypeTbl(String patientTypeDesc, Set patientDetailsTbls) {
		this.patientTypeDesc = patientTypeDesc;
		this.patientDetailsTbls = patientDetailsTbls;
	}

	// Property accessors

	public Integer getPatientTypeId() {
		return this.patientTypeId;
	}

	public void setPatientTypeId(Integer patientTypeId) {
		this.patientTypeId = patientTypeId;
	}

	public String getPatientTypeDesc() {
		return this.patientTypeDesc;
	}

	public void setPatientTypeDesc(String patientTypeDesc) {
		this.patientTypeDesc = patientTypeDesc;
	}

	public Set getPatientDetailsTbls() {
		return this.patientDetailsTbls;
	}

	public void setPatientDetailsTbls(Set patientDetailsTbls) {
		this.patientDetailsTbls = patientDetailsTbls;
	}

}