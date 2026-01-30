package com.cgsl.neura.bean;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * AtidhiDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class OrganPatMenstrualHistoryTbl extends ActionForm{

	// Fields

	private Integer patmenstrualhistoryid;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private String menstrualstatus;
	private String lump;
	private Date lumpdate;
	private Integer ageatmenarche;
	private Integer ageAtMenoPause;
	private String others;
	private String generatedBy;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
	
	
	public Integer getPatmenstrualhistoryid() {
		return patmenstrualhistoryid;
	}
	public void setPatmenstrualhistoryid(Integer patmenstrualhistoryid) {
		this.patmenstrualhistoryid = patmenstrualhistoryid;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public PatientInitialAssesmentTbl getPatientInitialAssesmentTbl() {
		return patientInitialAssesmentTbl;
	}
	public void setPatientInitialAssesmentTbl(
			PatientInitialAssesmentTbl patientInitialAssesmentTbl) {
		this.patientInitialAssesmentTbl = patientInitialAssesmentTbl;
	}
	public String getMenstrualstatus() {
		return menstrualstatus;
	}
	public void setMenstrualstatus(String menstrualstatus) {
		this.menstrualstatus = menstrualstatus;
	}
	public String getLump() {
		return lump;
	}
	public void setLump(String lump) {
		this.lump = lump;
	}
	public Date getLumpdate() {
		return lumpdate;
	}
	public void setLumpdate(Date lumpdate) {
		this.lumpdate = lumpdate;
	}
	public Integer getAgeatmenarche() {
		return ageatmenarche;
	}
	public void setAgeatmenarche(Integer ageatmenarche) {
		this.ageatmenarche = ageatmenarche;
	}
	public Integer getAgeAtMenoPause() {
		return ageAtMenoPause;
	}
	public void setAgeAtMenoPause(Integer ageAtMenoPause) {
		this.ageAtMenoPause = ageAtMenoPause;
	}
	public String getOthers() {
		return others;
	}
	public void setOthers(String others) {
		this.others = others;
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
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedTime() {
		return updatedTime;
	}
	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}
	
	
	
	
	
	
	
	
	
	
	
}