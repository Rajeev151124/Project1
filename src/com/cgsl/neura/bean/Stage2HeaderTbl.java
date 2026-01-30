package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * Stage2HeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class Stage2HeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String stage2Id;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String generatedBy;
	private String plurality;
	private Date generatedDate;
	private Date generatedTime;
	private Set stage2MaternalDetailsTbls = new HashSet(0);
	private Set stage2FoetusDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public Stage2HeaderTbl() {
	}

	
	// Property accessors

	public String getPlurality() {
		return plurality;
	}

	public void setPlurality(String plurality) {
		this.plurality = plurality;
	}

	public String getStage2Id() {
		return this.stage2Id;
	}

	public void setStage2Id(String stage2Id) {
		this.stage2Id = stage2Id;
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

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Set getStage2MaternalDetailsTbls() {
		return this.stage2MaternalDetailsTbls;
	}

	public void setStage2MaternalDetailsTbls(Set stage2MaternalDetailsTbls) {
		this.stage2MaternalDetailsTbls = stage2MaternalDetailsTbls;
	}

	public Set getStage2FoetusDetailsTbls() {
		return this.stage2FoetusDetailsTbls;
	}

	public void setStage2FoetusDetailsTbls(Set stage2FoetusDetailsTbls) {
		this.stage2FoetusDetailsTbls = stage2FoetusDetailsTbls;
	}

}