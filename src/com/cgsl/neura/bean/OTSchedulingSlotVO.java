package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class OTSchedulingSlotVO extends ActionForm {
	private String date;
	private String day;
	private String slotTime;
	private String slotDate;
	private String toTime;
	private String fromTime;
	private String patientId;
	private String episodeId;
	private String surgeonName;
	private String nurseName;
	private String technicianName;
	private String activityArea;
	private String anesthetisticName;
	private String requestedDepartment;
	private String resourceDesc;
	private String equipmentName;
	private String serviceName;
	private String empFlag;
	private String otRequestID;
	
	public String getActivityArea() {
		return activityArea;
	}

	/**
	 * @return
	 */
	public String getAnesthetisticName() {
		return anesthetisticName;
	}

	/**
	 * @return
	 */
	public String getDate() {
		return date;
	}

	/**
	 * @return
	 */
	public String getDay() {
		return day;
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
	public String getFromTime() {
		return fromTime;
	}

	/**
	 * @return
	 */
	public String getNurseName() {
		return nurseName;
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
	public String getRequestedDepartment() {
		return requestedDepartment;
	}

	/**
	 * @return
	 */
	public String getSlotDate() {
		return slotDate;
	}

	/**
	 * @return
	 */
	public String getSlotTime() {
		return slotTime;
	}

	/**
	 * @return
	 */
	public String getSurgeonName() {
		return surgeonName;
	}

	/**
	 * @return
	 */
	public String getTechnicianName() {
		return technicianName;
	}

	/**
	 * @return
	 */
	public String getToTime() {
		return toTime;
	}

	/**
	 * @param string
	 */
	public void setActivityArea(String string) {
		activityArea = string;
	}

	/**
	 * @param string
	 */
	public void setAnesthetisticName(String string) {
		anesthetisticName = string;
	}

	/**
	 * @param string
	 */
	public void setDate(String string) {
		date = string;
	}

	/**
	 * @param string
	 */
	public void setDay(String string) {
		day = string;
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
	public void setFromTime(String string) {
		fromTime = string;
	}

	/**
	 * @param string
	 */
	public void setNurseName(String string) {
		nurseName = string;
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
	public void setRequestedDepartment(String string) {
		requestedDepartment = string;
	}

	/**
	 * @param string
	 */
	public void setSlotDate(String string) {
		slotDate = string;
	}

	/**
	 * @param string
	 */
	public void setSlotTime(String string) {
		slotTime = string;
	}

	/**
	 * @param string
	 */
	public void setSurgeonName(String string) {
		surgeonName = string;
	}

	/**
	 * @param string
	 */
	public void setTechnicianName(String string) {
		technicianName = string;
	}

	/**
	 * @param string
	 */
	public void setToTime(String string) {
		toTime = string;
	}
	/**
	 * @return
	 */
	public String getResourceDesc() {
		return resourceDesc;
	}

	/**
	 * @param string
	 */
	public void setResourceDesc(String string) {
		resourceDesc = string;
	}

	/**
	 * @return
	 */
	public String getEquipmentName() {
		return equipmentName;
	}

	/**
	 * @param string
	 */
	public void setEquipmentName(String string) {
		equipmentName = string;
	}

	/**
	 * @return
	 */
	public String getServiceName() {
		return serviceName;
	}

	/**
	 * @param string
	 */
	public void setServiceName(String string) {
		serviceName = string;
	}

	/**
	 * @return
	 */
	public String getEmpFlag() {
		return empFlag;
	}

	/**
	 * @param string
	 */
	public void setEmpFlag(String string) {
		empFlag = string;
	}

	/**
	 * @return
	 */
	public String getOtRequestID() {
		return otRequestID;
	}

	/**
	 * @param string
	 */
	public void setOtRequestID(String string) {
		otRequestID = string;
	}

}
