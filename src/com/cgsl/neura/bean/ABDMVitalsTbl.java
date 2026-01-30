package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */
public class ABDMVitalsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer abdmVitalsId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EmpDetailsTbl empDetailsTbl;
	
	private String bmi;
	private String bodyFat;
	private String boneMass;
	private String muscleMass;
	private String baselMetabolicRate;
	private String food;
	private String pattern;
	private String allergic;
	private String caloriesIntake;
	private String remarks;
	private String phyActivityPattern;
	private String caloriesBurn;
	private String footSteps;
	private String respiratoryRate;
	private String smokingHabit;
	private String alcohol;
	private String oralTobacco;
	private String substance;
	private String sleepDuration;
	private String lifeStyleRemarks;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	
	
	public Integer getAbdmVitalsId() {
		return abdmVitalsId;
	}
	public void setAbdmVitalsId(Integer abdmVitalsId) {
		this.abdmVitalsId = abdmVitalsId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}
	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}
	public String getBmi() {
		return bmi;
	}
	public void setBmi(String bmi) {
		this.bmi = bmi;
	}
	public String getBodyFat() {
		return bodyFat;
	}
	public void setBodyFat(String bodyFat) {
		this.bodyFat = bodyFat;
	}
	public String getBoneMass() {
		return boneMass;
	}
	public void setBoneMass(String boneMass) {
		this.boneMass = boneMass;
	}
	public String getMuscleMass() {
		return muscleMass;
	}
	public void setMuscleMass(String muscleMass) {
		this.muscleMass = muscleMass;
	}
	public String getBaselMetabolicRate() {
		return baselMetabolicRate;
	}
	public void setBaselMetabolicRate(String baselMetabolicRate) {
		this.baselMetabolicRate = baselMetabolicRate;
	}
	public String getFood() {
		return food;
	}
	public void setFood(String food) {
		this.food = food;
	}
	public String getPattern() {
		return pattern;
	}
	public void setPattern(String pattern) {
		this.pattern = pattern;
	}
	public String getAllergic() {
		return allergic;
	}
	public void setAllergic(String allergic) {
		this.allergic = allergic;
	}
	public String getCaloriesIntake() {
		return caloriesIntake;
	}
	public void setCaloriesIntake(String caloriesIntake) {
		this.caloriesIntake = caloriesIntake;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getPhyActivityPattern() {
		return phyActivityPattern;
	}
	public void setPhyActivityPattern(String phyActivityPattern) {
		this.phyActivityPattern = phyActivityPattern;
	}
	public String getCaloriesBurn() {
		return caloriesBurn;
	}
	public void setCaloriesBurn(String caloriesBurn) {
		this.caloriesBurn = caloriesBurn;
	}
	public String getFootSteps() {
		return footSteps;
	}
	public void setFootSteps(String footSteps) {
		this.footSteps = footSteps;
	}
	public String getRespiratoryRate() {
		return respiratoryRate;
	}
	public void setRespiratoryRate(String respiratoryRate) {
		this.respiratoryRate = respiratoryRate;
	}
	public String getSmokingHabit() {
		return smokingHabit;
	}
	public void setSmokingHabit(String smokingHabit) {
		this.smokingHabit = smokingHabit;
	}
	public String getAlcohol() {
		return alcohol;
	}
	public void setAlcohol(String alcohol) {
		this.alcohol = alcohol;
	}
	public String getOralTobacco() {
		return oralTobacco;
	}
	public void setOralTobacco(String oralTobacco) {
		this.oralTobacco = oralTobacco;
	}
	public String getSubstance() {
		return substance;
	}
	public void setSubstance(String substance) {
		this.substance = substance;
	}
	public String getSleepDuration() {
		return sleepDuration;
	}
	public void setSleepDuration(String sleepDuration) {
		this.sleepDuration = sleepDuration;
	}
	public String getLifeStyleRemarks() {
		return lifeStyleRemarks;
	}
	public void setLifeStyleRemarks(String lifeStyleRemarks) {
		this.lifeStyleRemarks = lifeStyleRemarks;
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
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	
	
	
}