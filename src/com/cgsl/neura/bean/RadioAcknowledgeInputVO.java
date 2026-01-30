/*
 * Created on Oct 8, 2008
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.cgsl.neura.bean;


import org.apache.struts.action.ActionForm;
public class RadioAcknowledgeInputVO extends ActionForm {
	
	private String patientID="";
	private String dateFrom="";
	private String dateTo="";
	private String testTypeID="";
	private String testNameID="";
	private String testName="";
	private String status="";
	private String episodeType="";
	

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
	public String getPatientID() {
		return patientID;
	}

	/**
	 * @return
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * @return
	 */
	public String getTestNameID() {
		return testNameID;
	}

	/**
	 * @return
	 */
	public String getTestTypeID() {
		return testTypeID;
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
	public void setPatientID(String string) {
		patientID = string;
	}

	/**
	 * @param string
	 */
	public void setStatus(String string) {
		status = string;
	}

	/**
	 * @param string
	 */
	public void setTestNameID(String string) {
		testNameID = string;
	}

	/**
	 * @param string
	 */
	public void setTestTypeID(String string) {
		testTypeID = string;
	}

	/**
	 * @return
	 */
	public String getTestName() {
		return testName;
	}

	/**
	 * @param string
	 */
	public void setTestName(String string) {
		testName = string;
	}

	/**
	 * @return
	 */
	public String getEpisodeType() {
		return episodeType;
	}

	/**
	 * @param string
	 */
	public void setEpisodeType(String string) {
		episodeType = string;
	}

}