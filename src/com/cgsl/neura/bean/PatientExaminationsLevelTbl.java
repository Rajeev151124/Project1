package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientExaminationsLevelTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientExaminationsLevelTbl extends ActionForm  {

	// Fields

	private Integer patientExaminationId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private MasterExaminationTbl masterExaminationTbl;
	private MasterExaminationLevel1Tbl masterExaminationLevel1Tbl;
	private MasterExaminationLevel2Tbl masterExaminationLevel2Tbl;
	private String level1Value;
	private String level2Value;
	private String level3Remarks;
	private Date generatedDate;
	private String generatedBy;
	private Byte signOff;
	private Byte isLevel1Check;
	public Integer getPatientExaminationId() {
		return patientExaminationId;
	}
	public void setPatientExaminationId(Integer patientExaminationId) {
		this.patientExaminationId = patientExaminationId;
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
	public MasterExaminationTbl getMasterExaminationTbl() {
		return masterExaminationTbl;
	}
	public void setMasterExaminationTbl(MasterExaminationTbl masterExaminationTbl) {
		this.masterExaminationTbl = masterExaminationTbl;
	}
	public MasterExaminationLevel1Tbl getMasterExaminationLevel1Tbl() {
		return masterExaminationLevel1Tbl;
	}
	public void setMasterExaminationLevel1Tbl(
			MasterExaminationLevel1Tbl masterExaminationLevel1Tbl) {
		this.masterExaminationLevel1Tbl = masterExaminationLevel1Tbl;
	}
	public MasterExaminationLevel2Tbl getMasterExaminationLevel2Tbl() {
		return masterExaminationLevel2Tbl;
	}
	public void setMasterExaminationLevel2Tbl(
			MasterExaminationLevel2Tbl masterExaminationLevel2Tbl) {
		this.masterExaminationLevel2Tbl = masterExaminationLevel2Tbl;
	}
	public String getLevel1Value() {
		return level1Value;
	}
	public void setLevel1Value(String level1Value) {
		this.level1Value = level1Value;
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
	public Byte getSignOff() {
		return signOff;
	}
	public void setSignOff(Byte signOff) {
		this.signOff = signOff;
	}
	public Byte getIsLevel1Check() {
		return isLevel1Check;
	}
	public void setIsLevel1Check(Byte isLevel1Check) {
		this.isLevel1Check = isLevel1Check;
	}
	
}
