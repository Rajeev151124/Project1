
package com.cgsl.neura.bean;

import java.util.Date;


public class IPDWorkListVO{
	private String patientId="";
	private String episodeId="";
	private String title = "";
	private String firstName="";
	private String lastName;
	private String dob="";
	private String gender="";
	private String bedName="";
	private String nursinStationName="";
	private String roomName="";
	private String priorityZone="";
	private String generatedDate="";
	private String doctorFirstName="";
	private String doctorLastName="";
	private String medicalDischargeId="";
	private String departmentDesc="";
	private Integer tatId=0;
	private String tatStatus="";
	private boolean docFlag;
	private EmpDetailsTbl empDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private boolean greenFlag;
	private String status="";
	private Date dischargeDate;
	private String newDischargeSummaryId ="";
	private Date dischargeSumDate;
	private String dischargeType;
	
	public String getNewDischargeSummaryId() {
		return newDischargeSummaryId;
	}
	public void setNewDischargeSummaryId(String newDischargeSummaryId) {
		this.newDischargeSummaryId = newDischargeSummaryId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public boolean isGreenFlag() {
		return greenFlag;
	}
	public void setGreenFlag(boolean greenFlag) {
		this.greenFlag = greenFlag;
	}
	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}
	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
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
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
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
	public String getNursinStationName() {
		return nursinStationName;
	}
	public void setNursinStationName(String nursinStationName) {
		this.nursinStationName = nursinStationName;
	}
	public String getRoomName() {
		return roomName;
	}
	public void setRoomName(String roomName) {
		this.roomName = roomName;
	}
	public String getPriorityZone() {
		return priorityZone;
	}
	public void setPriorityZone(String priorityZone) {
		this.priorityZone = priorityZone;
	}
	public String getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(String generatedDate) {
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
	public Integer getTatId() {
		return tatId;
	}
	public void setTatId(Integer tatId) {
		this.tatId = tatId;
	}
	public String getTatStatus() {
		return tatStatus;
	}
	public void setTatStatus(String tatStatus) {
		this.tatStatus = tatStatus;
	}
	public boolean isDocFlag() {
		return docFlag;
	}
	public void setDocFlag(boolean docFlag) {
		this.docFlag = docFlag;
	}
	public Date getDischargeDate() {
		return dischargeDate;
	}
	public void setDischargeDate(Date dischargeDate) {
		this.dischargeDate = dischargeDate;
	}
	public String getDischargeType() {
		return dischargeType;
	}
	public void setDischargeType(String dischargeType) {
		this.dischargeType = dischargeType;
	}
	public Date getDischargeSumDate() {
		return dischargeSumDate;
	}
	public void setDischargeSumDate(Date dischargeSumDate) {
		this.dischargeSumDate = dischargeSumDate;
	}
	
}
