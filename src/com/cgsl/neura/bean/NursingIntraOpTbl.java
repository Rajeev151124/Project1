package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * NursingIntraOpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class NursingIntraOpTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String nursingIntraOp;
	private EmpDetailsTbl empDetailsTblByPrimaryAnesthetistId;
	private EmpDetailsTbl empDetailsTblByAssistantSurgeonId;
	private EmpDetailsTbl empDetailsTblByPrimaryNurseId;
	private MasterTransferTbl masterTransferTbl;
	private EmpDetailsTbl empDetailsTblByAssistantAnesthetistId;
	private OtPoaTbl otPoaTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private EmpDetailsTbl empDetailsTblByTechnicianId;
	private EmpDetailsTbl empDetailsTblByAssistantNurseId;
	private EmpDetailsTbl empDetailsTblByPrimarySurgeonId;
	private EquipmentDetailsTbl equipmentDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private boolean isPreProcedureCount;
	private boolean isPostProcedureCount;
	private boolean isCountDone;
	private String comments;
	private Date otSetupStartDate;
	private Date otSetupEndDate;
	private Date anesthesiaStartDate;
	private Date anesthesiaEndDate;
	private Date otSetupStartTime;
	private Date otSetupEndTime;
	private Date otStartTime;
	private Date otEndTime;
	private Date anesthesiaStartTime;
	private Date anesthesiaEndTime;
	private Date surgeoryStartTime;
	private Date surgeoryEndTime;
	private Date primaryProcedureStartTime;
	private Date primaryProcedureEndTime;
	private Date additionalProcedureStartTime;
	private Date additionalProcedureEndTime;
	private Date otCleanupStartTime;
	private Date otCleanupEndTime;
	private boolean isSentToLab;
	private boolean isSoiled;
	private boolean isOthers;
	private String othersComments;
	private Date equipmentStartTime;
	private Date equipmentEndTime;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Set surgeonNotesTbls = new HashSet(0);
	// Extra Fields
	private Integer icdCodeId;
	private String icdCodeShortDesc;
	private String icdCodeDesc;
	private Long otProcedureId;
	
	// Constructors

	/** default constructor */
	public NursingIntraOpTbl() {
	}

	/** full constructor */
	public NursingIntraOpTbl(EmpDetailsTbl empDetailsTblByPrimaryAnesthetistId,
			EmpDetailsTbl empDetailsTblByAssistantSurgeonId,
			EmpDetailsTbl empDetailsTblByPrimaryNurseId,
			MasterTransferTbl masterTransferTbl,
			EmpDetailsTbl empDetailsTblByAssistantAnesthetistId,
			OtPoaTbl otPoaTbl, EpisodeDetailsTbl episodeDetailsTbl,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			EmpDetailsTbl empDetailsTblByTechnicianId,
			EmpDetailsTbl empDetailsTblByAssistantNurseId,
			EmpDetailsTbl empDetailsTblByPrimarySurgeonId,
			EquipmentDetailsTbl equipmentDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, boolean isPreProcedureCount,
			boolean isPostProcedureCount, boolean isCountDone, String comments,
			Date otSetupStartDate, Date otSetupEndDate,
			Date anesthesiaStartDate, Date anesthesiaEndDate,
			Date otSetupStartTime, Date otSetupEndTime, Date otStartTime,
			Date otEndTime, Date anesthesiaStartTime, Date anesthesiaEndTime,
			Date surgeoryStartTime, Date surgeoryEndTime,
			Date primaryProcedureStartTime, Date primaryProcedureEndTime,
			Date additionalProcedureStartTime, Date additionalProcedureEndTime,
			Date otCleanupStartTime, Date otCleanupEndTime, boolean isSentToLab,
			boolean isSoiled, boolean isOthers, String othersComments,
			Date equipmentStartTime,Date equipmentEndTime, 
			String generatedBy, Date generatedDate,
			Date generatedTime, Set surgeonNotesTbls) {
		this.empDetailsTblByPrimaryAnesthetistId = empDetailsTblByPrimaryAnesthetistId;
		this.empDetailsTblByAssistantSurgeonId = empDetailsTblByAssistantSurgeonId;
		this.empDetailsTblByPrimaryNurseId = empDetailsTblByPrimaryNurseId;
		this.masterTransferTbl = masterTransferTbl;
		this.empDetailsTblByAssistantAnesthetistId = empDetailsTblByAssistantAnesthetistId;
		this.otPoaTbl = otPoaTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.empDetailsTblByTechnicianId = empDetailsTblByTechnicianId;
		this.empDetailsTblByAssistantNurseId = empDetailsTblByAssistantNurseId;
		this.empDetailsTblByPrimarySurgeonId = empDetailsTblByPrimarySurgeonId;
		this.equipmentDetailsTbl = equipmentDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.isPreProcedureCount = isPreProcedureCount;
		this.isPostProcedureCount = isPostProcedureCount;
		this.isCountDone = isCountDone;
		this.comments = comments;
		this.otSetupStartDate = otSetupStartDate;
		this.otSetupEndDate = otSetupEndDate;
		this.anesthesiaStartDate = anesthesiaStartDate;
		this.anesthesiaEndDate = anesthesiaEndDate;
		this.otSetupStartTime = otSetupStartTime;
		this.otSetupEndTime = otSetupEndTime;
		this.otStartTime = otStartTime;
		this.otEndTime = otEndTime;
		this.anesthesiaStartTime = anesthesiaStartTime;
		this.anesthesiaEndTime = anesthesiaEndTime;
		this.surgeoryStartTime = surgeoryStartTime;
		this.surgeoryEndTime = surgeoryEndTime;
		this.primaryProcedureStartTime = primaryProcedureStartTime;
		this.primaryProcedureEndTime = primaryProcedureEndTime;
		this.additionalProcedureStartTime = additionalProcedureStartTime;
		this.additionalProcedureEndTime = additionalProcedureEndTime;
		this.otCleanupStartTime = otCleanupStartTime;
		this.otCleanupEndTime = otCleanupEndTime;
		this.isSentToLab = isSentToLab;
		this.isSoiled = isSoiled;
		this.isOthers = isOthers;
		this.othersComments = othersComments;
		this.equipmentStartTime = equipmentStartTime;
		this.equipmentEndTime = equipmentEndTime;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.surgeonNotesTbls = surgeonNotesTbls;
	}

	// Property accessors
	
	public String getNursingIntraOp() {
		return nursingIntraOp;
	}

	public void setNursingIntraOp(String nursingIntraOp) {
		this.nursingIntraOp = nursingIntraOp;
	}

	public EmpDetailsTbl getEmpDetailsTblByPrimaryAnesthetistId() {
		return empDetailsTblByPrimaryAnesthetistId;
	}

	public void setEmpDetailsTblByPrimaryAnesthetistId(
			EmpDetailsTbl empDetailsTblByPrimaryAnesthetistId) {
		this.empDetailsTblByPrimaryAnesthetistId = empDetailsTblByPrimaryAnesthetistId;
	}

	public EmpDetailsTbl getEmpDetailsTblByAssistantSurgeonId() {
		return empDetailsTblByAssistantSurgeonId;
	}

	public void setEmpDetailsTblByAssistantSurgeonId(
			EmpDetailsTbl empDetailsTblByAssistantSurgeonId) {
		this.empDetailsTblByAssistantSurgeonId = empDetailsTblByAssistantSurgeonId;
	}

	public EmpDetailsTbl getEmpDetailsTblByPrimaryNurseId() {
		return empDetailsTblByPrimaryNurseId;
	}

	public void setEmpDetailsTblByPrimaryNurseId(
			EmpDetailsTbl empDetailsTblByPrimaryNurseId) {
		this.empDetailsTblByPrimaryNurseId = empDetailsTblByPrimaryNurseId;
	}

	public MasterTransferTbl getMasterTransferTbl() {
		return masterTransferTbl;
	}

	public void setMasterTransferTbl(MasterTransferTbl masterTransferTbl) {
		this.masterTransferTbl = masterTransferTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByAssistantAnesthetistId() {
		return empDetailsTblByAssistantAnesthetistId;
	}

	public void setEmpDetailsTblByAssistantAnesthetistId(
			EmpDetailsTbl empDetailsTblByAssistantAnesthetistId) {
		this.empDetailsTblByAssistantAnesthetistId = empDetailsTblByAssistantAnesthetistId;
	}

	public OtPoaTbl getOtPoaTbl() {
		return otPoaTbl;
	}

	public void setOtPoaTbl(OtPoaTbl otPoaTbl) {
		this.otPoaTbl = otPoaTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByTechnicianId() {
		return empDetailsTblByTechnicianId;
	}

	public void setEmpDetailsTblByTechnicianId(
			EmpDetailsTbl empDetailsTblByTechnicianId) {
		this.empDetailsTblByTechnicianId = empDetailsTblByTechnicianId;
	}

	public EmpDetailsTbl getEmpDetailsTblByAssistantNurseId() {
		return empDetailsTblByAssistantNurseId;
	}

	public void setEmpDetailsTblByAssistantNurseId(
			EmpDetailsTbl empDetailsTblByAssistantNurseId) {
		this.empDetailsTblByAssistantNurseId = empDetailsTblByAssistantNurseId;
	}

	public EmpDetailsTbl getEmpDetailsTblByPrimarySurgeonId() {
		return empDetailsTblByPrimarySurgeonId;
	}

	public void setEmpDetailsTblByPrimarySurgeonId(
			EmpDetailsTbl empDetailsTblByPrimarySurgeonId) {
		this.empDetailsTblByPrimarySurgeonId = empDetailsTblByPrimarySurgeonId;
	}

	public EquipmentDetailsTbl getEquipmentDetailsTbl() {
		return equipmentDetailsTbl;
	}

	public void setEquipmentDetailsTbl(EquipmentDetailsTbl equipmentDetailsTbl) {
		this.equipmentDetailsTbl = equipmentDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public boolean isIsPreProcedureCount() {
		return isPreProcedureCount;
	}

	public void setIsPreProcedureCount(boolean isPreProcedureCount) {
		this.isPreProcedureCount = isPreProcedureCount;
	}

	public boolean isIsPostProcedureCount() {
		return isPostProcedureCount;
	}

	public void setIsPostProcedureCount(boolean isPostProcedureCount) {
		this.isPostProcedureCount = isPostProcedureCount;
	}

	public boolean isIsCountDone() {
		return isCountDone;
	}

	public void setIsCountDone(boolean isCountDone) {
		this.isCountDone = isCountDone;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Date getOtSetupStartDate() {
		return otSetupStartDate;
	}

	public void setOtSetupStartDate(Date otSetupStartDate) {
		this.otSetupStartDate = otSetupStartDate;
	}

	public Date getOtSetupEndDate() {
		return otSetupEndDate;
	}

	public void setOtSetupEndDate(Date otSetupEndDate) {
		this.otSetupEndDate = otSetupEndDate;
	}

	public Date getAnesthesiaStartDate() {
		return anesthesiaStartDate;
	}

	public void setAnesthesiaStartDate(Date anesthesiaStartDate) {
		this.anesthesiaStartDate = anesthesiaStartDate;
	}

	public Date getAnesthesiaEndDate() {
		return anesthesiaEndDate;
	}

	public void setAnesthesiaEndDate(Date anesthesiaEndDate) {
		this.anesthesiaEndDate = anesthesiaEndDate;
	}

	public Date getOtSetupStartTime() {
		return otSetupStartTime;
	}

	public void setOtSetupStartTime(Date otSetupStartTime) {
		this.otSetupStartTime = otSetupStartTime;
	}

	public Date getOtSetupEndTime() {
		return otSetupEndTime;
	}

	public void setOtSetupEndTime(Date otSetupEndTime) {
		this.otSetupEndTime = otSetupEndTime;
	}

	public Date getOtStartTime() {
		return otStartTime;
	}

	public void setOtStartTime(Date otStartTime) {
		this.otStartTime = otStartTime;
	}

	public Date getOtEndTime() {
		return otEndTime;
	}

	public void setOtEndTime(Date otEndTime) {
		this.otEndTime = otEndTime;
	}

	public Date getAnesthesiaStartTime() {
		return anesthesiaStartTime;
	}

	public void setAnesthesiaStartTime(Date anesthesiaStartTime) {
		this.anesthesiaStartTime = anesthesiaStartTime;
	}

	public Date getAnesthesiaEndTime() {
		return anesthesiaEndTime;
	}

	public void setAnesthesiaEndTime(Date anesthesiaEndTime) {
		this.anesthesiaEndTime = anesthesiaEndTime;
	}

	public Date getSurgeoryStartTime() {
		return surgeoryStartTime;
	}

	public void setSurgeoryStartTime(Date surgeoryStartTime) {
		this.surgeoryStartTime = surgeoryStartTime;
	}

	public Date getSurgeoryEndTime() {
		return surgeoryEndTime;
	}

	public void setSurgeoryEndTime(Date surgeoryEndTime) {
		this.surgeoryEndTime = surgeoryEndTime;
	}

	public Date getPrimaryProcedureStartTime() {
		return primaryProcedureStartTime;
	}

	public void setPrimaryProcedureStartTime(Date primaryProcedureStartTime) {
		this.primaryProcedureStartTime = primaryProcedureStartTime;
	}

	public Date getPrimaryProcedureEndTime() {
		return primaryProcedureEndTime;
	}

	public void setPrimaryProcedureEndTime(Date primaryProcedureEndTime) {
		this.primaryProcedureEndTime = primaryProcedureEndTime;
	}

	public Date getAdditionalProcedureStartTime() {
		return additionalProcedureStartTime;
	}

	public void setAdditionalProcedureStartTime(Date additionalProcedureStartTime) {
		this.additionalProcedureStartTime = additionalProcedureStartTime;
	}

	public Date getAdditionalProcedureEndTime() {
		return additionalProcedureEndTime;
	}

	public void setAdditionalProcedureEndTime(Date additionalProcedureEndTime) {
		this.additionalProcedureEndTime = additionalProcedureEndTime;
	}

	public Date getOtCleanupStartTime() {
		return otCleanupStartTime;
	}

	public void setOtCleanupStartTime(Date otCleanupStartTime) {
		this.otCleanupStartTime = otCleanupStartTime;
	}

	public Date getOtCleanupEndTime() {
		return otCleanupEndTime;
	}

	public void setOtCleanupEndTime(Date otCleanupEndTime) {
		this.otCleanupEndTime = otCleanupEndTime;
	}

	public boolean isIsSentToLab() {
		return isSentToLab;
	}

	public void setIsSentToLab(boolean isSentToLab) {
		this.isSentToLab = isSentToLab;
	}

	public boolean isIsSoiled() {
		return isSoiled;
	}

	public void setIsSoiled(boolean isSoiled) {
		this.isSoiled = isSoiled;
	}

	public boolean isIsOthers() {
		return isOthers;
	}

	public void setIsOthers(boolean isOthers) {
		this.isOthers = isOthers;
	}

	public String getOthersComments() {
		return this.othersComments;
	}

	public void setOthersComments(String othersComments) {
		this.othersComments = othersComments;
	}

	public Date getEquipmentStartTime() {
		return equipmentStartTime;
	}

	public void setEquipmentStartTime(Date equipmentStartTime) {
		this.equipmentStartTime = equipmentStartTime;
	}

	public Date getEquipmentEndTime() {
		return equipmentEndTime;
	}

	public void setEquipmentEndTime(Date equipmentEndTime) {
		this.equipmentEndTime = equipmentEndTime;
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

	public Set getSurgeonNotesTbls() {
		return surgeonNotesTbls;
	}

	public void setSurgeonNotesTbls(Set surgeonNotesTbls) {
		this.surgeonNotesTbls = surgeonNotesTbls;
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

	public Long getOtProcedureId() {
		return otProcedureId;
	}

	public void setOtProcedureId(Long otProcedureId) {
		this.otProcedureId = otProcedureId;
	}

}