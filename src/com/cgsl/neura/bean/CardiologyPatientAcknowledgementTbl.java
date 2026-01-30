package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * RadiologyPatientAcknowledgementTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CardiologyPatientAcknowledgementTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String patientAcknowledgementId;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	//private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterCardiologyTestTypeTbl masterRadiologyTestTypeTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterCardiologyLabTbl masterRadiologyLabTbl;
	private MasterVendorTbl masterVendorTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterCancerHistoryTbl masterCancerHistoryTbl;
	private String priority;
	private Byte isOutsourced;
	private Byte isInstructed;
	private Byte acknRejected;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String reasonRejection;
	private Byte isResultEntered;
	private Set radiologyPatientResultTbls = new HashSet(0);
	
	//added by venky
	private String rejectedBy;
	private Date rejectedDate;
	private NuclearMedRejReasonTble nuclearMedRejReasonTble;
	
	
	
	/**
	 *  the following fields are added for Radiology
	 */
	
	private String dateFrom 	= 	"";
	private String dateTo 		= 	"";
	private String orderDate	=	"";
	private String orderTime	=	"";
	private String instructiondetail="";
	private String testName		=	"";
	private String status		=	"";
	private String acknowledge	=	"";
	private String reason		=	"";
	private String testType		=	"";
	private String uniqueID		=	"";
	private String ackStatus    =   "";
	
	
	public String getPatientAcknowledgementId() {
		return this.patientAcknowledgementId;
	}

	public void setPatientAcknowledgementId(String patientAcknowledgementId) {
		this.patientAcknowledgementId = patientAcknowledgementId;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public MasterCardiologyTestTypeTbl getMasterRadiologyTestTypeTbl() {
		return this.masterRadiologyTestTypeTbl;
	}

	public void setMasterRadiologyTestTypeTbl(
			MasterCardiologyTestTypeTbl masterRadiologyTestTypeTbl) {
		this.masterRadiologyTestTypeTbl = masterRadiologyTestTypeTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterCardiologyLabTbl getMasterRadiologyLabTbl() {
		return this.masterRadiologyLabTbl;
	}

	public void setMasterRadiologyLabTbl(
			MasterCardiologyLabTbl masterRadiologyLabTbl) {
		this.masterRadiologyLabTbl = masterRadiologyLabTbl;
	}

	public MasterVendorTbl getMasterVendorTbl() {
		return this.masterVendorTbl;
	}

	public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
		this.masterVendorTbl = masterVendorTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterCancerHistoryTbl getMasterCancerHistoryTbl() {
		return masterCancerHistoryTbl;
	}

	public void setMasterCancerHistoryTbl(
			MasterCancerHistoryTbl masterCancerHistoryTbl) {
		this.masterCancerHistoryTbl = masterCancerHistoryTbl;
	}

	public String getPriority() {
		return this.priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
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

	public String getReasonRejection() {
		return this.reasonRejection;
	}

	public void setReasonRejection(String reasonRejection) {
		this.reasonRejection = reasonRejection;
	}

	

	public Set getRadiologyPatientResultTbls() {
		return this.radiologyPatientResultTbls;
	}

	public void setRadiologyPatientResultTbls(Set radiologyPatientResultTbls) {
		this.radiologyPatientResultTbls = radiologyPatientResultTbls;
	}

	public String getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(String dateFrom) {
		this.dateFrom = dateFrom;
	}

	public String getDateTo() {
		return dateTo;
	}

	public void setDateTo(String dateTo) {
		this.dateTo = dateTo;
	}

	public String getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	public String getOrderTime() {
		return orderTime;
	}

	public void setOrderTime(String orderTime) {
		this.orderTime = orderTime;
	}

	public String getInstructiondetail() {
		return instructiondetail;
	}

	public void setInstructiondetail(String instructiondetail) {
		this.instructiondetail = instructiondetail;
	}

	public String getTestName() {
		return testName;
	}

	public void setTestName(String testName) {
		this.testName = testName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	public String getTestType() {
		return testType;
	}

	public void setTestType(String testType) {
		this.testType = testType;
	}

	public String getUniqueID() {
		return uniqueID;
	}

	public void setUniqueID(String uniqueID) {
		this.uniqueID = uniqueID;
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

	public Byte getIsResultEntered() {
		return isResultEntered;
	}

	public void setIsResultEntered(Byte isResultEntered) {
		this.isResultEntered = isResultEntered;
	}

	public String getAckStatus() {
		return ackStatus;
	}

	public void setAckStatus(String ackStatus) {
		this.ackStatus = ackStatus;
	}

	public String getRejectedBy() {
		return rejectedBy;
	}

	public void setRejectedBy(String rejectedBy) {
		this.rejectedBy = rejectedBy;
	}

	public Date getRejectedDate() {
		return rejectedDate;
	}

	public void setRejectedDate(Date rejectedDate) {
		this.rejectedDate = rejectedDate;
	}

	public NuclearMedRejReasonTble getNuclearMedRejReasonTble() {
		return nuclearMedRejReasonTble;
	}

	public void setNuclearMedRejReasonTble(
			NuclearMedRejReasonTble nuclearMedRejReasonTble) {
		this.nuclearMedRejReasonTble = nuclearMedRejReasonTble;
	}
	
	

	
}