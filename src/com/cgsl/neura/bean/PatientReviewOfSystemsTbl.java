package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientReviewOfSystemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientReviewOfSystemsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer id;
	private MasterFinding3Tbl masterFinding3Tbl;
	private MasterFinding4Tbl masterFinding4Tbl;
	private MasterReviewSystemsTbl masterReviewSystemsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterRosExaminationTbl masterRosExaminationTbl;
	private MasterFinding2Tbl masterFinding2Tbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterFinding1Tbl masterFinding1Tbl;
	private MasterAssessmentTbl masterAssessmentTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String dcId;
	private String duration;
	private String description;
	private String captureFrom;
	private Date generatedDate;
	private String generatedBy;
	private String isDischargePrint;
	private String signOff;
	// Constructors

	/** default constructor */
	public PatientReviewOfSystemsTbl() {
	}

	/** full constructor */
	public PatientReviewOfSystemsTbl(MasterFinding3Tbl masterFinding3Tbl,
			MasterFinding4Tbl masterFinding4Tbl,
			MasterReviewSystemsTbl masterReviewSystemsTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterRosExaminationTbl masterRosExaminationTbl,
			MasterFinding2Tbl masterFinding2Tbl,
			PatientDetailsTbl patientDetailsTbl,
			MasterFinding1Tbl masterFinding1Tbl,
			MasterAssessmentTbl masterAssessmentTbl, String dcId,
			String duration, String description, String captureFrom) {
		this.masterFinding3Tbl = masterFinding3Tbl;
		this.masterFinding4Tbl = masterFinding4Tbl;
		this.masterReviewSystemsTbl = masterReviewSystemsTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterRosExaminationTbl = masterRosExaminationTbl;
		this.masterFinding2Tbl = masterFinding2Tbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.masterFinding1Tbl = masterFinding1Tbl;
		this.masterAssessmentTbl = masterAssessmentTbl;
		this.dcId = dcId;
		this.duration = duration;
		this.description = description;
		this.captureFrom = captureFrom;
	}

	// Property accessors

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public MasterFinding3Tbl getMasterFinding3Tbl() {
		return this.masterFinding3Tbl;
	}

	public void setMasterFinding3Tbl(MasterFinding3Tbl masterFinding3Tbl) {
		this.masterFinding3Tbl = masterFinding3Tbl;
	}

	public MasterFinding4Tbl getMasterFinding4Tbl() {
		return this.masterFinding4Tbl;
	}

	public void setMasterFinding4Tbl(MasterFinding4Tbl masterFinding4Tbl) {
		this.masterFinding4Tbl = masterFinding4Tbl;
	}

	public MasterReviewSystemsTbl getMasterReviewSystemsTbl() {
		return this.masterReviewSystemsTbl;
	}

	public void setMasterReviewSystemsTbl(
			MasterReviewSystemsTbl masterReviewSystemsTbl) {
		this.masterReviewSystemsTbl = masterReviewSystemsTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterRosExaminationTbl getMasterRosExaminationTbl() {
		return masterRosExaminationTbl;
	}

	public void setMasterRosExaminationTbl(
			MasterRosExaminationTbl masterRosExaminationTbl) {
		this.masterRosExaminationTbl = masterRosExaminationTbl;
	}

	public MasterFinding2Tbl getMasterFinding2Tbl() {
		return this.masterFinding2Tbl;
	}

	public void setMasterFinding2Tbl(MasterFinding2Tbl masterFinding2Tbl) {
		this.masterFinding2Tbl = masterFinding2Tbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterFinding1Tbl getMasterFinding1Tbl() {
		return this.masterFinding1Tbl;
	}

	public void setMasterFinding1Tbl(MasterFinding1Tbl masterFinding1Tbl) {
		this.masterFinding1Tbl = masterFinding1Tbl;
	}

	public MasterAssessmentTbl getMasterAssessmentTbl() {
		return this.masterAssessmentTbl;
	}

	public void setMasterAssessmentTbl(MasterAssessmentTbl masterAssessmentTbl) {
		this.masterAssessmentTbl = masterAssessmentTbl;
	}

	public TurnAroundConsTbl getTurnAroundConsTbl() {
		return turnAroundConsTbl;
	}

	public void setTurnAroundConsTbl(TurnAroundConsTbl turnAroundConsTbl) {
		this.turnAroundConsTbl = turnAroundConsTbl;
	}

	public String getDcId() {
		return this.dcId;
	}

	public void setDcId(String dcId) {
		this.dcId = dcId;
	}

	public String getDuration() {
		return this.duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCaptureFrom() {
		return this.captureFrom;
	}

	public void setCaptureFrom(String captureFrom) {
		this.captureFrom = captureFrom;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getIsDischargePrint() {
		return isDischargePrint;
	}

	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	

}