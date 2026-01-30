package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * NuclearMedPatAckTbl entity. @author MyEclipse Persistence Tools
 */

public class NuclearMedPatAckTbl extends ActionForm implements
		java.io.Serializable {

	// Fields

	private String patAckId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterVendorTbl masterVendorTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterCancerHistoryTbl masterCancerHistoryTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;

	// private String materialServiceSpId;
	private String priority;
	private Byte isOutsourced;
	private Byte isInstructed;
	private Byte acknRejected;
	private String generatedBy;
	private Date generatedDate;
	private String reasonRejection;
	private Byte isResultEntered;
	private Date generatedTime;
	private String ackStatus;

	private String acknowledge = "";
	private String reason = "";
	private String status = "";
	private String testName = "";
	private String testType = "";

	// added by venky
	private String internalNumber;
	private NuclearMedRejReasonTble nuclearMedRejReasonTble;
	private Date rejectedDate;
	private String rejBy;

	public NuclearMedPatAckTbl() {

	}

	public NuclearMedPatAckTbl(String patAckId,
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl,
			MasterVendorTbl masterVendorTbl,
			PatientDetailsTbl patientDetailsTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterCancerHistoryTbl masterCancerHistoryTbl,
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl,
			String priority, Byte isOutsourced, Byte isInstructed,
			Byte acknRejected, String generatedBy, Date generatedDate,
			String reasonRejection, Byte isResultEntered, Date generatedTime,
			String ackStatus) {
		super();
		this.patAckId = patAckId;
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
		this.masterVendorTbl = masterVendorTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterCancerHistoryTbl = masterCancerHistoryTbl;
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
		this.priority = priority;
		this.isOutsourced = isOutsourced;
		this.isInstructed = isInstructed;
		this.acknRejected = acknRejected;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.reasonRejection = reasonRejection;
		this.isResultEntered = isResultEntered;
		this.generatedTime = generatedTime;
		this.ackStatus = ackStatus;
	}

	public String getPatAckId() {
		return patAckId;
	}

	public void setPatAckId(String patAckId) {
		this.patAckId = patAckId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public MasterVendorTbl getMasterVendorTbl() {
		return masterVendorTbl;
	}

	public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
		this.masterVendorTbl = masterVendorTbl;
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

	public MasterCancerHistoryTbl getMasterCancerHistoryTbl() {
		return masterCancerHistoryTbl;
	}

	public void setMasterCancerHistoryTbl(
			MasterCancerHistoryTbl masterCancerHistoryTbl) {
		this.masterCancerHistoryTbl = masterCancerHistoryTbl;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public Byte getIsOutsourced() {
		return isOutsourced;
	}

	public void setIsOutsourced(Byte isOutsourced) {
		this.isOutsourced = isOutsourced;
	}

	public Byte getIsInstructed() {
		return isInstructed;
	}

	public void setIsInstructed(Byte isInstructed) {
		this.isInstructed = isInstructed;
	}

	public Byte getAcknRejected() {
		return acknRejected;
	}

	public void setAcknRejected(Byte acknRejected) {
		this.acknRejected = acknRejected;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getReasonRejection() {
		return reasonRejection;
	}

	public void setReasonRejection(String reasonRejection) {
		this.reasonRejection = reasonRejection;
	}

	public Byte getIsResultEntered() {
		return isResultEntered;
	}

	public void setIsResultEntered(Byte isResultEntered) {
		this.isResultEntered = isResultEntered;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getAckStatus() {
		return ackStatus;
	}

	public void setAckStatus(String ackStatus) {
		this.ackStatus = ackStatus;
	}

	public String getAcknowledge() {
		return acknowledge;
	}

	public void setAcknowledge(String acknowledge) {
		this.acknowledge = acknowledge;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getTestName() {
		return testName;
	}

	public void setTestName(String testName) {
		this.testName = testName;
	}

	public String getTestType() {
		return testType;
	}

	public void setTestType(String testType) {
		this.testType = testType;
	}

	public String getInternalNumber() {
		return internalNumber;
	}

	public void setInternalNumber(String internalNumber) {
		this.internalNumber = internalNumber;
	}

	public NuclearMedRejReasonTble getNuclearMedRejReasonTble() {
		return nuclearMedRejReasonTble;
	}

	public void setNuclearMedRejReasonTble(
			NuclearMedRejReasonTble nuclearMedRejReasonTble) {
		this.nuclearMedRejReasonTble = nuclearMedRejReasonTble;
	}

	public Date getRejectedDate() {
		return rejectedDate;
	}

	public void setRejectedDate(Date rejectedDate) {
		this.rejectedDate = rejectedDate;
	}

	public String getRejBy() {
		return rejBy;
	}

	public void setRejBy(String rejBy) {
		this.rejBy = rejBy;
	}

}