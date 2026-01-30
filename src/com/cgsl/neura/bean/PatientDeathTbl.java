package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * EpisodePayerPlanTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientDeathTbl extends ActionForm  {

	// Fields
	private String patientId;
	private String  patientName;
	private Date dob;
	private String gender;
	private Date doa;
	private Date dod;
	private String physician;
	private String speciality;
    private String location="";
    private Integer consultingDoctorId;
	private String causeOfDeath;
	
	// Property accessors
	
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public Date getDob() {
		return dob;
	}
	public void setDob(Date dob) {
		this.dob = dob;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public Date getDoa() {
		return doa;
	}
	public void setDoa(Date doa) {
		this.doa = doa;
	}
	public Date getDod() {
		return dod;
	}
	public void setDod(Date dod) {
		this.dod = dod;
	}
	public String getPhysician() {
		return physician;
	}
	public void setPhysician(String physician) {
		this.physician = physician;
	}
	public String getSpeciality() {
		return speciality;
	}
	public void setSpeciality(String speciality) {
		this.speciality = speciality;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Integer getConsultingDoctorId() {
		return consultingDoctorId;
	}
	public void setConsultingDoctorId(Integer consultingDoctorId) {
		this.consultingDoctorId = consultingDoctorId;
	}
	public String getCauseOfDeath() {
		return causeOfDeath;
	}
	public void setCauseOfDeath(String causeOfDeath) {
		this.causeOfDeath = causeOfDeath;
	}

}