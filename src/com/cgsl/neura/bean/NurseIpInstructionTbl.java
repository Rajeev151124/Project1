package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * NurseIpInstructionTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class NurseIpInstructionTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long id;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private UserProfilesTbl userProfilesTbl;
	private MasterUomTbl masterUomTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String processId;
	private MasterCareTypeTbl masterCareTypeTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterLocationTbl masterLocationTbl;
	private Integer lineItemId;
	private Integer intervals;
	private Integer noOfEntries;
	private Date nurseIpDate;
	private Byte isCareGiven;
	private String description;
	private Date startDate;
	private Date endDate;
	private String captureFrom;
	private Date careGiveDate;
	private Date generatedDate;
	private Date generatedTime;
	private String isDischargePrint;
	private Byte isDeleted;
	private String deletedBy;
	private Date deletedDate;
	private String instructions;
	private String routeOfAdm;
	private String dosage;
	// Constructors

	/** default constructor */
	public NurseIpInstructionTbl() {
	}
	
	// Property accessors

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public String getProcessId() {
		return processId;
	}

	public void setProcessId(String processId) {
		this.processId = processId;
	}

	public MasterCareTypeTbl getMasterCareTypeTbl() {
		return this.masterCareTypeTbl;
	}

	public void setMasterCareTypeTbl(MasterCareTypeTbl masterCareTypeTbl) {
		this.masterCareTypeTbl = masterCareTypeTbl;
	}

	public Integer getLineItemId() {
		return this.lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public Integer getIntervals() {
		return this.intervals;
	}

	public void setIntervals(Integer intervals) {
		this.intervals = intervals;
	}

	public Integer getNoOfEntries() {
		return this.noOfEntries;
	}

	public void setNoOfEntries(Integer noOfEntries) {
		this.noOfEntries = noOfEntries;
	}


	public Date getNurseIpDate() {
		return nurseIpDate;
	}

	public void setNurseIpDate(Date nurseIpDate) {
		this.nurseIpDate = nurseIpDate;
	}

	public Byte getIsCareGiven() {
		return this.isCareGiven;
	}

	public void setIsCareGiven(Byte isCareGiven) {
		this.isCareGiven = isCareGiven;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getStartDate() {
		return this.startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return this.endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getCaptureFrom() {
		return this.captureFrom;
	}

	public void setCaptureFrom(String captureFrom) {
		this.captureFrom = captureFrom;
	}

	public Date getCareGiveDate() {
		return this.careGiveDate;
	}

	public void setCareGiveDate(Date careGiveDate) {
		this.careGiveDate = careGiveDate;
	}

	public MasterUomTbl getMasterUomTbl() {
		return masterUomTbl;
	}

	public void setMasterUomTbl(MasterUomTbl masterUomTbl) {
		this.masterUomTbl = masterUomTbl;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getIsDischargePrint() {
		return isDischargePrint;
	}

	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}

	public Byte getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Byte isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getInstructions() {
		return instructions;
	}

	public void setInstructions(String instructions) {
		this.instructions = instructions;
	}

	public String getRouteOfAdm() {
		return routeOfAdm;
	}

	public void setRouteOfAdm(String routeOfAdm) {
		this.routeOfAdm = routeOfAdm;
	}

	public String getDosage() {
		return dosage;
	}

	public void setDosage(String dosage) {
		this.dosage = dosage;
	}
	
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public String getDeletedBy() {
		return deletedBy;
	}

	public void setDeletedBy(String deletedBy) {
		this.deletedBy = deletedBy;
	}

	public Date getDeletedDate() {
		return deletedDate;
	}

	public void setDeletedDate(Date deletedDate) {
		this.deletedDate = deletedDate;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	
	
}