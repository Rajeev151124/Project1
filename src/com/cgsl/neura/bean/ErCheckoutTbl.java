package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * ErCheckoutTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ErCheckoutTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long erCheckoutId;
	private EmpDetailsTbl empDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterCheckoutTypeTbl masterCheckoutTypeTbl;
	private String generatedBy;
	private Date generatedDateAndTime;


	// Property accessors

	public Long getErCheckoutId() {
		return this.erCheckoutId;
	}

	public void setErCheckoutId(Long erCheckoutId) {
		this.erCheckoutId = erCheckoutId;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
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

	public MasterCheckoutTypeTbl getMasterCheckoutTypeTbl() {
		return this.masterCheckoutTypeTbl;
	}

	public void setMasterCheckoutTypeTbl(
			MasterCheckoutTypeTbl masterCheckoutTypeTbl) {
		this.masterCheckoutTypeTbl = masterCheckoutTypeTbl;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDateAndTime() {
		return generatedDateAndTime;
	}

	public void setGeneratedDateAndTime(Date generatedDateAndTime) {
		this.generatedDateAndTime = generatedDateAndTime;
	}
	
}