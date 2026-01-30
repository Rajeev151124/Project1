package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * PatientChildBirthDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientChildBirthDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long id;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String dcId;
	private Integer monthYear;
	private String methodOfDelivery;
	private String babyGender;
	private String isDischargePrint;
	private String signOff;
	// Constructors

	/** default constructor */
	public PatientChildBirthDetailsTbl() {
	}

	/** full constructor */
	public PatientChildBirthDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, String dcId,
			Integer monthYear, String methodOfDelivery, String babyGender) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.dcId = dcId;
		this.monthYear = monthYear;
		this.methodOfDelivery = methodOfDelivery;
		this.babyGender = babyGender;
	}

	// Property accessors

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public TurnAroundConsTbl getTurnAroundConsTbl() {
		return turnAroundConsTbl;
	}

	public void setTurnAroundConsTbl(TurnAroundConsTbl turnAroundConsTbl) {
		this.turnAroundConsTbl = turnAroundConsTbl;
	}

	public String getDcId() {
		return this.dcId;
	}

	public void setDcId(String dcId) {
		this.dcId = dcId;
	}

	public Integer getMonthYear() {
		return this.monthYear;
	}

	public void setMonthYear(Integer monthYear) {
		this.monthYear = monthYear;
	}

	public String getMethodOfDelivery() {
		return this.methodOfDelivery;
	}

	public void setMethodOfDelivery(String methodOfDelivery) {
		this.methodOfDelivery = methodOfDelivery;
	}

	public String getBabyGender() {
		return this.babyGender;
	}

	public void setBabyGender(String babyGender) {
		this.babyGender = babyGender;
	}

	public String getIsDischargePrint() {
		return isDischargePrint;
	}

	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	

}