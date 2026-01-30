package com.cgsl.neura.bean;

/**
 * @author sunilverma.ct
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
import org.apache.struts.action.ActionForm;
public class SaveAcknowledgeSampleVO extends ActionForm {
	private String uniqueID = "";
	private String patientID = "";
	private String patientName = "";
	private String episodeID = "";
	private String sampleID = "";
	private String labID = "";
	private String labName = "";
	private String testID = "";
	private String testName = "";
	private String dateOfCollection = "";
	private String status = "";
	private String reason = "";
	private boolean acknowledge=false;
	private boolean rejection=false;
	private boolean outsourcing=false;
	private String expected="";
	private String vendorid="";
	private String vendorName="";
	private String bomName="";
	private String type="";
	private String priority="";

	/**
	 * @return
	 */
	public boolean isAcknowledge() {
		return acknowledge;
	}

	/**
	 * @return
	 */
	public boolean isOutsourcing() {
		return outsourcing;
	}

	/**
	 * @return
	 */
	public String getReason() {
		return reason;
	}

	/**
	 * @return
	 */
	public String getUniqueID() {
		return uniqueID;
	}

	/**
	 * @param b
	 */
	public void setAcknowledge(boolean b) {
		acknowledge = b;
	}

	/**
	 * @param b
	 */
	public void setOutsourcing(boolean b) {
		outsourcing = b;
	}

	/**
	 * @param string
	 */
	public void setReason(String string) {
		reason = string;
	}

	/**
	 * @param string
	 */
	public void setUniqueID(String string) {
		uniqueID = string;
	}

	/**
	 * @return
	 */
	public String getDateOfCollection() {
		return dateOfCollection;
	}

	/**
	 * @return
	 */
	public String getEpisodeID() {
		return episodeID;
	}

	/**
	 * @return
	 */
	public String getLabID() {
		return labID;
	}

	/**
	 * @return
	 */
	public String getLabName() {
		return labName;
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
	public String getSampleID() {
		return sampleID;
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
	 * @return
	 */
	public String getTestName() {
		return testName;
	}

	/**
	 * @param string
	 */
	public void setDateOfCollection(String string) {
		dateOfCollection = string;
	}

	/**
	 * @param string
	 */
	public void setEpisodeID(String string) {
		episodeID = string;
	}

	/**
	 * @param string
	 */
	public void setLabID(String string) {
		labID = string;
	}

	/**
	 * @param string
	 */
	public void setLabName(String string) {
		labName = string;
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
	 * @param string
	 */
	public void setSampleID(String string) {
		sampleID = string;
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
	 * @param string
	 */
	public void setTestName(String string) {
		testName = string;
	}

	/**
	 * @return
	 */
	public boolean isRejection() {
		return rejection;
	}

	/**
	 * @param b
	 */
	public void setRejection(boolean b) {
		rejection = b;
	}

	/**
	 * @return
	 */
	public String getExpected() {
		return expected;
	}

	/**
	 * @param string
	 */
	public void setExpected(String string) {
		expected = string;
	}

	/**
	 * @return
	 */
	public String getVendorid() {
		return vendorid;
	}

	/**
	 * @param string
	 */
	public void setVendorid(String string) {
		vendorid = string;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public String getBomName() {
		return bomName;
	}

	public void setBomName(String bomName) {
		this.bomName = bomName;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}
	
	
}
