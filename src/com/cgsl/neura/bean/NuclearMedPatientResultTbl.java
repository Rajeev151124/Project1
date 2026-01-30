package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * NuclearMedPatientResultTbl entity. @author MyEclipse Persistence Tools
 */

public class NuclearMedPatientResultTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String patientResultId;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterPostProcedureComplicationsTbl masterPostProcComplTbl;
	private MasterFilmSizeTbl masterFilmSizeTbl;
	private MasterFilmTypeTbl masterFilmTypeTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private NuclearMedPatAckTbl nuclearMedPatAckTbl;
	private MasterContrastTypeTbl masterContrastTypeTbl;
	private MasterAmtContrastTbl masterAmtContrastTbl;	
	private EmpDetailsTbl empDetailsTblByAnesthesistId;
	private EmpDetailsTbl empDetailsTblByTechnicianId;
	private String result;
	private boolean contrastUsed;
	private boolean VoiceRecorded;	
	private boolean sensitiveResult;
	private boolean ImageLoaded;
	private String status;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String procedural;
	private String comments;	
	private String finalRadResult;
	private String impression;
	
	private String uniqueID="";
	private String testType="";
	private String testName="";
	private String testNameID="";
	private String finalComment="";
	private String reasForRej="";
	private String onHold="";
	
	
	public NuclearMedPatientResultTbl(){
		
	}
	
	public NuclearMedPatientResultTbl(String patientResultId,
			PatientDetailsTbl patientDetailsTbl,
			MasterPostProcedureComplicationsTbl masterPostProcComplTbl,
			MasterFilmSizeTbl masterFilmSizeTbl,
			MasterFilmTypeTbl masterFilmTypeTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			NuclearMedPatAckTbl nuclearMedPatAckTbl,
			MasterContrastTypeTbl masterContrastTypeTbl,
			MasterAmtContrastTbl masterAmtContrastTbl,
			EmpDetailsTbl empDetailsTblByAnesthesistId,
			EmpDetailsTbl empDetailsTblByTechnicianId, String result,
			boolean contrastUsed, boolean isVoiceRecorded,
			boolean sensitiveResult, boolean isImageLoaded, String status,
			String generatedBy, Date generatedDate, Date generatedTime,
			String procedural, String comments, String finalNmResult,
			String impression) {
		super();
		this.patientResultId = patientResultId;
		this.patientDetailsTbl = patientDetailsTbl;
		this.masterPostProcComplTbl = masterPostProcComplTbl;
		this.masterFilmSizeTbl = masterFilmSizeTbl;
		this.masterFilmTypeTbl = masterFilmTypeTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.nuclearMedPatAckTbl = nuclearMedPatAckTbl;
		this.masterContrastTypeTbl = masterContrastTypeTbl;
		this.masterAmtContrastTbl = masterAmtContrastTbl;
		this.empDetailsTblByAnesthesistId = empDetailsTblByAnesthesistId;
		this.empDetailsTblByTechnicianId = empDetailsTblByTechnicianId;
		this.result = result;
		this.contrastUsed = contrastUsed;
		this.sensitiveResult = sensitiveResult;
		this.status = status;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.procedural = procedural;
		this.comments = comments;
		this.finalRadResult = finalRadResult;
		this.impression = impression;
	}
	public String getPatientResultId() {
		return patientResultId;
	}
	public void setPatientResultId(String patientResultId) {
		this.patientResultId = patientResultId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public MasterPostProcedureComplicationsTbl getMasterPostProcComplTbl() {
		return masterPostProcComplTbl;
	}
	public void setMasterPostProcComplTbl(
			MasterPostProcedureComplicationsTbl masterPostProcComplTbl) {
		this.masterPostProcComplTbl = masterPostProcComplTbl;
	}
	public MasterFilmSizeTbl getMasterFilmSizeTbl() {
		return masterFilmSizeTbl;
	}
	public void setMasterFilmSizeTbl(MasterFilmSizeTbl masterFilmSizeTbl) {
		this.masterFilmSizeTbl = masterFilmSizeTbl;
	}
	public MasterFilmTypeTbl getMasterFilmTypeTbl() {
		return masterFilmTypeTbl;
	}
	public void setMasterFilmTypeTbl(MasterFilmTypeTbl masterFilmTypeTbl) {
		this.masterFilmTypeTbl = masterFilmTypeTbl;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public NuclearMedPatAckTbl getNuclearMedPatAckTbl() {
		return nuclearMedPatAckTbl;
	}
	public void setNuclearMedPatAckTbl(NuclearMedPatAckTbl nuclearMedPatAckTbl) {
		this.nuclearMedPatAckTbl = nuclearMedPatAckTbl;
	}
	public MasterContrastTypeTbl getMasterContrastTypeTbl() {
		return masterContrastTypeTbl;
	}
	public void setMasterContrastTypeTbl(MasterContrastTypeTbl masterContrastTypeTbl) {
		this.masterContrastTypeTbl = masterContrastTypeTbl;
	}
	public MasterAmtContrastTbl getMasterAmtContrastTbl() {
		return masterAmtContrastTbl;
	}
	public void setMasterAmtContrastTbl(MasterAmtContrastTbl masterAmtContrastTbl) {
		this.masterAmtContrastTbl = masterAmtContrastTbl;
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
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	
	public boolean isContrastUsed() {
		return contrastUsed;
	}

	public void setContrastUsed(boolean contrastUsed) {
		this.contrastUsed = contrastUsed;
	}

	
	public boolean isSensitiveResult() {
		return sensitiveResult;
	}

	public void setSensitiveResult(boolean sensitiveResult) {
		this.sensitiveResult = sensitiveResult;
	}

	
	public boolean isVoiceRecorded() {
		return VoiceRecorded;
	}

	public void setVoiceRecorded(boolean voiceRecorded) {
		VoiceRecorded = voiceRecorded;
	}

	public boolean isImageLoaded() {
		return ImageLoaded;
	}

	public void setImageLoaded(boolean imageLoaded) {
		ImageLoaded = imageLoaded;
	}

	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getProcedural() {
		return procedural;
	}
	public void setProcedural(String procedural) {
		this.procedural = procedural;
	}
	public String getComments() {
		return comments;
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

	public String getImpression() {
		return impression;
	}
	public void setImpression(String impression) {
		this.impression = impression;
	}

	public String getUniqueID() {
		return uniqueID;
	}

	public void setUniqueID(String uniqueID) {
		this.uniqueID = uniqueID;
	}

	public String getTestType() {
		return testType;
	}

	public void setTestType(String testType) {
		this.testType = testType;
	}

	public String getTestName() {
		return testName;
	}

	public void setTestName(String testName) {
		this.testName = testName;
	}

	public String getTestNameID() {
		return testNameID;
	}

	public void setTestNameID(String testNameID) {
		this.testNameID = testNameID;
	}

	public String getFinalComment() {
		return finalComment;
	}

	public void setFinalComment(String finalComment) {
		this.finalComment = finalComment;
	}

	public String getReasForRej() {
		return reasForRej;
	}

	public void setReasForRej(String reasForRej) {
		this.reasForRej = reasForRej;
	}

	public String getOnHold() {
		return onHold;
	}

	public void setOnHold(String onHold) {
		this.onHold = onHold;
	}
	
	
	
	
	
	
	
	
	

	// Constructors

	
}