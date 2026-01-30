package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterPatientStatusTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPatientStatusTbl extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer patientStatusId;
	private String patientStatusDesc;
	private Set medicalDischargeDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterPatientStatusTbl() {
	}

	/** full constructor */
	public MasterPatientStatusTbl(String patientStatusDesc,
			Set medicalDischargeDetailsTbls) {
		this.patientStatusDesc = patientStatusDesc;
		this.medicalDischargeDetailsTbls = medicalDischargeDetailsTbls;
	}

	// Property accessors

	public Integer getPatientStatusId() {
		return this.patientStatusId;
	}

	public void setPatientStatusId(Integer patientStatusId) {
		this.patientStatusId = patientStatusId;
	}

	public String getPatientStatusDesc() {
		return this.patientStatusDesc;
	}

	public void setPatientStatusDesc(String patientStatusDesc) {
		this.patientStatusDesc = patientStatusDesc;
	}

	public Set getMedicalDischargeDetailsTbls() {
		return this.medicalDischargeDetailsTbls;
	}

	public void setMedicalDischargeDetailsTbls(Set medicalDischargeDetailsTbls) {
		this.medicalDischargeDetailsTbls = medicalDischargeDetailsTbls;
	}

}