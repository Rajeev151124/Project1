package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class BriefPyschiarticTbl extends ActionForm implements Serializable {
	
	private Integer briefPsychiatricId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String somaticConcern;
	private String anxietyScore;
	private String emotionWithdrawal;
	private String conceptualDisorg;
	private String guiltFeeling;
	private String tensionScore;
	private String mannerismsPosturing;
	private String grandiosityScore;
	private String depressiveMood;
	private String hostilityScore;
	private String suspiciousScore;
	private String hallucinatoryBehaviour;
	private String motorRetardation;
	private String uncoooperativeScore;
	private String unusalThroughContent;
	private String bluntedAffect;
	private String excitementScore;
	private String disorientedScore;
	private String totalScore;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	
	public Integer getBriefPsychiatricId() {
		return briefPsychiatricId;
	}
	public void setBriefPsychiatricId(Integer briefPsychiatricId) {
		this.briefPsychiatricId = briefPsychiatricId;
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
	public String getSomaticConcern() {
		return somaticConcern;
	}
	public void setSomaticConcern(String somaticConcern) {
		this.somaticConcern = somaticConcern;
	}
	public String getAnxietyScore() {
		return anxietyScore;
	}
	public void setAnxietyScore(String anxietyScore) {
		this.anxietyScore = anxietyScore;
	}
	public String getEmotionWithdrawal() {
		return emotionWithdrawal;
	}
	public void setEmotionWithdrawal(String emotionWithdrawal) {
		this.emotionWithdrawal = emotionWithdrawal;
	}
	public String getConceptualDisorg() {
		return conceptualDisorg;
	}
	public void setConceptualDisorg(String conceptualDisorg) {
		this.conceptualDisorg = conceptualDisorg;
	}
	public String getGuiltFeeling() {
		return guiltFeeling;
	}
	public void setGuiltFeeling(String guiltFeeling) {
		this.guiltFeeling = guiltFeeling;
	}
	public String getTensionScore() {
		return tensionScore;
	}
	public void setTensionScore(String tensionScore) {
		this.tensionScore = tensionScore;
	}

	public String getMannerismsPosturing() {
		return mannerismsPosturing;
	}
	public void setMannerismsPosturing(String mannerismsPosturing) {
		this.mannerismsPosturing = mannerismsPosturing;
	}
	public String getGrandiosityScore() {
		return grandiosityScore;
	}
	public void setGrandiosityScore(String grandiosityScore) {
		this.grandiosityScore = grandiosityScore;
	}
	public String getDepressiveMood() {
		return depressiveMood;
	}
	public void setDepressiveMood(String depressiveMood) {
		this.depressiveMood = depressiveMood;
	}
	public String getHostilityScore() {
		return hostilityScore;
	}
	public void setHostilityScore(String hostilityScore) {
		this.hostilityScore = hostilityScore;
	}
	public String getSuspiciousScore() {
		return suspiciousScore;
	}
	public void setSuspiciousScore(String suspiciousScore) {
		this.suspiciousScore = suspiciousScore;
	}
	public String getHallucinatoryBehaviour() {
		return hallucinatoryBehaviour;
	}
	public void setHallucinatoryBehaviour(String hallucinatoryBehaviour) {
		this.hallucinatoryBehaviour = hallucinatoryBehaviour;
	}
	public String getMotorRetardation() {
		return motorRetardation;
	}
	public void setMotorRetardation(String motorRetardation) {
		this.motorRetardation = motorRetardation;
	}
	public String getUncoooperativeScore() {
		return uncoooperativeScore;
	}
	public void setUncoooperativeScore(String uncoooperativeScore) {
		this.uncoooperativeScore = uncoooperativeScore;
	}
	public String getUnusalThroughContent() {
		return unusalThroughContent;
	}
	public void setUnusalThroughContent(String unusalThroughContent) {
		this.unusalThroughContent = unusalThroughContent;
	}
	public String getBluntedAffect() {
		return bluntedAffect;
	}
	public void setBluntedAffect(String bluntedAffect) {
		this.bluntedAffect = bluntedAffect;
	}
	public String getExcitementScore() {
		return excitementScore;
	}
	public void setExcitementScore(String excitementScore) {
		this.excitementScore = excitementScore;
	}
	public String getDisorientedScore() {
		return disorientedScore;
	}
	public void setDisorientedScore(String disorientedScore) {
		this.disorientedScore = disorientedScore;
	}
	public String getTotalScore() {
		return totalScore;
	}
	public void setTotalScore(String totalScore) {
		this.totalScore = totalScore;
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
