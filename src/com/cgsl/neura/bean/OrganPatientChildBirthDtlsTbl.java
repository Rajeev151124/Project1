package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class OrganPatientChildBirthDtlsTbl extends ActionForm implements java.io.Serializable{
	private int organId;
	private PatientDetailsTbl PatientDetailsTbl;
	private EpisodeDetailsTbl EpisodeDetailsTbl;
	private String dcId;
	private String methodOfDelivery;
	private String babyGender;
	private String isDischargePrint;
	private int monthYear;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	
	public int getOrganId() {
		return organId;
	}
	public void setOrganId(int organId) {
		this.organId = organId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return PatientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		PatientDetailsTbl = patientDetailsTbl;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return EpisodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		EpisodeDetailsTbl = episodeDetailsTbl;
	}
	
	public String getDcId() {
		return dcId;
	}
	public void setDcId(String dcId) {
		this.dcId = dcId;
	}
	public String getMethodOfDelivery() {
		return methodOfDelivery;
	}
	public void setMethodOfDelivery(String methodOfDelivery) {
		this.methodOfDelivery = methodOfDelivery;
	}
	public String getBabyGender() {
		return babyGender;
	}
	public void setBabyGender(String babyGender) {
		this.babyGender = babyGender;
	}
	public String getIsDischargePrint() {
		return isDischargePrint;
	}
	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}
	public int getMonthYear() {
		return monthYear;
	}
	public void setMonthYear(int monthYear) {
		this.monthYear = monthYear;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	
}
