package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class PatientPendingInvestigationsTbl extends ActionForm implements java.io.Serializable {
	
	//Fields
	private String patientPendingInvestigationId;
	private UserProfilesTbl userProfilesTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private EmpDetailsTbl empDetailsTbl;
	private String remarks;
	private Date generatedDate;	
	
	
	public String getPatientPendingInvestigationId() {
		return patientPendingInvestigationId;
	}
	public void setPatientPendingInvestigationId(
			String patientPendingInvestigationId) {
		this.patientPendingInvestigationId = patientPendingInvestigationId;
	}
	public UserProfilesTbl getUserProfilesTbl() {
		return userProfilesTbl;
	}
	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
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
	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}
	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}


}
