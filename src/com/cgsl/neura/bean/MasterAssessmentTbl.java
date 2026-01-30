package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterAssessmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAssessmentTbl extends ActionForm implements java.io.Serializable{

	// Fields

	private Integer assesssmentId;
	private MasterRosExaminationTbl masterRosExaminationTbl;
	private String assesssmentDesc;
	private Set masterFinding1Tbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterAssessmentTbl() {
	}

	/** full constructor */
	public MasterAssessmentTbl(MasterRosExaminationTbl masterRosExaminationTbl,
			String assesssmentDesc, Set masterFinding1Tbls) {
		this.masterRosExaminationTbl = masterRosExaminationTbl;
		this.assesssmentDesc = assesssmentDesc;
		this.masterFinding1Tbls = masterFinding1Tbls;
	}

	// Property accessors

	public Integer getAssesssmentId() {
		return this.assesssmentId;
	}

	public void setAssesssmentId(Integer assesssmentId) {
		this.assesssmentId = assesssmentId;
	}

	public MasterRosExaminationTbl getMasterRosExaminationTbl() {
		return this.masterRosExaminationTbl;
	}

	public void setMasterRosExaminationTbl(
			MasterRosExaminationTbl masterRosExaminationTbl) {
		this.masterRosExaminationTbl = masterRosExaminationTbl;
	}

	public String getAssesssmentDesc() {
		return this.assesssmentDesc;
	}

	public void setAssesssmentDesc(String assesssmentDesc) {
		this.assesssmentDesc = assesssmentDesc;
	}

	public Set getMasterFinding1Tbls() {
		return this.masterFinding1Tbls;
	}

	public void setMasterFinding1Tbls(Set masterFinding1Tbls) {
		this.masterFinding1Tbls = masterFinding1Tbls;
	}

}