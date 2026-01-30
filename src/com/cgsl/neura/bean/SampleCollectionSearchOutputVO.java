package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
public class SampleCollectionSearchOutputVO extends ActionForm {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String uniqueID="";
	private String patientID = "";
	private String patientName = "";
	private String episodeID = "";
	private String sampleID = "";
	private String labID = "";
	private String labName = "";
	private String testID = "";
	private String testName = "";
	private String dateOfCollection = "";
	private String sampleType = "";
	private String sampleTypeID = "";
	private String status = "";
	//private int volume=0;
	private String volumeRequired="";
	private String containerTypeID="";
	private String containerTypeDesc="";
	private String age="";
	private String gender="";
	private String DOB="";
	private String type="";
	
	private String priority = "";
	private boolean consentTaken=false;
	private String remarks = "";
	private boolean fasting=false;
	private int fastingHours = 0;
	private String collectionSiteID = "";
	private String collectionRouteID = "";
	private String collectionMethodID = "";
	private String volumeCollected = "";
	private String time="";
	private String bomName="";
	private String testGroupName="";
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
	public String getSampleType() {
		return sampleType;
	}

	/**
	 * @return
	 */
	public String getSampleTypeID() {
		return sampleTypeID;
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
	 * @return
	 */
	public String getUniqueID() {
		return uniqueID;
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
	public void setSampleType(String string) {
		sampleType = string;
	}

	/**
	 * @param string
	 */
	public void setSampleTypeID(String string) {
		sampleTypeID = string;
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
	 * @param string
	 */
	public void setUniqueID(String string) {
		uniqueID = string;
	}

	
	/**
	 * @return
	 */
	public String getContainerTypeID() {
		return containerTypeID;
	}

	/**
	 * @param string
	 */
	public void setContainerTypeID(String string) {
		containerTypeID = string;
	}

	/**
	 * @return
	 */
	public String getContainerTypeDesc() {
		return containerTypeDesc;
	}

	/**
	 * @param string
	 */
	public void setContainerTypeDesc(String string) {
		containerTypeDesc = string;
	}

	/**
	 * @return
	 */
	public String getAge() {
		return age;
	}

	/**
	 * @return
	 */
	public String getGender() {
		return gender;
	}

	/**
	 * @param string
	 */
	public void setAge(String string) {
		age = string;
	}

	/**
	 * @param string
	 */
	public void setGender(String string) {
		gender = string;
	}

	/**
	 * @return
	 */
	public String getDOB() {
		return DOB;
	}

	/**
	 * @param string
	 */
	public void setDOB(String string) {
		DOB = string;
	}

	/**
	 * @return
	 */
	public String getCollectionMethodID() {
		return collectionMethodID;
	}

	/**
	 * @return
	 */
	public String getCollectionRouteID() {
		return collectionRouteID;
	}

	/**
	 * @return
	 */
	public String getCollectionSiteID() {
		return collectionSiteID;
	}

	/**
	 * @return
	 */
	public boolean isConsentTaken() {
		return consentTaken;
	}

	/**
	 * @return
	 */
	public boolean isFasting() {
		return fasting;
	}

	/**
	 * @return
	 */
	public int getFastingHours() {
		return fastingHours;
	}

	/**
	 * @return
	 */
	public String getPriority() {
		return priority;
	}

	/**
	 * @return
	 */
	public String getRemarks() {
		return remarks;
	}

	/**
	 * @return
	 */
	public String getVolumeCollected() {
		return volumeCollected;
	}

	/**
	 * @param string
	 */
	public void setCollectionMethodID(String string) {
		collectionMethodID = string;
	}

	/**
	 * @param string
	 */
	public void setCollectionRouteID(String string) {
		collectionRouteID = string;
	}

	/**
	 * @param string
	 */
	public void setCollectionSiteID(String string) {
		collectionSiteID = string;
	}

	/**
	 * @param b
	 */
	public void setConsentTaken(boolean b) {
		consentTaken = b;
	}

	/**
	 * @param b
	 */
	public void setFasting(boolean b) {
		fasting = b;
	}

	/**
	 * @param i
	 */
	public void setFastingHours(int i) {
		fastingHours = i;
	}

	/**
	 * @param string
	 */
	public void setPriority(String string) {
		priority = string;
	}

	/**
	 * @param string
	 */
	public void setRemarks(String string) {
		remarks = string;
	}

	/**
	 * @param string
	 */
	public void setVolumeCollected(String string) {
		volumeCollected = string;
	}

	/**
	 * @return
	 */
	public String getTime() {
		return time;
	}

	/**
	 * @param string
	 */
	public void setTime(String string) {
		time = string;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getVolumeRequired() {
		return volumeRequired;
	}

	public void setVolumeRequired(String volumeRequired) {
		this.volumeRequired = volumeRequired;
	}

	public String getBomName() {
		return bomName;
	}

	public void setBomName(String bomName) {
		this.bomName = bomName;
	}

	public String getTestGroupName() {
		return testGroupName;
	}

	public void setTestGroupName(String testGroupName) {
		this.testGroupName = testGroupName;
	}
	
	
	
}
