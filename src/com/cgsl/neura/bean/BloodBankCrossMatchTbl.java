package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * BloodBankCrossMatchTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class BloodBankCrossMatchTbl extends ActionForm {

	// Fields

	private Long bbCrossMatchId;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private BbComponentSplittingTbl bbComponentSplittingTbl;
	private MasterBloodGroupTbl masterBloodGroupTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EmpDetailsTbl empDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String diagnosis;
	private String unitNum;
	private String component;
	private String crossMatchResult;
	private Date crossMatchDate;
	private Date crossMatchTime;
	private Byte issueFlag;
	private String generatedBy;
	private Date generatedDate;
	private String updatedBy;
	private Date updatedDate;

	// Constructors

	/** default constructor */
	public BloodBankCrossMatchTbl() {
	}

	/** minimal constructor */
	public BloodBankCrossMatchTbl(Long bbCrossMatchId) {
		this.bbCrossMatchId = bbCrossMatchId;
	}

	/** full constructor */
	public BloodBankCrossMatchTbl(Long bbCrossMatchId,
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl,
			MasterBloodGroupTbl masterBloodGroupTbl,
			EpisodeDetailsTbl episodeDetailsTbl, EmpDetailsTbl empDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, String diagnosis,
			String unitNum, String component, String crossMatchResult,
			Date crossMatchDate, Date crossMatchTime, String generatedBy,
			Date generatedDate, String updatedBy, Date updatedDate) {
		this.bbCrossMatchId = bbCrossMatchId;
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
		this.masterBloodGroupTbl = masterBloodGroupTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.empDetailsTbl = empDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.diagnosis = diagnosis;
		this.unitNum = unitNum;
		this.component = component;
		this.crossMatchResult = crossMatchResult;
		this.crossMatchDate = crossMatchDate;
		this.crossMatchTime = crossMatchTime;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.updatedBy = updatedBy;
		this.updatedDate = updatedDate;
	}

	// Property accessors

	public Long getBbCrossMatchId() {
		return this.bbCrossMatchId;
	}

	public void setBbCrossMatchId(Long bbCrossMatchId) {
		this.bbCrossMatchId = bbCrossMatchId;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public BbComponentSplittingTbl getBbComponentSplittingTbl() {
		return bbComponentSplittingTbl;
	}

	public void setBbComponentSplittingTbl(
			BbComponentSplittingTbl bbComponentSplittingTbl) {
		this.bbComponentSplittingTbl = bbComponentSplittingTbl;
	}

	public MasterBloodGroupTbl getMasterBloodGroupTbl() {
		return this.masterBloodGroupTbl;
	}

	public void setMasterBloodGroupTbl(MasterBloodGroupTbl masterBloodGroupTbl) {
		this.masterBloodGroupTbl = masterBloodGroupTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getDiagnosis() {
		return this.diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}

	public String getUnitNum() {
		return this.unitNum;
	}

	public void setUnitNum(String unitNum) {
		this.unitNum = unitNum;
	}

	public String getComponent() {
		return this.component;
	}

	public void setComponent(String component) {
		this.component = component;
	}

	public String getCrossMatchResult() {
		return this.crossMatchResult;
	}

	public void setCrossMatchResult(String crossMatchResult) {
		this.crossMatchResult = crossMatchResult;
	}

	public Date getCrossMatchDate() {
		return this.crossMatchDate;
	}

	public void setCrossMatchDate(Date crossMatchDate) {
		this.crossMatchDate = crossMatchDate;
	}

	public Date getCrossMatchTime() {
		return this.crossMatchTime;
	}

	public void setCrossMatchTime(Date crossMatchTime) {
		this.crossMatchTime = crossMatchTime;
	}
	public Byte getIssueFlag() {
		return issueFlag;
	}

	public void setIssueFlag(Byte issueFlag) {
		this.issueFlag = issueFlag;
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

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

}