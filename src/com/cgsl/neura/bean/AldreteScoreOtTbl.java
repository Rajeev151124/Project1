package com.cgsl.neura.bean;
import java.util.Date;

/**
 * AldreteScoreOtTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AldreteScoreOtTbl implements java.io.Serializable {

	// Fields

	private Integer aldreteScoreOtId;
	private OtWorklistTbl otWorklistTbl;
	private String activityTask;
	private String respirationTask;
	private String circulationTask;
	private String consciousnessTask;
	private String o2SaturationTask;
	private Integer activityScore;
	private Integer respirationScore;
	private Integer circulationScore;
	private Integer consciousnessScore;
	private Integer o2SaturationScore;
	private Integer totalScore;
	private Date generatedDate;
	private String generatedBy;
	private String signOff;
	// Property accessors

	public Integer getAldreteScoreOtId() {
		return this.aldreteScoreOtId;
	}

	public void setAldreteScoreOtId(Integer aldreteScoreOtId) {
		this.aldreteScoreOtId = aldreteScoreOtId;
	}

	public OtWorklistTbl getOtWorklistTbl() {
		return this.otWorklistTbl;
	}

	public void setOtWorklistTbl(OtWorklistTbl otWorklistTbl) {
		this.otWorklistTbl = otWorklistTbl;
	}

	public String getActivityTask() {
		return this.activityTask;
	}

	public void setActivityTask(String activityTask) {
		this.activityTask = activityTask;
	}

	public String getRespirationTask() {
		return this.respirationTask;
	}

	public void setRespirationTask(String respirationTask) {
		this.respirationTask = respirationTask;
	}

	public String getCirculationTask() {
		return this.circulationTask;
	}

	public void setCirculationTask(String circulationTask) {
		this.circulationTask = circulationTask;
	}

	public String getConsciousnessTask() {
		return this.consciousnessTask;
	}

	public void setConsciousnessTask(String consciousnessTask) {
		this.consciousnessTask = consciousnessTask;
	}

	public String getO2SaturationTask() {
		return this.o2SaturationTask;
	}

	public void setO2SaturationTask(String o2SaturationTask) {
		this.o2SaturationTask = o2SaturationTask;
	}

	public Integer getActivityScore() {
		return this.activityScore;
	}

	public void setActivityScore(Integer activityScore) {
		this.activityScore = activityScore;
	}

	public Integer getRespirationScore() {
		return this.respirationScore;
	}

	public void setRespirationScore(Integer respirationScore) {
		this.respirationScore = respirationScore;
	}

	public Integer getCirculationScore() {
		return this.circulationScore;
	}

	public void setCirculationScore(Integer circulationScore) {
		this.circulationScore = circulationScore;
	}

	public Integer getConsciousnessScore() {
		return this.consciousnessScore;
	}

	public void setConsciousnessScore(Integer consciousnessScore) {
		this.consciousnessScore = consciousnessScore;
	}

	public Integer getO2SaturationScore() {
		return this.o2SaturationScore;
	}

	public void setO2SaturationScore(Integer o2SaturationScore) {
		this.o2SaturationScore = o2SaturationScore;
	}

	public Integer getTotalScore() {
		return totalScore;
	}

	public void setTotalScore(Integer totalScore) {
		this.totalScore = totalScore;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}

}