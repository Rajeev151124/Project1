package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class CancelBedInputVO extends ActionForm{
	
	private String cancelId;
	private String waitingId;
	private String bookingId;
	private String patientId;
	private String dateFrom="";
	private String dateTo="";
	private String doctor="";
	private String roomType="";
	private String department="";
	private String episodeId;
	private String bedId;
	private String wardId;
	private String reasonForCancel="";
	private String bookingType="";
	private String deptName="";
	private String docName="";
	private String wardName="";
	private String bedName="";
	private String patName="";
	private String gender="";


	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public String getDocName() {
		return docName;
	}

	public void setDocName(String docName) {
		this.docName = docName;
	}

	public String getWardName() {
		return wardName;
	}

	public void setWardName(String wardName) {
		this.wardName = wardName;
	}

	public String getBedName() {
		return bedName;
	}

	public void setBedName(String bedName) {
		this.bedName = bedName;
	}

	public String getPatName() {
		return patName;
	}

	public void setPatName(String patName) {
		this.patName = patName;
	}

	/**
	 * @return
	 */
	public String getBedId() {
		return bedId;
	}

	/**
	 * @return
	 */
	public String getBookingId() {
		return bookingId;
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
	public String getCancelId() {
		return cancelId;
	}

	/**
	 * @return
	 */
	public String getDateFrom() {
		return dateFrom;
	}

	/**
	 * @return
	 */
	public String getDateTo() {
		return dateTo;
	}

	/**
	 * @return
	 */
	public String getDepartment() {
		return department;
	}

	/**
	 * @return
	 */
	public String getDoctor() {
		return doctor;
	}

	/**
	 * @return
	 */
	public String getEpisodeId() {
		return episodeId;
	}

	/**
	 * @return
	 */
	public String getPatientId() {
		return patientId;
	}

	/**
	 * @return
	 */
	public String getReasonForCancel() {
		return reasonForCancel;
	}

	/**
	 * @return
	 */
	public String getRoomType() {
		return roomType;
	}

	/**
	 * @return
	 */
	public String getWaitingId() {
		return waitingId;
	}

	/**
	 * @return
	 */
	public String getWardId() {
		return wardId;
	}

	/**
	 * @param string
	 */
	public void setBedId(String string) {
		bedId = string;
	}

	/**
	 * @param string
	 */
	public void setBookingId(String string) {
		bookingId = string;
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
	public void setCancelId(String string) {
		cancelId = string;
	}

	/**
	 * @param string
	 */
	public void setDateFrom(String string) {
		dateFrom = string;
	}

	/**
	 * @param string
	 */
	public void setDateTo(String string) {
		dateTo = string;
	}

	/**
	 * @param string
	 */
	public void setDepartment(String string) {
		department = string;
	}

	/**
	 * @param string
	 */
	public void setDoctor(String string) {
		doctor = string;
	}

	/**
	 * @param string
	 */
	public void setEpisodeId(String string) {
		episodeId = string;
	}

	/**
	 * @param string
	 */
	public void setPatientId(String string) {
		patientId = string;
	}

	/**
	 * @param string
	 */
	public void setReasonForCancel(String string) {
		reasonForCancel = string;
	}

	/**
	 * @param string
	 */
	public void setRoomType(String string) {
		roomType = string;
	}

	/**
	 * @param string
	 */
	public void setWaitingId(String string) {
		waitingId = string;
	}

	/**
	 * @param string
	 */
	public void setWardId(String string) {
		wardId = string;
	}

}