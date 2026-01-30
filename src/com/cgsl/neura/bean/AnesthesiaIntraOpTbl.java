package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * AnesthesiaIntraOpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AnesthesiaIntraOpTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String anesthesiaIntraOp;
	private MasterIvcathTbl masterIvcathTbl;
	private MasterEttSizeTbl masterEttSizeTbl;
	private MasterInhalationAgentTbl masterInhalationAgentTbl;
	private EmpDetailsTbl empDetailsTblByAssistantTechnicianId;
	private MasterNarcoticsTbl masterNarcoticsTbl;
	private MasterAntisialogogueTbl masterAntisialogogueTbl;
	private MasterAnesthesiaTypeTbl masterAnesthesiaTypeTbl;
	private EmpDetailsTbl empDetailsTblByAssistantSurgeonId;
	private MasterVentilationTbl masterVentilationTbl;
	private MasterIntraOpComplicationsTbl masterIntraOpComplicationsTbl;
	private EmpDetailsTbl empDetailsTblByPrimaryTechnicianId;
	private EmpDetailsTbl empDetailsTblByPrimaryNurseId;
	private MasterMuscleRelaxantTbl masterMuscleRelaxantTbl;
	private EmpDetailsTbl empDetailsTblByPrimaryAnesthesiaId;
	private OtPoaTbl otPoaTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterPatientPositionTbl masterPatientPositionTbl;
	private MasterInductionAgentTbl masterInductionAgentTbl;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private EmpDetailsTbl empDetailsTblByAssistantNurseId;
	private EmpDetailsTbl empDetailsTblByPrimarySurgeonId;
	private PatientDetailsTbl patientDetailsTbl;
	private EmpDetailsTbl empDetailsTblByAssistantAnesthesiaId;
	private String surgeonNoteId;
	private Date startDate;
	private Date startTime;
	private Date endDate;
	private Date endTime;
	private String anesthetistNotes;
	private String o2;
	private String n2o;
	private String localAnesthesiaUsed;
	private String lpNeedleUsed;
	private String siteOfInjection;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	// extra fields
	private Integer icdCodeId;
	private String icdCodeShortDesc;
	private String icdCodeDesc;

	// Constructors

	/** default constructor */
	public AnesthesiaIntraOpTbl() {
	}

	/** full constructor */
	public AnesthesiaIntraOpTbl(MasterIvcathTbl masterIvcathTbl,
			MasterEttSizeTbl masterEttSizeTbl,
			MasterInhalationAgentTbl masterInhalationAgentTbl,
			EmpDetailsTbl empDetailsTblByAssistantTechnicianId,
			MasterNarcoticsTbl masterNarcoticsTbl,
			MasterAntisialogogueTbl masterAntisialogogueTbl,
			MasterAnesthesiaTypeTbl masterAnesthesiaTypeTbl,
			EmpDetailsTbl empDetailsTblByAssistantSurgeonId,
			MasterVentilationTbl masterVentilationTbl,
			MasterIntraOpComplicationsTbl masterIntraOpComplicationsTbl,
			EmpDetailsTbl empDetailsTblByPrimaryTechnicianId,
			EmpDetailsTbl empDetailsTblByPrimaryNurseId,
			MasterMuscleRelaxantTbl masterMuscleRelaxantTbl,
			EmpDetailsTbl empDetailsTblByPrimaryAnesthesiaId,
			OtPoaTbl otPoaTbl, EpisodeDetailsTbl episodeDetailsTbl,
			MasterPatientPositionTbl masterPatientPositionTbl,
			MasterInductionAgentTbl masterInductionAgentTbl,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			EmpDetailsTbl empDetailsTblByAssistantNurseId,
			EmpDetailsTbl empDetailsTblByPrimarySurgeonId,
			PatientDetailsTbl patientDetailsTbl,
			EmpDetailsTbl empDetailsTblByAssistantAnesthesiaId,
			String surgeonNoteId, Date startDate, Date startTime, Date endDate,
			Date endTime, String anesthetistNotes, String o2, String n2o,
			String localAnesthesiaUsed, String lpNeedleUsed,
			String siteOfInjection, String generatedBy, Date generatedDate,
			Date generatedTime) {
		this.masterIvcathTbl = masterIvcathTbl;
		this.masterEttSizeTbl = masterEttSizeTbl;
		this.masterInhalationAgentTbl = masterInhalationAgentTbl;
		this.empDetailsTblByAssistantTechnicianId = empDetailsTblByAssistantTechnicianId;
		this.masterNarcoticsTbl = masterNarcoticsTbl;
		this.masterAntisialogogueTbl = masterAntisialogogueTbl;
		this.masterAnesthesiaTypeTbl = masterAnesthesiaTypeTbl;
		this.empDetailsTblByAssistantSurgeonId = empDetailsTblByAssistantSurgeonId;
		this.masterVentilationTbl = masterVentilationTbl;
		this.masterIntraOpComplicationsTbl = masterIntraOpComplicationsTbl;
		this.empDetailsTblByPrimaryTechnicianId = empDetailsTblByPrimaryTechnicianId;
		this.empDetailsTblByPrimaryNurseId = empDetailsTblByPrimaryNurseId;
		this.masterMuscleRelaxantTbl = masterMuscleRelaxantTbl;
		this.empDetailsTblByPrimaryAnesthesiaId = empDetailsTblByPrimaryAnesthesiaId;
		this.otPoaTbl = otPoaTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterPatientPositionTbl = masterPatientPositionTbl;
		this.masterInductionAgentTbl = masterInductionAgentTbl;
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.empDetailsTblByAssistantNurseId = empDetailsTblByAssistantNurseId;
		this.empDetailsTblByPrimarySurgeonId = empDetailsTblByPrimarySurgeonId;
		this.patientDetailsTbl = patientDetailsTbl;
		this.empDetailsTblByAssistantAnesthesiaId = empDetailsTblByAssistantAnesthesiaId;
		this.surgeonNoteId = surgeonNoteId;
		this.startDate = startDate;
		this.startTime = startTime;
		this.endDate = endDate;
		this.endTime = endTime;
		this.anesthetistNotes = anesthetistNotes;
		this.o2 = o2;
		this.n2o = n2o;
		this.localAnesthesiaUsed = localAnesthesiaUsed;
		this.lpNeedleUsed = lpNeedleUsed;
		this.siteOfInjection = siteOfInjection;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public String getAnesthesiaIntraOp() {
		return this.anesthesiaIntraOp;
	}

	public void setAnesthesiaIntraOp(String anesthesiaIntraOp) {
		this.anesthesiaIntraOp = anesthesiaIntraOp;
	}

	public MasterIvcathTbl getMasterIvcathTbl() {
		return this.masterIvcathTbl;
	}

	public void setMasterIvcathTbl(MasterIvcathTbl masterIvcathTbl) {
		this.masterIvcathTbl = masterIvcathTbl;
	}

	public MasterEttSizeTbl getMasterEttSizeTbl() {
		return this.masterEttSizeTbl;
	}

	public void setMasterEttSizeTbl(MasterEttSizeTbl masterEttSizeTbl) {
		this.masterEttSizeTbl = masterEttSizeTbl;
	}

	public MasterInhalationAgentTbl getMasterInhalationAgentTbl() {
		return this.masterInhalationAgentTbl;
	}

	public void setMasterInhalationAgentTbl(
			MasterInhalationAgentTbl masterInhalationAgentTbl) {
		this.masterInhalationAgentTbl = masterInhalationAgentTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByAssistantTechnicianId() {
		return this.empDetailsTblByAssistantTechnicianId;
	}

	public void setEmpDetailsTblByAssistantTechnicianId(
			EmpDetailsTbl empDetailsTblByAssistantTechnicianId) {
		this.empDetailsTblByAssistantTechnicianId = empDetailsTblByAssistantTechnicianId;
	}

	public MasterNarcoticsTbl getMasterNarcoticsTbl() {
		return this.masterNarcoticsTbl;
	}

	public void setMasterNarcoticsTbl(MasterNarcoticsTbl masterNarcoticsTbl) {
		this.masterNarcoticsTbl = masterNarcoticsTbl;
	}

	public MasterAntisialogogueTbl getMasterAntisialogogueTbl() {
		return this.masterAntisialogogueTbl;
	}

	public void setMasterAntisialogogueTbl(
			MasterAntisialogogueTbl masterAntisialogogueTbl) {
		this.masterAntisialogogueTbl = masterAntisialogogueTbl;
	}

	public MasterAnesthesiaTypeTbl getMasterAnesthesiaTypeTbl() {
		return this.masterAnesthesiaTypeTbl;
	}

	public void setMasterAnesthesiaTypeTbl(
			MasterAnesthesiaTypeTbl masterAnesthesiaTypeTbl) {
		this.masterAnesthesiaTypeTbl = masterAnesthesiaTypeTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByAssistantSurgeonId() {
		return this.empDetailsTblByAssistantSurgeonId;
	}

	public void setEmpDetailsTblByAssistantSurgeonId(
			EmpDetailsTbl empDetailsTblByAssistantSurgeonId) {
		this.empDetailsTblByAssistantSurgeonId = empDetailsTblByAssistantSurgeonId;
	}

	public MasterVentilationTbl getMasterVentilationTbl() {
		return this.masterVentilationTbl;
	}

	public void setMasterVentilationTbl(
			MasterVentilationTbl masterVentilationTbl) {
		this.masterVentilationTbl = masterVentilationTbl;
	}

	public MasterIntraOpComplicationsTbl getMasterIntraOpComplicationsTbl() {
		return this.masterIntraOpComplicationsTbl;
	}

	public void setMasterIntraOpComplicationsTbl(
			MasterIntraOpComplicationsTbl masterIntraOpComplicationsTbl) {
		this.masterIntraOpComplicationsTbl = masterIntraOpComplicationsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByPrimaryTechnicianId() {
		return this.empDetailsTblByPrimaryTechnicianId;
	}

	public void setEmpDetailsTblByPrimaryTechnicianId(
			EmpDetailsTbl empDetailsTblByPrimaryTechnicianId) {
		this.empDetailsTblByPrimaryTechnicianId = empDetailsTblByPrimaryTechnicianId;
	}

	public EmpDetailsTbl getEmpDetailsTblByPrimaryNurseId() {
		return this.empDetailsTblByPrimaryNurseId;
	}

	public void setEmpDetailsTblByPrimaryNurseId(
			EmpDetailsTbl empDetailsTblByPrimaryNurseId) {
		this.empDetailsTblByPrimaryNurseId = empDetailsTblByPrimaryNurseId;
	}

	public MasterMuscleRelaxantTbl getMasterMuscleRelaxantTbl() {
		return this.masterMuscleRelaxantTbl;
	}

	public void setMasterMuscleRelaxantTbl(
			MasterMuscleRelaxantTbl masterMuscleRelaxantTbl) {
		this.masterMuscleRelaxantTbl = masterMuscleRelaxantTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByPrimaryAnesthesiaId() {
		return this.empDetailsTblByPrimaryAnesthesiaId;
	}

	public void setEmpDetailsTblByPrimaryAnesthesiaId(
			EmpDetailsTbl empDetailsTblByPrimaryAnesthesiaId) {
		this.empDetailsTblByPrimaryAnesthesiaId = empDetailsTblByPrimaryAnesthesiaId;
	}

	public OtPoaTbl getOtPoaTbl() {
		return this.otPoaTbl;
	}

	public void setOtPoaTbl(OtPoaTbl otPoaTbl) {
		this.otPoaTbl = otPoaTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterPatientPositionTbl getMasterPatientPositionTbl() {
		return this.masterPatientPositionTbl;
	}

	public void setMasterPatientPositionTbl(
			MasterPatientPositionTbl masterPatientPositionTbl) {
		this.masterPatientPositionTbl = masterPatientPositionTbl;
	}

	public MasterInductionAgentTbl getMasterInductionAgentTbl() {
		return this.masterInductionAgentTbl;
	}

	public void setMasterInductionAgentTbl(
			MasterInductionAgentTbl masterInductionAgentTbl) {
		this.masterInductionAgentTbl = masterInductionAgentTbl;
	}

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByAssistantNurseId() {
		return this.empDetailsTblByAssistantNurseId;
	}

	public void setEmpDetailsTblByAssistantNurseId(
			EmpDetailsTbl empDetailsTblByAssistantNurseId) {
		this.empDetailsTblByAssistantNurseId = empDetailsTblByAssistantNurseId;
	}

	public EmpDetailsTbl getEmpDetailsTblByPrimarySurgeonId() {
		return this.empDetailsTblByPrimarySurgeonId;
	}

	public void setEmpDetailsTblByPrimarySurgeonId(
			EmpDetailsTbl empDetailsTblByPrimarySurgeonId) {
		this.empDetailsTblByPrimarySurgeonId = empDetailsTblByPrimarySurgeonId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByAssistantAnesthesiaId() {
		return this.empDetailsTblByAssistantAnesthesiaId;
	}

	public void setEmpDetailsTblByAssistantAnesthesiaId(
			EmpDetailsTbl empDetailsTblByAssistantAnesthesiaId) {
		this.empDetailsTblByAssistantAnesthesiaId = empDetailsTblByAssistantAnesthesiaId;
	}

	public String getSurgeonNoteId() {
		return this.surgeonNoteId;
	}

	public void setSurgeonNoteId(String surgeonNoteId) {
		this.surgeonNoteId = surgeonNoteId;
	}

	public Date getStartDate() {
		return this.startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getStartTime() {
		return this.startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getEndDate() {
		return this.endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public Date getEndTime() {
		return this.endTime;
	}

	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public String getAnesthetistNotes() {
		return this.anesthetistNotes;
	}

	public void setAnesthetistNotes(String anesthetistNotes) {
		this.anesthetistNotes = anesthetistNotes;
	}

	public String getO2() {
		return this.o2;
	}

	public void setO2(String o2) {
		this.o2 = o2;
	}

	public String getN2o() {
		return this.n2o;
	}

	public void setN2o(String n2o) {
		this.n2o = n2o;
	}

	public String getLocalAnesthesiaUsed() {
		return this.localAnesthesiaUsed;
	}

	public void setLocalAnesthesiaUsed(String localAnesthesiaUsed) {
		this.localAnesthesiaUsed = localAnesthesiaUsed;
	}

	public String getLpNeedleUsed() {
		return this.lpNeedleUsed;
	}

	public void setLpNeedleUsed(String lpNeedleUsed) {
		this.lpNeedleUsed = lpNeedleUsed;
	}

	public String getSiteOfInjection() {
		return this.siteOfInjection;
	}

	public void setSiteOfInjection(String siteOfInjection) {
		this.siteOfInjection = siteOfInjection;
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
	
}