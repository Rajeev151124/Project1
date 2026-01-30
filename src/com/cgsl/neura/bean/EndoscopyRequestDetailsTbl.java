package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * EndoscopyRequestDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class EndoscopyRequestDetailsTbl extends ActionForm {

	// Fields

	private String endoRequestId;
	private EmpDetailsTbl empDetailsTblByAnesthesiologistId;
	private EmpDetailsTbl empDetailsTbl;
	private EmpDetailsTbl empDetailsTblAddSurgeon1;
	private EmpDetailsTbl empDetailsTblAddSurgeon2;
	private MasterBillHeadsTbl masterBillHeadsTbl;
	private MasterDepartmentTbl masterDepartmentTblByDepartmentId;
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	private MasterActivityAreaTbl masterActivityAreaTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private String bookingType;
	private Long departmentId;
	private String estimatedTime;
	private String reqTime;
	private Date reqDate;
	private String anesthesiaMethodId;
	private String comments;
	private String specialInstrumentRequired;
	private String status;
	private String generatedBy;
	private String diagnosis;
	private Date generatedDate;

	
	// Property accessors

	public String getEndoRequestId() {
		return this.endoRequestId;
	}

	public void setEndoRequestId(String endoRequestId) {
		this.endoRequestId = endoRequestId;
	}

	public EmpDetailsTbl getEmpDetailsTblByAnesthesiologistId() {
		return this.empDetailsTblByAnesthesiologistId;
	}

	public void setEmpDetailsTblByAnesthesiologistId(
			EmpDetailsTbl empDetailsTblByAnesthesiologistId) {
		this.empDetailsTblByAnesthesiologistId = empDetailsTblByAnesthesiologistId;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTblByDepartmentId() {
		return masterDepartmentTblByDepartmentId;
	}

	public void setMasterDepartmentTblByDepartmentId(
			MasterDepartmentTbl masterDepartmentTblByDepartmentId) {
		this.masterDepartmentTblByDepartmentId = masterDepartmentTblByDepartmentId;
	}

	public MasterBillHeadsTbl getMasterBillHeadsTbl() {
		return this.masterBillHeadsTbl;
	}

	public void setMasterBillHeadsTbl(MasterBillHeadsTbl masterBillHeadsTbl) {
		this.masterBillHeadsTbl = masterBillHeadsTbl;
	}
	public MasterMaterialGroupSpTbl getMasterMaterialGroupSpTbl() {
		return this.masterMaterialGroupSpTbl;
	}

	public void setMasterMaterialGroupSpTbl(
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl) {
		this.masterMaterialGroupSpTbl = masterMaterialGroupSpTbl;
	}

	public MasterActivityAreaTbl getMasterActivityAreaTbl() {
		return this.masterActivityAreaTbl;
	}

	public void setMasterActivityAreaTbl(
			MasterActivityAreaTbl masterActivityAreaTbl) {
		this.masterActivityAreaTbl = masterActivityAreaTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public String getBookingType() {
		return this.bookingType;
	}

	public void setBookingType(String bookingType) {
		this.bookingType = bookingType;
	}

	public Long getDepartmentId() {
		return this.departmentId;
	}

	public void setDepartmentId(Long departmentId) {
		this.departmentId = departmentId;
	}

	public String getEstimatedTime() {
		return this.estimatedTime;
	}

	public void setEstimatedTime(String estimatedTime) {
		this.estimatedTime = estimatedTime;
	}

	public String getReqTime() {
		return this.reqTime;
	}

	public void setReqTime(String reqTime) {
		this.reqTime = reqTime;
	}

	public Date getReqDate() {
		return this.reqDate;
	}

	public void setReqDate(Date reqDate) {
		this.reqDate = reqDate;
	}

	public String getAnesthesiaMethodId() {
		return this.anesthesiaMethodId;
	}

	public void setAnesthesiaMethodId(String anesthesiaMethodId) {
		this.anesthesiaMethodId = anesthesiaMethodId;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getSpecialInstrumentRequired() {
		return this.specialInstrumentRequired;
	}

	public void setSpecialInstrumentRequired(String specialInstrumentRequired) {
		this.specialInstrumentRequired = specialInstrumentRequired;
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

	public String getDiagnosis() {
		return this.diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public EmpDetailsTbl getEmpDetailsTblAddSurgeon1() {
		return empDetailsTblAddSurgeon1;
	}

	public void setEmpDetailsTblAddSurgeon1(EmpDetailsTbl empDetailsTblAddSurgeon1) {
		this.empDetailsTblAddSurgeon1 = empDetailsTblAddSurgeon1;
	}

	public EmpDetailsTbl getEmpDetailsTblAddSurgeon2() {
		return empDetailsTblAddSurgeon2;
	}

	public void setEmpDetailsTblAddSurgeon2(EmpDetailsTbl empDetailsTblAddSurgeon2) {
		this.empDetailsTblAddSurgeon2 = empDetailsTblAddSurgeon2;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

}