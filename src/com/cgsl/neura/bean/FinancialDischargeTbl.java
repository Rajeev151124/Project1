package com.cgsl.neura.bean;

import java.util.Date;

/**
 * FinancialDischargeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FinancialDischargeTbl implements java.io.Serializable {

	// Fields

	private String financialDischargeId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private boolean isFinancialDischarge;

	// Constructors

	/** default constructor */
	public FinancialDischargeTbl() {
	}

	/** minimal constructor */
	public FinancialDischargeTbl(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	
	// Property accessors

	public String getFinancialDischargeId() {
		return this.financialDischargeId;
	}

	public void setFinancialDischargeId(String financialDischargeId) {
		this.financialDischargeId = financialDischargeId;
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

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public boolean isIsFinancialDischarge() {
		return isFinancialDischarge;
	}

	public void setIsFinancialDischarge(boolean isFinancialDischarge) {
		this.isFinancialDischarge = isFinancialDischarge;
	}

}