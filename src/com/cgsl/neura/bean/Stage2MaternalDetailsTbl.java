package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * Stage2MaternalDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class Stage2MaternalDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long stage2MaternalId;
	private MasterBabyPresentationTbl masterBabyPresentationTbl;
	private Stage2HeaderTbl stage2HeaderTbl;
	private MasterEpisiotomyTypeTbl masterEpisiotomyTypeTbl;
	private MasterBabyPositionTbl masterBabyPositionTbl;
	private MasterDegreeTearTbl masterDegreeTearTbl;
	private MasterDeliveryMethodTbl masterDeliveryMethodTbl;
	private Integer deliveryMethodId;
	private String plurality;
	private Integer recordNo;
	private Byte cordAroundNeck;
	private String outcomeOfPregnancy;
	private String perinaelTear;

	// Constructors

	/** default constructor */
	public Stage2MaternalDetailsTbl() {
	}

	// Property accessors

	public MasterDeliveryMethodTbl getMasterDeliveryMethodTbl() {
		return masterDeliveryMethodTbl;
	}

	public void setMasterDeliveryMethodTbl(
			MasterDeliveryMethodTbl masterDeliveryMethodTbl) {
		this.masterDeliveryMethodTbl = masterDeliveryMethodTbl;
	}

	public Long getStage2MaternalId() {
		return this.stage2MaternalId;
	}

	public void setStage2MaternalId(Long stage2MaternalId) {
		this.stage2MaternalId = stage2MaternalId;
	}

	public MasterBabyPresentationTbl getMasterBabyPresentationTbl() {
		return this.masterBabyPresentationTbl;
	}

	public void setMasterBabyPresentationTbl(
			MasterBabyPresentationTbl masterBabyPresentationTbl) {
		this.masterBabyPresentationTbl = masterBabyPresentationTbl;
	}

	public Stage2HeaderTbl getStage2HeaderTbl() {
		return this.stage2HeaderTbl;
	}

	public void setStage2HeaderTbl(Stage2HeaderTbl stage2HeaderTbl) {
		this.stage2HeaderTbl = stage2HeaderTbl;
	}

	public MasterEpisiotomyTypeTbl getMasterEpisiotomyTypeTbl() {
		return this.masterEpisiotomyTypeTbl;
	}

	public void setMasterEpisiotomyTypeTbl(
			MasterEpisiotomyTypeTbl masterEpisiotomyTypeTbl) {
		this.masterEpisiotomyTypeTbl = masterEpisiotomyTypeTbl;
	}

	public MasterBabyPositionTbl getMasterBabyPositionTbl() {
		return this.masterBabyPositionTbl;
	}

	public void setMasterBabyPositionTbl(
			MasterBabyPositionTbl masterBabyPositionTbl) {
		this.masterBabyPositionTbl = masterBabyPositionTbl;
	}

	public MasterDegreeTearTbl getMasterDegreeTearTbl() {
		return this.masterDegreeTearTbl;
	}

	public void setMasterDegreeTearTbl(MasterDegreeTearTbl masterDegreeTearTbl) {
		this.masterDegreeTearTbl = masterDegreeTearTbl;
	}

	public Integer getDeliveryMethodId() {
		return this.deliveryMethodId;
	}

	public void setDeliveryMethodId(Integer deliveryMethodId) {
		this.deliveryMethodId = deliveryMethodId;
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

	public Byte getCordAroundNeck() {
		return this.cordAroundNeck;
	}

	public void setCordAroundNeck(Byte cordAroundNeck) {
		this.cordAroundNeck = cordAroundNeck;
	}

	public String getOutcomeOfPregnancy() {
		return this.outcomeOfPregnancy;
	}

	public void setOutcomeOfPregnancy(String outcomeOfPregnancy) {
		this.outcomeOfPregnancy = outcomeOfPregnancy;
	}

	public String getPerinaelTear() {
		return this.perinaelTear;
	}

	public void setPerinaelTear(String perinaelTear) {
		this.perinaelTear = perinaelTear;
	}

}