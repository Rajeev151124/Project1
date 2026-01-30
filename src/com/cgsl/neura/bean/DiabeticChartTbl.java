package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * DiabeticChartTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DiabeticChartTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String diabeticChartId;
	private MasterBedTbl masterBedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EmpDetailsTbl empDetailsTblByDoctorOrderedId;
	private MasterDepartmentTbl masterDepartmentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterWardTbl masterWardTbl;
	private EmpDetailsTbl empDetailsTblByNurseId;
	private EmpDetailsTbl empDetailsTblByConsultantId;
	private LabResultTbl labResultTbl;
	private String bloodSugar;
	private String insulinOrdered;
	private String doseOrdered;
	private Double doseGiven;
	private Date createdDate;
	private Date createdTime;
	private String createdBy;

	// Constructors

	/** default constructor */
	public DiabeticChartTbl() {
	}


	public String getDiabeticChartId() {
		return this.diabeticChartId;
	}

	public void setDiabeticChartId(String diabeticChartId) {
		this.diabeticChartId = diabeticChartId;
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

	public EmpDetailsTbl getEmpDetailsTblByDoctorOrderedId() {
		return this.empDetailsTblByDoctorOrderedId;
	}

	public void setEmpDetailsTblByDoctorOrderedId(
			EmpDetailsTbl empDetailsTblByDoctorOrderedId) {
		this.empDetailsTblByDoctorOrderedId = empDetailsTblByDoctorOrderedId;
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

	public EmpDetailsTbl getEmpDetailsTblByNurseId() {
		return this.empDetailsTblByNurseId;
	}

	public void setEmpDetailsTblByNurseId(EmpDetailsTbl empDetailsTblByNurseId) {
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
	}

	public EmpDetailsTbl getEmpDetailsTblByConsultantId() {
		return this.empDetailsTblByConsultantId;
	}

	public void setEmpDetailsTblByConsultantId(
			EmpDetailsTbl empDetailsTblByConsultantId) {
		this.empDetailsTblByConsultantId = empDetailsTblByConsultantId;
	}

	public String getBloodSugar() {
		return this.bloodSugar;
	}

	public void setBloodSugar(String bloodSugar) {
		this.bloodSugar = bloodSugar;
	}

	public String getInsulinOrdered() {
		return this.insulinOrdered;
	}

	public void setInsulinOrdered(String insulinOrdered) {
		this.insulinOrdered = insulinOrdered;
	}

	public String getDoseOrdered() {
		return this.doseOrdered;
	}

	public void setDoseOrdered(String doseOrdered) {
		this.doseOrdered = doseOrdered;
	}

	public Double getDoseGiven() {
		return this.doseGiven;
	}

	public void setDoseGiven(Double doseGiven) {
		this.doseGiven = doseGiven;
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

	public String getCreatedBy() {
		return this.createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public LabResultTbl getLabResultTbl() {
		return labResultTbl;
	}


	public void setLabResultTbl(LabResultTbl labResultTbl) {
		this.labResultTbl = labResultTbl;
	}

}