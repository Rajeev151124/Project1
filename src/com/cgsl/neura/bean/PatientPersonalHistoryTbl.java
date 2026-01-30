package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientPersonalHistoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientPersonalHistoryTbl extends ActionForm implements java.io.Serializable  {

	// Fields

	private Integer id;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterPersonalHistoryTbl masterPersonalHistoryTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String dcId;
	private String description;
	private Integer months;
	private Integer years;
	private Integer quantity;
	private String dietType;
	private Date generatedDate;
	private String generatedBy;
	private String isDischargePrint;
	private String signOff;
	// Constructors

	/** default constructor */
	public PatientPersonalHistoryTbl() {
	}

	/** full constructor */
	public PatientPersonalHistoryTbl(EpisodeDetailsTbl episodeDetailsTbl,
			MasterPersonalHistoryTbl masterPersonalHistoryTbl,
			PatientDetailsTbl patientDetailsTbl, String dcId,
			String description, Integer months, Integer years,
			Integer quantity, String dietType) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterPersonalHistoryTbl = masterPersonalHistoryTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.dcId = dcId;
		this.description = description;
		this.months = months;
		this.years = years;
		this.quantity = quantity;
		this.dietType = dietType;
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

	public MasterPersonalHistoryTbl getMasterPersonalHistoryTbl() {
		return this.masterPersonalHistoryTbl;
	}

	public void setMasterPersonalHistoryTbl(
			MasterPersonalHistoryTbl masterPersonalHistoryTbl) {
		this.masterPersonalHistoryTbl = masterPersonalHistoryTbl;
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

	public Integer getMonths() {
		return this.months;
	}

	public void setMonths(Integer months) {
		this.months = months;
	}

	public Integer getYears() {
		return this.years;
	}

	public void setYears(Integer years) {
		this.years = years;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public String getDietType() {
		return this.dietType;
	}

	public void setDietType(String dietType) {
		this.dietType = dietType;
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