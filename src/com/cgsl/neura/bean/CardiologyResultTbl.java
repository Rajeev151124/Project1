package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * CardiologyResultTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CardiologyResultTbl extends ActionForm {

	private Integer cardiologyResultId;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterTestTbl masterTestTbl;
	private AssignParametersTbl assignParametersTbl;
	private PatientDetailsTbl patientDetailsTbl;
	//added by varshini 
	private EmpDetailsTbl empDetailsTblByCardiology;
	private MasterDepartmentTbl masterDepartmentTblByCardiology;
	private String resultDesc;
	private Date generatedDate;
	private String generatedBy;
	private String age;//addedc
	private MasterGenderTbl masterGenderTbl;
	private Integer printCount;
	
	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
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

	public AssignParametersTbl getAssignParametersTbl() {
		return this.assignParametersTbl;
	}

	public void setAssignParametersTbl(AssignParametersTbl assignParametersTbl) {
		this.assignParametersTbl = assignParametersTbl;
	}

	public String getResultDesc() {
		return this.resultDesc;
	}

	public void setResultDesc(String resultDesc) {
		this.resultDesc = resultDesc;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Integer getCardiologyResultId() {
		return cardiologyResultId;
	}

	public void setCardiologyResultId(Integer cardiologyResultId) {
		this.cardiologyResultId = cardiologyResultId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public MasterGenderTbl getMasterGenderTbl() {
		return masterGenderTbl;
	}

	public void setMasterGenderTbl(MasterGenderTbl masterGenderTbl) {
		this.masterGenderTbl = masterGenderTbl;
	}

	public Integer getPrintCount() {
		return printCount;
	}

	public void setPrintCount(Integer printCount) {
		this.printCount = printCount;
	}

	public EmpDetailsTbl getEmpDetailsTblByCardiology() {
		return empDetailsTblByCardiology;
	}

	public void setEmpDetailsTblByCardiology(EmpDetailsTbl empDetailsTblByCardiology) {
		this.empDetailsTblByCardiology = empDetailsTblByCardiology;
	}

	public MasterDepartmentTbl getMasterDepartmentTblByCardiology() {
		return masterDepartmentTblByCardiology;
	}

	public void setMasterDepartmentTblByCardiology(
			MasterDepartmentTbl masterDepartmentTblByCardiology) {
		this.masterDepartmentTblByCardiology = masterDepartmentTblByCardiology;
	}

	

	
}