package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * TurnAroundConsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class TurnAroundConsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer tatId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private UserProfilesTbl userProfilesTbl;
	private EmpDetailsTbl empDetailsTbl;
	private Date arrivedTat;
	private Date preConsTat;
	private Date consTat;
	private Date checkOutTat;
	private String status;
	private String action;
	private Long tokenNo;
	private Date generatedDate;
	private Date signOffTime;
	private String fullDoctorFee;
	private byte referredFlag = 0;
	private UserProfilesTbl userProfileTransferedUserId;
	private EmpDetailsTbl empDetailoldDocotorId;
	private UserProfilesTbl userProfileTblForNoteRecordedBy;
	private Date noteRecordedTime;
	private Long tokenNoCp;
	//Added for save opd registration scrren 
	private String deptCategory;
	private MasterMedicalDisciplineTbl medicalDisciplineId;

	
	public String getDeptCategory() {
		return deptCategory;
	}

	public void setDeptCategory(String deptCategory) {
		this.deptCategory = deptCategory;
	}

	public Long getTokenNoCp() {
		return tokenNoCp;
	}

	public void setTokenNoCp(Long tokenNoCp) {
		this.tokenNoCp = tokenNoCp;
	}

	public UserProfilesTbl getUserProfileTransferedUserId() {
		return userProfileTransferedUserId;
	}

	public void setUserProfileTransferedUserId(
			UserProfilesTbl userProfileTransferedUserId) {
		this.userProfileTransferedUserId = userProfileTransferedUserId;
	}

	public EmpDetailsTbl getEmpDetailoldDocotorId() {
		return empDetailoldDocotorId;
	}

	public void setEmpDetailoldDocotorId(EmpDetailsTbl empDetailoldDocotorId) {
		this.empDetailoldDocotorId = empDetailoldDocotorId;
	}

	
	
	
	// Property accessors

	public Integer getTatId() {
		return this.tatId;
	}

	public void setTatId(Integer tatId) {
		this.tatId = tatId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public Date getArrivedTat() {
		return this.arrivedTat;
	}

	public void setArrivedTat(Date arrivedTat) {
		this.arrivedTat = arrivedTat;
	}

	public Date getPreConsTat() {
		return this.preConsTat;
	}

	public void setPreConsTat(Date preConsTat) {
		this.preConsTat = preConsTat;
	}

	public Date getConsTat() {
		return this.consTat;
	}

	public void setConsTat(Date consTat) {
		this.consTat = consTat;
	}

	public Date getCheckOutTat() {
		return this.checkOutTat;
	}

	public void setCheckOutTat(Date checkOutTat) {
		this.checkOutTat = checkOutTat;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getAction() {
		return this.action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public Long getTokenNo() {
		return tokenNo;
	}

	public void setTokenNo(Long tokenNo) {
		this.tokenNo = tokenNo;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public byte isReferredFlag() {
		return referredFlag;
	}

	public void setReferredFlag(byte referredFlag) {
		this.referredFlag = referredFlag;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public Date getSignOffTime() {
		return signOffTime;
	}

	public void setSignOffTime(Date signOffTime) {
		this.signOffTime = signOffTime;
	}

	public String getFullDoctorFee() {
		return fullDoctorFee;
	}

	public void setFullDoctorFee(String fullDoctorFee) {
		this.fullDoctorFee = fullDoctorFee;
	}

	public UserProfilesTbl getUserProfileTblForNoteRecordedBy() {
		return userProfileTblForNoteRecordedBy;
	}

	public void setUserProfileTblForNoteRecordedBy(
			UserProfilesTbl userProfileTblForNoteRecordedBy) {
		this.userProfileTblForNoteRecordedBy = userProfileTblForNoteRecordedBy;
	}

	public Date getNoteRecordedTime() {
		return noteRecordedTime;
	}

	public void setNoteRecordedTime(Date noteRecordedTime) {
		this.noteRecordedTime = noteRecordedTime;
	}

	public MasterMedicalDisciplineTbl getMedicalDisciplineId() {
		return medicalDisciplineId;
	}

	public void setMedicalDisciplineId(MasterMedicalDisciplineTbl medicalDisciplineId) {
		this.medicalDisciplineId = medicalDisciplineId;
	}
	
}