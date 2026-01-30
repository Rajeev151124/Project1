package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterActiveProblemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterActiveProblemsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer activeProblemId;
	private String activeProblemDesc;
	private Set medicalDischargeActiveProblemsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterActiveProblemsTbl() {
	}

	/** full constructor */
	public MasterActiveProblemsTbl(String activeProblemDesc,
			Set medicalDischargeActiveProblemsTbls) {
		this.activeProblemDesc = activeProblemDesc;
		this.medicalDischargeActiveProblemsTbls = medicalDischargeActiveProblemsTbls;
	}

	// Property accessors

	public Integer getActiveProblemId() {
		return this.activeProblemId;
	}

	public void setActiveProblemId(Integer activeProblemId) {
		this.activeProblemId = activeProblemId;
	}

	public String getActiveProblemDesc() {
		return this.activeProblemDesc;
	}

	public void setActiveProblemDesc(String activeProblemDesc) {
		this.activeProblemDesc = activeProblemDesc;
	}

	public Set getMedicalDischargeActiveProblemsTbls() {
		return this.medicalDischargeActiveProblemsTbls;
	}

	public void setMedicalDischargeActiveProblemsTbls(
			Set medicalDischargeActiveProblemsTbls) {
		this.medicalDischargeActiveProblemsTbls = medicalDischargeActiveProblemsTbls;
	}

}