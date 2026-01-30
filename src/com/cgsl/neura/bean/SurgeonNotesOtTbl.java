package com.cgsl.neura.bean;

import java.util.Date;

/**
 * SurgeonNotesOtTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class SurgeonNotesOtTbl implements java.io.Serializable {

	// Fields

	private Integer surgeonNotesOtId;
	private OtWorklistTbl otWorklistTbl;
	private Integer heartRate;
	private Integer spo2;
	private Integer pulseRate;
	private Integer respiratoryRate;
	private Integer bpSbp;
	private Integer bpDbp;
	private Float temperatureCel;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	private String comments;
	private Integer vitalHours;
	private Integer vitalMins;
	private String diagnosis; 
	private String procedureDone; 
	private String findings; 
	private String operativeSteps; 
	private String signOff;
	

	// Constructors

	/** default constructor */
	public SurgeonNotesOtTbl() {
	}

	// Property accessors

	public Integer getSurgeonNotesOtId() {
		return this.surgeonNotesOtId;
	}

	public void setSurgeonNotesOtId(Integer surgeonNotesOtId) {
		this.surgeonNotesOtId = surgeonNotesOtId;
	}

	public OtWorklistTbl getOtWorklistTbl() {
		return this.otWorklistTbl;
	}

	public void setOtWorklistTbl(OtWorklistTbl otWorklistTbl) {
		this.otWorklistTbl = otWorklistTbl;
	}

	public Integer getHeartRate() {
		return this.heartRate;
	}

	public void setHeartRate(Integer heartRate) {
		this.heartRate = heartRate;
	}

	public Integer getSpo2() {
		return this.spo2;
	}

	public void setSpo2(Integer spo2) {
		this.spo2 = spo2;
	}

	public Integer getPulseRate() {
		return this.pulseRate;
	}

	public void setPulseRate(Integer pulseRate) {
		this.pulseRate = pulseRate;
	}

	public Integer getRespiratoryRate() {
		return this.respiratoryRate;
	}

	public void setRespiratoryRate(Integer respiratoryRate) {
		this.respiratoryRate = respiratoryRate;
	}

	public Integer getBpSbp() {
		return this.bpSbp;
	}

	public void setBpSbp(Integer bpSbp) {
		this.bpSbp = bpSbp;
	}

	public Integer getBpDbp() {
		return this.bpDbp;
	}

	public void setBpDbp(Integer bpDbp) {
		this.bpDbp = bpDbp;
	}

	public Float getTemperatureCel() {
		return this.temperatureCel;
	}

	public void setTemperatureCel(Float temperatureCel) {
		this.temperatureCel = temperatureCel;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	
	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Integer getVitalHours() {
		return this.vitalHours;
	}

	public void setVitalHours(Integer vitalHours) {
		this.vitalHours = vitalHours;
	}

	public Integer getVitalMins() {
		return this.vitalMins;
	}

	public void setVitalMins(Integer vitalMins) {
		this.vitalMins = vitalMins;
	}

	public String getDiagnosis() {
		return diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}

	public String getProcedureDone() {
		return procedureDone;
	}

	public void setProcedureDone(String procedureDone) {
		this.procedureDone = procedureDone;
	}

	public String getFindings() {
		return findings;
	}

	public void setFindings(String findings) {
		this.findings = findings;
	}

	public String getOperativeSteps() {
		return operativeSteps;
	}

	public void setOperativeSteps(String operativeSteps) {
		this.operativeSteps = operativeSteps;
	}

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}

}