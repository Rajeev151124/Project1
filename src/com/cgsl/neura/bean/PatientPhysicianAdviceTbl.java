package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientPhysicianAdviceTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientPhysicianAdviceTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String patientPhysicianAdviceId;
	private UserProfilesTbl userProfilesTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private TurnAroundNurseTbl turnAroundNurseTbl;

	private EmpDetailsTbl empDetailsTbl;
	//private EpisodeDetailsTbl episodeDetailsTblForIPEpisodeId;
	private String remarks;
	private Date generatedDate;
	private Byte isAdmissionAdvice;
	private String isDischargePrint;
	private String admissionAdvice;
	//private Byte isConvert;//for convertion 

	// Property accessors
	
	 //Added by anil 
	private String admissionDetails;
	private Date generatedTime;
	private MasterGenderTbl masterGenderTbl;
	private Integer numberOfDays;
	private Byte medicalLeaveFlag;
	
	public String getPatientPhysicianAdviceId() {
		return this.patientPhysicianAdviceId;
	}

	public void setPatientPhysicianAdviceId(String patientPhysicianAdviceId) {
		this.patientPhysicianAdviceId = patientPhysicianAdviceId;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return this.userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public TurnAroundConsTbl getTurnAroundConsTbl() {
		return turnAroundConsTbl;
	}

	public void setTurnAroundConsTbl(TurnAroundConsTbl turnAroundConsTbl) {
		this.turnAroundConsTbl = turnAroundConsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	/*public Byte getAdmissionAdvice() {
		return admissionAdvice;
	}

	public void setAdmissionAdvice(Byte admissionAdvice) {
		this.admissionAdvice = admissionAdvice;
	}*/
	

	public String getIsDischargePrint() {
		return isDischargePrint;
	}

	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}

	public Byte getIsAdmissionAdvice() {
		return isAdmissionAdvice;
	}

	public void setIsAdmissionAdvice(Byte isAdmissionAdvice) {
		this.isAdmissionAdvice = isAdmissionAdvice;
	}

	public String getAdmissionAdvice() {
		return admissionAdvice;
	}

	public void setAdmissionAdvice(String admissionAdvice) {
		this.admissionAdvice = admissionAdvice;
	}

	public String getAdmissionDetails() {
		return admissionDetails;
	}

	public void setAdmissionDetails(String admissionDetails) {
		this.admissionDetails = admissionDetails;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public MasterGenderTbl getMasterGenderTbl() {
		return masterGenderTbl;
	}

	public void setMasterGenderTbl(MasterGenderTbl masterGenderTbl) {
		this.masterGenderTbl = masterGenderTbl;
	}

	public TurnAroundNurseTbl getTurnAroundNurseTbl() {
		return turnAroundNurseTbl;
	}

	public void setTurnAroundNurseTbl(TurnAroundNurseTbl turnAroundNurseTbl) {
		this.turnAroundNurseTbl = turnAroundNurseTbl;
	}

	public Integer getNumberOfDays() {
		return numberOfDays;
	}

	public void setNumberOfDays(Integer numberOfDays) {
		this.numberOfDays = numberOfDays;
	}

	public Byte getMedicalLeaveFlag() {
		return medicalLeaveFlag;
	}

	public void setMedicalLeaveFlag(Byte medicalLeaveFlag) {
		this.medicalLeaveFlag = medicalLeaveFlag;
	}

	
	
	
	/*public EpisodeDetailsTbl getEpisodeDetailsTblForIPEpisodeId() {
		return episodeDetailsTblForIPEpisodeId;
	}

	public void setEpisodeDetailsTblForIPEpisodeId(
			EpisodeDetailsTbl episodeDetailsTblForIPEpisodeId) {
		this.episodeDetailsTblForIPEpisodeId = episodeDetailsTblForIPEpisodeId;
	}

	public Byte getIsConvert() {
		return isConvert;
	}

	public void setIsConvert(Byte isConvert) {
		this.isConvert = isConvert;
	}*/

	

	
	
}