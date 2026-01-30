package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * PatientScreeningTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientScreeningTbl implements java.io.Serializable {

	// Fields

	private String patientScreeningId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private Byte isPrevScreening;
	private String ethnicScreening;
	private Byte isPrevInvestigationDone;
	private String risk;
	private String riskFor;
	private Byte counsellingNeed;
	private Date reviewDate;
	private String comments;
	private String preInvestigationDone;
	private String pageId;
	private Date pageStartTime;
	private String penId;
	private Long transactionId;
	private Date generatedDate;
	private String digPatientId;
	private String digEpisodeId;
	private Set patientMedicalBackgroundTbls = new HashSet(0);
	private Set patientVitalsTbl = new HashSet(0);
	// Constructors

	/** default constructor */
	public PatientScreeningTbl() {
	}

	/** full constructor */
	public PatientScreeningTbl(String patientId, String episodeId,
			Byte isPrevScreening, String ethnicScreening,
			Byte isPrevInvestigationDone, String risk, String riskFor,
			Byte counsellingNeed, Date reviewDate, String comments,
			String preInvestigationDone, String pageId, Date pageStartTime,
			String penId, Long transactionId, Set patientMedicalBackgroundTbls,Set patientVitalsTbl) {
		this.isPrevScreening = isPrevScreening;
		this.ethnicScreening = ethnicScreening;
		this.isPrevInvestigationDone = isPrevInvestigationDone;
		this.risk = risk;
		this.riskFor = riskFor;
		this.counsellingNeed = counsellingNeed;
		this.reviewDate = reviewDate;
		this.comments = comments;
		this.preInvestigationDone = preInvestigationDone;
		this.pageId = pageId;
		this.pageStartTime = pageStartTime;
		this.penId = penId;
		this.transactionId = transactionId;
		this.patientMedicalBackgroundTbls = patientMedicalBackgroundTbls;
		this.patientVitalsTbl = patientVitalsTbl;
	}

	// Property accessors

	public String getPatientScreeningId() {
		return this.patientScreeningId;
	}

	public void setPatientScreeningId(String patientScreeningId) {
		this.patientScreeningId = patientScreeningId;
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

	public Byte getIsPrevScreening() {
		return this.isPrevScreening;
	}

	public void setIsPrevScreening(Byte isPrevScreening) {
		this.isPrevScreening = isPrevScreening;
	}

	public String getEthnicScreening() {
		return this.ethnicScreening;
	}

	public void setEthnicScreening(String ethnicScreening) {
		this.ethnicScreening = ethnicScreening;
	}

	public Byte getIsPrevInvestigationDone() {
		return this.isPrevInvestigationDone;
	}

	public void setIsPrevInvestigationDone(Byte isPrevInvestigationDone) {
		this.isPrevInvestigationDone = isPrevInvestigationDone;
	}

	public String getRisk() {
		return this.risk;
	}

	public void setRisk(String risk) {
		this.risk = risk;
	}

	public String getRiskFor() {
		return this.riskFor;
	}

	public void setRiskFor(String riskFor) {
		this.riskFor = riskFor;
	}

	public Byte getCounsellingNeed() {
		return this.counsellingNeed;
	}

	public void setCounsellingNeed(Byte counsellingNeed) {
		this.counsellingNeed = counsellingNeed;
	}

	public Date getReviewDate() {
		return this.reviewDate;
	}

	public void setReviewDate(Date reviewDate) {
		this.reviewDate = reviewDate;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getPreInvestigationDone() {
		return this.preInvestigationDone;
	}

	public void setPreInvestigationDone(String preInvestigationDone) {
		this.preInvestigationDone = preInvestigationDone;
	}

	public String getPageId() {
		return this.pageId;
	}

	public void setPageId(String pageId) {
		this.pageId = pageId;
	}

	public Date getPageStartTime() {
		return this.pageStartTime;
	}

	public void setPageStartTime(Date pageStartTime) {
		this.pageStartTime = pageStartTime;
	}

	public String getPenId() {
		return this.penId;
	}

	public void setPenId(String penId) {
		this.penId = penId;
	}

	public Long getTransactionId() {
		return this.transactionId;
	}

	public void setTransactionId(Long transactionId) {
		this.transactionId = transactionId;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getDigPatientId() {
		return digPatientId;
	}

	public void setDigPatientId(String digPatientId) {
		this.digPatientId = digPatientId;
	}

	public String getDigEpisodeId() {
		return digEpisodeId;
	}

	public void setDigEpisodeId(String digEpisodeId) {
		this.digEpisodeId = digEpisodeId;
	}

	public Set getPatientMedicalBackgroundTbls() {
		return this.patientMedicalBackgroundTbls;
	}

	public void setPatientMedicalBackgroundTbls(Set patientMedicalBackgroundTbls) {
		this.patientMedicalBackgroundTbls = patientMedicalBackgroundTbls;
	}
	
	public Set getPatientVitalsTbl() {
		return this.patientVitalsTbl;
	}

	public void setPatientVitalsTbl(Set patientVitalsTbl) {
		this.patientVitalsTbl = patientVitalsTbl;
	}

}