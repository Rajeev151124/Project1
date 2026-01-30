package com.cgsl.neura.bean;

import java.util.Date;

public class IPDCardiologyWorkListVO {
	private String serviceRenderedId="";
	private String patientId="";
	private String episodeId="";
	private String firstName="";
	private String lastName;
	private String dob="";
//	private Date dob;
	private String gender="";
	private String serviceName="";
	private String serviceId="";
	private String prescribedBy="";
	private Date generatedDate;
	private String bedName="";
	private String room="";
	private String floor="";
	private String nursingStation="";
	private String priorityZone="";
	private String doctorFirstName="";
	private String doctorLastName="";
	private String medicalDischargeId="";
	private String departmentDesc="";
	private String status;
	private String cancellRemarks;
	
	
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getServiceId() {
		return serviceId;
	}
	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}
	public String getServiceRenderedId() {
		return serviceRenderedId;
	}
	public void setServiceRenderedId(String serviceRenderedId) {
		this.serviceRenderedId = serviceRenderedId;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getEpisodeId() {
		return episodeId;
	}
	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getBedName() {
		return bedName;
	}
	public void setBedName(String bedName) {
		this.bedName = bedName;
	}	
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public String getPrescribedBy() {
		return prescribedBy;
	}
	public void setPrescribedBy(String prescribedBy) {
		this.prescribedBy = prescribedBy;
	}
	public String getRoom() {
		return room;
	}
	public void setRoom(String room) {
		this.room = room;
	}
	public String getFloor() {
		return floor;
	}
	public void setFloor(String floor) {
		this.floor = floor;
	}
	public String getNursingStation() {
		return nursingStation;
	}
	public void setNursingStation(String nursingStation) {
		this.nursingStation = nursingStation;
	}
	public String getPriorityZone() {
		return priorityZone;
	}
	public void setPriorityZone(String priorityZone) {
		this.priorityZone = priorityZone;
	}
	
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getDoctorFirstName() {
		return doctorFirstName;
	}
	public void setDoctorFirstName(String doctorFirstName) {
		this.doctorFirstName = doctorFirstName;
	}
	public String getDoctorLastName() {
		return doctorLastName;
	}
	public void setDoctorLastName(String doctorLastName) {
		this.doctorLastName = doctorLastName;
	}
	public String getMedicalDischargeId() {
		return medicalDischargeId;
	}
	public void setMedicalDischargeId(String medicalDischargeId) {
		this.medicalDischargeId = medicalDischargeId;
	}
	public String getDepartmentDesc() {
		return departmentDesc;
	}
	public void setDepartmentDesc(String departmentDesc) {
		this.departmentDesc = departmentDesc;
	}
	public String getCancellRemarks() {
		return cancellRemarks;
	}
	public void setCancellRemarks(String cancellRemarks) {
		this.cancellRemarks = cancellRemarks;
	}
	
	
}
