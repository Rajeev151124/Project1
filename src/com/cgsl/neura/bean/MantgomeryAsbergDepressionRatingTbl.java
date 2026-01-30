package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class MantgomeryAsbergDepressionRatingTbl  extends ActionForm implements Serializable  {
	
	private Integer mantgomeryId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String apparentSadness;
	private String reportedSadness;
	private String innerTension;
	private String reducedSleep;
	private String reducedAppetite;
	private String concentrationDifficulties;
	private String lassitudeScore;
	private String inabilityToFeel;
	private String pessimisticThoughts;
	private String suicidalThoughts;
	private String totalScore;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	
	public Integer getMantgomeryId() {
		return mantgomeryId;
	}
	public void setMantgomeryId(Integer mantgomeryId) {
		this.mantgomeryId = mantgomeryId;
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
	public String getApparentSadness() {
		return apparentSadness;
	}
	public void setApparentSadness(String apparentSadness) {
		this.apparentSadness = apparentSadness;
	}
	public String getReportedSadness() {
		return reportedSadness;
	}
	public void setReportedSadness(String reportedSadness) {
		this.reportedSadness = reportedSadness;
	}
	public String getInnerTension() {
		return innerTension;
	}
	public void setInnerTension(String innerTension) {
		this.innerTension = innerTension;
	}
	public String getReducedSleep() {
		return reducedSleep;
	}
	public void setReducedSleep(String reducedSleep) {
		this.reducedSleep = reducedSleep;
	}
	public String getReducedAppetite() {
		return reducedAppetite;
	}
	public void setReducedAppetite(String reducedAppetite) {
		this.reducedAppetite = reducedAppetite;
	}
	public String getConcentrationDifficulties() {
		return concentrationDifficulties;
	}
	public void setConcentrationDifficulties(String concentrationDifficulties) {
		this.concentrationDifficulties = concentrationDifficulties;
	}
	public String getLassitudeScore() {
		return lassitudeScore;
	}
	public void setLassitudeScore(String lassitudeScore) {
		this.lassitudeScore = lassitudeScore;
	}
	public String getInabilityToFeel() {
		return inabilityToFeel;
	}
	public void setInabilityToFeel(String inabilityToFeel) {
		this.inabilityToFeel = inabilityToFeel;
	}
	public String getPessimisticThoughts() {
		return pessimisticThoughts;
	}
	public void setPessimisticThoughts(String pessimisticThoughts) {
		this.pessimisticThoughts = pessimisticThoughts;
	}
	public String getSuicidalThoughts() {
		return suicidalThoughts;
	}
	public void setSuicidalThoughts(String suicidalThoughts) {
		this.suicidalThoughts = suicidalThoughts;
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
