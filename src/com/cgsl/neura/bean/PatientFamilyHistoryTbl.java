package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientFamilyHistoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientFamilyHistoryTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer id;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterIcdCodesTbl masterIcdCodesTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String dcId;
	private String relation;
	private String description;
	private Date generatedDate;
	private String generatedBy;
	private String isDischargePrint;
	private String signOff;
	// Constructors

	/** default constructor */
	public PatientFamilyHistoryTbl() {
	}

	/** full constructor */
	public PatientFamilyHistoryTbl(EpisodeDetailsTbl episodeDetailsTbl,
			MasterIcdCodesTbl masterIcdCodesTbl,
			PatientDetailsTbl patientDetailsTbl, String dcId, String relation,
			String description) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterIcdCodesTbl = masterIcdCodesTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.dcId = dcId;
		this.relation = relation;
		this.description = description;
	}

	// Property accessors

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterIcdCodesTbl getMasterIcdCodesTbl() {
		return this.masterIcdCodesTbl;
	}

	public void setMasterIcdCodesTbl(MasterIcdCodesTbl masterIcdCodesTbl) {
		this.masterIcdCodesTbl = masterIcdCodesTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getDcId() {
		return this.dcId;
	}

	public void setDcId(String dcId) {
		this.dcId = dcId;
	}

	public String getRelation() {
		return this.relation;
	}

	public void setRelation(String relation) {
		this.relation = relation;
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

	public TurnAroundConsTbl getTurnAroundConsTbl() {
		return turnAroundConsTbl;
	}

	public void setTurnAroundConsTbl(TurnAroundConsTbl turnAroundConsTbl) {
		this.turnAroundConsTbl = turnAroundConsTbl;
	}

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	
}