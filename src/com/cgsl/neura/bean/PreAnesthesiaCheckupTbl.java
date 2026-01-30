package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * PreAnesthesiaCheckupTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PreAnesthesiaCheckupTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String pacId;
	private MasterOralCavityTbl masterOralCavityTbl;
	private MasterAsaClassificationTbl masterAsaClassificationTbl;
	private MasterNeckExamTbl masterNeckExamTbl;
	private MasterAnesthesiaPlanTbl masterAnesthesiaPlanTbl;
	private MasterNyhaClassificationTbl masterNyhaClassificationTbl;
	private MasterPeriphralPulsesTbl masterPeriphralPulsesTbl;
	private OtShedulingTbl otShedulingTbl;
	private EmpDetailsTbl empDetailsTblByAnesthetistId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterMallumpattiClassessTbl masterMallumpattiClassessTbl;
	private EmpDetailsTbl empDetailsTblBySurgeonId;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private boolean isPreviousAnesthesiaUsed;
	private boolean isPreviousAnestheticComplication;
	private String previousAnestheticComplicationComments;
	private boolean isThromboembolismRisk;
	private String assessmentNotes;
	private String associatedNotes;
	private String preOpInstructions;
	private String pacStatus;
	private boolean proceedFlag;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date operationDate;
	private String startTime;
	private String endTime;
	private String comments;
	private Set nursingPreOpTbls = new HashSet(0);
	// extra fields
	private Integer icdCodeId;
	private String icdCodeShortDesc;
	private String icdCodeDesc;
	private Integer surgeryId;
	private String surgeryDesc;

	// Constructors

	/** default constructor */
	public PreAnesthesiaCheckupTbl() {
	}

	/** full constructor */
	public PreAnesthesiaCheckupTbl(MasterOralCavityTbl masterOralCavityTbl,
			MasterAsaClassificationTbl masterAsaClassificationTbl,
			MasterNeckExamTbl masterNeckExamTbl,
			MasterAnesthesiaPlanTbl masterAnesthesiaPlanTbl,
			MasterNyhaClassificationTbl masterNyhaClassificationTbl,
			MasterPeriphralPulsesTbl masterPeriphralPulsesTbl,
			OtShedulingTbl otShedulingTbl,
			EmpDetailsTbl empDetailsTblByAnesthetistId,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterMallumpattiClassessTbl masterMallumpattiClassessTbl,
			EmpDetailsTbl empDetailsTblBySurgeonId,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			PatientDetailsTbl patientDetailsTbl, boolean isPreviousAnesthesiaUsed,
			boolean isPreviousAnestheticComplication,
			String previousAnestheticComplicationComments,
			boolean isThromboembolismRisk, String assessmentNotes,
			String associatedNotes, String preOpInstructions, String pacStatus,
			boolean proceedFlag,String generatedBy, Date generatedDate, Date generatedTime,
			Date operationDate, String startTime, String endTime,
			String comments, Set nursingPreOpTbls) {
		this.masterOralCavityTbl = masterOralCavityTbl;
		this.masterAsaClassificationTbl = masterAsaClassificationTbl;
		this.masterNeckExamTbl = masterNeckExamTbl;
		this.masterAnesthesiaPlanTbl = masterAnesthesiaPlanTbl;
		this.masterNyhaClassificationTbl = masterNyhaClassificationTbl;
		this.masterPeriphralPulsesTbl = masterPeriphralPulsesTbl;
		this.otShedulingTbl = otShedulingTbl;
		this.empDetailsTblByAnesthetistId = empDetailsTblByAnesthetistId;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterMallumpattiClassessTbl = masterMallumpattiClassessTbl;
		this.empDetailsTblBySurgeonId = empDetailsTblBySurgeonId;
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.isPreviousAnesthesiaUsed = isPreviousAnesthesiaUsed;
		this.isPreviousAnestheticComplication = isPreviousAnestheticComplication;
		this.previousAnestheticComplicationComments = previousAnestheticComplicationComments;
		this.isThromboembolismRisk = isThromboembolismRisk;
		this.assessmentNotes = assessmentNotes;
		this.associatedNotes = associatedNotes;
		this.preOpInstructions = preOpInstructions;
		this.pacStatus = pacStatus;
		this.proceedFlag = proceedFlag;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.operationDate = operationDate;
		this.startTime = startTime;
		this.endTime = endTime;
		this.comments = comments;
		this.nursingPreOpTbls = nursingPreOpTbls;
	}

	// Property accessors

	public String getPacId() {
		return this.pacId;
	}

	public void setPacId(String pacId) {
		this.pacId = pacId;
	}

	public MasterOralCavityTbl getMasterOralCavityTbl() {
		return this.masterOralCavityTbl;
	}

	public void setMasterOralCavityTbl(MasterOralCavityTbl masterOralCavityTbl) {
		this.masterOralCavityTbl = masterOralCavityTbl;
	}

	public MasterAsaClassificationTbl getMasterAsaClassificationTbl() {
		return this.masterAsaClassificationTbl;
	}

	public void setMasterAsaClassificationTbl(
			MasterAsaClassificationTbl masterAsaClassificationTbl) {
		this.masterAsaClassificationTbl = masterAsaClassificationTbl;
	}

	public MasterNeckExamTbl getMasterNeckExamTbl() {
		return this.masterNeckExamTbl;
	}

	public void setMasterNeckExamTbl(MasterNeckExamTbl masterNeckExamTbl) {
		this.masterNeckExamTbl = masterNeckExamTbl;
	}

	public MasterAnesthesiaPlanTbl getMasterAnesthesiaPlanTbl() {
		return this.masterAnesthesiaPlanTbl;
	}

	public void setMasterAnesthesiaPlanTbl(
			MasterAnesthesiaPlanTbl masterAnesthesiaPlanTbl) {
		this.masterAnesthesiaPlanTbl = masterAnesthesiaPlanTbl;
	}

	public MasterNyhaClassificationTbl getMasterNyhaClassificationTbl() {
		return this.masterNyhaClassificationTbl;
	}

	public void setMasterNyhaClassificationTbl(
			MasterNyhaClassificationTbl masterNyhaClassificationTbl) {
		this.masterNyhaClassificationTbl = masterNyhaClassificationTbl;
	}

	public MasterPeriphralPulsesTbl getMasterPeriphralPulsesTbl() {
		return this.masterPeriphralPulsesTbl;
	}

	public void setMasterPeriphralPulsesTbl(
			MasterPeriphralPulsesTbl masterPeriphralPulsesTbl) {
		this.masterPeriphralPulsesTbl = masterPeriphralPulsesTbl;
	}

	public OtShedulingTbl getOtShedulingTbl() {
		return this.otShedulingTbl;
	}

	public void setOtShedulingTbl(OtShedulingTbl otShedulingTbl) {
		this.otShedulingTbl = otShedulingTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByAnesthetistId() {
		return this.empDetailsTblByAnesthetistId;
	}

	public void setEmpDetailsTblByAnesthetistId(
			EmpDetailsTbl empDetailsTblByAnesthetistId) {
		this.empDetailsTblByAnesthetistId = empDetailsTblByAnesthetistId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterMallumpattiClassessTbl getMasterMallumpattiClassessTbl() {
		return this.masterMallumpattiClassessTbl;
	}

	public void setMasterMallumpattiClassessTbl(
			MasterMallumpattiClassessTbl masterMallumpattiClassessTbl) {
		this.masterMallumpattiClassessTbl = masterMallumpattiClassessTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblBySurgeonId() {
		return this.empDetailsTblBySurgeonId;
	}

	public void setEmpDetailsTblBySurgeonId(
			EmpDetailsTbl empDetailsTblBySurgeonId) {
		this.empDetailsTblBySurgeonId = empDetailsTblBySurgeonId;
	}

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getPreviousAnestheticComplicationComments() {
		return this.previousAnestheticComplicationComments;
	}

	public void setPreviousAnestheticComplicationComments(
			String previousAnestheticComplicationComments) {
		this.previousAnestheticComplicationComments = previousAnestheticComplicationComments;
	}
	
	public boolean isIsPreviousAnesthesiaUsed() {
		return isPreviousAnesthesiaUsed;
	}

	public void setIsPreviousAnesthesiaUsed(boolean isPreviousAnesthesiaUsed) {
		this.isPreviousAnesthesiaUsed = isPreviousAnesthesiaUsed;
	}

	public boolean isIsPreviousAnestheticComplication() {
		return isPreviousAnestheticComplication;
	}

	public void setIsPreviousAnestheticComplication(
			boolean isPreviousAnestheticComplication) {
		this.isPreviousAnestheticComplication = isPreviousAnestheticComplication;
	}

	public boolean isIsThromboembolismRisk() {
		return isThromboembolismRisk;
	}

	public void setIsThromboembolismRisk(boolean isThromboembolismRisk) {
		this.isThromboembolismRisk = isThromboembolismRisk;
	}

	public String getAssessmentNotes() {
		return this.assessmentNotes;
	}

	public void setAssessmentNotes(String assessmentNotes) {
		this.assessmentNotes = assessmentNotes;
	}

	public String getAssociatedNotes() {
		return this.associatedNotes;
	}

	public void setAssociatedNotes(String associatedNotes) {
		this.associatedNotes = associatedNotes;
	}

	public String getPreOpInstructions() {
		return this.preOpInstructions;
	}

	public void setPreOpInstructions(String preOpInstructions) {
		this.preOpInstructions = preOpInstructions;
	}

	public String getPacStatus() {
		return this.pacStatus;
	}

	public void setPacStatus(String pacStatus) {
		this.pacStatus = pacStatus;
	}
	
	public boolean isProceedFlag() {
		return proceedFlag;
	}

	public void setProceedFlag(boolean proceedFlag) {
		this.proceedFlag = proceedFlag;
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

	public Date getOperationDate() {
		return this.operationDate;
	}

	public void setOperationDate(Date operationDate) {
		this.operationDate = operationDate;
	}

	public String getStartTime() {
		return this.startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getEndTime() {
		return this.endTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Set getNursingPreOpTbls() {
		return this.nursingPreOpTbls;
	}

	public void setNursingPreOpTbls(Set nursingPreOpTbls) {
		this.nursingPreOpTbls = nursingPreOpTbls;
	}

	public Integer getIcdCodeId() {
		return icdCodeId;
	}

	public void setIcdCodeId(Integer icdCodeId) {
		this.icdCodeId = icdCodeId;
	}

	public String getIcdCodeShortDesc() {
		return icdCodeShortDesc;
	}

	public void setIcdCodeShortDesc(String icdCodeShortDesc) {
		this.icdCodeShortDesc = icdCodeShortDesc;
	}

	public String getIcdCodeDesc() {
		return icdCodeDesc;
	}

	public void setIcdCodeDesc(String icdCodeDesc) {
		this.icdCodeDesc = icdCodeDesc;
	}

	public Integer getSurgeryId() {
		return surgeryId;
	}

	public void setSurgeryId(Integer surgeryId) {
		this.surgeryId = surgeryId;
	}

	public String getSurgeryDesc() {
		return surgeryDesc;
	}

	public void setSurgeryDesc(String surgeryDesc) {
		this.surgeryDesc = surgeryDesc;
	}
	
}