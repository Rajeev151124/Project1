package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MedicalDischargeDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MedicalDischargeDetailsTbl  extends ActionForm implements java.io.Serializable {

	// Fields

	private String dischargeId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EmpDetailsTbl empDetailsTblBySecondaryConsultantId;
	private EmpDetailsTbl empDetailsTblByPrimaryConsultantId;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterPatientStatusTbl masterPatientStatusTbl;
	private Date admissionDate;
	private Date dischargeDate;
	private String dischargeTime;
	private String progressOfStay;
	private String referalDoctor;
	private Integer duration;
	private String timeFrame;
	private Date appointmentDate;
	private String hospitalCourse;
	private String advice;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date deathDate;
	//private String deathTime;
	private Date deathTime;
	private String causeOfDeath;
	private Byte isConfirmDeath;
	private Byte cancelFlag;
	private String deathNotes;
	private String medicaldischarge;
	
	private String dischargeType;
	private String dischargeStatus;
	private String reasonForCancellation;
	private Date cancelDate;
	private String cancelBy;
	private String status;
	private String statusUpdatedBy;
	private Set medicalDischargeProcedurePerformedTbls = new HashSet(0);
	private Set medicalDischargeActiveProblemsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MedicalDischargeDetailsTbl() {
	}

	// Property accessors

	public String getDischargeId() {
		return this.dischargeId;
	}

	public void setDischargeId(String dischargeId) {
		this.dischargeId = dischargeId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblBySecondaryConsultantId() {
		return this.empDetailsTblBySecondaryConsultantId;
	}

	public void setEmpDetailsTblBySecondaryConsultantId(
			EmpDetailsTbl empDetailsTblBySecondaryConsultantId) {
		this.empDetailsTblBySecondaryConsultantId = empDetailsTblBySecondaryConsultantId;
	}

	public EmpDetailsTbl getEmpDetailsTblByPrimaryConsultantId() {
		return this.empDetailsTblByPrimaryConsultantId;
	}

	public void setEmpDetailsTblByPrimaryConsultantId(
			EmpDetailsTbl empDetailsTblByPrimaryConsultantId) {
		this.empDetailsTblByPrimaryConsultantId = empDetailsTblByPrimaryConsultantId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterPatientStatusTbl getMasterPatientStatusTbl() {
		return this.masterPatientStatusTbl;
	}

	public void setMasterPatientStatusTbl(
			MasterPatientStatusTbl masterPatientStatusTbl) {
		this.masterPatientStatusTbl = masterPatientStatusTbl;
	}

	public Date getAdmissionDate() {
		return this.admissionDate;
	}

	public void setAdmissionDate(Date admissionDate) {
		this.admissionDate = admissionDate;
	}

	public Date getDischargeDate() {
		return this.dischargeDate;
	}

	public void setDischargeDate(Date dischargeDate) {
		this.dischargeDate = dischargeDate;
	}

	public String getDischargeTime() {
		return this.dischargeTime;
	}

	public void setDischargeTime(String dischargeTime) {
		this.dischargeTime = dischargeTime;
	}

	public String getProgressOfStay() {
		return this.progressOfStay;
	}

	public void setProgressOfStay(String progressOfStay) {
		this.progressOfStay = progressOfStay;
	}

	public String getReferalDoctor() {
		return this.referalDoctor;
	}

	public void setReferalDoctor(String referalDoctor) {
		this.referalDoctor = referalDoctor;
	}

	public Integer getDuration() {
		return this.duration;
	}

	public void setDuration(Integer duration) {
		this.duration = duration;
	}

	public String getTimeFrame() {
		return this.timeFrame;
	}

	public void setTimeFrame(String timeFrame) {
		this.timeFrame = timeFrame;
	}

	public Date getAppointmentDate() {
		return this.appointmentDate;
	}

	public void setAppointmentDate(Date appointmentDate) {
		this.appointmentDate = appointmentDate;
	}

	public String getHospitalCourse() {
		return this.hospitalCourse;
	}

	public void setHospitalCourse(String hospitalCourse) {
		this.hospitalCourse = hospitalCourse;
	}

	public String getAdvice() {
		return this.advice;
	}

	public void setAdvice(String advice) {
		this.advice = advice;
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

	public Date getDeathDate() {
		return this.deathDate;
	}

	public void setDeathDate(Date deathDate) {
		this.deathDate = deathDate;
	}

	/*public String getDeathTime() {
		return this.deathTime;
	}

	public void setDeathTime(String deathTime) {
		this.deathTime = deathTime;
	}*/
	public Date getDeathTime() {
		return deathTime;
	}

	public void setDeathTime(Date deathTime) {
		this.deathTime = deathTime;
	}
	
	public String getCauseOfDeath() {
		return this.causeOfDeath;
	}

	public void setCauseOfDeath(String causeOfDeath) {
		this.causeOfDeath = causeOfDeath;
	}

	public Byte getIsConfirmDeath() {
		return this.isConfirmDeath;
	}

	public void setIsConfirmDeath(Byte isConfirmDeath) {
		this.isConfirmDeath = isConfirmDeath;
	}

	public String getDeathNotes() {
		return this.deathNotes;
	}

	public void setDeathNotes(String deathNotes) {
		this.deathNotes = deathNotes;
	}

	public Set getMedicalDischargeProcedurePerformedTbls() {
		return this.medicalDischargeProcedurePerformedTbls;
	}

	public void setMedicalDischargeProcedurePerformedTbls(
			Set medicalDischargeProcedurePerformedTbls) {
		this.medicalDischargeProcedurePerformedTbls = medicalDischargeProcedurePerformedTbls;
	}

	public Set getMedicalDischargeActiveProblemsTbls() {
		return this.medicalDischargeActiveProblemsTbls;
	}

	public void setMedicalDischargeActiveProblemsTbls(
			Set medicalDischargeActiveProblemsTbls) {
		this.medicalDischargeActiveProblemsTbls = medicalDischargeActiveProblemsTbls;
	}

	public String getMedicaldischarge() {
		return medicaldischarge;
	}

	public void setMedicaldischarge(String medicaldischarge) {
		this.medicaldischarge = medicaldischarge;
	}

	public Byte getCancelFlag() {
		return cancelFlag;
	}

	public void setCancelFlag(Byte cancelFlag) {
		this.cancelFlag = cancelFlag;
	}

	public String getDischargeType() {
		return dischargeType;
	}

	public void setDischargeType(String dischargeType) {
		this.dischargeType = dischargeType;
	}

	public String getDischargeStatus() {
		return dischargeStatus;
	}

	public void setDischargeStatus(String dischargeStatus) {
		this.dischargeStatus = dischargeStatus;
	}

	public String getReasonForCancellation() {
		return reasonForCancellation;
	}

	public void setReasonForCancellation(String reasonForCancellation) {
		this.reasonForCancellation = reasonForCancellation;
	}

	public Date getCancelDate() {
		return cancelDate;
	}

	public void setCancelDate(Date cancelDate) {
		this.cancelDate = cancelDate;
	}

	public String getCancelBy() {
		return cancelBy;
	}

	public void setCancelBy(String cancelBy) {
		this.cancelBy = cancelBy;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStatusUpdatedBy() {
		return statusUpdatedBy;
	}

	public void setStatusUpdatedBy(String statusUpdatedBy) {
		this.statusUpdatedBy = statusUpdatedBy;
	}

}