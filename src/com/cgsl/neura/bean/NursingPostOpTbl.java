package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * NursingPostOpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class NursingPostOpTbl extends ActionForm implements java.io.Serializable {

	// Fields
	
	private String nursingPostOpId;
	private PacuDetailsTbl pacuDetailsTbl;
	private EmpDetailsTbl empDetailsTblByPrimaryAnesthetistId;
	private EmpDetailsTbl empDetailsTblByAssistantTechnicianId;
	private EmpDetailsTbl empDetailsTblByAssistantSurgeonId;
	private EmpDetailsTbl empDetailsTblByPrimaryTechnicianId;
	private EmpDetailsTbl empDetailsTblByPrimaryNurseId;
	private MasterTransferTbl masterTransferTbl;
	private EmpDetailsTbl empDetailsTblByNurseId;
	private EmpDetailsTbl empDetailsTblByAssistantAnesthetistId;
	private MasterInvasiveLineInSituTbl masterInvasiveLineInSituTbl;
	private OtPoaTbl otPoaTbl;
	private EmpDetailsTbl empDetailsTblByAnesthetistId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private EmpDetailsTbl empDetailsTblByPrimarySurgeonId;
	private EmpDetailsTbl empDetailsTblByAssistantNurseId;
	private PatientDetailsTbl patientDetailsTbl;
	private String dressing;
	private String comments;
	private String mode;
	private String expiratoryVolume;
	private String minVolume;
	private String fio2;
	private boolean ifIntubated;
	private Date date;
	private String inspiratoryRate;
	private String tidalVolume;
	private String airwayPressure;
	private String saturation;
	private Date time;
	private boolean extubation;
	private Date generatedDate;
	private String generatedBy;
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
	public NursingPostOpTbl() {
	}

	/** full constructor */
	public NursingPostOpTbl(PacuDetailsTbl pacuDetailsTbl,
			EmpDetailsTbl empDetailsTblByPrimaryAnesthetistId,
			EmpDetailsTbl empDetailsTblByAssistantTechnicianId,
			EmpDetailsTbl empDetailsTblByAssistantSurgeonId,
			EmpDetailsTbl empDetailsTblByPrimaryTechnicianId,
			EmpDetailsTbl empDetailsTblByPrimaryNurseId,
			MasterTransferTbl masterTransferTbl,
			EmpDetailsTbl empDetailsTblByNurseId,
			EmpDetailsTbl empDetailsTblByAssistantAnesthetistId,
			MasterInvasiveLineInSituTbl masterInvasiveLineInSituTbl,
			OtPoaTbl otPoaTbl, EmpDetailsTbl empDetailsTblByAnesthetistId,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			EmpDetailsTbl empDetailsTblByPrimarySurgeonId,
			EmpDetailsTbl empDetailsTblByAssistantNurseId,
			PatientDetailsTbl patientDetailsTbl,
			String dressing, String comments, String mode,
			String expiratoryVolume, String minVolume, String fio2,
			boolean ifIntubated, Date date, String inspiratoryRate,
			String tidalVolume, String airwayPressure, String saturation,
			Date time, boolean extubation, Date generatedDate,
			String generatedBy, Date generatedTime) {
		this.pacuDetailsTbl = pacuDetailsTbl;
		this.empDetailsTblByPrimaryAnesthetistId = empDetailsTblByPrimaryAnesthetistId;
		this.empDetailsTblByAssistantTechnicianId = empDetailsTblByAssistantTechnicianId;
		this.empDetailsTblByAssistantSurgeonId = empDetailsTblByAssistantSurgeonId;
		this.empDetailsTblByPrimaryTechnicianId = empDetailsTblByPrimaryTechnicianId;
		this.empDetailsTblByPrimaryNurseId = empDetailsTblByPrimaryNurseId;
		this.masterTransferTbl = masterTransferTbl;
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
		this.empDetailsTblByAssistantAnesthetistId = empDetailsTblByAssistantAnesthetistId;
		this.masterInvasiveLineInSituTbl = masterInvasiveLineInSituTbl;
		this.otPoaTbl = otPoaTbl;
		this.empDetailsTblByAnesthetistId = empDetailsTblByAnesthetistId;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.empDetailsTblByPrimarySurgeonId = empDetailsTblByPrimarySurgeonId;
		this.empDetailsTblByAssistantNurseId = empDetailsTblByAssistantNurseId;
		this.patientDetailsTbl = patientDetailsTbl;
		this.dressing = dressing;
		this.comments = comments;
		this.mode = mode;
		this.expiratoryVolume = expiratoryVolume;
		this.minVolume = minVolume;
		this.fio2 = fio2;
		this.ifIntubated = ifIntubated;
		this.date = date;
		this.inspiratoryRate = inspiratoryRate;
		this.tidalVolume = tidalVolume;
		this.airwayPressure = airwayPressure;
		this.saturation = saturation;
		this.time = time;
		this.extubation = extubation;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public String getNursingPostOpId() {
		return this.nursingPostOpId;
	}

	public void setNursingPostOpId(String nursingPostOpId) {
		this.nursingPostOpId = nursingPostOpId;
	}
	
	public PacuDetailsTbl getPacuDetailsTbl() {
		return this.pacuDetailsTbl;
	}

	public void setPacuDetailsTbl(PacuDetailsTbl pacuDetailsTbl) {
		this.pacuDetailsTbl = pacuDetailsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByPrimaryAnesthetistId() {
		return this.empDetailsTblByPrimaryAnesthetistId;
	}

	public void setEmpDetailsTblByPrimaryAnesthetistId(
			EmpDetailsTbl empDetailsTblByPrimaryAnesthetistId) {
		this.empDetailsTblByPrimaryAnesthetistId = empDetailsTblByPrimaryAnesthetistId;
	}

	public EmpDetailsTbl getEmpDetailsTblByAssistantTechnicianId() {
		return this.empDetailsTblByAssistantTechnicianId;
	}

	public void setEmpDetailsTblByAssistantTechnicianId(
			EmpDetailsTbl empDetailsTblByAssistantTechnicianId) {
		this.empDetailsTblByAssistantTechnicianId = empDetailsTblByAssistantTechnicianId;
	}

	public EmpDetailsTbl getEmpDetailsTblByAssistantSurgeonId() {
		return this.empDetailsTblByAssistantSurgeonId;
	}

	public void setEmpDetailsTblByAssistantSurgeonId(
			EmpDetailsTbl empDetailsTblByAssistantSurgeonId) {
		this.empDetailsTblByAssistantSurgeonId = empDetailsTblByAssistantSurgeonId;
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

	public MasterTransferTbl getMasterTransferTbl() {
		return this.masterTransferTbl;
	}

	public void setMasterTransferTbl(MasterTransferTbl masterTransferTbl) {
		this.masterTransferTbl = masterTransferTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByNurseId() {
		return this.empDetailsTblByNurseId;
	}

	public void setEmpDetailsTblByNurseId(EmpDetailsTbl empDetailsTblByNurseId) {
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
	}

	public EmpDetailsTbl getEmpDetailsTblByAssistantAnesthetistId() {
		return this.empDetailsTblByAssistantAnesthetistId;
	}

	public void setEmpDetailsTblByAssistantAnesthetistId(
			EmpDetailsTbl empDetailsTblByAssistantAnesthetistId) {
		this.empDetailsTblByAssistantAnesthetistId = empDetailsTblByAssistantAnesthetistId;
	}

	public MasterInvasiveLineInSituTbl getMasterInvasiveLineInSituTbl() {
		return this.masterInvasiveLineInSituTbl;
	}

	public void setMasterInvasiveLineInSituTbl(
			MasterInvasiveLineInSituTbl masterInvasiveLineInSituTbl) {
		this.masterInvasiveLineInSituTbl = masterInvasiveLineInSituTbl;
	}

	public OtPoaTbl getOtPoaTbl() {
		return this.otPoaTbl;
	}

	public void setOtPoaTbl(OtPoaTbl otPoaTbl) {
		this.otPoaTbl = otPoaTbl;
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

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByPrimarySurgeonId() {
		return this.empDetailsTblByPrimarySurgeonId;
	}

	public void setEmpDetailsTblByPrimarySurgeonId(
			EmpDetailsTbl empDetailsTblByPrimarySurgeonId) {
		this.empDetailsTblByPrimarySurgeonId = empDetailsTblByPrimarySurgeonId;
	}

	public EmpDetailsTbl getEmpDetailsTblByAssistantNurseId() {
		return this.empDetailsTblByAssistantNurseId;
	}

	public void setEmpDetailsTblByAssistantNurseId(
			EmpDetailsTbl empDetailsTblByAssistantNurseId) {
		this.empDetailsTblByAssistantNurseId = empDetailsTblByAssistantNurseId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getDressing() {
		return this.dressing;
	}

	public void setDressing(String dressing) {
		this.dressing = dressing;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getMode() {
		return this.mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getExpiratoryVolume() {
		return this.expiratoryVolume;
	}

	public void setExpiratoryVolume(String expiratoryVolume) {
		this.expiratoryVolume = expiratoryVolume;
	}

	public String getMinVolume() {
		return this.minVolume;
	}

	public void setMinVolume(String minVolume) {
		this.minVolume = minVolume;
	}

	public String getFio2() {
		return this.fio2;
	}

	public void setFio2(String fio2) {
		this.fio2 = fio2;
	}

	public boolean isIfIntubated() {
		return ifIntubated;
	}

	public void setIfIntubated(boolean ifIntubated) {
		this.ifIntubated = ifIntubated;
	}

	public Date getDate() {
		return this.date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getInspiratoryRate() {
		return this.inspiratoryRate;
	}

	public void setInspiratoryRate(String inspiratoryRate) {
		this.inspiratoryRate = inspiratoryRate;
	}

	public String getTidalVolume() {
		return this.tidalVolume;
	}

	public void setTidalVolume(String tidalVolume) {
		this.tidalVolume = tidalVolume;
	}

	public String getAirwayPressure() {
		return this.airwayPressure;
	}

	public void setAirwayPressure(String airwayPressure) {
		this.airwayPressure = airwayPressure;
	}

	public String getSaturation() {
		return this.saturation;
	}

	public void setSaturation(String saturation) {
		this.saturation = saturation;
	}

	public Date getTime() {
		return this.time;
	}

	public void setTime(Date time) {
		this.time = time;
	}

	public boolean isExtubation() {
		return extubation;
	}

	public void setExtubation(boolean extubation) {
		this.extubation = extubation;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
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
	
}