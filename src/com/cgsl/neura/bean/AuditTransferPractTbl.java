package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * AuditTransferPractTbl entity. @author MyEclipse Persistence Tools
 */

public class AuditTransferPractTbl extends ActionForm {

	// Fields

	private Long auditTransPractId;
	private TurnAroundConsTbl turnAroundConsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterDepartmentTbl masterDepartmentTblByFromtranspractdept;
	private MasterDepartmentTbl masterDepartmentTblByTotranspractdept;
	private EmpDetailsTbl empDetailsTblByFromtranspractemp;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EmpDetailsTbl empDetailsTblByTotranspractemp;
	private Date generatedDateTime;
	private String generatedBy;
	private Date generatedDate;
	private MasterMedicalDisciplineTbl masterMedicalDisciplineTbl;
	

	// Property accessors

	public Long getAuditTransPractId() {
		return this.auditTransPractId;
	}

	public void setAuditTransPractId(Long auditTransPractId) {
		this.auditTransPractId = auditTransPractId;
	}

	public TurnAroundConsTbl getTurnAroundConsTbl() {
		return this.turnAroundConsTbl;
	}

	public void setTurnAroundConsTbl(TurnAroundConsTbl turnAroundConsTbl) {
		this.turnAroundConsTbl = turnAroundConsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTblByFromtranspractdept() {
		return this.masterDepartmentTblByFromtranspractdept;
	}

	public void setMasterDepartmentTblByFromtranspractdept(
			MasterDepartmentTbl masterDepartmentTblByFromtranspractdept) {
		this.masterDepartmentTblByFromtranspractdept = masterDepartmentTblByFromtranspractdept;
	}

	public MasterDepartmentTbl getMasterDepartmentTblByTotranspractdept() {
		return this.masterDepartmentTblByTotranspractdept;
	}

	public void setMasterDepartmentTblByTotranspractdept(
			MasterDepartmentTbl masterDepartmentTblByTotranspractdept) {
		this.masterDepartmentTblByTotranspractdept = masterDepartmentTblByTotranspractdept;
	}

	public EmpDetailsTbl getEmpDetailsTblByFromtranspractemp() {
		return this.empDetailsTblByFromtranspractemp;
	}

	public void setEmpDetailsTblByFromtranspractemp(
			EmpDetailsTbl empDetailsTblByFromtranspractemp) {
		this.empDetailsTblByFromtranspractemp = empDetailsTblByFromtranspractemp;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByTotranspractemp() {
		return this.empDetailsTblByTotranspractemp;
	}

	public void setEmpDetailsTblByTotranspractemp(
			EmpDetailsTbl empDetailsTblByTotranspractemp) {
		this.empDetailsTblByTotranspractemp = empDetailsTblByTotranspractemp;
	}

	public Date getGeneratedDateTime() {
		return generatedDateTime;
	}

	public void setGeneratedDateTime(Date generatedDateTime) {
		this.generatedDateTime = generatedDateTime;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public MasterMedicalDisciplineTbl getMasterMedicalDisciplineTbl() {
		return masterMedicalDisciplineTbl;
	}

	public void setMasterMedicalDisciplineTbl(
			MasterMedicalDisciplineTbl masterMedicalDisciplineTbl) {
		this.masterMedicalDisciplineTbl = masterMedicalDisciplineTbl;
	}
	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

}