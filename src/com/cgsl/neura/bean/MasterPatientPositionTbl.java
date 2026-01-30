package com.cgsl.neura.bean;

/**
 * MasterPatientPositionTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPatientPositionTbl implements java.io.Serializable {

	// Fields

	private Integer patientPositionId;
	private String patientPositionDesc;

	// Constructors

	/** default constructor */
	public MasterPatientPositionTbl() {
	}

	/** full constructor */
	public MasterPatientPositionTbl(String patientPositionDesc) {
		this.patientPositionDesc = patientPositionDesc;
	}

	// Property accessors

	public Integer getPatientPositionId() {
		return this.patientPositionId;
	}

	public void setPatientPositionId(Integer patientPositionId) {
		this.patientPositionId = patientPositionId;
	}

	public String getPatientPositionDesc() {
		return this.patientPositionDesc;
	}

	public void setPatientPositionDesc(String patientPositionDesc) {
		this.patientPositionDesc = patientPositionDesc;
	}

}