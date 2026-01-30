package com.cgsl.neura.bean;

import java.util.Date;


public class PatientUploadReportTbl implements java.io.Serializable {

	// Fields

	private Integer patientUploadRptId;
	public Integer getPatientUploadRptId() {
		return patientUploadRptId;
	}
	public void setPatientUploadRptId(Integer patientUploadRptId) {
		this.patientUploadRptId = patientUploadRptId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public byte[] getReports() {
		return reports;
	}
	public void setReports(byte[] reports) {
		this.reports = reports;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	private PatientDetailsTbl patientDetailsTbl;
	private byte[] reports;
	private Date generatedTime;
	private String generatedBy;

}