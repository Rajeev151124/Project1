package com.cgsl.neura.bean;

import java.util.Date;

/**
 * Stage2FoetusDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class Stage2FoetusDetailsTbl implements java.io.Serializable {

	// Fields

	private Long sage2FoetusId;
	private Stage2HeaderTbl stage2HeaderTbl;
	private MasterGenderTbl masterGenderTbl;
	private String plurality;
	private Integer recordNo;
	private Date dateOfBirth;
	private Integer apgarScore;
	private String appearance;
	private Integer appearanceScore;
	private String pulse;
	private Integer pulseScore;
	private String grimace;
	private Integer grimaceScore;
	private String activity;
	private Integer activityScore;
	private String respiration;
	private Integer respirationScore;
	private Integer totalScore;
	private Integer BHours;
	private Integer BMin;
	private Integer BSec;
    //Extra Fields for birth reg
	private Integer deliveryId;
	private String deliveryDesc;
	private String outcomeOfPregnancy;
	// Constructors

	/** default constructor */
	public Stage2FoetusDetailsTbl() {
	}

	

	// Property accessors

	public Long getSage2FoetusId() {
		return this.sage2FoetusId;
	}

	public void setSage2FoetusId(Long sage2FoetusId) {
		this.sage2FoetusId = sage2FoetusId;
	}

	public Stage2HeaderTbl getStage2HeaderTbl() {
		return this.stage2HeaderTbl;
	}

	public void setStage2HeaderTbl(Stage2HeaderTbl stage2HeaderTbl) {
		this.stage2HeaderTbl = stage2HeaderTbl;
	}

	public MasterGenderTbl getMasterGenderTbl() {
		return this.masterGenderTbl;
	}

	public void setMasterGenderTbl(MasterGenderTbl masterGenderTbl) {
		this.masterGenderTbl = masterGenderTbl;
	}

	public String getPlurality() {
		return this.plurality;
	}

	public void setPlurality(String plurality) {
		this.plurality = plurality;
	}

	public Integer getRecordNo() {
		return this.recordNo;
	}

	public void setRecordNo(Integer recordNo) {
		this.recordNo = recordNo;
	}

	public Date getDateOfBirth() {
		return this.dateOfBirth;
	}

	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public Integer getApgarScore() {
		return this.apgarScore;
	}

	public void setApgarScore(Integer apgarScore) {
		this.apgarScore = apgarScore;
	}

	public String getAppearance() {
		return this.appearance;
	}

	public void setAppearance(String appearance) {
		this.appearance = appearance;
	}

	public Integer getAppearanceScore() {
		return this.appearanceScore;
	}

	public void setAppearanceScore(Integer appearanceScore) {
		this.appearanceScore = appearanceScore;
	}

	public String getPulse() {
		return this.pulse;
	}

	public void setPulse(String pulse) {
		this.pulse = pulse;
	}

	public Integer getPulseScore() {
		return this.pulseScore;
	}

	public void setPulseScore(Integer pulseScore) {
		this.pulseScore = pulseScore;
	}

	public String getGrimace() {
		return this.grimace;
	}

	public void setGrimace(String grimace) {
		this.grimace = grimace;
	}

	public Integer getGrimaceScore() {
		return this.grimaceScore;
	}

	public void setGrimaceScore(Integer grimaceScore) {
		this.grimaceScore = grimaceScore;
	}

	public String getActivity() {
		return this.activity;
	}

	public void setActivity(String activity) {
		this.activity = activity;
	}

	public Integer getActivityScore() {
		return this.activityScore;
	}

	public void setActivityScore(Integer activityScore) {
		this.activityScore = activityScore;
	}

	public String getRespiration() {
		return this.respiration;
	}

	public void setRespiration(String respiration) {
		this.respiration = respiration;
	}

	public Integer getRespirationScore() {
		return this.respirationScore;
	}

	public void setRespirationScore(Integer respirationScore) {
		this.respirationScore = respirationScore;
	}

	public Integer getTotalScore() {
		return this.totalScore;
	}

	public void setTotalScore(Integer totalScore) {
		this.totalScore = totalScore;
	}

	public Integer getBHours() {
		return this.BHours;
	}

	public void setBHours(Integer BHours) {
		this.BHours = BHours;
	}

	public Integer getBMin() {
		return this.BMin;
	}

	public void setBMin(Integer BMin) {
		this.BMin = BMin;
	}

	public Integer getBSec() {
		return this.BSec;
	}

	public void setBSec(Integer BSec) {
		this.BSec = BSec;
	}

	public Integer getDeliveryId() {
		return deliveryId;
	}

	public void setDeliveryId(Integer deliveryId) {
		this.deliveryId = deliveryId;
	}

	public String getDeliveryDesc() {
		return deliveryDesc;
	}

	public void setDeliveryDesc(String deliveryDesc) {
		this.deliveryDesc = deliveryDesc;
	}

	public String getOutcomeOfPregnancy() {
		return outcomeOfPregnancy;
	}

	public void setOutcomeOfPregnancy(String outcomeOfPregnancy) {
		this.outcomeOfPregnancy = outcomeOfPregnancy;
	}

}