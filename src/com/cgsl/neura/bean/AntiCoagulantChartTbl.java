package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * AntiCoagulantChartTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AntiCoagulantChartTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String antiCoagulantChartId;
	private MasterBedTbl masterBedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterTestTbl masterTestTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterWardTbl masterWardTbl;
	private EmpDetailsTbl empDetailsTblByConsultantId;
	private EmpDetailsTbl empDetailsTblByNurseId;
	private EmpDetailsTbl empDetailsTblByDoctorOrderedId;
	private Integer control;
	private Double inr;
	private String drug;
	private String doseOrder;
	private Integer doseGiven;
	private String createdBy;
	private Date createdDate;
	private Date createdTime;
	

	// Constructors

	/** default constructor */
	public AntiCoagulantChartTbl() {
	}


	// Property accessors

	public String getAntiCoagulantChartId() {
		return this.antiCoagulantChartId;
	}

	public void setAntiCoagulantChartId(String antiCoagulantChartId) {
		this.antiCoagulantChartId = antiCoagulantChartId;
	}

	public MasterBedTbl getMasterBedTbl() {
		return this.masterBedTbl;
	}

	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterTestTbl getMasterTestTbl() {
		return this.masterTestTbl;
	}

	public void setMasterTestTbl(MasterTestTbl masterTestTbl) {
		this.masterTestTbl = masterTestTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterWardTbl getMasterWardTbl() {
		return this.masterWardTbl;
	}

	public void setMasterWardTbl(MasterWardTbl masterWardTbl) {
		this.masterWardTbl = masterWardTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByConsultantId() {
		return this.empDetailsTblByConsultantId;
	}

	public void setEmpDetailsTblByConsultantId(
			EmpDetailsTbl empDetailsTblByConsultantId) {
		this.empDetailsTblByConsultantId = empDetailsTblByConsultantId;
	}

	public EmpDetailsTbl getEmpDetailsTblByNurseId() {
		return this.empDetailsTblByNurseId;
	}

	public void setEmpDetailsTblByNurseId(EmpDetailsTbl empDetailsTblByNurseId) {
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
	}

	public Integer getControl() {
		return this.control;
	}

	public void setControl(Integer control) {
		this.control = control;
	}

	public Double getInr() {
		return this.inr;
	}

	public void setInr(Double inr) {
		this.inr = inr;
	}

	public String getDrug() {
		return this.drug;
	}

	public void setDrug(String drug) {
		this.drug = drug;
	}

	public String getDoseOrder() {
		return this.doseOrder;
	}

	public void setDoseOrder(String doseOrder) {
		this.doseOrder = doseOrder;
	}

	public Integer getDoseGiven() {
		return this.doseGiven;
	}

	public void setDoseGiven(Integer doseGiven) {
		this.doseGiven = doseGiven;
	}

	public String getCreatedBy() {
		return this.createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedDate() {
		return this.createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Date getCreatedTime() {
		return this.createdTime;
	}

	public void setCreatedTime(Date createdTime) {
		this.createdTime = createdTime;
	}


	public EmpDetailsTbl getEmpDetailsTblByDoctorOrderedId() {
		return empDetailsTblByDoctorOrderedId;
	}


	public void setEmpDetailsTblByDoctorOrderedId(
			EmpDetailsTbl empDetailsTblByDoctorOrderedId) {
		this.empDetailsTblByDoctorOrderedId = empDetailsTblByDoctorOrderedId;
	}
}