package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientCareTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientCareTbl extends  ActionForm implements java.io.Serializable {

	// Fields

	private Long id;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterCareTypeTbl masterCareTypeTbl;
	private EmpDetailsTbl empDetailsTblByDoctor;
	private EmpDetailsTbl empDetailsTblByNurse;
	private MasterLocationTbl masterLocationTbl;
	private NurseIpInstructionTbl nurseIpInstructionTbl;
	private String InstDesc;
	private Date instDate;
	private String processId;
	private Integer lineItemId;
	private String uomId;
	private Integer intervals;
	private Integer noOfEntries;
	private Date patientCareDate;
	private Byte isCareGiven;
	private Integer carePrescribeBy;
	private String description;
	private Date startDate;
	private Date endDate;
	private String captureFrom;
	private Date careGiveDate;
	private Date generatedTime;//Added for displaying time.

	// Constructors

	/** default constructor */
	public PatientCareTbl() {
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

	public MasterCareTypeTbl getMasterCareTypeTbl() {
		return this.masterCareTypeTbl;
	}

	public void setMasterCareTypeTbl(MasterCareTypeTbl masterCareTypeTbl) {
		this.masterCareTypeTbl = masterCareTypeTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByDoctor() {
		return empDetailsTblByDoctor;
	}

	public void setEmpDetailsTblByDoctor(EmpDetailsTbl empDetailsTblByDoctor) {
		this.empDetailsTblByDoctor = empDetailsTblByDoctor;
	}

	public EmpDetailsTbl getEmpDetailsTblByNurse() {
		return empDetailsTblByNurse;
	}

	public void setEmpDetailsTblByNurse(EmpDetailsTbl empDetailsTblByNurse) {
		this.empDetailsTblByNurse = empDetailsTblByNurse;
	}

	public String getProcessId() {
		return this.processId;
	}

	public void setProcessId(String processId) {
		this.processId = processId;
	}

	public Integer getLineItemId() {
		return this.lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public String getUomId() {
		return this.uomId;
	}

	public void setUomId(String uomId) {
		this.uomId = uomId;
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

	public Date getPatientCareDate() {
		return patientCareDate;
	}

	public void setPatientCareDate(Date patientCareDate) {
		this.patientCareDate = patientCareDate;
	}

	public Byte getIsCareGiven() {
		return this.isCareGiven;
	}

	public void setIsCareGiven(Byte isCareGiven) {
		this.isCareGiven = isCareGiven;
	}

	public Integer getCarePrescribeBy() {
		return this.carePrescribeBy;
	}

	public void setCarePrescribeBy(Integer carePrescribeBy) {
		this.carePrescribeBy = carePrescribeBy;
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
	
	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public NurseIpInstructionTbl getNurseIpInstructionTbl() {
		return nurseIpInstructionTbl;
	}

	public void setNurseIpInstructionTbl(NurseIpInstructionTbl nurseIpInstructionTbl) {
		this.nurseIpInstructionTbl = nurseIpInstructionTbl;
	}

	public String getInstDesc() {
		return InstDesc;
	}

	public void setInstDesc(String instDesc) {
		InstDesc = instDesc;
	}

	public Date getInstDate() {
		return instDate;
	}

	public void setInstDate(Date instDate) {
		this.instDate = instDate;
	}
	
}