package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * SurgeonNotesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class SurgeonNotesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String surgeonNotesId;
	private MasterIcdCodesTbl masterIcdCodesTbl;
	private EmpDetailsTbl empDetailsTblByAsstNurseId;
	private EmpDetailsTbl empDetailsTblByNurseId;
	private OtPoaTbl otPoaTbl;
	private EmpDetailsTbl empDetailsTblByAnesthetistId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EmpDetailsTbl empDetailsTblByAsstSurgeonId;
	private EmpDetailsTbl empDetailsTblBySurgeonId;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private NursingIntraOpTbl nursingIntraOpTbl;
	private EmpDetailsTbl empDetailsTblByAsstAnesthetistId;
	private EmpDetailsTbl empDetailsTblByTechnicianId;
	private PatientDetailsTbl patientDetailsTbl;
	private String surgeonNoteDesc;
	private boolean isBiopsyPerformed;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String surgeryType;
	// extra fields
	private Integer icdCodeId;
	private String icdCodeShortDesc;
	private String icdCodeDesc;
	private String serviceName;
	private String deptName;
	private String serviceGroupName;
	
	// Constructors

	/** default constructor */
	public SurgeonNotesTbl() {
	}

	/** full constructor */
	public SurgeonNotesTbl(MasterIcdCodesTbl masterIcdCodesTbl,
			EmpDetailsTbl empDetailsTblByAsstNurseId,
			EmpDetailsTbl empDetailsTblByNurseId, OtPoaTbl otPoaTbl,
			EmpDetailsTbl empDetailsTblByAnesthetistId,
			EpisodeDetailsTbl episodeDetailsTbl,
			EmpDetailsTbl empDetailsTblByAsstSurgeonId,
			EmpDetailsTbl empDetailsTblBySurgeonId,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			NursingIntraOpTbl nursingIntraOpTbl,
			EmpDetailsTbl empDetailsTblByAsstAnesthetistId,
			EmpDetailsTbl empDetailsTblByTechnicianId,
			PatientDetailsTbl patientDetailsTbl, String surgeonNoteDesc,
			boolean isBiopsyPerformed, String generatedBy, Date generatedDate,
			Date generatedTime, String surgeryType) {
		this.masterIcdCodesTbl = masterIcdCodesTbl;
		this.empDetailsTblByAsstNurseId = empDetailsTblByAsstNurseId;
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
		this.otPoaTbl = otPoaTbl;
		this.empDetailsTblByAnesthetistId = empDetailsTblByAnesthetistId;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.empDetailsTblByAsstSurgeonId = empDetailsTblByAsstSurgeonId;
		this.empDetailsTblBySurgeonId = empDetailsTblBySurgeonId;
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.nursingIntraOpTbl = nursingIntraOpTbl;
		this.empDetailsTblByAsstAnesthetistId = empDetailsTblByAsstAnesthetistId;
		this.empDetailsTblByTechnicianId = empDetailsTblByTechnicianId;
		this.patientDetailsTbl = patientDetailsTbl;
		this.surgeonNoteDesc = surgeonNoteDesc;
		this.isBiopsyPerformed = isBiopsyPerformed;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.surgeryType = surgeryType;
	}

	// Property accessors

	public String getSurgeonNotesId() {
		return this.surgeonNotesId;
	}

	public void setSurgeonNotesId(String surgeonNotesId) {
		this.surgeonNotesId = surgeonNotesId;
	}

	public MasterIcdCodesTbl getMasterIcdCodesTbl() {
		return this.masterIcdCodesTbl;
	}

	public void setMasterIcdCodesTbl(MasterIcdCodesTbl masterIcdCodesTbl) {
		this.masterIcdCodesTbl = masterIcdCodesTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByAsstNurseId() {
		return this.empDetailsTblByAsstNurseId;
	}

	public void setEmpDetailsTblByAsstNurseId(
			EmpDetailsTbl empDetailsTblByAsstNurseId) {
		this.empDetailsTblByAsstNurseId = empDetailsTblByAsstNurseId;
	}

	public EmpDetailsTbl getEmpDetailsTblByNurseId() {
		return this.empDetailsTblByNurseId;
	}

	public void setEmpDetailsTblByNurseId(EmpDetailsTbl empDetailsTblByNurseId) {
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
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

	public EmpDetailsTbl getEmpDetailsTblByAsstSurgeonId() {
		return this.empDetailsTblByAsstSurgeonId;
	}

	public void setEmpDetailsTblByAsstSurgeonId(
			EmpDetailsTbl empDetailsTblByAsstSurgeonId) {
		this.empDetailsTblByAsstSurgeonId = empDetailsTblByAsstSurgeonId;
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

	public NursingIntraOpTbl getNursingIntraOpTbl() {
		return this.nursingIntraOpTbl;
	}

	public void setNursingIntraOpTbl(NursingIntraOpTbl nursingIntraOpTbl) {
		this.nursingIntraOpTbl = nursingIntraOpTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByAsstAnesthetistId() {
		return this.empDetailsTblByAsstAnesthetistId;
	}

	public void setEmpDetailsTblByAsstAnesthetistId(
			EmpDetailsTbl empDetailsTblByAsstAnesthetistId) {
		this.empDetailsTblByAsstAnesthetistId = empDetailsTblByAsstAnesthetistId;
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

	public String getSurgeonNoteDesc() {
		return this.surgeonNoteDesc;
	}

	public void setSurgeonNoteDesc(String surgeonNoteDesc) {
		this.surgeonNoteDesc = surgeonNoteDesc;
	}

	public boolean isIsBiopsyPerformed() {
		return isBiopsyPerformed;
	}

	public void setIsBiopsyPerformed(boolean isBiopsyPerformed) {
		this.isBiopsyPerformed = isBiopsyPerformed;
	}

	public String getGeneratedBy() {
		return generatedBy;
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

	public String getSurgeryType() {
		return this.surgeryType;
	}

	public void setSurgeryType(String surgeryType) {
		this.surgeryType = surgeryType;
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