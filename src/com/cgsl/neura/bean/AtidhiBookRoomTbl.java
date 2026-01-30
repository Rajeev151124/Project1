package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * BookBedTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AtidhiBookRoomTbl extends ActionForm {

	// Fields

	private String bookingId;
	private EmpDetailsTbl empDetailsTbl;
	private MasterBedTbl masterBedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterRateTypeTbl masterRateTypeTbl;
	private TurnAroundNurseTbl turnAroundNurseTbl;
	private Integer lineId;
	private Date dateFrom;
	private Date dateTo;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String waitingId;
	private String checkUnAvailability;
	private String cashOrCredit="";//for Report
	private String remarks;
	private Integer noOfDays;
	private String status;
	private Byte cancelledFlag;
	private String cancelledReason;
	private String cancelledBy;
	private Date cancelledTime;
	


	// Property accessors

	public String getBookingId() {
		return this.bookingId;
	}

	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public MasterBedTbl getMasterBedTbl() {
		return this.masterBedTbl;
	}

	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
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
	
	public TurnAroundNurseTbl getTurnAroundNurseTbl() {
		return turnAroundNurseTbl;
	}

	public void setTurnAroundNurseTbl(TurnAroundNurseTbl turnAroundNurseTbl) {
		this.turnAroundNurseTbl = turnAroundNurseTbl;
	}

	public Integer getLineId() {
		return this.lineId;
	}

	public void setLineId(Integer lineId) {
		this.lineId = lineId;
	}

	public Date getDateFrom() {
		return this.dateFrom;
	}

	public void setDateFrom(Date dateFrom) {
		this.dateFrom = dateFrom;
	}

	public Date getDateTo() {
		return this.dateTo;
	}

	public void setDateTo(Date dateTo) {
		this.dateTo = dateTo;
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

	public String getWaitingId() {
		return this.waitingId;
	}

	public void setWaitingId(String waitingId) {
		this.waitingId = waitingId;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return masterRateTypeTbl;
	}

	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
	}

	public String getCheckUnAvailability() {
		return checkUnAvailability;
	}

	public void setCheckUnAvailability(String checkUnAvailability) {
		this.checkUnAvailability = checkUnAvailability;
	}

	public String getCashOrCredit() {
		return cashOrCredit;
	}

	public void setCashOrCredit(String cashOrCredit) {
		this.cashOrCredit = cashOrCredit;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Integer getNoOfDays() {
		return noOfDays;
	}

	public void setNoOfDays(Integer noOfDays) {
		this.noOfDays = noOfDays;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Byte getCancelledFlag() {
		return cancelledFlag;
	}

	public void setCancelledFlag(Byte cancelledFlag) {
		this.cancelledFlag = cancelledFlag;
	}

	public String getCancelledReason() {
		return cancelledReason;
	}

	public void setCancelledReason(String cancelledReason) {
		this.cancelledReason = cancelledReason;
	}

	public String getCancelledBy() {
		return cancelledBy;
	}

	public void setCancelledBy(String cancelledBy) {
		this.cancelledBy = cancelledBy;
	}

	public Date getCancelledTime() {
		return cancelledTime;
	}

	public void setCancelledTime(Date cancelledTime) {
		this.cancelledTime = cancelledTime;
	}
	
	

}