package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * PatientClinicalRecordTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientClinicalRecordTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String dcId;
	private EmpDetailsTbl empDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private Byte isChiefComplaints;
	private Byte isPastMedicalSurgicalHistory;
	private Byte isFamilyHistory;
	private Byte isPersonalHistory;
	private Byte isOccupationalHistory;
	private Byte isMenstrualHistory;
	private Byte isObstreticHistory;
	private Byte isVitals;
	private Byte isGeneralExaminations;
	private Byte isChildBirth;
	private Byte isReviewOfSystems;
	private Byte isDiagonisis;
	private Byte isIpInstructions;
	private String comments;
	private String advice;
	private String appointment;
	private String progressNotes;
	private String generatedBy;
	private Date generatedTime;
	private Date generatedDate;
	private Byte isServices;
	private Byte isDrugs;
	private Byte isFollowUp;
	private String followFromTime;
	private String followToTime;
	private Date followUpDate;
	
	private String digPatientId;
	private String digEpisodeId;
	private String pageId;
	private Date pageStartTime;
	private String penId;
	private Long transactionId;
	private Set patientVitalsTbls = new HashSet(0);

	// for Image Uploading
	private List formFiles = new ArrayList();

	public List getUploads() {
		return this.formFiles; 
	}

	public void setUploads(int iIndex, FormFile formFile){
	   this.formFiles.add(formFile);
	} 
		
	// Constructors

	/** default constructor */
	public PatientClinicalRecordTbl() {
	}

	/** minimal constructor */
	public PatientClinicalRecordTbl(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	/** full constructor */
	public PatientClinicalRecordTbl(EmpDetailsTbl empDetailsTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, Byte isChiefComplaints,
			Byte isPastMedicalSurgicalHistory, Byte isFamilyHistory,
			Byte isPersonalHistory, Byte isOccupationalHistory,
			Byte isMenstrualHistory, Byte isObstreticHistory, Byte isVitals,
			Byte isGeneralExaminations, Byte isChildBirth,
			Byte isReviewOfSystems, Byte isDiagonisis, Byte isIpInstructions,
			String comments, String advice, String appointment,
			String progressNotes, String generatedBy, Date generatedTime,
			Date generatedDate, Byte isServices, Byte isDrugs, Byte isFollowUp,
			String followFromTime, String followToTime, Date followUpDate,
			Set patientVitalsTbls) {
		this.empDetailsTbl = empDetailsTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.isChiefComplaints = isChiefComplaints;
		this.isPastMedicalSurgicalHistory = isPastMedicalSurgicalHistory;
		this.isFamilyHistory = isFamilyHistory;
		this.isPersonalHistory = isPersonalHistory;
		this.isOccupationalHistory = isOccupationalHistory;
		this.isMenstrualHistory = isMenstrualHistory;
		this.isObstreticHistory = isObstreticHistory;
		this.isVitals = isVitals;
		this.isGeneralExaminations = isGeneralExaminations;
		this.isChildBirth = isChildBirth;
		this.isReviewOfSystems = isReviewOfSystems;
		this.isDiagonisis = isDiagonisis;
		this.isIpInstructions = isIpInstructions;
		this.comments = comments;
		this.advice = advice;
		this.appointment = appointment;
		this.progressNotes = progressNotes;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
		this.generatedDate = generatedDate;
		this.isServices = isServices;
		this.isDrugs = isDrugs;
		this.isFollowUp = isFollowUp;
		this.followFromTime = followFromTime;
		this.followToTime = followToTime;
		this.followUpDate = followUpDate;
		this.patientVitalsTbls = patientVitalsTbls;
	}

	// Property accessors

	public String getDcId() {
		return this.dcId;
	}

	public void setDcId(String dcId) {
		this.dcId = dcId;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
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

	public Byte getIsChiefComplaints() {
		return this.isChiefComplaints;
	}

	public void setIsChiefComplaints(Byte isChiefComplaints) {
		this.isChiefComplaints = isChiefComplaints;
	}

	public Byte getIsPastMedicalSurgicalHistory() {
		return this.isPastMedicalSurgicalHistory;
	}

	public void setIsPastMedicalSurgicalHistory(
			Byte isPastMedicalSurgicalHistory) {
		this.isPastMedicalSurgicalHistory = isPastMedicalSurgicalHistory;
	}

	public Byte getIsFamilyHistory() {
		return this.isFamilyHistory;
	}

	public void setIsFamilyHistory(Byte isFamilyHistory) {
		this.isFamilyHistory = isFamilyHistory;
	}

	public Byte getIsPersonalHistory() {
		return this.isPersonalHistory;
	}

	public void setIsPersonalHistory(Byte isPersonalHistory) {
		this.isPersonalHistory = isPersonalHistory;
	}

	public Byte getIsOccupationalHistory() {
		return this.isOccupationalHistory;
	}

	public void setIsOccupationalHistory(Byte isOccupationalHistory) {
		this.isOccupationalHistory = isOccupationalHistory;
	}

	public Byte getIsMenstrualHistory() {
		return this.isMenstrualHistory;
	}

	public void setIsMenstrualHistory(Byte isMenstrualHistory) {
		this.isMenstrualHistory = isMenstrualHistory;
	}

	public Byte getIsObstreticHistory() {
		return this.isObstreticHistory;
	}

	public void setIsObstreticHistory(Byte isObstreticHistory) {
		this.isObstreticHistory = isObstreticHistory;
	}

	public Byte getIsVitals() {
		return this.isVitals;
	}

	public void setIsVitals(Byte isVitals) {
		this.isVitals = isVitals;
	}

	public Byte getIsGeneralExaminations() {
		return this.isGeneralExaminations;
	}

	public void setIsGeneralExaminations(Byte isGeneralExaminations) {
		this.isGeneralExaminations = isGeneralExaminations;
	}

	public Byte getIsChildBirth() {
		return this.isChildBirth;
	}

	public void setIsChildBirth(Byte isChildBirth) {
		this.isChildBirth = isChildBirth;
	}

	public Byte getIsReviewOfSystems() {
		return this.isReviewOfSystems;
	}

	public void setIsReviewOfSystems(Byte isReviewOfSystems) {
		this.isReviewOfSystems = isReviewOfSystems;
	}

	public Byte getIsDiagonisis() {
		return this.isDiagonisis;
	}

	public void setIsDiagonisis(Byte isDiagonisis) {
		this.isDiagonisis = isDiagonisis;
	}

	public Byte getIsIpInstructions() {
		return this.isIpInstructions;
	}

	public void setIsIpInstructions(Byte isIpInstructions) {
		this.isIpInstructions = isIpInstructions;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getAdvice() {
		return this.advice;
	}

	public void setAdvice(String advice) {
		this.advice = advice;
	}

	public String getAppointment() {
		return this.appointment;
	}

	public void setAppointment(String appointment) {
		this.appointment = appointment;
	}

	public String getProgressNotes() {
		return this.progressNotes;
	}

	public void setProgressNotes(String progressNotes) {
		this.progressNotes = progressNotes;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Byte getIsServices() {
		return this.isServices;
	}

	public void setIsServices(Byte isServices) {
		this.isServices = isServices;
	}

	public Byte getIsDrugs() {
		return this.isDrugs;
	}

	public void setIsDrugs(Byte isDrugs) {
		this.isDrugs = isDrugs;
	}

	public Byte getIsFollowUp() {
		return this.isFollowUp;
	}

	public void setIsFollowUp(Byte isFollowUp) {
		this.isFollowUp = isFollowUp;
	}

	public String getFollowFromTime() {
		return this.followFromTime;
	}

	public void setFollowFromTime(String followFromTime) {
		this.followFromTime = followFromTime;
	}

	public String getFollowToTime() {
		return this.followToTime;
	}

	public void setFollowToTime(String followToTime) {
		this.followToTime = followToTime;
	}

	public Date getFollowUpDate() {
		return this.followUpDate;
	}

	public void setFollowUpDate(Date followUpDate) {
		this.followUpDate = followUpDate;
	}

	public Set getPatientVitalsTbls() {
		return this.patientVitalsTbls;
	}

	public void setPatientVitalsTbls(Set patientVitalsTbls) {
		this.patientVitalsTbls = patientVitalsTbls;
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

	public String getPageId() {
		return pageId;
	}

	public void setPageId(String pageId) {
		this.pageId = pageId;
	}

	public Date getPageStartTime() {
		return pageStartTime;
	}

	public void setPageStartTime(Date pageStartTime) {
		this.pageStartTime = pageStartTime;
	}

	public String getPenId() {
		return penId;
	}

	public void setPenId(String penId) {
		this.penId = penId;
	}

	public Long getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(Long transactionId) {
		this.transactionId = transactionId;
	}

}