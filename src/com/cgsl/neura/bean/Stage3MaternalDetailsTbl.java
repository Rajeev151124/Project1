package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * Stage3MaternalDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class Stage3MaternalDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String stage3Id;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String placentalCondition;
	private String placentalDeliveryType;
	private String sutureType;
	private Byte placentalAnomaly;
	private String placentalAnomalyType;
	private String deliveryNotes;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String manualPlacentalDelivery;

	// Constructors

	/** default constructor */
	public Stage3MaternalDetailsTbl() {
	}

	/** minimal constructor */
	public Stage3MaternalDetailsTbl(String manualPlacentalDelivery) {
		this.manualPlacentalDelivery = manualPlacentalDelivery;
	}

	/** full constructor */
	public Stage3MaternalDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, String placentalCondition,
			String placentalDeliveryType, String sutureType,
			Byte placentalAnomaly, String placentalAnomalyType,
			String deliveryNotes, String generatedBy, Date generatedDate,
			Date generatedTime, String manualPlacentalDelivery) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.placentalCondition = placentalCondition;
		this.placentalDeliveryType = placentalDeliveryType;
		this.sutureType = sutureType;
		this.placentalAnomaly = placentalAnomaly;
		this.placentalAnomalyType = placentalAnomalyType;
		this.deliveryNotes = deliveryNotes;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.manualPlacentalDelivery = manualPlacentalDelivery;
	}

	// Property accessors

	public String getStage3Id() {
		return this.stage3Id;
	}

	public void setStage3Id(String stage3Id) {
		this.stage3Id = stage3Id;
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

	public String getPlacentalCondition() {
		return this.placentalCondition;
	}

	public void setPlacentalCondition(String placentalCondition) {
		this.placentalCondition = placentalCondition;
	}

	public String getPlacentalDeliveryType() {
		return this.placentalDeliveryType;
	}

	public void setPlacentalDeliveryType(String placentalDeliveryType) {
		this.placentalDeliveryType = placentalDeliveryType;
	}

	public String getSutureType() {
		return this.sutureType;
	}

	public void setSutureType(String sutureType) {
		this.sutureType = sutureType;
	}

	public Byte getPlacentalAnomaly() {
		return this.placentalAnomaly;
	}

	public void setPlacentalAnomaly(Byte placentalAnomaly) {
		this.placentalAnomaly = placentalAnomaly;
	}

	public String getPlacentalAnomalyType() {
		return this.placentalAnomalyType;
	}

	public void setPlacentalAnomalyType(String placentalAnomalyType) {
		this.placentalAnomalyType = placentalAnomalyType;
	}

	public String getDeliveryNotes() {
		return this.deliveryNotes;
	}

	public void setDeliveryNotes(String deliveryNotes) {
		this.deliveryNotes = deliveryNotes;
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

	public String getManualPlacentalDelivery() {
		return this.manualPlacentalDelivery;
	}

	public void setManualPlacentalDelivery(String manualPlacentalDelivery) {
		this.manualPlacentalDelivery = manualPlacentalDelivery;
	}

}