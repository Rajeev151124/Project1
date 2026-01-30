package com.cgsl.neura.bean;

import java.util.Date;

/**
 * BldTransRecFrmOtTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class BldTransRecFrmOtTbl implements java.io.Serializable {

	// Fields

	private Integer bldTransRecFrmOtId;
	private OtWorklistTbl otWorklistTbl;
	private String bloodBagNo;
	private String bldgrpRdhType;
	private String qtyBlood;
	private String infusedVol;
	private Date expiryDate;
	private String preTransfusion;
	private Date startDate;
	private String startTime;
	private String temperature;
	private String hr;
	private String rr;
	private String bpSbp;
	private String bpDbp;
	private String spo2;
	private String remarks;
	private String symptomTime;
	private String symptomsSigns;
	private String symptomRemarks;
	private Date dateCompletion;
	private String timeCompeltion;
	private String finalRemarks;
	private String staffNurseName;
	private String doctorsName;
	private String generatedBy;
	private Date generatedTime;

	public Integer getBldTransRecFrmOtId() {
		return this.bldTransRecFrmOtId;
	}

	public void setBldTransRecFrmOtId(Integer bldTransRecFrmOtId) {
		this.bldTransRecFrmOtId = bldTransRecFrmOtId;
	}

	public OtWorklistTbl getOtWorklistTbl() {
		return this.otWorklistTbl;
	}

	public void setOtWorklistTbl(OtWorklistTbl otWorklistTbl) {
		this.otWorklistTbl = otWorklistTbl;
	}

	public String getBloodBagNo() {
		return this.bloodBagNo;
	}

	public void setBloodBagNo(String bloodBagNo) {
		this.bloodBagNo = bloodBagNo;
	}

	public String getBldgrpRdhType() {
		return this.bldgrpRdhType;
	}

	public void setBldgrpRdhType(String bldgrpRdhType) {
		this.bldgrpRdhType = bldgrpRdhType;
	}

	public String getQtyBlood() {
		return this.qtyBlood;
	}

	public void setQtyBlood(String qtyBlood) {
		this.qtyBlood = qtyBlood;
	}

	public String getInfusedVol() {
		return this.infusedVol;
	}

	public void setInfusedVol(String infusedVol) {
		this.infusedVol = infusedVol;
	}

	public Date getExpiryDate() {
		return this.expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public String getPreTransfusion() {
		return this.preTransfusion;
	}

	public void setPreTransfusion(String preTransfusion) {
		this.preTransfusion = preTransfusion;
	}

	public Date getStartDate() {
		return this.startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public String getStartTime() {
		return this.startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getTemperature() {
		return this.temperature;
	}

	public void setTemperature(String temperature) {
		this.temperature = temperature;
	}

	public String getHr() {
		return this.hr;
	}

	public void setHr(String hr) {
		this.hr = hr;
	}

	public String getRr() {
		return this.rr;
	}

	public void setRr(String rr) {
		this.rr = rr;
	}

	public String getBpSbp() {
		return bpSbp;
	}

	public void setBpSbp(String bpSbp) {
		this.bpSbp = bpSbp;
	}

	public String getBpDbp() {
		return bpDbp;
	}

	public void setBpDbp(String bpDbp) {
		this.bpDbp = bpDbp;
	}

	public String getSpo2() {
		return this.spo2;
	}

	public void setSpo2(String spo2) {
		this.spo2 = spo2;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getSymptomTime() {
		return this.symptomTime;
	}

	public void setSymptomTime(String symptomTime) {
		this.symptomTime = symptomTime;
	}

	public String getSymptomsSigns() {
		return this.symptomsSigns;
	}

	public void setSymptomsSigns(String symptomsSigns) {
		this.symptomsSigns = symptomsSigns;
	}

	public String getSymptomRemarks() {
		return this.symptomRemarks;
	}

	public void setSymptomRemarks(String symptomRemarks) {
		this.symptomRemarks = symptomRemarks;
	}

	public Date getDateCompletion() {
		return this.dateCompletion;
	}

	public void setDateCompletion(Date dateCompletion) {
		this.dateCompletion = dateCompletion;
	}

	public String getTimeCompeltion() {
		return this.timeCompeltion;
	}

	public void setTimeCompeltion(String timeCompeltion) {
		this.timeCompeltion = timeCompeltion;
	}

	public String getFinalRemarks() {
		return this.finalRemarks;
	}

	public void setFinalRemarks(String finalRemarks) {
		this.finalRemarks = finalRemarks;
	}

	public String getStaffNurseName() {
		return this.staffNurseName;
	}

	public void setStaffNurseName(String staffNurseName) {
		this.staffNurseName = staffNurseName;
	}

	public String getDoctorsName() {
		return this.doctorsName;
	}

	public void setDoctorsName(String doctorsName) {
		this.doctorsName = doctorsName;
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

}