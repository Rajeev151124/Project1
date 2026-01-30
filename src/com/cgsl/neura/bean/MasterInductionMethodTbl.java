package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterInductionMethodTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterInductionMethodTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer inductionMethodId;
	private String inductionMethodDesc;
	private Set patientVitalsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterInductionMethodTbl() {
	}

	/** full constructor */
	public MasterInductionMethodTbl(String inductionMethodDesc,
			Set patientVitalsTbls) {
		this.inductionMethodDesc = inductionMethodDesc;
		this.patientVitalsTbls = patientVitalsTbls;
	}

	// Property accessors

	public Integer getInductionMethodId() {
		return this.inductionMethodId;
	}

	public void setInductionMethodId(Integer inductionMethodId) {
		this.inductionMethodId = inductionMethodId;
	}

	public String getInductionMethodDesc() {
		return this.inductionMethodDesc;
	}

	public void setInductionMethodDesc(String inductionMethodDesc) {
		this.inductionMethodDesc = inductionMethodDesc;
	}

	public Set getPatientVitalsTbls() {
		return this.patientVitalsTbls;
	}

	public void setPatientVitalsTbls(Set patientVitalsTbls) {
		this.patientVitalsTbls = patientVitalsTbls;
	}

}