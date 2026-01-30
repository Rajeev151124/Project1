package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * NursingNotesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class NursingNotesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String nursingNotesId;
	private MasterBedTbl masterBedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterWardTbl masterWardTbl;
	private EmpDetailsTbl empDetailsTblByConsultantId;
	private EmpDetailsTbl empDetailsTblByNurseId;
	private String nursingNotesDesc;
	private Date createdDate;
	private String createdBy;
	private Date createdTime;

	// Constructors

	/** default constructor */
	public NursingNotesTbl() {
	}

	/** full constructor */
	public NursingNotesTbl(MasterBedTbl masterBedTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterDepartmentTbl masterDepartmentTbl,
			PatientDetailsTbl patientDetailsTbl, MasterWardTbl masterWardTbl,
			EmpDetailsTbl empDetailsTblByConsultantId,
			EmpDetailsTbl empDetailsTblByNurseId, String nursingNotesDesc,
			Date createdDate, String createdBy, Date createdTime) {
		this.masterBedTbl = masterBedTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.masterWardTbl = masterWardTbl;
		this.empDetailsTblByConsultantId = empDetailsTblByConsultantId;
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
		this.nursingNotesDesc = nursingNotesDesc;
		this.createdDate = createdDate;
		this.createdBy = createdBy;
		this.createdTime = createdTime;
	}

	// Property accessors

	public String getNursingNotesId() {
		return this.nursingNotesId;
	}

	public void setNursingNotesId(String nursingNotesId) {
		this.nursingNotesId = nursingNotesId;
	}

	public MasterBedTbl getMasterBedTbl() {
		return this.masterBedTbl;
	}

	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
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

	public MasterWardTbl getMasterWardTbl() {
		return this.masterWardTbl;
	}

	public void setMasterWardTbl(MasterWardTbl masterWardTbl) {
		this.masterWardTbl = masterWardTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByConsultantId() {
		return this.empDetailsTblByConsultantId;
	}

	public void setEmpDetailsTblByConsultantId(
			EmpDetailsTbl empDetailsTblByConsultantId) {
		this.empDetailsTblByConsultantId = empDetailsTblByConsultantId;
	}

	public EmpDetailsTbl getEmpDetailsTblByNurseId() {
		return this.empDetailsTblByNurseId;
	}

	public void setEmpDetailsTblByNurseId(EmpDetailsTbl empDetailsTblByNurseId) {
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
	}

	public String getNursingNotesDesc() {
		return this.nursingNotesDesc;
	}

	public void setNursingNotesDesc(String nursingNotesDesc) {
		this.nursingNotesDesc = nursingNotesDesc;
	}

	public Date getCreatedDate() {
		return this.createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public String getCreatedBy() {
		return this.createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedTime() {
		return this.createdTime;
	}

	public void setCreatedTime(Date createdTime) {
		this.createdTime = createdTime;
	}

}