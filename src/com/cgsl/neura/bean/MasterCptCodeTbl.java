package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterCptCodeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCptCodeTbl implements java.io.Serializable {

	// Fields

	private String cptCodeId;
	private String cptCodeDesc;
	private Set patientProceduresTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCptCodeTbl() {
	}

	/** minimal constructor */
	public MasterCptCodeTbl(String cptCodeId) {
		this.cptCodeId = cptCodeId;
	}

	/** full constructor */
	public MasterCptCodeTbl(String cptCodeId, String cptCodeDesc,
			Set patientProceduresTbls) {
		this.cptCodeId = cptCodeId;
		this.cptCodeDesc = cptCodeDesc;
		this.patientProceduresTbls = patientProceduresTbls;
	}

	// Property accessors

	public String getCptCodeId() {
		return this.cptCodeId;
	}

	public void setCptCodeId(String cptCodeId) {
		this.cptCodeId = cptCodeId;
	}

	public String getCptCodeDesc() {
		return this.cptCodeDesc;
	}

	public void setCptCodeDesc(String cptCodeDesc) {
		this.cptCodeDesc = cptCodeDesc;
	}

	public Set getPatientProceduresTbls() {
		return this.patientProceduresTbls;
	}

	public void setPatientProceduresTbls(Set patientProceduresTbls) {
		this.patientProceduresTbls = patientProceduresTbls;
	}

}