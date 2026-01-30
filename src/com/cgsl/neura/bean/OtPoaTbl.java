package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * OtPoaTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OtPoaTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String otId;
	private MasterOralCavityTbl masterOralCavityTbl;
	private MasterAsaClassificationTbl masterAsaClassificationTbl;
	private EmpDetailsTbl empDetailsTblByNurseId;
	private MasterNeckExamTbl masterNeckExamTbl;
	private MasterAnesthesiaPlanTbl masterAnesthesiaPlanTbl;
	private MasterNyhaClassificationTbl masterNyhaClassificationTbl;
	private MasterPeriphralPulsesTbl masterPeriphralPulsesTbl;
	private EmpDetailsTbl empDetailsTblByAnesthetistId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterMallumpattiClassessTbl masterMallumpattiClassessTbl;
	private EmpDetailsTbl empDetailsTblBySurgeonId;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private EmpDetailsTbl empDetailsTblByTechnicianId;
	private PatientDetailsTbl patientDetailsTbl;
	private NursingPreOpTbl nursingPreOpTbl;
	private boolean isPreviousAnesthesiaUsed;
	private boolean isThromboembolismRisk;
	private boolean isPreviousAnestheticComplication;
	private String previousAnestheticComplicationComments;
	private String assessmentNotes;
	private String associatedNotes;
	private String preOpInstructions;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date operationDate;
	private String pacStatus;
	private String poaStatus;
	private Set intraOpCheckListTbls = new HashSet(0);
	private Set pacuDetailsTbls = new HashSet(0);
	//private Set nursingPostOpTbls = new HashSet(0);
	private Set nursingIntraOpTbls = new HashSet(0);
	private Set anesthesiaIntraOpTbls = new HashSet(0);
	private Set surgeonNotesTbls = new HashSet(0);
	private Set otProcedurePerformedTbls = new HashSet(0);

	// extra fields
	private Integer icdCodeId;
	private String icdCodeShortDesc;
	private String icdCodeDesc;
	private Integer surgeryId;
	private String surgeryDesc;
	
	private String startTime;
	private String endTime;
	
	// Constructors

	/** default constructor */
	public OtPoaTbl() {
	}

	/** full constructor */
	public OtPoaTbl(MasterOralCavityTbl masterOralCavityTbl,
			MasterAsaClassificationTbl masterAsaClassificationTbl,
			EmpDetailsTbl empDetailsTblByNurseId,
			MasterNeckExamTbl masterNeckExamTbl,
			MasterAnesthesiaPlanTbl masterAnesthesiaPlanTbl,
			MasterNyhaClassificationTbl masterNyhaClassificationTbl,
			MasterPeriphralPulsesTbl masterPeriphralPulsesTbl,
			EmpDetailsTbl empDetailsTblByAnesthetistId,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterMallumpattiClassessTbl masterMallumpattiClassessTbl,
			EmpDetailsTbl empDetailsTblBySurgeonId,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			EmpDetailsTbl empDetailsTblByTechnicianId,
			PatientDetailsTbl patientDetailsTbl,
			NursingPreOpTbl nursingPreOpTbl, boolean isPreviousAnesthesiaUsed,
			boolean isThromboembolismRisk, boolean isPreviousAnestheticComplication,
			String previousAnestheticComplicationComments,
			String assessmentNotes, String associatedNotes,
			String preOpInstructions, String generatedBy, Date generatedDate,
			Date generatedTime, Date operationDate, String pacStatus,
			String poaStatus,Set intraOpCheckListTbls, Set pacuDetailsTbls,
			//Set nursingPostOpTbls, 
			Set nursingIntraOpTbls,
			Set anesthesiaIntraOpTbls, Set surgeonNotesTbls,
			Set otProcedurePerformedTbls) {
		this.masterOralCavityTbl = masterOralCavityTbl;
		this.masterAsaClassificationTbl = masterAsaClassificationTbl;
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
		this.masterNeckExamTbl = masterNeckExamTbl;
		this.masterAnesthesiaPlanTbl = masterAnesthesiaPlanTbl;
		this.masterNyhaClassificationTbl = masterNyhaClassificationTbl;
		this.masterPeriphralPulsesTbl = masterPeriphralPulsesTbl;
		this.empDetailsTblByAnesthetistId = empDetailsTblByAnesthetistId;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterMallumpattiClassessTbl = masterMallumpattiClassessTbl;
		this.empDetailsTblBySurgeonId = empDetailsTblBySurgeonId;
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.empDetailsTblByTechnicianId = empDetailsTblByTechnicianId;
		this.patientDetailsTbl = patientDetailsTbl;
		this.nursingPreOpTbl = nursingPreOpTbl;
		this.isPreviousAnesthesiaUsed = isPreviousAnesthesiaUsed;
		this.isThromboembolismRisk = isThromboembolismRisk;
		this.isPreviousAnestheticComplication = isPreviousAnestheticComplication;
		this.previousAnestheticComplicationComments = previousAnestheticComplicationComments;
		this.assessmentNotes = assessmentNotes;
		this.associatedNotes = associatedNotes;
		this.preOpInstructions = preOpInstructions;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.operationDate = operationDate;
		this.pacStatus = pacStatus;
		this.poaStatus = poaStatus;
		this.intraOpCheckListTbls = intraOpCheckListTbls;
		this.pacuDetailsTbls = pacuDetailsTbls;
		//this.nursingPostOpTbls = nursingPostOpTbls;
		this.nursingIntraOpTbls = nursingIntraOpTbls;
		this.anesthesiaIntraOpTbls = anesthesiaIntraOpTbls;
		this.surgeonNotesTbls = surgeonNotesTbls;
		this.otProcedurePerformedTbls = otProcedurePerformedTbls;
	}

	// Property accessors

	public String getOtId() {
		return this.otId;
	}

	public void setOtId(String otId) {
		this.otId = otId;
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

	public EmpDetailsTbl getEmpDetailsTblByNurseId() {
		return this.empDetailsTblByNurseId;
	}

	public void setEmpDetailsTblByNurseId(EmpDetailsTbl empDetailsTblByNurseId) {
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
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

	public EmpDetailsTbl getEmpDetailsTblByTechnicianId() {
		return this.empDetailsTblByTechnicianId;
	}

	public void setEmpDetailsTblByTechnicianId(
			EmpDetailsTbl empDetailsTblByTechnicianId) {
		this.empDetailsTblByTechnicianId = empDetailsTblByTechnicianId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public NursingPreOpTbl getNursingPreOpTbl() {
		return this.nursingPreOpTbl;
	}

	public void setNursingPreOpTbl(NursingPreOpTbl nursingPreOpTbl) {
		this.nursingPreOpTbl = nursingPreOpTbl;
	}

	public boolean isIsPreviousAnesthesiaUsed() {
		return isPreviousAnesthesiaUsed;
	}

	public void setIsPreviousAnesthesiaUsed(boolean isPreviousAnesthesiaUsed) {
		this.isPreviousAnesthesiaUsed = isPreviousAnesthesiaUsed;
	}

	public boolean isIsThromboembolismRisk() {
		return isThromboembolismRisk;
	}

	public void setIsThromboembolismRisk(boolean isThromboembolismRisk) {
		this.isThromboembolismRisk = isThromboembolismRisk;
	}

	public boolean isIsPreviousAnestheticComplication() {
		return isPreviousAnestheticComplication;
	}

	public void setIsPreviousAnestheticComplication(
			boolean isPreviousAnestheticComplication) {
		this.isPreviousAnestheticComplication = isPreviousAnestheticComplication;
	}

	public String getPreviousAnestheticComplicationComments() {
		return this.previousAnestheticComplicationComments;
	}

	public void setPreviousAnestheticComplicationComments(
			String previousAnestheticComplicationComments) {
		this.previousAnestheticComplicationComments = previousAnestheticComplicationComments;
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
	
	public String getPacStatus() {
		return this.pacStatus;
	}

	public void setPacStatus(String pacStatus) {
		this.pacStatus = pacStatus;
	}

	public String getPoaStatus() {
		return this.poaStatus;
	}

	public void setPoaStatus(String poaStatus) {
		this.poaStatus = poaStatus;
	}

	public Set getIntraOpCheckListTbls() {
		return this.intraOpCheckListTbls;
	}

	public void setIntraOpCheckListTbls(Set intraOpCheckListTbls) {
		this.intraOpCheckListTbls = intraOpCheckListTbls;
	}

	public Set getPacuDetailsTbls() {
		return this.pacuDetailsTbls;
	}

	public void setPacuDetailsTbls(Set pacuDetailsTbls) {
		this.pacuDetailsTbls = pacuDetailsTbls;
	}

	/*public Set getNursingPostOpTbls() {
		return this.nursingPostOpTbls;
	}

	public void setNursingPostOpTbls(Set nursingPostOpTbls) {
		this.nursingPostOpTbls = nursingPostOpTbls;
	}*/

	public Set getNursingIntraOpTbls() {
		return this.nursingIntraOpTbls;
	}

	public void setNursingIntraOpTbls(Set nursingIntraOpTbls) {
		this.nursingIntraOpTbls = nursingIntraOpTbls;
	}

	public Set getAnesthesiaIntraOpTbls() {
		return this.anesthesiaIntraOpTbls;
	}

	public void setAnesthesiaIntraOpTbls(Set anesthesiaIntraOpTbls) {
		this.anesthesiaIntraOpTbls = anesthesiaIntraOpTbls;
	}

	public Set getSurgeonNotesTbls() {
		return this.surgeonNotesTbls;
	}

	public void setSurgeonNotesTbls(Set surgeonNotesTbls) {
		this.surgeonNotesTbls = surgeonNotesTbls;
	}

	public Set getOtProcedurePerformedTbls() {
		return this.otProcedurePerformedTbls;
	}

	public void setOtProcedurePerformedTbls(Set otProcedurePerformedTbls) {
		this.otProcedurePerformedTbls = otProcedurePerformedTbls;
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

}