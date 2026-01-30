package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatientGeneralExaminationTbl extends ActionForm{

	// Fields

	private Integer id;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterEcogTbl masterEcogTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private Double spo;//Changed from integer to Double
	private String heartRate;//Changed from integer to Double
	private Double pulseRate;//Changed from integer to Double
	private String respiratoryRate;//Changed from integer to Double
	private Double bpSbp;//Changed from integer to Double
	private Double bpDbp;//Changed from integer to Double
	private String temperatureFrom;
	private Double temperature;//Changed from integer to Double
	private Date generatedTime;
	private Date generatedDate;
	private String generatedBy;
	private String labor;
	private String comments;
	private Date vitalDate;
	private String vitalTime;
	private Double height;
	private Double weight;
	private Double bmi;
	private String painScore;
	private String processName;
	private String vitalId;
	private String generalcondition;
	private String pallor;
	private String icterus;
	private String cyanosis;
	private String clubbing;
	private String oedema;
	private String obesity;
	private String purpura;
	private String nutrition;
	private String hydration;
	//private String ecog;
	private String remarks;
	private Double heightFeet;
	private Double heightInches;
	private Double weightPounds;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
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
	public Double getSpo() {
		return spo;
	}
	public void setSpo(Double spo) {
		this.spo = spo;
	}
	public String getHeartRate() {
		return heartRate;
	}
	public void setHeartRate(String heartRate) {
		this.heartRate = heartRate;
	}
	public Double getPulseRate() {
		return pulseRate;
	}
	public void setPulseRate(Double pulseRate) {
		this.pulseRate = pulseRate;
	}
	public String getRespiratoryRate() {
		return respiratoryRate;
	}
	public void setRespiratoryRate(String respiratoryRate) {
		this.respiratoryRate = respiratoryRate;
	}
	public Double getBpSbp() {
		return bpSbp;
	}
	public void setBpSbp(Double bpSbp) {
		this.bpSbp = bpSbp;
	}
	public Double getBpDbp() {
		return bpDbp;
	}
	public void setBpDbp(Double bpDbp) {
		this.bpDbp = bpDbp;
	}
	public String getTemperatureFrom() {
		return temperatureFrom;
	}
	public void setTemperatureFrom(String temperatureFrom) {
		this.temperatureFrom = temperatureFrom;
	}
	public Double getTemperature() {
		return temperature;
	}
	public void setTemperature(Double temperature) {
		this.temperature = temperature;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getLabor() {
		return labor;
	}
	public void setLabor(String labor) {
		this.labor = labor;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public Date getVitalDate() {
		return vitalDate;
	}
	public void setVitalDate(Date vitalDate) {
		this.vitalDate = vitalDate;
	}
	public String getVitalTime() {
		return vitalTime;
	}
	public void setVitalTime(String vitalTime) {
		this.vitalTime = vitalTime;
	}
	public Double getHeight() {
		return height;
	}
	public void setHeight(Double height) {
		this.height = height;
	}
	public Double getWeight() {
		return weight;
	}
	public void setWeight(Double weight) {
		this.weight = weight;
	}
	public Double getBmi() {
		return bmi;
	}
	public void setBmi(Double bmi) {
		this.bmi = bmi;
	}
	public String getPainScore() {
		return painScore;
	}
	public void setPainScore(String painScore) {
		this.painScore = painScore;
	}
	public String getProcessName() {
		return processName;
	}
	public void setProcessName(String processName) {
		this.processName = processName;
	}
	public String getVitalId() {
		return vitalId;
	}
	public void setVitalId(String vitalId) {
		this.vitalId = vitalId;
	}
	public String getGeneralcondition() {
		return generalcondition;
	}
	public void setGeneralcondition(String generalcondition) {
		this.generalcondition = generalcondition;
	}
	public String getPallor() {
		return pallor;
	}
	public void setPallor(String pallor) {
		this.pallor = pallor;
	}
	public String getIcterus() {
		return icterus;
	}
	public void setIcterus(String icterus) {
		this.icterus = icterus;
	}
	public String getCyanosis() {
		return cyanosis;
	}
	public void setCyanosis(String cyanosis) {
		this.cyanosis = cyanosis;
	}
	public String getClubbing() {
		return clubbing;
	}
	public void setClubbing(String clubbing) {
		this.clubbing = clubbing;
	}
	public String getOedema() {
		return oedema;
	}
	public void setOedema(String oedema) {
		this.oedema = oedema;
	}
	public String getObesity() {
		return obesity;
	}
	public void setObesity(String obesity) {
		this.obesity = obesity;
	}
	public String getPurpura() {
		return purpura;
	}
	public void setPurpura(String purpura) {
		this.purpura = purpura;
	}
	public String getNutrition() {
		return nutrition;
	}
	public void setNutrition(String nutrition) {
		this.nutrition = nutrition;
	}
	public String getHydration() {
		return hydration;
	}
	public void setHydration(String hydration) {
		this.hydration = hydration;
	}
	
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public PatientInitialAssesmentTbl getPatientInitialAssesmentTbl() {
		return patientInitialAssesmentTbl;
	}
	public void setPatientInitialAssesmentTbl(
			PatientInitialAssesmentTbl patientInitialAssesmentTbl) {
		this.patientInitialAssesmentTbl = patientInitialAssesmentTbl;
	}
	public MasterEcogTbl getMasterEcogTbl() {
		return masterEcogTbl;
	}
	public void setMasterEcogTbl(MasterEcogTbl masterEcogTbl) {
		this.masterEcogTbl = masterEcogTbl;
	}
	public Double getHeightFeet() {
		return heightFeet;
	}
	public void setHeightFeet(Double heightFeet) {
		this.heightFeet = heightFeet;
	}
	public Double getHeightInches() {
		return heightInches;
	}
	public void setHeightInches(Double heightInches) {
		this.heightInches = heightInches;
	}
	public Double getWeightPounds() {
		return weightPounds;
	}
	public void setWeightPounds(Double weightPounds) {
		this.weightPounds = weightPounds;
	}
	
}