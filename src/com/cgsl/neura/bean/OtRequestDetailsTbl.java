package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * OtRequestDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OtRequestDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields
	private static final long serialVersionUID = -1978050494440285478L;
	private String otRequestId;
	private MasterDepartmentTbl masterDepartmentTblByDepartmentId;
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	private MasterBillHeadsTbl masterBillHeadsTbl;//By Akshat
	private MasterActivityAreaTbl masterActivityAreaTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterDepartmentTbl masterDepartmentTblByReqDepartmentId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;//By Akshat
	private EmpDetailsTbl empDetailsTblByAnesthesiologistId;
	private EmpDetailsTbl empDetailsTbl;
	private String diagnosis;
	private String bookingType;
	private String estimatedTime;
	private String reqTime;
	private Date reqDate;
	private String anesthesiaMethodId;
	private String comments;
	private String specialInstrumentRequired;
	private String status;
	private String generatedBy;
	private String updatedBy;
	//USed in OTBookingStatusDBAction
	private Date dateFrom;
	private Date dateTo;
	//Used in search of ot scheduling
	private Date operationDate;
	private String startTime;
	private String endTime;
	private String otSchedulingId;
	private String episodeId;//By Akshat
	private String scheduledSurgeon;
	private String scheduledAnesthetist;
	
	//For Banner Print only by Sandy
	Date financeDischargeDate;
	
	private Set otShedulingTbls = new HashSet(0);
	
	public String getOtSchedulingId() {
		return otSchedulingId;
	}

	public void setOtSchedulingId(String otSchedulingId) {
		this.otSchedulingId = otSchedulingId;
	}

	private String slotDate;
	// Constructors

	public String getSlotDate() {
		return slotDate;
	}

	public Date getOperationDate() {
		return operationDate;
	}

	public void setOperationDate(Date operationDate) {
		this.operationDate = operationDate;
	}

	public String getStartTime() {
		return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getEndTime() {
		return endTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	public void setSlotDate(String slotDate) {
		this.slotDate = slotDate;
	}

	/** default constructor */
	public OtRequestDetailsTbl() {
	}

	// Property accessors

	public String getOtRequestId() {
		return this.otRequestId;
	}

	public void setOtRequestId(String otRequestId) {
		this.otRequestId = otRequestId;
	}

	public String getEpisodeId() {
		return episodeId;
	}

	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}

	public MasterDepartmentTbl getMasterDepartmentTblByDepartmentId() {
		return this.masterDepartmentTblByDepartmentId;
	}

	public void setMasterDepartmentTblByDepartmentId(
			MasterDepartmentTbl masterDepartmentTblByDepartmentId) {
		this.masterDepartmentTblByDepartmentId = masterDepartmentTblByDepartmentId;
	}

	public MasterMaterialGroupSpTbl getMasterMaterialGroupSpTbl() {
		return masterMaterialGroupSpTbl;
	}

	public void setMasterMaterialGroupSpTbl(
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl) {
		this.masterMaterialGroupSpTbl = masterMaterialGroupSpTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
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

	public MasterBillHeadsTbl getMasterBillHeadsTbl() {
		return masterBillHeadsTbl;
	}

	public void setMasterBillHeadsTbl(MasterBillHeadsTbl masterBillHeadsTbl) {
		this.masterBillHeadsTbl = masterBillHeadsTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTblByReqDepartmentId() {
		return this.masterDepartmentTblByReqDepartmentId;
	}

	public void setMasterDepartmentTblByReqDepartmentId(
			MasterDepartmentTbl masterDepartmentTblByReqDepartmentId) {
		this.masterDepartmentTblByReqDepartmentId = masterDepartmentTblByReqDepartmentId;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public String getBookingType() {
		return this.bookingType;
	}

	public void setBookingType(String bookingType) {
		this.bookingType = bookingType;
	}

	public String getEstimatedTime() {
		return this.estimatedTime;
	}

	public void setEstimatedTime(String estimatedTime) {
		this.estimatedTime = estimatedTime;
	}

	public String getReqTime() {
		return this.reqTime;
	}

	public void setReqTime(String reqTime) {
		this.reqTime = reqTime;
	}

	public Date getReqDate() {
		return this.reqDate;
	}

	public void setReqDate(Date reqDate) {
		this.reqDate = reqDate;
	}

	public String getAnesthesiaMethodId() {
		return this.anesthesiaMethodId;
	}

	public void setAnesthesiaMethodId(String anesthesiaMethodId) {
		this.anesthesiaMethodId = anesthesiaMethodId;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getSpecialInstrumentRequired() {
		return this.specialInstrumentRequired;
	}

	public void setSpecialInstrumentRequired(String specialInstrumentRequired) {
		this.specialInstrumentRequired = specialInstrumentRequired;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(Date dateFrom) {
		this.dateFrom = dateFrom;
	}

	public Date getDateTo() {
		return dateTo;
	}

	public void setDateTo(Date dateTo) {
		this.dateTo = dateTo;
	}
	
	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	
	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Set getOtShedulingTbls() {
		return this.otShedulingTbls;
	}

	public void setOtShedulingTbls(Set otShedulingTbls) {
		this.otShedulingTbls = otShedulingTbls;
	}

	public EmpDetailsTbl getEmpDetailsTblByAnesthesiologistId() {
		return empDetailsTblByAnesthesiologistId;
	}

	public void setEmpDetailsTblByAnesthesiologistId(
			EmpDetailsTbl empDetailsTblByAnesthesiologistId) {
		this.empDetailsTblByAnesthesiologistId = empDetailsTblByAnesthesiologistId;
	}

	public String getDiagnosis() {
		return diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}

	public String getScheduledSurgeon() {
		return scheduledSurgeon;
	}

	public void setScheduledSurgeon(String scheduledSurgeon) {
		this.scheduledSurgeon = scheduledSurgeon;
	}

	public String getScheduledAnesthetist() {
		return scheduledAnesthetist;
	}

	public void setScheduledAnesthetist(String scheduledAnesthetist) {
		this.scheduledAnesthetist = scheduledAnesthetist;
	}

	public Date getFinanceDischargeDate() {
		return financeDischargeDate;
	}

	public void setFinanceDischargeDate(Date financeDischargeDate) {
		this.financeDischargeDate = financeDischargeDate;
	}
	

}