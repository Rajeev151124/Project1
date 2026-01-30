package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * TurnAroundNurseTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class TurnAroundNurseTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long tatNurseId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String status;
	private Date bedAssignedTime;
	private Date arrviedTime;
	//private Date occupiedTime;
	private Date prepareDischargeTime;
	private Date dischargeTime;
	private Set bookBedTbls = new HashSet(0);


	// Property accessors

	public Long getTatNurseId() {
		return this.tatNurseId;
	}

	public void setTatNurseId(Long tatNurseId) {
		this.tatNurseId = tatNurseId;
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

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getBedAssignedTime() {
		return this.bedAssignedTime;
	}

	public void setBedAssignedTime(Date bedAssignedTime) {
		this.bedAssignedTime = bedAssignedTime;
	}

	public Date getArrviedTime() {
		return this.arrviedTime;
	}

	public void setArrviedTime(Date arrviedTime) {
		this.arrviedTime = arrviedTime;
	}

	/*public Date getOccupiedTime() {
		return this.occupiedTime;
	}

	public void setOccupiedTime(Date occupiedTime) {
		this.occupiedTime = occupiedTime;
	}*/

	public Date getPrepareDischargeTime() {
		return this.prepareDischargeTime;
	}

	public void setPrepareDischargeTime(Date prepareDischargeTime) {
		this.prepareDischargeTime = prepareDischargeTime;
	}

	public Date getDischargeTime() {
		return this.dischargeTime;
	}

	public void setDischargeTime(Date dischargeTime) {
		this.dischargeTime = dischargeTime;
	}

	public Set getBookBedTbls() {
		return this.bookBedTbls;
	}

	public void setBookBedTbls(Set bookBedTbls) {
		this.bookBedTbls = bookBedTbls;
	}

}