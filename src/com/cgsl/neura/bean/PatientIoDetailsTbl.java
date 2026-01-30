package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * PatientIoDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientIoDetailsTbl  extends ActionForm implements java.io.Serializable {

	// Fields

	private String ioId;
	private EmpDetailsTbl empDetailsTblByDoctorId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private NurseActivityTbl nurseActivityTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterWardTbl masterWardTbl;
	private EmpDetailsTbl empDetailsTblByNurseId;
	private Date recordingDate;
	private Date recordingEndDate;
	private String fromTime;
	private String toTime;
	private String recordingInterval;
	private MasterBedTbl masterBedTbl;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String comments;
	private Set patientIoTimingTbls = new HashSet(0);

	// EXTRA FIELDS 
	private String recDate; 
	private String count="";
	private String fromDate="";
	private String toDate="";
	private long diffDays=0;
	
	
	// Constructors

	public String getCount() {
		return count;
	}

	public void setCount(String count) {
		this.count = count;
	}

	/** default constructor */
	public PatientIoDetailsTbl() {
	}

	/** full constructor */
	public PatientIoDetailsTbl(EmpDetailsTbl empDetailsTblByDoctorId,
			EpisodeDetailsTbl episodeDetailsTbl,
			NurseActivityTbl nurseActivityTbl,
			MasterDepartmentTbl masterDepartmentTbl,
			PatientDetailsTbl patientDetailsTbl, MasterWardTbl masterWardTbl,
			EmpDetailsTbl empDetailsTblByNurseId, Date recordingDate,
			String fromTime, String toTime, String recordingInterval,
			String bedId, String generatedBy, Date generatedDate,
			Date generatedTime, String comments, Set patientIoTimingTbls) {
		this.empDetailsTblByDoctorId = empDetailsTblByDoctorId;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.nurseActivityTbl = nurseActivityTbl;
		this.masterDepartmentTbl = masterDepartmentTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.masterWardTbl = masterWardTbl;
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
		this.recordingDate = recordingDate;
		this.fromTime = fromTime;
		this.toTime = toTime;
		this.recordingInterval = recordingInterval;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.comments = comments;
		this.patientIoTimingTbls = patientIoTimingTbls;
	}

	// Property accessors

	public String getIoId() {
		return this.ioId;
	}

	public void setIoId(String ioId) {
		this.ioId = ioId;
	}

	public EmpDetailsTbl getEmpDetailsTblByDoctorId() {
		return this.empDetailsTblByDoctorId;
	}

	public void setEmpDetailsTblByDoctorId(EmpDetailsTbl empDetailsTblByDoctorId) {
		this.empDetailsTblByDoctorId = empDetailsTblByDoctorId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public NurseActivityTbl getNurseActivityTbl() {
		return this.nurseActivityTbl;
	}

	public void setNurseActivityTbl(NurseActivityTbl nurseActivityTbl) {
		this.nurseActivityTbl = nurseActivityTbl;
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

	public Date getRecordingDate() {
		return this.recordingDate;
	}

	public void setRecordingDate(Date recordingDate) {
		this.recordingDate = recordingDate;
	}

	public Date getRecordingEndDate() {
		return recordingEndDate;
	}

	public void setRecordingEndDate(Date recordingEndDate) {
		this.recordingEndDate = recordingEndDate;
	}

	public String getFromTime() {
		return this.fromTime;
	}

	public void setFromTime(String fromTime) {
		this.fromTime = fromTime;
	}

	public String getToTime() {
		return this.toTime;
	}

	public void setToTime(String toTime) {
		this.toTime = toTime;
	}

	public String getRecordingInterval() {
		return this.recordingInterval;
	}

	public void setRecordingInterval(String recordingInterval) {
		this.recordingInterval = recordingInterval;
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

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Set getPatientIoTimingTbls() {
		return this.patientIoTimingTbls;
	}

	public void setPatientIoTimingTbls(Set patientIoTimingTbls) {
		this.patientIoTimingTbls = patientIoTimingTbls;
	}

	public String getRecDate() {
		return recDate;
	}

	public void setRecDate(String recDate) {
		this.recDate = recDate;
	}

	public MasterBedTbl getMasterBedTbl() {
		return masterBedTbl;
	}

	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public long getDiffDays() {
		return diffDays;
	}

	public void setDiffDays(long diffDays) {
		this.diffDays = diffDays;
	}
}