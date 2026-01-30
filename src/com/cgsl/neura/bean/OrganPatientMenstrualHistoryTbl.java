package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientMenstrualHistoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatientMenstrualHistoryTbl extends ActionForm implements java.io.Serializable {

	private Integer id;
	private MasterMenstrualHistoryTbl masterMenstrualHistoryTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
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
	private Date generatedTime;
	
	private int ageAtMenoPause;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public MasterMenstrualHistoryTbl getMasterMenstrualHistoryTbl() {
		return masterMenstrualHistoryTbl;
	}
	public void setMasterMenstrualHistoryTbl(
			MasterMenstrualHistoryTbl masterMenstrualHistoryTbl) {
		this.masterMenstrualHistoryTbl = masterMenstrualHistoryTbl;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	
	public Integer getMonths() {
		return months;
	}
	public void setMonths(Integer months) {
		this.months = months;
	}
	public Integer getYears() {
		return years;
	}
	public void setYears(Integer years) {
		this.years = years;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public String getContraception() {
		return contraception;
	}
	public void setContraception(String contraception) {
		this.contraception = contraception;
	}
	public String getMenstrualCyle() {
		return menstrualCyle;
	}
	public void setMenstrualCyle(String menstrualCyle) {
		this.menstrualCyle = menstrualCyle;
	}
	public String getEdd() {
		return edd;
	}
	public void setEdd(String edd) {
		this.edd = edd;
	}
	public Integer getDaysCycle() {
		return daysCycle;
	}
	public void setDaysCycle(Integer daysCycle) {
		this.daysCycle = daysCycle;
	}
	public String getPeriodOfGestation() {
		return periodOfGestation;
	}
	public void setPeriodOfGestation(String periodOfGestation) {
		this.periodOfGestation = periodOfGestation;
	}
	public String getDescription() {
		return description;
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
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public int getAgeAtMenoPause() {
		return ageAtMenoPause;
	}
	public void setAgeAtMenoPause(int ageAtMenoPause) {
		this.ageAtMenoPause = ageAtMenoPause;
	}
	
	
	
	
	
	
	
	
	
	

}