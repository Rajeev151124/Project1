package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PatientProceduresTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientProceduresTbl implements java.io.Serializable {

	// Fields

	private Integer patientProceduresId;
	private MasterCptCodeTbl masterCptCodeTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private UserProfilesTbl userProfilesTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String description;
	private String captureFrom;
	private Date generatedDate;
	private String isDischargePrint;
	private Date dateOfProcedure;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public PatientProceduresTbl() {
	}

	/** minimal constructor */
	public PatientProceduresTbl(Integer patientProceduresId) {
		this.patientProceduresId = patientProceduresId;
	}

	/** full constructor */
	public PatientProceduresTbl(Integer patientProceduresId,
			MasterCptCodeTbl masterCptCodeTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, String description,
			String captureFrom) {
		this.patientProceduresId = patientProceduresId;
		this.masterCptCodeTbl = masterCptCodeTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.description = description;
		this.captureFrom = captureFrom;
	}

	// Property accessors

	public Integer getPatientProceduresId() {
		return this.patientProceduresId;
	}

	public void setPatientProceduresId(Integer patientProceduresId) {
		this.patientProceduresId = patientProceduresId;
	}

	public MasterCptCodeTbl getMasterCptCodeTbl() {
		return this.masterCptCodeTbl;
	}

	public void setMasterCptCodeTbl(MasterCptCodeTbl masterCptCodeTbl) {
		this.masterCptCodeTbl = masterCptCodeTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public TurnAroundConsTbl getTurnAroundConsTbl() {
		return turnAroundConsTbl;
	}

	public void setTurnAroundConsTbl(TurnAroundConsTbl turnAroundConsTbl) {
		this.turnAroundConsTbl = turnAroundConsTbl;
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

	public String getIsDischargePrint() {
		return isDischargePrint;
	}

	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}

	public Date getDateOfProcedure() {
		return dateOfProcedure;
	}

	public void setDateOfProcedure(Date dateOfProcedure) {
		this.dateOfProcedure = dateOfProcedure;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	
	
}