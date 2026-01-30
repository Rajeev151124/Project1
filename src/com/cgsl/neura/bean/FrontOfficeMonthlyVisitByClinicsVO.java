package com.cgsl.neura.bean;

public class FrontOfficeMonthlyVisitByClinicsVO {
	private String deptName="";
	private String practitioner="";
	private Long appointment;
	private Long walkin;
	private Long newPatients;
	private Long followUpPatients;
	private Integer totalVisits;
	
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
	public Long getAppointment() {
		return appointment;
	}
	public Integer getTotalVisits() {
		return totalVisits;
	}
	public void setTotalVisits(Integer totalVisits) {
		this.totalVisits = totalVisits;
	}
	public Long getWalkin() {
		return walkin;
	}
	public void setWalkin(Long walkin) {
		this.walkin = walkin;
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
	public void setAppointment(Long appointment) {
		this.appointment = appointment;
	}
	
}
