package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterFinding1Tbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterFinding1Tbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer findingId1;
	private MasterAssessmentTbl masterAssessmentTbl;
	private String findingDesc1;
	private Set masterFinding2Tbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterFinding1Tbl() {
	}

	/** full constructor */
	public MasterFinding1Tbl(MasterAssessmentTbl masterAssessmentTbl,
			String findingDesc1, Set masterFinding2Tbls) {
		this.masterAssessmentTbl = masterAssessmentTbl;
		this.findingDesc1 = findingDesc1;
		this.masterFinding2Tbls = masterFinding2Tbls;
	}

	// Property accessors

	public Integer getFindingId1() {
		return this.findingId1;
	}

	public void setFindingId1(Integer findingId1) {
		this.findingId1 = findingId1;
	}

	public MasterAssessmentTbl getMasterAssessmentTbl() {
		return this.masterAssessmentTbl;
	}

	public void setMasterAssessmentTbl(MasterAssessmentTbl masterAssessmentTbl) {
		this.masterAssessmentTbl = masterAssessmentTbl;
	}

	public String getFindingDesc1() {
		return this.findingDesc1;
	}

	public void setFindingDesc1(String findingDesc1) {
		this.findingDesc1 = findingDesc1;
	}

	public Set getMasterFinding2Tbls() {
		return this.masterFinding2Tbls;
	}

	public void setMasterFinding2Tbls(Set masterFinding2Tbls) {
		this.masterFinding2Tbls = masterFinding2Tbls;
	}

}