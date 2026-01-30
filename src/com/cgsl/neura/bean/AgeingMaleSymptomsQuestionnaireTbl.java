package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;


public class AgeingMaleSymptomsQuestionnaireTbl extends ActionForm implements Serializable {
	
	private Integer ageingSymptomsId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String generalWellBeing;
	private String jointMuscularPain;	
	private String excessiveSweating;
	private String sleepProblems;
	private String feelingTired;
	private String irritability;
	private String nervousness;
	private String anxiety;
	private String physicalExhaustion;
	private String muscularStrength;
	private String depressiveMood;
	private String feelingPeak;
	private String feelingBurntOut;
	private String beardGrowth;
	private String decreaseInAbility ;
	private String morningErections;
	private String sexualDesire;
	private String otherSymptomsFlag;
	private String otherSymptomsDescription;
	private String total;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	public Integer getAgeingSymptomsId() {
		return ageingSymptomsId;
	}
	public void setAgeingSymptomsId(Integer ageingSymptomsId) {
		this.ageingSymptomsId = ageingSymptomsId;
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
	public String getGeneralWellBeing() {
		return generalWellBeing;
	}
	public void setGeneralWellBeing(String generalWellBeing) {
		this.generalWellBeing = generalWellBeing;
	}
	
	public String getJointMuscularPain() {
		return jointMuscularPain;
	}
	public void setJointMuscularPain(String jointMuscularPain) {
		this.jointMuscularPain = jointMuscularPain;
	}
	public String getExcessiveSweating() {
		return excessiveSweating;
	}
	public void setExcessiveSweating(String excessiveSweating) {
		this.excessiveSweating = excessiveSweating;
	}
	public String getSleepProblems() {
		return sleepProblems;
	}
	public void setSleepProblems(String sleepProblems) {
		this.sleepProblems = sleepProblems;
	}
	public String getFeelingTired() {
		return feelingTired;
	}
	public void setFeelingTired(String feelingTired) {
		this.feelingTired = feelingTired;
	}
	public String getIrritability() {
		return irritability;
	}
	public void setIrritability(String irritability) {
		this.irritability = irritability;
	}
	public String getNervousness() {
		return nervousness;
	}
	public void setNervousness(String nervousness) {
		this.nervousness = nervousness;
	}
	public String getAnxiety() {
		return anxiety;
	}
	public void setAnxiety(String anxiety) {
		this.anxiety = anxiety;
	}
	public String getPhysicalExhaustion() {
		return physicalExhaustion;
	}
	public void setPhysicalExhaustion(String physicalExhaustion) {
		this.physicalExhaustion = physicalExhaustion;
	}
	public String getMuscularStrength() {
		return muscularStrength;
	}
	public void setMuscularStrength(String muscularStrength) {
		this.muscularStrength = muscularStrength;
	}
	public String getDepressiveMood() {
		return depressiveMood;
	}
	public void setDepressiveMood(String depressiveMood) {
		this.depressiveMood = depressiveMood;
	}
	public String getFeelingPeak() {
		return feelingPeak;
	}
	public void setFeelingPeak(String feelingPeak) {
		this.feelingPeak = feelingPeak;
	}
	public String getFeelingBurntOut() {
		return feelingBurntOut;
	}
	public void setFeelingBurntOut(String feelingBurntOut) {
		this.feelingBurntOut = feelingBurntOut;
	}
	public String getBeardGrowth() {
		return beardGrowth;
	}
	public void setBeardGrowth(String beardGrowth) {
		this.beardGrowth = beardGrowth;
	}
	public String getDecreaseInAbility() {
		return decreaseInAbility;
	}
	public void setDecreaseInAbility(String decreaseInAbility) {
		this.decreaseInAbility = decreaseInAbility;
	}
	public String getMorningErections() {
		return morningErections;
	}
	public void setMorningErections(String morningErections) {
		this.morningErections = morningErections;
	}
	public String getSexualDesire() {
		return sexualDesire;
	}
	public void setSexualDesire(String sexualDesire) {
		this.sexualDesire = sexualDesire;
	}
	public String getOtherSymptomsFlag() {
		return otherSymptomsFlag;
	}
	public void setOtherSymptomsFlag(String otherSymptomsFlag) {
		this.otherSymptomsFlag = otherSymptomsFlag;
	}
	public String getOtherSymptomsDescription() {
		return otherSymptomsDescription;
	}
	public void setOtherSymptomsDescription(String otherSymptomsDescription) {
		this.otherSymptomsDescription = otherSymptomsDescription;
	}
	public String getTotal() {
		return total;
	}
	public void setTotal(String total) {
		this.total = total;
	}
	public String getSignOff() {
		return signOff;
	}
	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDateTime() {
		return generatedDateTime;
	}
	public void setGeneratedDateTime(Date generatedDateTime) {
		this.generatedDateTime = generatedDateTime;
	}
}
