package com.cgsl.neura.bean;

import java.util.Date;

/**
 * DocCrossReferralTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DocCrossReferralTbl implements java.io.Serializable {

	// Fields

	private Integer docCrossReferralId;
	private EmpDetailsTbl empDetailsTblByFromDoctor;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterDepartmentTbl masterDepartmentTblByToSpeciality;
	private MasterDepartmentTbl masterDepartmentTblByFrmSpeciality;
	private EmpDetailsTbl empDetailsTblByToDoctor;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String refNotes;
	private Boolean isAcknowledged;
	private Date generatedDate;
	private String generatedBy;
	private String isDischargePrint;
	 private MasterMedicalDisciplineTbl fromMedicalDisciplineId;
	private MasterMedicalDisciplineTbl toMedicalDisciplineId;
	// Constructors

	/** default constructor */
	public DocCrossReferralTbl() {
	}

	/** minimal constructor */
	public DocCrossReferralTbl(Integer docCrossReferralId) {
		this.docCrossReferralId = docCrossReferralId;
	}

	/** full constructor */
	public DocCrossReferralTbl(Integer docCrossReferralId,
			EmpDetailsTbl empDetailsTblByFromDoctor,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterDepartmentTbl masterDepartmentTblByToSpeciality,
			MasterDepartmentTbl masterDepartmentTblByFrmSpeciality,
			EmpDetailsTbl empDetailsTblByToDoctor,
			PatientDetailsTbl patientDetailsTbl, String refNotes,
			Boolean isAcknowledged, Date generatedDate, String generatedBy) {
		this.docCrossReferralId = docCrossReferralId;
		this.empDetailsTblByFromDoctor = empDetailsTblByFromDoctor;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterDepartmentTblByToSpeciality = masterDepartmentTblByToSpeciality;
		this.masterDepartmentTblByFrmSpeciality = masterDepartmentTblByFrmSpeciality;
		this.empDetailsTblByToDoctor = empDetailsTblByToDoctor;
		this.patientDetailsTbl = patientDetailsTbl;
		this.refNotes = refNotes;
		this.isAcknowledged = isAcknowledged;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
	}

	// Property accessors

	public Integer getDocCrossReferralId() {
		return this.docCrossReferralId;
	}

	public void setDocCrossReferralId(Integer docCrossReferralId) {
		this.docCrossReferralId = docCrossReferralId;
	}

	public EmpDetailsTbl getEmpDetailsTblByFromDoctor() {
		return this.empDetailsTblByFromDoctor;
	}

	public void setEmpDetailsTblByFromDoctor(
			EmpDetailsTbl empDetailsTblByFromDoctor) {
		this.empDetailsTblByFromDoctor = empDetailsTblByFromDoctor;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTblByToSpeciality() {
		return this.masterDepartmentTblByToSpeciality;
	}

	public void setMasterDepartmentTblByToSpeciality(
			MasterDepartmentTbl masterDepartmentTblByToSpeciality) {
		this.masterDepartmentTblByToSpeciality = masterDepartmentTblByToSpeciality;
	}

	public MasterDepartmentTbl getMasterDepartmentTblByFrmSpeciality() {
		return this.masterDepartmentTblByFrmSpeciality;
	}

	public void setMasterDepartmentTblByFrmSpeciality(
			MasterDepartmentTbl masterDepartmentTblByFrmSpeciality) {
		this.masterDepartmentTblByFrmSpeciality = masterDepartmentTblByFrmSpeciality;
	}

	public EmpDetailsTbl getEmpDetailsTblByToDoctor() {
		return this.empDetailsTblByToDoctor;
	}

	public void setEmpDetailsTblByToDoctor(EmpDetailsTbl empDetailsTblByToDoctor) {
		this.empDetailsTblByToDoctor = empDetailsTblByToDoctor;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getRefNotes() {
		return this.refNotes;
	}

	public void setRefNotes(String refNotes) {
		this.refNotes = refNotes;
	}

	public Boolean isIsAcknowledged() {
		return isAcknowledged;
	}

	public void setIsAcknowledged(Boolean isAcknowledged) {
		this.isAcknowledged = isAcknowledged;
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

	public String getIsDischargePrint() {
		return isDischargePrint;
	}

	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}

	public TurnAroundConsTbl getTurnAroundConsTbl() {
		return turnAroundConsTbl;
	}

	public void setTurnAroundConsTbl(TurnAroundConsTbl turnAroundConsTbl) {
		this.turnAroundConsTbl = turnAroundConsTbl;
	}
	public MasterMedicalDisciplineTbl getFromMedicalDisciplineId() {
		return fromMedicalDisciplineId;
	}

	public void setFromMedicalDisciplineId(
			MasterMedicalDisciplineTbl fromMedicalDisciplineId) {
		this.fromMedicalDisciplineId = fromMedicalDisciplineId;
	}

	public MasterMedicalDisciplineTbl getToMedicalDisciplineId() {
		return toMedicalDisciplineId;
	}

	public void setToMedicalDisciplineId(
			MasterMedicalDisciplineTbl toMedicalDisciplineId) {
		this.toMedicalDisciplineId = toMedicalDisciplineId;
	}
}