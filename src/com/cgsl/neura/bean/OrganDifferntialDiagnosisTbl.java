package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class OrganDifferntialDiagnosisTbl extends ActionForm implements java.io.Serializable{
	private int differntialid;
	private PatientDetailsTbl PatientDetailsTbl;
	private EpisodeDetailsTbl EpisodeDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;
	private String dignosis;
	private String laterality;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	
	
	public int getDifferntialid() {
		return differntialid;
	}
	public void setDifferntialid(int differntialid) {
		this.differntialid = differntialid;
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
	public String getDignosis() {
		return dignosis;
	}
	public void setDignosis(String dignosis) {
		this.dignosis = dignosis;
	}
	public String getLaterality() {
		return laterality;
	}
	public void setLaterality(String laterality) {
		this.laterality = laterality;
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
	public PatientInitialAssesmentTbl getPatientInitialAssesmentTbl() {
		return patientInitialAssesmentTbl;
	}
	public void setPatientInitialAssesmentTbl(
			PatientInitialAssesmentTbl patientInitialAssesmentTbl) {
		this.patientInitialAssesmentTbl = patientInitialAssesmentTbl;
	}
	
	
	
	
	
	
	
	
}
