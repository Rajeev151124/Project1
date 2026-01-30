package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientOccupationalHistoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientOccupationalHistoryTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer id;
	private MasterOccupationalHistoryTbl masterOccupationalHistoryTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String dcId;
	private String description;
	private Date generatedDate;
	private String generatedBy;
	private String isDischargePrint;
	private String signOff;
	
	// Constructors

	/** default constructor */
	public PatientOccupationalHistoryTbl() {
	}

	/** full constructor */
	public PatientOccupationalHistoryTbl(
			MasterOccupationalHistoryTbl masterOccupationalHistoryTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, String dcId, String description) {
		this.masterOccupationalHistoryTbl = masterOccupationalHistoryTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.dcId = dcId;
		this.description = description;
	}

	// Property accessors

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public MasterOccupationalHistoryTbl getMasterOccupationalHistoryTbl() {
		return this.masterOccupationalHistoryTbl;
	}

	public void setMasterOccupationalHistoryTbl(
			MasterOccupationalHistoryTbl masterOccupationalHistoryTbl) {
		this.masterOccupationalHistoryTbl = masterOccupationalHistoryTbl;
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

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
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