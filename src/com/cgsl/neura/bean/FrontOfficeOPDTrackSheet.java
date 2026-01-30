package com.cgsl.neura.bean;

public class FrontOfficeOPDTrackSheet {
	private String patientId;
	private String episodeId;
	private String deptName;
	private String practitioner;
	private String visitType;
	private String age;
	private String gender;
	private Long totalOPDVisits;
	private Long newPatients;
	private Long followUpPatients;
	private Integer radOrderPlaced;
	private Integer radOrderDone;
	private Integer radOrderCancel;
	private Integer labOrderPlaced;
	private Integer labOrderDone;
	private Integer labOrderCancel;
	private Integer pharOrderDone;
	private Integer pharOrderDispatch;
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
	public String getDeptName() {
		return deptName;
	}
	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}
	public String getPractitioner() {
		return practitioner;
	}
	public void setPractitioner(String practitioner) {
		this.practitioner = practitioner;
	}
	public String getVisitType() {
		return visitType;
	}
	public void setVisitType(String visitType) {
		this.visitType = visitType;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public Long getTotalOPDVisits() {
		return totalOPDVisits;
	}
	public void setTotalOPDVisits(Long totalOPDVisits) {
		this.totalOPDVisits = totalOPDVisits;
	}
	public Long getNewPatients() {
		return newPatients;
	}
	public void setNewPatients(Long newPatients) {
		this.newPatients = newPatients;
	}
	public Long getFollowUpPatients() {
		return followUpPatients;
	}
	public void setFollowUpPatients(Long followUpPatients) {
		this.followUpPatients = followUpPatients;
	}
	public Integer getRadOrderPlaced() {
		return radOrderPlaced;
	}
	public void setRadOrderPlaced(Integer radOrderPlaced) {
		this.radOrderPlaced = radOrderPlaced;
	}
	public Integer getRadOrderDone() {
		return radOrderDone;
	}
	public void setRadOrderDone(Integer radOrderDone) {
		this.radOrderDone = radOrderDone;
	}
	public Integer getRadOrderCancel() {
		return radOrderCancel;
	}
	public void setRadOrderCancel(Integer radOrderCancel) {
		this.radOrderCancel = radOrderCancel;
	}
	public Integer getLabOrderPlaced() {
		return labOrderPlaced;
	}
	public void setLabOrderPlaced(Integer labOrderPlaced) {
		this.labOrderPlaced = labOrderPlaced;
	}
	public Integer getLabOrderDone() {
		return labOrderDone;
	}
	public void setLabOrderDone(Integer labOrderDone) {
		this.labOrderDone = labOrderDone;
	}
	public Integer getLabOrderCancel() {
		return labOrderCancel;
	}
	public void setLabOrderCancel(Integer labOrderCancel) {
		this.labOrderCancel = labOrderCancel;
	}
	public Integer getPharOrderDone() {
		return pharOrderDone;
	}
	public void setPharOrderDone(Integer pharOrderDone) {
		this.pharOrderDone = pharOrderDone;
	}
	public Integer getPharOrderDispatch() {
		return pharOrderDispatch;
	}
	public void setPharOrderDispatch(Integer pharOrderDispatch) {
		this.pharOrderDispatch = pharOrderDispatch;
	}
	
	
}
