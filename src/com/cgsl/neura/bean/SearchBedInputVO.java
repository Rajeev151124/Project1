/*
 * Created on Sep 12, 2008
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class SearchBedInputVO extends ActionForm{
	
	private String bookingType;
	private String waitingID;
	private String bookingID;	
	private String selectedBookingID;
	private int lineID;
	private String patientID;
	private String fromDate="";
	private String toDate="";
	private String srcFromDate="";
	private String srcToDate="";
	private String departmentID;
	private Long doctorID;
	private String wardID;
	private String fromTransfer;
	private Integer reasonID;
	private Integer floorId;
	//private Integer zoneId;
	//Extra Field
	private Integer rateTypeId;
	private Byte checkUnAvailability;
	private Integer bedId;
	private Integer treatmentId;//For emergency bed


	/**
	 * @return
	 */
	public String getBookingID() {
		return bookingID;
	}

	/**
	 * @return
	 */
	public String getBookingType() {
		return bookingType;
	}

	/**
	 * @return
	 */
	public String getDepartmentID() {
		return departmentID;
	}

	/**
	 * @return
	 */
	public Long getDoctorID() {
		return doctorID;
	}

	/**
	 * @return
	 */
	public String getFromDate() {
		return fromDate;
	}

	/**
	 * @return
	 */
	public String getFromTransfer() {
		return fromTransfer;
	}

	/**
	 * @return
	 */
	public int getLineID() {
		return lineID;
	}

	/**
	 * @return
	 */
	public String getPatientID() {
		return patientID;
	}

	/**
	 * @return
	 */
	public String getSelectedBookingID() {
		return selectedBookingID;
	}

	/**
	 * @return
	 */
	public String getSrcFromDate() {
		return srcFromDate;
	}

	/**
	 * @return
	 */
	public String getSrcToDate() {
		return srcToDate;
	}

	/**
	 * @return
	 */
	public String getToDate() {
		return toDate;
	}

	/**
	 * @return
	 */
	public String getWaitingID() {
		return waitingID;
	}

	/**
	 * @return
	 */
	public String getWardID() {
		return wardID;
	}

	/**
	 * @param string
	 */
	public void setBookingID(String string) {
		bookingID = string;
	}

	/**
	 * @param string
	 */
	public void setBookingType(String string) {
		bookingType = string;
	}

	/**
	 * @param string
	 */
	public void setDepartmentID(String string) {
		departmentID = string;
	}

	/**
	 * @param string
	 */
	public void setFromDate(String string) {
		fromDate = string;
	}

	

	public void setDoctorID(Long doctorID) {
		this.doctorID = doctorID;
	}

	/**
	 * @param string
	 */
	public void setFromTransfer(String string) {
		fromTransfer = string;
	}

	/**
	 * @param i
	 */
	public void setLineID(int i) {
		lineID = i;
	}

	/**
	 * @param string
	 */
	public void setPatientID(String string) {
		patientID = string;
	}

	/**
	 * @param string
	 */
	public void setSelectedBookingID(String string) {
		selectedBookingID = string;
	}

	/**
	 * @param string
	 */
	public void setSrcFromDate(String string) {
		srcFromDate = string;
	}

	/**
	 * @param string
	 */
	public void setSrcToDate(String string) {
		srcToDate = string;
	}

	/**
	 * @param string
	 */
	public void setToDate(String string) {
		toDate = string;
	}

	/**
	 * @param string
	 */
	public void setWaitingID(String string) {
		waitingID = string;
	}

	/**
	 * @param string
	 */
	public void setWardID(String string) {
		wardID = string;
	}

	public Integer getReasonID() {
		return reasonID;
	}

	public void setReasonID(Integer reasonID) {
		this.reasonID = reasonID;
	}

	public Integer getFloorId() {
		return floorId;
	}

	public void setFloorId(Integer floorId) {
		this.floorId = floorId;
	}

	public Integer getRateTypeId() {
		return rateTypeId;
	}

	public void setRateTypeId(Integer rateTypeId) {
		this.rateTypeId = rateTypeId;
	}

	public Byte getCheckUnAvailability() {
		return checkUnAvailability;
	}

	public void setCheckUnAvailability(Byte checkUnAvailability) {
		this.checkUnAvailability = checkUnAvailability;
	}

	public Integer getBedId() {
		return bedId;
	}

	public void setBedId(Integer bedId) {
		this.bedId = bedId;
	}

	public Integer getTreatmentId() {
		return treatmentId;
	}

	public void setTreatmentId(Integer treatmentId) {
		this.treatmentId = treatmentId;
	}
	

}
