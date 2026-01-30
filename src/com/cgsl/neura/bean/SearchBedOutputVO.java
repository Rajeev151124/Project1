package com.cgsl.neura.bean;

import java.util.Date;

public class SearchBedOutputVO {
	
	private String patientID;
	private String patientName;
	private String gender;
	private String patientCategory;
	private Date date;
	private String bedID;
	private String bedName;
	private String bedStatus;	
	private int reasonID;
		

	/**
	 * @return
	 */
	public String getBedID() {
		return bedID;
	}

	/**
	 * @return
	 */
	public String getBedName() {
		return bedName;
	}

	/**
	 * @return
	 */
	public String getBedStatus() {
		return bedStatus;
	}

	/**
	 * @return
	 */
	public Date getDate() {
		return date;
	}

	/**
	 * @return
	 */
	public String getGender() {
		return gender;
	}

	/**
	 * @return
	 */
	public String getPatientCategory() {
		return patientCategory;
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
	public String getPatientName() {
		return patientName;
	}

	/**
	 * @return
	 */
	public int getReasonID() {
		return reasonID;
	}

	/**
	 * @param string
	 */
	public void setBedID(String string) {
		bedID = string;
	}

	/**
	 * @param string
	 */
	public void setBedName(String string) {
		bedName = string;
	}

	/**
	 * @param string
	 */
	public void setBedStatus(String string) {
		bedStatus = string;
	}

	/**
	 * @param date
	 */
	public void setDate(Date date) {
		this.date = date;
	}

	/**
	 * @param string
	 */
	public void setGender(String string) {
		gender = string;
	}

	/**
	 * @param string
	 */
	public void setPatientCategory(String string) {
		patientCategory = string;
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
	public void setPatientName(String string) {
		patientName = string;
	}

	/**
	 * @param i
	 */
	public void setReasonID(int i) {
		reasonID = i;
	}

}
