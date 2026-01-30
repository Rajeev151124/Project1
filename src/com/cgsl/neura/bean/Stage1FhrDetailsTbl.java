package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * Stage1FhrDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class Stage1FhrDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long fhrId;
	private Stage1HeaderTbl stage1HeaderTbl;
	private Integer fhr;
	private String degreeOfMoulding;
	private Byte caputFormation;
	private Byte distressEvidence;
	private Byte excessiveFoetalMovements;
	private Byte meconiumStainedLiquor;
	private String foetalHeartRate;
	private Byte dryTongue;
	private Byte acetoneSmellInBreath;
	private Byte tachycardia;
	private Byte hotVaginaOffensiveDischarge;
	//Extra property
	private boolean isfhr ;

	// Constructors

	public boolean isIsfhr() {
		return isfhr;
	}

	public void setIsfhr(boolean isfhr) {
		this.isfhr = isfhr;
	}

	/** default constructor */
	public Stage1FhrDetailsTbl() {
	}

	// Property accessors

	public Long getFhrId() {
		return this.fhrId;
	}

	public void setFhrId(Long fhrId) {
		this.fhrId = fhrId;
	}

	public Stage1HeaderTbl getStage1HeaderTbl() {
		return this.stage1HeaderTbl;
	}

	public void setStage1HeaderTbl(Stage1HeaderTbl stage1HeaderTbl) {
		this.stage1HeaderTbl = stage1HeaderTbl;
	}

	public Integer getFhr() {
		return this.fhr;
	}

	public void setFhr(Integer fhr) {
		this.fhr = fhr;
	}

	public String getDegreeOfMoulding() {
		return this.degreeOfMoulding;
	}

	public void setDegreeOfMoulding(String degreeOfMoulding) {
		this.degreeOfMoulding = degreeOfMoulding;
	}

	public Byte getCaputFormation() {
		return this.caputFormation;
	}

	public void setCaputFormation(Byte caputFormation) {
		this.caputFormation = caputFormation;
	}

	public Byte getDistressEvidence() {
		return this.distressEvidence;
	}

	public void setDistressEvidence(Byte distressEvidence) {
		this.distressEvidence = distressEvidence;
	}

	public Byte getExcessiveFoetalMovements() {
		return this.excessiveFoetalMovements;
	}

	public void setExcessiveFoetalMovements(Byte excessiveFoetalMovements) {
		this.excessiveFoetalMovements = excessiveFoetalMovements;
	}

	public Byte getMeconiumStainedLiquor() {
		return this.meconiumStainedLiquor;
	}

	public void setMeconiumStainedLiquor(Byte meconiumStainedLiquor) {
		this.meconiumStainedLiquor = meconiumStainedLiquor;
	}

	public String getFoetalHeartRate() {
		return this.foetalHeartRate;
	}

	public void setFoetalHeartRate(String foetalHeartRate) {
		this.foetalHeartRate = foetalHeartRate;
	}

	public Byte getDryTongue() {
		return this.dryTongue;
	}

	public void setDryTongue(Byte dryTongue) {
		this.dryTongue = dryTongue;
	}

	public Byte getAcetoneSmellInBreath() {
		return this.acetoneSmellInBreath;
	}

	public void setAcetoneSmellInBreath(Byte acetoneSmellInBreath) {
		this.acetoneSmellInBreath = acetoneSmellInBreath;
	}

	public Byte getTachycardia() {
		return this.tachycardia;
	}

	public void setTachycardia(Byte tachycardia) {
		this.tachycardia = tachycardia;
	}

	public Byte getHotVaginaOffensiveDischarge() {
		return this.hotVaginaOffensiveDischarge;
	}

	public void setHotVaginaOffensiveDischarge(Byte hotVaginaOffensiveDischarge) {
		this.hotVaginaOffensiveDischarge = hotVaginaOffensiveDischarge;
	}

}