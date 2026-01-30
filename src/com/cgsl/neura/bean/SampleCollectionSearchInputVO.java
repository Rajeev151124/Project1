package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;
public class SampleCollectionSearchInputVO extends ActionForm {
	private String patientID="";
	private String dateFrom="";
	private String dateTo="";
	private String testID="";
	private String status="";
	private String episodeType = "";
	private String deptId	=	"";
	
	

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
	/*public String getLabID() {
		return labID;
	}*/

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
	public String getTestID() {
		return testID;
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
	/*public void setLabID(String string) {
		labID = string;
	}*/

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
	public void setTestID(String string) {
		testID = string;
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

	public String getDeptId() {
		return deptId;
	}

	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}
	
	

}
