package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * RadiologyPatientResultTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CardiologyPatientResultTbl extends ActionForm implements java.io.Serializable {

	// Fields
	private String patientResultId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private CardiologyPatientAcknowledgementTbl radiologyPatientAcknowledgementTbl;
	private MasterFilmTypeTbl masterFilmTypeTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterFilmSizeTbl masterFilmSizeTbl;
	private MasterAmtContrastTbl masterAmtContrastTbl;
	private MasterContrastTypeTbl masterContrastTypeTbl;
	private EmpDetailsTbl empDetailsTblByAnesthesistId;
	private EmpDetailsTbl empDetailsTblByTechnicianId;
	private MasterPostProcedureComplicationsTbl masterPostProcedureComplicationsTbl;
	private String result;
	private String impression;
	private boolean contrastUsed;
	private boolean sensitiveResult;
	private boolean isVoiceRecorded;
	private boolean isImageLoaded;
	private String status;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String procedural;
	private String comments;
	private String finalRadResult;
	// EXTRA PARAMETERS USED FOR Cardiology
	private String testName="";
	private String testType="";
	private String testNameID="";
	private String testTypeID="";
	private String path="";
	private String no_image="";
	private String uniqueID="";
	private String activityArea="";
	private String noOfFilms="";
	private String onHold="";
	private String finalComment="";
	private String reasForRej="";
	
	public String getReasForRej() {
		return reasForRej;
	}

	public void setReasForRej(String reasForRej) {
		this.reasForRej = reasForRej;
	}
	
	public String getFinalComment() {
		return finalComment;
	}

	public void setFinalComment(String finalComment) {
		this.finalComment = finalComment;
	}
	
	public String getOnHold() {
		return onHold;
	}

	public void setOnHold(String onHold) {
		this.onHold = onHold;
	}
	
	public String getNoOfFilms() {
		return noOfFilms;
	}

	public void setNoOfFilms(String noOfFilms) {
		this.noOfFilms = noOfFilms;
	}

	public String getActivityArea() {
		return activityArea;
	}

	public void setActivityArea(String activityArea) {
		this.activityArea = activityArea;
	}

	// Constructors
	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getNo_image() {
		return no_image;
	}

	public void setNo_image(String no_image) {
		this.no_image = no_image;
	}
	
	public String getUniqueID() {
		return uniqueID;
	}

	public void setUniqueID(String uniqueID) {
		this.uniqueID = uniqueID;
	}

	public String getTestNameID() {
		return testNameID;
	}

	public void setTestNameID(String testNameID) {
		this.testNameID = testNameID;
	}

	public String getTestTypeID() {
		return testTypeID;
	}

	public void setTestTypeID(String testTypeID) {
		this.testTypeID = testTypeID;
	}

	public String getTestName() {
		return testName;
	}

	public void setTestName(String testName) {
		this.testName = testName;
	}

	public String getTestType() {
		return testType;
	}

	public void setTestType(String testType) {
		this.testType = testType;
	}

	/** default constructor */
	public CardiologyPatientResultTbl() {
	}

	/** full constructor */
	public CardiologyPatientResultTbl(
			EpisodeDetailsTbl episodeDetailsTbl,
			CardiologyPatientAcknowledgementTbl radiologyPatientAcknowledgementTbl,
			MasterFilmTypeTbl masterFilmTypeTbl,
			PatientDetailsTbl patientDetailsTbl,
			MasterFilmSizeTbl masterFilmSizeTbl, boolean contrastUsed,
			boolean isVoiceRecorded, String result, boolean sensitiveResult,
			String status, String generatedBy, Date generatedDate,
			Date generatedTime, String procedural,
			String comments, boolean isImageLoaded) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.radiologyPatientAcknowledgementTbl = radiologyPatientAcknowledgementTbl;
		this.masterFilmTypeTbl = masterFilmTypeTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.masterFilmSizeTbl = masterFilmSizeTbl;
		this.contrastUsed = contrastUsed;
		this.isVoiceRecorded = isVoiceRecorded;
		this.result = result;
		this.sensitiveResult = sensitiveResult;
		this.status = status;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.procedural = procedural;
		this.comments = comments;
		this.isImageLoaded = isImageLoaded;
	}

	// Property accessors

	public String getPatientResultId() {
		return this.patientResultId;
	}

	public void setPatientResultId(String patientResultId) {
		this.patientResultId = patientResultId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public MasterPostProcedureComplicationsTbl getMasterPostProcedureComplicationsTbl() {
		return masterPostProcedureComplicationsTbl;
	}

	public void setMasterPostProcedureComplicationsTbl(
			MasterPostProcedureComplicationsTbl masterPostProcedureComplicationsTbl) {
		this.masterPostProcedureComplicationsTbl = masterPostProcedureComplicationsTbl;
	}

	public CardiologyPatientAcknowledgementTbl getRadiologyPatientAcknowledgementTbl() {
		return this.radiologyPatientAcknowledgementTbl;
	}

	public void setRadiologyPatientAcknowledgementTbl(
			CardiologyPatientAcknowledgementTbl radiologyPatientAcknowledgementTbl) {
		this.radiologyPatientAcknowledgementTbl = radiologyPatientAcknowledgementTbl;
	}

	public MasterFilmTypeTbl getMasterFilmTypeTbl() {
		return this.masterFilmTypeTbl;
	}

	public void setMasterFilmTypeTbl(MasterFilmTypeTbl masterFilmTypeTbl) {
		this.masterFilmTypeTbl = masterFilmTypeTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterFilmSizeTbl getMasterFilmSizeTbl() {
		return this.masterFilmSizeTbl;
	}

	public void setMasterFilmSizeTbl(MasterFilmSizeTbl masterFilmSizeTbl) {
		this.masterFilmSizeTbl = masterFilmSizeTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByAnesthesistId() {
		return empDetailsTblByAnesthesistId;
	}

	public void setEmpDetailsTblByAnesthesistId(
			EmpDetailsTbl empDetailsTblByAnesthesistId) {
		this.empDetailsTblByAnesthesistId = empDetailsTblByAnesthesistId;
	}

	public EmpDetailsTbl getEmpDetailsTblByTechnicianId() {
		return empDetailsTblByTechnicianId;
	}

	public void setEmpDetailsTblByTechnicianId(
			EmpDetailsTbl empDetailsTblByTechnicianId) {
		this.empDetailsTblByTechnicianId = empDetailsTblByTechnicianId;
	}

	public String getResult() {
		return this.result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String getImpression() {
		return impression;
	}

	public void setImpression(String impression) {
		this.impression = impression;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	public String getProcedural() {
		return this.procedural;
	}

	public void setProcedural(String procedural) {
		this.procedural = procedural;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getFinalRadResult() {
		return finalRadResult;
	}

	public void setFinalRadResult(String finalRadResult) {
		this.finalRadResult = finalRadResult;
	}

	public MasterAmtContrastTbl getMasterAmtContrastTbl() {
		return masterAmtContrastTbl;
	}

	public void setMasterAmtContrastTbl(MasterAmtContrastTbl masterAmtContrastTbl) {
		this.masterAmtContrastTbl = masterAmtContrastTbl;
	}

	public MasterContrastTypeTbl getMasterContrastTypeTbl() {
		return masterContrastTypeTbl;
	}

	public void setMasterContrastTypeTbl(MasterContrastTypeTbl masterContrastTypeTbl) {
		this.masterContrastTypeTbl = masterContrastTypeTbl;
	}

	public boolean isSensitiveResult() {
		return sensitiveResult;
	}

	public void setSensitiveResult(boolean sensitiveResult) {
		this.sensitiveResult = sensitiveResult;
	}

	public boolean isIsVoiceRecorded() {
		return isVoiceRecorded;
	}

	public void setIsVoiceRecorded(boolean isVoiceRecorded) {
		this.isVoiceRecorded = isVoiceRecorded;
	}

	public boolean isIsImageLoaded() {
		return isImageLoaded;
	}

	public void setIsImageLoaded(boolean isImageLoaded) {
		this.isImageLoaded = isImageLoaded;
	}

	public boolean isContrastUsed() {
		return contrastUsed;
	}

	public void setContrastUsed(boolean contrastUsed) {
		this.contrastUsed = contrastUsed;
	}
}