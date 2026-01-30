package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * SecTriageDtlsErTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class SecTriageDtlsErTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long secTriageDtlsErId;
	private MasterMlcTypeTbl masterMlcTypeTbl;
	private MasterBedTbl masterBedTbl;
	private MasterErDisasterTypeTbl masterErDisasterTypeTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MsMechanismOfInjTbl msMechanismOfInjTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private Byte donotAssignBed;
	private Byte reAssignBed;
	private String secPriorityZone;
	private String secPriorityZoneDesc;
	private Byte secDisasterFlag;
	private String secDisaterArea;
	private String secTreatmentArea;
	private String secPreentingPrblm;
	private Byte secDtlsInjury;
	private Date secDateAccident;
	private Date secTimeAccident;
	private String secPlaceOfAccident;
	private Byte secMlcFlag;
	private String secMlcNo;
	private String secPoliceRprtNo;
	private String secPoliceStnDtls;
	private Date generatedDate;
	private String generatedBy;


	// Property accessors

	public Long getSecTriageDtlsErId() {
		return this.secTriageDtlsErId;
	}

	public void setSecTriageDtlsErId(Long secTriageDtlsErId) {
		this.secTriageDtlsErId = secTriageDtlsErId;
	}

	public MasterMlcTypeTbl getMasterMlcTypeTbl() {
		return this.masterMlcTypeTbl;
	}

	public void setMasterMlcTypeTbl(MasterMlcTypeTbl masterMlcTypeTbl) {
		this.masterMlcTypeTbl = masterMlcTypeTbl;
	}

	public MasterBedTbl getMasterBedTbl() {
		return this.masterBedTbl;
	}

	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
	}

	public MasterErDisasterTypeTbl getMasterErDisasterTypeTbl() {
		return this.masterErDisasterTypeTbl;
	}

	public void setMasterErDisasterTypeTbl(
			MasterErDisasterTypeTbl masterErDisasterTypeTbl) {
		this.masterErDisasterTypeTbl = masterErDisasterTypeTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MsMechanismOfInjTbl getMsMechanismOfInjTbl() {
		return this.msMechanismOfInjTbl;
	}

	public void setMsMechanismOfInjTbl(MsMechanismOfInjTbl msMechanismOfInjTbl) {
		this.msMechanismOfInjTbl = msMechanismOfInjTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public Byte getDonotAssignBed() {
		return donotAssignBed;
	}

	public void setDonotAssignBed(Byte donotAssignBed) {
		this.donotAssignBed = donotAssignBed;
	}
	
	public Byte getReAssignBed() {
		return reAssignBed;
	}

	public void setReAssignBed(Byte reAssignBed) {
		this.reAssignBed = reAssignBed;
	}

	public String getSecPriorityZone() {
		return this.secPriorityZone;
	}

	public void setSecPriorityZone(String secPriorityZone) {
		this.secPriorityZone = secPriorityZone;
	}

	public String getSecPriorityZoneDesc() {
		return this.secPriorityZoneDesc;
	}

	public void setSecPriorityZoneDesc(String secPriorityZoneDesc) {
		this.secPriorityZoneDesc = secPriorityZoneDesc;
	}

	public Byte getSecDisasterFlag() {
		return secDisasterFlag;
	}

	public void setSecDisasterFlag(Byte secDisasterFlag) {
		this.secDisasterFlag = secDisasterFlag;
	}

	public String getSecDisaterArea() {
		return this.secDisaterArea;
	}

	public void setSecDisaterArea(String secDisaterArea) {
		this.secDisaterArea = secDisaterArea;
	}

	public String getSecTreatmentArea() {
		return this.secTreatmentArea;
	}

	public void setSecTreatmentArea(String secTreatmentArea) {
		this.secTreatmentArea = secTreatmentArea;
	}

	public String getSecPreentingPrblm() {
		return this.secPreentingPrblm;
	}

	public void setSecPreentingPrblm(String secPreentingPrblm) {
		this.secPreentingPrblm = secPreentingPrblm;
	}

	public Byte getSecDtlsInjury() {
		return secDtlsInjury;
	}

	public void setSecDtlsInjury(Byte secDtlsInjury) {
		this.secDtlsInjury = secDtlsInjury;
	}

	public Date getSecDateAccident() {
		return secDateAccident;
	}

	public void setSecDateAccident(Date secDateAccident) {
		this.secDateAccident = secDateAccident;
	}

	public Date getSecTimeAccident() {
		return secTimeAccident;
	}

	public void setSecTimeAccident(Date secTimeAccident) {
		this.secTimeAccident = secTimeAccident;
	}

	public String getSecPlaceOfAccident() {
		return this.secPlaceOfAccident;
	}

	public void setSecPlaceOfAccident(String secPlaceOfAccident) {
		this.secPlaceOfAccident = secPlaceOfAccident;
	}

	public Byte getSecMlcFlag() {
		return secMlcFlag;
	}

	public void setSecMlcFlag(Byte secMlcFlag) {
		this.secMlcFlag = secMlcFlag;
	}

	public String getSecMlcNo() {
		return this.secMlcNo;
	}

	public void setSecMlcNo(String secMlcNo) {
		this.secMlcNo = secMlcNo;
	}

	public String getSecPoliceRprtNo() {
		return this.secPoliceRprtNo;
	}

	public void setSecPoliceRprtNo(String secPoliceRprtNo) {
		this.secPoliceRprtNo = secPoliceRprtNo;
	}

	public String getSecPoliceStnDtls() {
		return this.secPoliceStnDtls;
	}

	public void setSecPoliceStnDtls(String secPoliceStnDtls) {
		this.secPoliceStnDtls = secPoliceStnDtls;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

}