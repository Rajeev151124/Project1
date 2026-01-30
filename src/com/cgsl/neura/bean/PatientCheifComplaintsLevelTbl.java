package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientCheifComplaintsLevelTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientCheifComplaintsLevelTbl extends ActionForm  {

	// Fields

	private Integer patientComplaintId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private MasterCheifComplaintsNewTbl masterCheifComplaintsNewTbl;
	private MasterChiefComplaintsLevel1Tbl masterChiefComplaintsLevel1Tbl;
	private MasterChiefComplaintsLevel2Tbl masterChiefComplaintsLevel2Tbl;
	private String level2Duration;
	private String level2Value;
	private String level3Remarks;
	private Date generatedDate;
	private String generatedBy;
	private String signOff;
	private Byte isLevel1Check;
	
	public Integer getPatientComplaintId() {
		return patientComplaintId;
	}
	public void setPatientComplaintId(Integer patientComplaintId) {
		this.patientComplaintId = patientComplaintId;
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
	public TurnAroundConsTbl getTurnAroundConsTbl() {
		return turnAroundConsTbl;
	}
	public void setTurnAroundConsTbl(TurnAroundConsTbl turnAroundConsTbl) {
		this.turnAroundConsTbl = turnAroundConsTbl;
	}
	public MasterCheifComplaintsNewTbl getMasterCheifComplaintsNewTbl() {
		return masterCheifComplaintsNewTbl;
	}
	public void setMasterCheifComplaintsNewTbl(
			MasterCheifComplaintsNewTbl masterCheifComplaintsNewTbl) {
		this.masterCheifComplaintsNewTbl = masterCheifComplaintsNewTbl;
	}
	public MasterChiefComplaintsLevel1Tbl getMasterChiefComplaintsLevel1Tbl() {
		return masterChiefComplaintsLevel1Tbl;
	}
	public void setMasterChiefComplaintsLevel1Tbl(
			MasterChiefComplaintsLevel1Tbl masterChiefComplaintsLevel1Tbl) {
		this.masterChiefComplaintsLevel1Tbl = masterChiefComplaintsLevel1Tbl;
	}
	public MasterChiefComplaintsLevel2Tbl getMasterChiefComplaintsLevel2Tbl() {
		return masterChiefComplaintsLevel2Tbl;
	}
	public void setMasterChiefComplaintsLevel2Tbl(
			MasterChiefComplaintsLevel2Tbl masterChiefComplaintsLevel2Tbl) {
		this.masterChiefComplaintsLevel2Tbl = masterChiefComplaintsLevel2Tbl;
	}
	public String getLevel2Duration() {
		return level2Duration;
	}
	public void setLevel2Duration(String level2Duration) {
		this.level2Duration = level2Duration;
	}
	public String getLevel2Value() {
		return level2Value;
	}
	public void setLevel2Value(String level2Value) {
		this.level2Value = level2Value;
	}
	public String getLevel3Remarks() {
		return level3Remarks;
	}
	public void setLevel3Remarks(String level3Remarks) {
		this.level3Remarks = level3Remarks;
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
	public String getSignOff() {
		return signOff;
	}
	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	public Byte getIsLevel1Check() {
		return isLevel1Check;
	}
	public void setIsLevel1Check(Byte isLevel1Check) {
		this.isLevel1Check = isLevel1Check;
	}
	
}
