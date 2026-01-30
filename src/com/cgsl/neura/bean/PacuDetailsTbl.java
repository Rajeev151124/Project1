package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PacuDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PacuDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String pacuId;
	private OtPoaTbl otPoaTbl;
	private EmpDetailsTbl empDetailsTblByScrubNurseId;
	private EmpDetailsTbl empDetailsTblByPrimaryAnesthetistId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EmpDetailsTbl empDetailsTblByAssistantSurgeonId;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTblBySecondaryProcedureId;
	private EmpDetailsTbl empDetailsTblByCirculatoryNurseId;
	private EmpDetailsTbl empDetailsTblByTechnicianId;
	private EmpDetailsTbl empDetailsTblByPrimarySurgeonId;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTblByPrimaryProcedureId;
	private EmpDetailsTbl empDetailsTblByAssistantAnesthetistId;
	private MasterTransferTbl masterTransferTbl;
	private String comments;
	private String specialInstruction;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	// extra fields
	private Integer icdCodeId;
	private String icdCodeShortDesc;
	private String icdCodeDesc;
	private String serviceName;
	private String deptName;
	private String serviceGroupName;
	
	// Constructors

	/** default constructor */
	public PacuDetailsTbl() {
	}

	/** full constructor */
	public PacuDetailsTbl(
			OtPoaTbl otPoaTbl,
			EmpDetailsTbl empDetailsTblByScrubNurseId,
			EmpDetailsTbl empDetailsTblByPrimaryAnesthetistId,
			EpisodeDetailsTbl episodeDetailsTbl,
			EmpDetailsTbl empDetailsTblByAssistantSurgeonId,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTblBySecondaryProcedureId,
			EmpDetailsTbl empDetailsTblByCirculatoryNurseId,
			EmpDetailsTbl empDetailsTblByTechnicianId,
			EmpDetailsTbl empDetailsTblByPrimarySurgeonId,
			PatientDetailsTbl patientDetailsTbl,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTblByPrimaryProcedureId,
			EmpDetailsTbl empDetailsTblByAssistantAnesthetistId,
			String comments, String specialInstruction,
			String generatedBy, Date generatedDate, Date generatedTime,MasterTransferTbl masterTransferTbl) {
		this.otPoaTbl = otPoaTbl;
		this.empDetailsTblByScrubNurseId = empDetailsTblByScrubNurseId;
		this.empDetailsTblByPrimaryAnesthetistId = empDetailsTblByPrimaryAnesthetistId;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.empDetailsTblByAssistantSurgeonId = empDetailsTblByAssistantSurgeonId;
		this.masterMaterialServiceHeaderTblBySecondaryProcedureId = masterMaterialServiceHeaderTblBySecondaryProcedureId;
		this.empDetailsTblByCirculatoryNurseId = empDetailsTblByCirculatoryNurseId;
		this.empDetailsTblByTechnicianId = empDetailsTblByTechnicianId;
		this.empDetailsTblByPrimarySurgeonId = empDetailsTblByPrimarySurgeonId;
		this.patientDetailsTbl = patientDetailsTbl;
		this.masterMaterialServiceHeaderTblByPrimaryProcedureId = masterMaterialServiceHeaderTblByPrimaryProcedureId;
		this.empDetailsTblByAssistantAnesthetistId = empDetailsTblByAssistantAnesthetistId;
		this.comments = comments;
		this.specialInstruction = specialInstruction;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.masterTransferTbl = masterTransferTbl;
	}

	// Property accessors

	public String getPacuId() {
		return this.pacuId;
	}

	public void setPacuId(String pacuId) {
		this.pacuId = pacuId;
	}

	public OtPoaTbl getOtPoaTbl() {
		return this.otPoaTbl;
	}

	public void setOtPoaTbl(OtPoaTbl otPoaTbl) {
		this.otPoaTbl = otPoaTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByScrubNurseId() {
		return this.empDetailsTblByScrubNurseId;
	}

	public void setEmpDetailsTblByScrubNurseId(
			EmpDetailsTbl empDetailsTblByScrubNurseId) {
		this.empDetailsTblByScrubNurseId = empDetailsTblByScrubNurseId;
	}

	public EmpDetailsTbl getEmpDetailsTblByPrimaryAnesthetistId() {
		return this.empDetailsTblByPrimaryAnesthetistId;
	}

	public void setEmpDetailsTblByPrimaryAnesthetistId(
			EmpDetailsTbl empDetailsTblByPrimaryAnesthetistId) {
		this.empDetailsTblByPrimaryAnesthetistId = empDetailsTblByPrimaryAnesthetistId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByAssistantSurgeonId() {
		return this.empDetailsTblByAssistantSurgeonId;
	}

	public void setEmpDetailsTblByAssistantSurgeonId(
			EmpDetailsTbl empDetailsTblByAssistantSurgeonId) {
		this.empDetailsTblByAssistantSurgeonId = empDetailsTblByAssistantSurgeonId;
	}

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTblBySecondaryProcedureId() {
		return this.masterMaterialServiceHeaderTblBySecondaryProcedureId;
	}

	public void setMasterMaterialServiceHeaderTblBySecondaryProcedureId(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTblBySecondaryProcedureId) {
		this.masterMaterialServiceHeaderTblBySecondaryProcedureId = masterMaterialServiceHeaderTblBySecondaryProcedureId;
	}

	public EmpDetailsTbl getEmpDetailsTblByCirculatoryNurseId() {
		return this.empDetailsTblByCirculatoryNurseId;
	}

	public void setEmpDetailsTblByCirculatoryNurseId(
			EmpDetailsTbl empDetailsTblByCirculatoryNurseId) {
		this.empDetailsTblByCirculatoryNurseId = empDetailsTblByCirculatoryNurseId;
	}

	public EmpDetailsTbl getEmpDetailsTblByTechnicianId() {
		return this.empDetailsTblByTechnicianId;
	}

	public void setEmpDetailsTblByTechnicianId(
			EmpDetailsTbl empDetailsTblByTechnicianId) {
		this.empDetailsTblByTechnicianId = empDetailsTblByTechnicianId;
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

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTblByPrimaryProcedureId() {
		return this.masterMaterialServiceHeaderTblByPrimaryProcedureId;
	}

	public void setMasterMaterialServiceHeaderTblByPrimaryProcedureId(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTblByPrimaryProcedureId) {
		this.masterMaterialServiceHeaderTblByPrimaryProcedureId = masterMaterialServiceHeaderTblByPrimaryProcedureId;
	}

	public EmpDetailsTbl getEmpDetailsTblByAssistantAnesthetistId() {
		return this.empDetailsTblByAssistantAnesthetistId;
	}

	public void setEmpDetailsTblByAssistantAnesthetistId(
			EmpDetailsTbl empDetailsTblByAssistantAnesthetistId) {
		this.empDetailsTblByAssistantAnesthetistId = empDetailsTblByAssistantAnesthetistId;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getSpecialInstruction() {
		return this.specialInstruction;
	}

	public void setSpecialInstruction(String specialInstruction) {
		this.specialInstruction = specialInstruction;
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

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public String getServiceGroupName() {
		return serviceGroupName;
	}

	public void setServiceGroupName(String serviceGroupName) {
		this.serviceGroupName = serviceGroupName;
	}
	public MasterTransferTbl getMasterTransferTbl() {
		return this.masterTransferTbl;
	}

	public void setMasterTransferTbl(MasterTransferTbl masterTransferTbl) {
		this.masterTransferTbl = masterTransferTbl;
	}
		
}