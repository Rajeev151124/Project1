package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * ShedulingDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ShedulingDetailsTbl extends ActionForm implements java.io.Serializable {

	private static final long serialVersionUID = 3236685657789050305L;
	private String shedulingId;
	private ReasonAppointmentBookingTbl reasonAppointmentBookingTbl;
	private RsnReschAppointTbl rsnReschAppointTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterActivityAreaTbl masterActivityAreaTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private EmpDetailsTbl empDetailsTbl;
	private TemporaryPatientTbl	temporaryPatientTbl;
	private MasterVisitTypeTbl masterVisitTypeTbl;
	private String fromTime;
	private String toTime;
	private Date shedulingDate;
	private String shedulingStatus;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String episodeId;
	private String day;
	private String date;
	private Byte arrivedFlag;
	private String reasonForCancellation;
	private String isDischargePrint;
	private String ampm;
	private String toampm;
	// Constructors

	public String getDay() {
		return day;
	}
	public void setDay(String day) {
		this.day = day;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	/** default constructor */
	public ShedulingDetailsTbl() {
	}

	// Property accessors

	public String getShedulingId() {
		return this.shedulingId;
	}

	public void setShedulingId(String shedulingId) {
		this.shedulingId = shedulingId;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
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

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public TemporaryPatientTbl getTemporaryPatientTbl() {
		return temporaryPatientTbl;
	}
	public void setTemporaryPatientTbl(TemporaryPatientTbl temporaryPatientTbl) {
		this.temporaryPatientTbl = temporaryPatientTbl;
	}
	
	public MasterVisitTypeTbl getMasterVisitTypeTbl() {
		return masterVisitTypeTbl;
	}
	public void setMasterVisitTypeTbl(MasterVisitTypeTbl masterVisitTypeTbl) {
		this.masterVisitTypeTbl = masterVisitTypeTbl;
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

	public Date getShedulingDate() {
		return this.shedulingDate;
	}

	public void setShedulingDate(Date shedulingDate) {
		this.shedulingDate = shedulingDate;
	}

	public String getShedulingStatus() {
		return this.shedulingStatus;
	}

	public void setShedulingStatus(String shedulingStatus) {
		this.shedulingStatus = shedulingStatus;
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

	public String getEpisodeId() {
		return this.episodeId;
	}

	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	public Byte getArrivedFlag() {
		return arrivedFlag;
	}
	public void setArrivedFlag(Byte arrivedFlag) {
		this.arrivedFlag = arrivedFlag;
	}
	public String getReasonForCancellation() {
		return reasonForCancellation;
	}
	public void setReasonForCancellation(String reasonForCancellation) {
		this.reasonForCancellation = reasonForCancellation;
	}
	public ReasonAppointmentBookingTbl getReasonAppointmentBookingTbl() {
		return reasonAppointmentBookingTbl;
	}
	public void setReasonAppointmentBookingTbl(
			ReasonAppointmentBookingTbl reasonAppointmentBookingTbl) {
		this.reasonAppointmentBookingTbl = reasonAppointmentBookingTbl;
	}
	public RsnReschAppointTbl getRsnReschAppointTbl() {
		return rsnReschAppointTbl;
	}
	public void setRsnReschAppointTbl(RsnReschAppointTbl rsnReschAppointTbl) {
		this.rsnReschAppointTbl = rsnReschAppointTbl;
	}
	public String getIsDischargePrint() {
		return isDischargePrint;
	}
	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}
	public String getAmpm() {
		return ampm;
	}
	public void setAmpm(String ampm) {
		this.ampm = ampm;
	}
	public String getToampm() {
		return toampm;
	}
	public void setToampm(String toampm) {
		this.toampm = toampm;
	}
	
}