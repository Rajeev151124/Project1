package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * DieticianWorklistOpdTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DieticianWorklistOpdTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer dieticianWorklistOpdId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EmpDetailsTbl empDetailsTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String diagnosis;
	private String comments;
	private Date generatedDate;

	// Constructors

	/** default constructor */
	public DieticianWorklistOpdTbl() {
	}

	/** minimal constructor */
	public DieticianWorklistOpdTbl(Integer dieticianWorklistOpdId) {
		this.dieticianWorklistOpdId = dieticianWorklistOpdId;
	}

	/** full constructor */
	public DieticianWorklistOpdTbl(Integer dieticianWorklistOpdId,
			EpisodeDetailsTbl episodeDetailsTbl, EmpDetailsTbl empDetailsTbl,
			MasterDepartmentTbl masterDepartmentTbl,
			PatientDetailsTbl patientDetailsTbl, String diagnosis,
			String comments, Date generatedDate) {
		this.dieticianWorklistOpdId = dieticianWorklistOpdId;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.empDetailsTbl = empDetailsTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.diagnosis = diagnosis;
		this.comments = comments;
		this.generatedDate = generatedDate;
	}

	// Property accessors

	public Integer getDieticianWorklistOpdId() {
		return this.dieticianWorklistOpdId;
	}

	public void setDieticianWorklistOpdId(Integer dieticianWorklistOpdId) {
		this.dieticianWorklistOpdId = dieticianWorklistOpdId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getDiagnosis() {
		return this.diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

}