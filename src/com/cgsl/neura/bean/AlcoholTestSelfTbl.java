package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class AlcoholTestSelfTbl extends ActionForm implements Serializable {
	
	private Integer alcoholTestSelfId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String drinkContainingAlcohol;
	private String typicalDayDrinking;	
	private String moreDrinks;                                                                                                   
	private String stopDrinking;
	private String expectedDrinking;
	private String firstDrinkMorning;
	private String guiltAfterDrinking;
	private String nightBeforeDrinking;
	private String someoneInjuredDrinking;
	private String concernedAboutDrinking;
	private String total;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	public Integer getAlcoholTestSelfId() {
		return alcoholTestSelfId;
	}
	public void setAlcoholTestSelfId(Integer alcoholTestSelfId) {
		this.alcoholTestSelfId = alcoholTestSelfId;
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
	public String getDrinkContainingAlcohol() {
		return drinkContainingAlcohol;
	}
	public void setDrinkContainingAlcohol(String drinkContainingAlcohol) {
		this.drinkContainingAlcohol = drinkContainingAlcohol;
	}
	public String getTypicalDayDrinking() {
		return typicalDayDrinking;
	}
	public void setTypicalDayDrinking(String typicalDayDrinking) {
		this.typicalDayDrinking = typicalDayDrinking;
	}
	public String getMoreDrinks() {
		return moreDrinks;
	}
	public void setMoreDrinks(String moreDrinks) {
		this.moreDrinks = moreDrinks;
	}
	public String getStopDrinking() {
		return stopDrinking;
	}
	public void setStopDrinking(String stopDrinking) {
		this.stopDrinking = stopDrinking;
	}
	public String getExpectedDrinking() {
		return expectedDrinking;
	}
	public void setExpectedDrinking(String expectedDrinking) {
		this.expectedDrinking = expectedDrinking;
	}
	public String getFirstDrinkMorning() {
		return firstDrinkMorning;
	}
	public void setFirstDrinkMorning(String firstDrinkMorning) {
		this.firstDrinkMorning = firstDrinkMorning;
	}
	public String getGuiltAfterDrinking() {
		return guiltAfterDrinking;
	}
	public void setGuiltAfterDrinking(String guiltAfterDrinking) {
		this.guiltAfterDrinking = guiltAfterDrinking;
	}
	public String getNightBeforeDrinking() {
		return nightBeforeDrinking;
	}
	public void setNightBeforeDrinking(String nightBeforeDrinking) {
		this.nightBeforeDrinking = nightBeforeDrinking;
	}
	public String getSomeoneInjuredDrinking() {
		return someoneInjuredDrinking;
	}
	public void setSomeoneInjuredDrinking(String someoneInjuredDrinking) {
		this.someoneInjuredDrinking = someoneInjuredDrinking;
	}
	public String getConcernedAboutDrinking() {
		return concernedAboutDrinking;
	}
	public void setConcernedAboutDrinking(String concernedAboutDrinking) {
		this.concernedAboutDrinking = concernedAboutDrinking;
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
