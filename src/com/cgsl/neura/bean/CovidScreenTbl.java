package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class CovidScreenTbl extends ActionForm {
	

	private Integer covidScreenId; 
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String signOff;
	private String historyOfTravel;
	private String anyCovidTesting;
	private String contactWithCovid;
	private String quarantienedCareTaker;
	private String foreignTraveler;
	private String fever;
	private String dryCough;
	private String runningNose;
	private String soreThroat;
	private String shortnessOfBreath;
	private Double temperature;
	private String spo2;
	private String generatedBy;
	private Date generatedDate;
	private Date travelDate;
	private String prBox;
	private String doctorSign;
	private String hisTraFlag;
	 private String anyCovidFlag;
	 private String contCovidFlag;
	 private String stayCovidPatFlag;
	 private String conForgienFlag;
	 private String shortBreatFlag;
	 private String soreThroFlag;
	 private String runNoseFlag;
	 private String dryCoughFlag;
	 private String feverFlag;
	
	 public String getAnyCovidFlag() {
		return anyCovidFlag;
	}
	public void setAnyCovidFlag(String anyCovidFlag) {
		this.anyCovidFlag = anyCovidFlag;
	}
	public String getContCovidFlag() {
		return contCovidFlag;
	}
	public void setContCovidFlag(String contCovidFlag) {
		this.contCovidFlag = contCovidFlag;
	}
	public String getStayCovidPatFlag() {
		return stayCovidPatFlag;
	}
	public void setStayCovidPatFlag(String stayCovidPatFlag) {
		this.stayCovidPatFlag = stayCovidPatFlag;
	}
	public String getConForgienFlag() {
		return conForgienFlag;
	}
	public void setConForgienFlag(String conForgienFlag) {
		this.conForgienFlag = conForgienFlag;
	}
	public String getShortBreatFlag() {
		return shortBreatFlag;
	}
	public void setShortBreatFlag(String shortBreatFlag) {
		this.shortBreatFlag = shortBreatFlag;
	}
	public String getSoreThroFlag() {
		return soreThroFlag;
	}
	public void setSoreThroFlag(String soreThroFlag) {
		this.soreThroFlag = soreThroFlag;
	}
	public String getRunNoseFlag() {
		return runNoseFlag;
	}
	public void setRunNoseFlag(String runNoseFlag) {
		this.runNoseFlag = runNoseFlag;
	}
	public String getDryCoughFlag() {
		return dryCoughFlag;
	}
	public void setDryCoughFlag(String dryCoughFlag) {
		this.dryCoughFlag = dryCoughFlag;
	}
	public String getFeverFlag() {
		return feverFlag;
	}
	public void setFeverFlag(String feverFlag) {
		this.feverFlag = feverFlag;
	}
	
	public String getHisTraFlag() {
		return hisTraFlag;
	}
	public void setHisTraFlag(String hisTraFlag) {
		this.hisTraFlag = hisTraFlag;
	}
	public String getDoctorSign() {
		return doctorSign;
	}
	public void setDoctorSign(String doctorSign) {
		this.doctorSign = doctorSign;
	}
	public String getPrBox() {
		return prBox;
	}
	public void setPrBox(String prBox) {
		this.prBox = prBox;
	}
	public Date getTravelDate() {
		return travelDate;
	}
	public void setTravelDate(Date travelDate) {
		this.travelDate = travelDate;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	
	public String getSoreThroat() {
		return soreThroat;
	}
	public void setSoreThroat(String soreThroat) {
		this.soreThroat = soreThroat;
	}
	
	
	
	public Integer getCovidScreenId() {
		return covidScreenId;
	}
	public void setCovidScreenId(Integer covidScreenId) {
		this.covidScreenId = covidScreenId;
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
	public String getSignOff() {
		return signOff;
	}
	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	public String getHistoryOfTravel() {
		return historyOfTravel;
	}
	public void setHistoryOfTravel(String historyOfTravel) {
		this.historyOfTravel = historyOfTravel;
	}
	public String getAnyCovidTesting() {
		return anyCovidTesting;
	}
	public void setAnyCovidTesting(String anyCovidTesting) {
		this.anyCovidTesting = anyCovidTesting;
	}
	public String getContactWithCovid() {
		return contactWithCovid;
	}
	public void setContactWithCovid(String contactWithCovid) {
		this.contactWithCovid = contactWithCovid;
	}
	public String getQuarantienedCareTaker() {
		return quarantienedCareTaker;
	}
	public void setQuarantienedCareTaker(String quarantienedCareTaker) {
		this.quarantienedCareTaker = quarantienedCareTaker;
	}
	public String getForeignTraveler() {
		return foreignTraveler;
	}
	public void setForeignTraveler(String foreignTraveler) {
		this.foreignTraveler = foreignTraveler;
	}
	public String getFever() {
		return fever;
	}
	public void setFever(String fever) {
		this.fever = fever;
	}
	public String getDryCough() {
		return dryCough;
	}
	public void setDryCough(String dryCough) {
		this.dryCough = dryCough;
	}
	public String getRunningNose() {
		return runningNose;
	}
	public void setRunningNose(String runningNose) {
		this.runningNose = runningNose;
	}
	public String getShortnessOfBreath() {
		return shortnessOfBreath;
	}
	public void setShortnessOfBreath(String shortnessOfBreath) {
		this.shortnessOfBreath = shortnessOfBreath;
	}
	public Double getTemperature() {
		return temperature;
	}
	public void setTemperature(Double temperature) {
		this.temperature = temperature;
	}
	public String getSpo2() {
		return spo2;
	}
	public void setSpo2(String spo2) {
		this.spo2 = spo2;
	}
	
}
