package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * DieticianWorklistTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DieticianWorklistTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer dieticianWorklistId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterDietModifierTbl masterDietModifierTbl;
	private MasterDietTypeTbl masterDietTypeTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private EmpDetailsTbl empDetailsTblOnBehalfOrderBy;
	private String clinicalId;
	private Integer wardId;
	private Integer roomNo;
	private String mealType;
	private Integer bedNo;
	private String reasonForChange;
	private String isStopped;
	private Integer stoppedBy;
	private String status;
	private String remarks;
	private String remarks_rx;
	private String extraOrder;
	private Date updatedTime;
	private String updatedBy;
	private String feedFlag;
	
	private String dieticianNote;
	private String othersHandover;
	private String bfRemarks;
	private String mmRemarks;
	private String lunchRemarks;
	private String evesnaRemarks;
	private String dinRemarks;
	
	
	 
	
	
	
	
	
	public String getBfRemarks() {
		return bfRemarks;
	}

	public void setBfRemarks(String bfRemarks) {
		this.bfRemarks = bfRemarks;
	}

	public String getMmRemarks() {
		return mmRemarks;
	}

	public void setMmRemarks(String mmRemarks) {
		this.mmRemarks = mmRemarks;
	}

	public String getLunchRemarks() {
		return lunchRemarks;
	}

	public void setLunchRemarks(String lunchRemarks) {
		this.lunchRemarks = lunchRemarks;
	}

	public String getEvesnaRemarks() {
		return evesnaRemarks;
	}

	public void setEvesnaRemarks(String evesnaRemarks) {
		this.evesnaRemarks = evesnaRemarks;
	}

	public String getDinRemarks() {
		return dinRemarks;
	}

	public void setDinRemarks(String dinRemarks) {
		this.dinRemarks = dinRemarks;
	}

	public String getDieticianNote() {
		return dieticianNote;
	}

	public void setDieticianNote(String dieticianNote) {
		this.dieticianNote = dieticianNote;
	}

	public String getOthersHandover() {
		return othersHandover;
	}

	public void setOthersHandover(String othersHandover) {
		this.othersHandover = othersHandover;
	}

	//ajay
	private String diagnosis;
	
	public String getRemarks_rx() {
		return remarks_rx;
	}

	public void setRemarks_rx(String remarks_rx) {
		this.remarks_rx = remarks_rx;
	}

	private Date startDate;
	private String selectedItems;
	private String isDelivered;
	private String dietIntakeTime;
	private Date generatedDate;
	private String generatedBy;
	private String isDischargePrint;
	private Set foodBeveragesTbls = new HashSet(0);

	//Extra Parameter
	String nursingStation;
	String room;
	String bed;
	String reqRateType;
	// Constructors

	/** default constructor */
	public DieticianWorklistTbl() {
	}

	/** minimal constructor */
	public DieticianWorklistTbl(Integer dieticianWorklistId) {
		this.dieticianWorklistId = dieticianWorklistId;
	}

	/** full constructor */
	public DieticianWorklistTbl(Integer dieticianWorklistId,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterDietModifierTbl masterDietModifierTbl,
			MasterDietTypeTbl masterDietTypeTbl,
			PatientDetailsTbl patientDetailsTbl, String clinicalId,
			Integer wardId, Integer roomNo, String mealType, Integer bedNo,
			String reasonForChange, String isStopped, Integer stoppedBy,
			String status, String remarks,String remarks_rx, String extraOrder, Date updatedTime,
			String updatedBy, String feedFlag, Date startDate,
			String selectedItems, String isDelivered, Set foodBeveragesTbls) {
		this.dieticianWorklistId = dieticianWorklistId;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterDietModifierTbl = masterDietModifierTbl;
		this.masterDietTypeTbl = masterDietTypeTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.clinicalId = clinicalId;
		this.wardId = wardId;
		this.roomNo = roomNo;
		this.mealType = mealType;
		this.bedNo = bedNo;
		this.reasonForChange = reasonForChange;
		this.isStopped = isStopped;
		this.stoppedBy = stoppedBy;
		this.status = status;
		this.remarks = remarks;
		this.remarks_rx = remarks_rx;
		this.extraOrder = extraOrder;
		this.updatedTime = updatedTime;
		this.updatedBy = updatedBy;
		this.feedFlag = feedFlag;
		this.startDate = startDate;
		this.selectedItems = selectedItems;
		this.isDelivered = isDelivered;
		this.foodBeveragesTbls = foodBeveragesTbls;
	}

	// Property accessors

	public Integer getDieticianWorklistId() {
		return this.dieticianWorklistId;
	}

	public void setDieticianWorklistId(Integer dieticianWorklistId) {
		this.dieticianWorklistId = dieticianWorklistId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterDietModifierTbl getMasterDietModifierTbl() {
		return this.masterDietModifierTbl;
	}

	public void setMasterDietModifierTbl(
			MasterDietModifierTbl masterDietModifierTbl) {
		this.masterDietModifierTbl = masterDietModifierTbl;
	}

	public MasterDietTypeTbl getMasterDietTypeTbl() {
		return this.masterDietTypeTbl;
	}

	public void setMasterDietTypeTbl(MasterDietTypeTbl masterDietTypeTbl) {
		this.masterDietTypeTbl = masterDietTypeTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getClinicalId() {
		return this.clinicalId;
	}

	public void setClinicalId(String clinicalId) {
		this.clinicalId = clinicalId;
	}

	public Integer getWardId() {
		return this.wardId;
	}

	public void setWardId(Integer wardId) {
		this.wardId = wardId;
	}

	public Integer getRoomNo() {
		return this.roomNo;
	}

	public void setRoomNo(Integer roomNo) {
		this.roomNo = roomNo;
	}

	public String getMealType() {
		return this.mealType;
	}

	public void setMealType(String mealType) {
		this.mealType = mealType;
	}

	public Integer getBedNo() {
		return this.bedNo;
	}

	public void setBedNo(Integer bedNo) {
		this.bedNo = bedNo;
	}

	public String getReasonForChange() {
		return this.reasonForChange;
	}

	public void setReasonForChange(String reasonForChange) {
		this.reasonForChange = reasonForChange;
	}

	public String getIsStopped() {
		return this.isStopped;
	}

	public void setIsStopped(String isStopped) {
		this.isStopped = isStopped;
	}

	public Integer getStoppedBy() {
		return this.stoppedBy;
	}

	public void setStoppedBy(Integer stoppedBy) {
		this.stoppedBy = stoppedBy;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getExtraOrder() {
		return this.extraOrder;
	}

	public void setExtraOrder(String extraOrder) {
		this.extraOrder = extraOrder;
	}

	public Date getUpdatedTime() {
		return this.updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getFeedFlag() {
		return this.feedFlag;
	}

	public void setFeedFlag(String feedFlag) {
		this.feedFlag = feedFlag;
	}

	public Date getStartDate() {
		return this.startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public String getSelectedItems() {
		return this.selectedItems;
	}

	public void setSelectedItems(String selectedItems) {
		this.selectedItems = selectedItems;
	}

	public String getIsDelivered() {
		return this.isDelivered;
	}

	public void setIsDelivered(String isDelivered) {
		this.isDelivered = isDelivered;
	}
	

	public String getDietIntakeTime() {
		return dietIntakeTime;
	}

	public void setDietIntakeTime(String dietIntakeTime) {
		this.dietIntakeTime = dietIntakeTime;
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

	public EmpDetailsTbl getEmpDetailsTblOnBehalfOrderBy() {
		return empDetailsTblOnBehalfOrderBy;
	}

	public void setEmpDetailsTblOnBehalfOrderBy(
			EmpDetailsTbl empDetailsTblOnBehalfOrderBy) {
		this.empDetailsTblOnBehalfOrderBy = empDetailsTblOnBehalfOrderBy;
	}

	public Set getFoodBeveragesTbls() {
		return this.foodBeveragesTbls;
	}

	public void setFoodBeveragesTbls(Set foodBeveragesTbls) {
		this.foodBeveragesTbls = foodBeveragesTbls;
	}

	public String getIsDischargePrint() {
		return isDischargePrint;
	}

	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}

	public String getNursingStation() {
		return nursingStation;
	}

	public void setNursingStation(String nursingStation) {
		this.nursingStation = nursingStation;
	}

	public String getRoom() {
		return room;
	}

	public void setRoom(String room) {
		this.room = room;
	}

	public String getBed() {
		return bed;
	}

	public void setBed(String bed) {
		this.bed = bed;
	}

	public String getReqRateType() {
		return reqRateType;
	}

	public void setReqRateType(String reqRateType) {
		this.reqRateType = reqRateType;
	}

	public String getDiagnosis() {
		return diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}
	
	
}