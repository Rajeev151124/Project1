package com.cgsl.neura.bean;

import java.util.Date;

/**
 * IntraOpNurNotesOtTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IntraOpNurNotesOtTbl implements java.io.Serializable {

	// Fields

	private Integer intraOpNurNotesOtId;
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
	private String comments;
	private Integer vitalHours;
	private Integer vitalMins;
	private String signOff;
	// Constructors

	/** default constructor */
	public IntraOpNurNotesOtTbl() {
	}

	// Property accessors

	public Integer getIntraOpNurNotesOtId() {
		return this.intraOpNurNotesOtId;
	}

	public void setIntraOpNurNotesOtId(Integer intraOpNurNotesOtId) {
		this.intraOpNurNotesOtId = intraOpNurNotesOtId;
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

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}

}