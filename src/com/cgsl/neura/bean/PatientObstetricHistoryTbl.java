package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * PatientObstetricHistoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientObstetricHistoryTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long id;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String dcId;
	private String maritialStatus;
	private Integer months;
	private Integer years;
	private String gravida;
	private String parity;
	private String GPLA;
	private String isDischargePrint;
	private String signOff;
	private String remarks = "";
	// Constructors

	/** default constructor */
	public PatientObstetricHistoryTbl() {
	}

	/** full constructor */
	public PatientObstetricHistoryTbl(EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, String dcId,
			String maritialStatus, Integer months, Integer years,
			String gravida, String parity, String GPLA) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.dcId = dcId;
		this.maritialStatus = maritialStatus;
		this.months = months;
		this.years = years;
		this.gravida = gravida;
		this.parity = parity;
		this.GPLA = GPLA;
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

	public String getMaritialStatus() {
		return this.maritialStatus;
	}

	public void setMaritialStatus(String maritialStatus) {
		this.maritialStatus = maritialStatus;
	}

	public Integer getMonths() {
		return this.months;
	}

	public void setMonths(Integer months) {
		this.months = months;
	}

	public Integer getYears() {
		return this.years;
	}

	public void setYears(Integer years) {
		this.years = years;
	}

	public String getGravida() {
		return this.gravida;
	}

	public void setGravida(String gravida) {
		this.gravida = gravida;
	}

	public String getParity() {
		return this.parity;
	}

	public void setParity(String parity) {
		this.parity = parity;
	}

	public String getGPLA() {
		return this.GPLA;
	}

	public void setGPLA(String GPLA) {
		this.GPLA = GPLA;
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

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	

}