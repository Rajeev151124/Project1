package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class TentativeDischargeDateTbl extends ActionForm {
	
	private Integer tentativeId;
	
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterBedTbl masterBedTbl;
	
	private String tentativeRemarks;
	private String generatedBy;
	
	private Date tentativeDischargeDate;
	private Date generatedTime;
	private Byte activeFlag;
	
	public Integer getTentativeId() {
		return tentativeId;
	}
	public void setTentativeId(Integer tentativeId) {
		this.tentativeId = tentativeId;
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
	public void setPatientDetailsTbl(PatientDetailsTbl pat) {
		this.patientDetailsTbl = pat;
	}
	public MasterBedTbl getMasterBedTbl() {
		return masterBedTbl;
	}
	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
	}
	public String getTentativeRemarks() {
		return tentativeRemarks;
	}
	public void setTentativeRemarks(String tentativeRemarks) {
		this.tentativeRemarks = tentativeRemarks;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getTentativeDischargeDate() {
		return tentativeDischargeDate;
	}
	public void setTentativeDischargeDate(Date tentativeDischargeDate) {
		this.tentativeDischargeDate = tentativeDischargeDate;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public Byte getActiveFlag() {
		return activeFlag;
	}
	public void setActiveFlag(Byte activeFlag) {
		this.activeFlag = activeFlag;
	}
	
	
	


}
