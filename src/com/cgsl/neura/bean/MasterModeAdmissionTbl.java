package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterModeAdmissionTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterModeAdmissionTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer modeId;
	private String modeDesc;
	private Set nurseAssessmentFormTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterModeAdmissionTbl() {
	}

	/** full constructor */
	public MasterModeAdmissionTbl(String modeDesc, Set nurseAssessmentFormTbls) {
		this.modeDesc = modeDesc;
		this.nurseAssessmentFormTbls = nurseAssessmentFormTbls;
	}

	// Property accessors

	public Integer getModeId() {
		return this.modeId;
	}

	public void setModeId(Integer modeId) {
		this.modeId = modeId;
	}

	public String getModeDesc() {
		return this.modeDesc;
	}

	public void setModeDesc(String modeDesc) {
		this.modeDesc = modeDesc;
	}

	public Set getNurseAssessmentFormTbls() {
		return this.nurseAssessmentFormTbls;
	}

	public void setNurseAssessmentFormTbls(Set nurseAssessmentFormTbls) {
		this.nurseAssessmentFormTbls = nurseAssessmentFormTbls;
	}

}