package com.cgsl.neura.bean;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * AtidhiDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class AtidhiDetailsTbl extends ActionForm{

	// Fields

	private Integer atidhiBookedId;
	private AtidhiPaymentDetailsTbl atidhiPaymentDetailsTbl;
	private MasterGenderTbl masterGenderTbl;
	private MasterPaymentModeTbl masterPaymentModeTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private AtidhiBookRoomTbl atidhiBookRoomTbl;
	private String name;
	private Long phone;
	private Date dob;
	private String attendName;
	private String roomNo;
	private Integer noDaysStay;
	private Double advanceToPaid;//it means noOfDays*roomCharge
	private Double totalAmt;
	private Double advancePaid;//it means Key Charge
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Double roomCharge;
	private Double refundKeycharge;
	private Double refundAmount;
	private String status;
	private String checkOutBy;
	private Date checkOutDate;
	private Date checkOutTime;
	
	//Discount and Discount Percentage
	private Double discount;
	private Double discountInPercentage;
	public Double getRefundKeycharge() {
		return refundKeycharge;
	}
	public void setRefundKeycharge(Double refundKeycharge) {
		this.refundKeycharge = refundKeycharge;
	}
	public Double getRefundAmount() {
		return refundAmount;
	}
	public void setRefundAmount(Double refundAmount) {
		this.refundAmount = refundAmount;
	}	
	public Double getRoomCharge() {
		return roomCharge;
	}
	public void setRoomCharge(Double roomCharge) {
		this.roomCharge = roomCharge;
	}
	
	public AtidhiPaymentDetailsTbl getAtidhiPaymentDetailsTbl() {
		return atidhiPaymentDetailsTbl;
	}
	public void setAtidhiPaymentDetailsTbl(
			AtidhiPaymentDetailsTbl atidhiPaymentDetailsTbl) {
		this.atidhiPaymentDetailsTbl = atidhiPaymentDetailsTbl;
	}
	public AtidhiBookRoomTbl getAtidhiBookRoomTbl() {
		return atidhiBookRoomTbl;
	}
	public void setAtidhiBookRoomTbl(AtidhiBookRoomTbl atidhiBookRoomTbl) {
		this.atidhiBookRoomTbl = atidhiBookRoomTbl;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Integer getAtidhiBookedId() {
		return atidhiBookedId;
	}
	public void setAtidhiBookedId(Integer atidhiBookedId) {
		this.atidhiBookedId = atidhiBookedId;
	}
	public MasterGenderTbl getMasterGenderTbl() {
		return this.masterGenderTbl;
	}

	public void setMasterGenderTbl(MasterGenderTbl masterGenderTbl) {
		this.masterGenderTbl = masterGenderTbl;
	}

	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return this.masterPaymentModeTbl;
	}

	public void setMasterPaymentModeTbl(
			MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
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
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getPhone() {
		return this.phone;
	}

	public void setPhone(Long phone) {
		this.phone = phone;
	}

	public Date getDob() {
		return this.dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getAttendName() {
		return this.attendName;
	}

	public void setAttendName(String attendName) {
		this.attendName = attendName;
	}

	public String getRoomNo() {
		return this.roomNo;
	}

	public void setRoomNo(String roomNo) {
		this.roomNo = roomNo;
	}

	public Integer getNoDaysStay() {
		return this.noDaysStay;
	}

	public void setNoDaysStay(Integer noDaysStay) {
		this.noDaysStay = noDaysStay;
	}

	public Double getAdvanceToPaid() {
		return this.advanceToPaid;
	}

	public void setAdvanceToPaid(Double advanceToPaid) {
		this.advanceToPaid = advanceToPaid;
	}

	public Double getTotalAmt() {
		return this.totalAmt;
	}

	public void setTotalAmt(Double totalAmt) {
		this.totalAmt = totalAmt;
	}

	public Double getAdvancePaid() {
		return this.advancePaid;
	}

	public void setAdvancePaid(Double advancePaid) {
		this.advancePaid = advancePaid;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}
	public void setGeneratedTime(Timestamp generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getCheckOutBy() {
		return checkOutBy;
	}
	public void setCheckOutBy(String checkOutBy) {
		this.checkOutBy = checkOutBy;
	}
	public Date getCheckOutDate() {
		return checkOutDate;
	}
	public void setCheckOutDate(Date checkOutDate) {
		this.checkOutDate = checkOutDate;
	}
	public Date getCheckOutTime() {
		return checkOutTime;
	}
	public void setCheckOutTime(Date checkOutTime) {
		this.checkOutTime = checkOutTime;
	}
	public Double getDiscount() {
		return discount;
	}
	public void setDiscount(Double discount) {
		this.discount = discount;
	}
	public Double getDiscountInPercentage() {
		return discountInPercentage;
	}
	public void setDiscountInPercentage(Double discountInPercentage) {
		this.discountInPercentage = discountInPercentage;
	}
	
}