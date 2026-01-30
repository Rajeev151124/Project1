package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientMenstrualHistoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientMenstrualHistoryTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer id;
	private MasterMenstrualHistoryTbl masterMenstrualHistoryTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String dcId;
	private Integer months;
	private Integer years;
	private Date date;
	private String contraception;
	private String menstrualCyle;
	private String edd;
	private Integer daysCycle;
	private String periodOfGestation;
	private String description;
	private Date generatedDate;
	private String generatedBy;
	private String isDischargePrint;
	private String signOff;
	// Constructors

	/** default constructor */
	public PatientMenstrualHistoryTbl() {
	}

	/** full constructor */
	public PatientMenstrualHistoryTbl(
			MasterMenstrualHistoryTbl masterMenstrualHistoryTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, String dcId, Integer months,
			Integer years, Date date, String contraception,
			String menstrualCyle, String edd, Integer daysCycle,
			String periodOfGestation, String description) {
		this.masterMenstrualHistoryTbl = masterMenstrualHistoryTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.dcId = dcId;
		this.months = months;
		this.years = years;
		this.date = date;
		this.contraception = contraception;
		this.menstrualCyle = menstrualCyle;
		this.edd = edd;
		this.daysCycle = daysCycle;
		this.periodOfGestation = periodOfGestation;
		this.description = description;
	}

	// Property accessors

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public MasterMenstrualHistoryTbl getMasterMenstrualHistoryTbl() {
		return this.masterMenstrualHistoryTbl;
	}

	public void setMasterMenstrualHistoryTbl(
			MasterMenstrualHistoryTbl masterMenstrualHistoryTbl) {
		this.masterMenstrualHistoryTbl = masterMenstrualHistoryTbl;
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

	public Date getDate() {
		return this.date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getContraception() {
		return this.contraception;
	}

	public void setContraception(String contraception) {
		this.contraception = contraception;
	}

	public String getMenstrualCyle() {
		return this.menstrualCyle;
	}

	public void setMenstrualCyle(String menstrualCyle) {
		this.menstrualCyle = menstrualCyle;
	}

	public String getEdd() {
		return this.edd;
	}

	public void setEdd(String edd) {
		this.edd = edd;
	}

	public Integer getDaysCycle() {
		return this.daysCycle;
	}

	public void setDaysCycle(Integer daysCycle) {
		this.daysCycle = daysCycle;
	}

	public String getPeriodOfGestation() {
		return this.periodOfGestation;
	}

	public void setPeriodOfGestation(String periodOfGestation) {
		this.periodOfGestation = periodOfGestation;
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