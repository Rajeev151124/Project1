package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientCheifComplaintsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientCheifComplaintsTbl extends ActionForm implements java.io.Serializable  {

	// Fields

	private Long id;
	private MasterHistoryChiefComplaintsTbl masterHistoryChiefComplaintsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterCheifComplaintsTbl masterCheifComplaintsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private TurnAroundConsTbl turnAroundConsTbl;
	private String dcId;
	private Integer digChiefComplaintId;
	private Integer digHistoryChiefComplaintId;
	private String description;
	private String digDescription;
	private Date startDate;
	private Date startTime;
	private Date endDate;
	private Date endTime;
	private String pageId;
	private Date generatedDate;
	private String generatedBy;
	private String isDischargePrint;
	private String signOff;
	public PatientCheifComplaintsTbl() {
	}

	/** full constructor */
	public PatientCheifComplaintsTbl(
			MasterHistoryChiefComplaintsTbl masterHistoryChiefComplaintsTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterCheifComplaintsTbl masterCheifComplaintsTbl,
			PatientDetailsTbl patientDetailsTbl, String dcId,
			String description, Date startDate, Date startTime, Date endDate,
			Date endTime) {
		this.masterHistoryChiefComplaintsTbl = masterHistoryChiefComplaintsTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterCheifComplaintsTbl = masterCheifComplaintsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.dcId = dcId;
		this.description = description;
		this.startDate = startDate;
		this.startTime = startTime;
		this.endDate = endDate;
		this.endTime = endTime;
	}

	// Property accessors

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public MasterHistoryChiefComplaintsTbl getMasterHistoryChiefComplaintsTbl() {
		return this.masterHistoryChiefComplaintsTbl;
	}

	public void setMasterHistoryChiefComplaintsTbl(
			MasterHistoryChiefComplaintsTbl masterHistoryChiefComplaintsTbl) {
		this.masterHistoryChiefComplaintsTbl = masterHistoryChiefComplaintsTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterCheifComplaintsTbl getMasterCheifComplaintsTbl() {
		return this.masterCheifComplaintsTbl;
	}

	public void setMasterCheifComplaintsTbl(
			MasterCheifComplaintsTbl masterCheifComplaintsTbl) {
		this.masterCheifComplaintsTbl = masterCheifComplaintsTbl;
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

	public String getDcId() {
		return this.dcId;
	}

	public void setDcId(String dcId) {
		this.dcId = dcId;
	}

	public Integer getDigChiefComplaintId() {
		return this.digChiefComplaintId;
	}

	public void setDigChiefComplaintId(Integer digChiefComplaintId) {
		this.digChiefComplaintId = digChiefComplaintId;
	}

	public Integer getDigHistoryChiefComplaintId() {
		return this.digHistoryChiefComplaintId;
	}

	public void setDigHistoryChiefComplaintId(Integer digHistoryChiefComplaintId) {
		this.digHistoryChiefComplaintId = digHistoryChiefComplaintId;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDigDescription() {
		return this.digDescription;
	}

	public void setDigDescription(String digDescription) {
		this.digDescription = digDescription;
	}

	public Date getStartDate() {
		return this.startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getStartTime() {
		return this.startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getEndDate() {
		return this.endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public Date getEndTime() {
		return this.endTime;
	}

	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public String getPageId() {
		return pageId;
	}

	public void setPageId(String pageId) {
		this.pageId = pageId;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return generatedBy;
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

	public String getSignOff() {
		return signOff;
	}

	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	

}
