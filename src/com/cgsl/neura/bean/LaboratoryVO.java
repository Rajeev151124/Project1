
package com.cgsl.neura.bean;

import java.io.Serializable;

import org.apache.struts.action.ActionForm;

public class LaboratoryVO extends ActionForm implements Serializable{
	private String patientId="";
	private String patientName;
	private String episodeId;
	private String orderId;
	private String age;
	private String gender;
	private String containerID;
	private String containerName;
	private String barcodeId;
	private String volume;
	private String units;
	private String colourOfContainer;
	//
	private String serviceRenderID;
	private String parameterID;
	private String collectedDateAndTime;
	private String panelID;
	private String groupID;
	private String testID;
	private String serviceName;
	private String outSournce;
	private String vendorDesc;
	private String vendorId;
	private String acknowledge;
	private String rank;
	//Extra properties
	private String priority;
	
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getEpisodeId() {
		return episodeId;
	}
	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getContainerID() {
		return containerID;
	}
	public void setContainerID(String containerID) {
		this.containerID = containerID;
	}
	public String getContainerName() {
		return containerName;
	}
	public void setContainerName(String containerName) {
		this.containerName = containerName;
	}
	public String getBarcodeId() {
		return barcodeId;
	}
	public void setBarcodeId(String barcodeId) {
		this.barcodeId = barcodeId;
	}
	public String getVolume() {
		return volume;
	}
	public void setVolume(String volume) {
		this.volume = volume;
	}
	public String getUnits() {
		return units;
	}
	public void setUnits(String units) {
		this.units = units;
	}
	public String getServiceRenderID() {
		return serviceRenderID;
	}
	public void setServiceRenderID(String serviceRenderID) {
		this.serviceRenderID = serviceRenderID;
	}
	public String getTestID() {
		return testID;
	}
	public void setTestID(String testID) {
		this.testID = testID;
	}
	public String getParameterID() {
		return parameterID;
	}
	public void setParameterID(String parameterID) {
		this.parameterID = parameterID;
	}
	public String getCollectedDateAndTime() {
		return collectedDateAndTime;
	}
	public void setCollectedDateAndTime(String collectedDateAndTime) {
		this.collectedDateAndTime = collectedDateAndTime;
	}
	public String getPanelID() {
		return panelID;
	}
	public void setPanelID(String panelID) {
		this.panelID = panelID;
	}
	public String getGroupID() {
		return groupID;
	}
	public void setGroupID(String groupID) {
		this.groupID = groupID;
	}
	public String getPriority() {
		return priority;
	}
	public void setPriority(String priority) {
		this.priority = priority;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public String getOutSournce() {
		return outSournce;
	}
	public void setOutSournce(String outSournce) {
		this.outSournce = outSournce;
	}
	public String getVendorDesc() {
		return vendorDesc;
	}
	public void setVendorDesc(String vendorDesc) {
		this.vendorDesc = vendorDesc;
	}
	public String getVendorId() {
		return vendorId;
	}
	public void setVendorId(String vendorId) {
		this.vendorId = vendorId;
	}
	public String getAcknowledge() {
		return acknowledge;
	}
	public void setAcknowledge(String acknowledge) {
		this.acknowledge = acknowledge;
	}
	public String getColourOfContainer() {
		return colourOfContainer;
	}
	public void setColourOfContainer(String colourOfContainer) {
		this.colourOfContainer = colourOfContainer;
	}
	public String getRank() {
		return rank;
	}
	public void setRank(String rank) {
		this.rank = rank;
	}
	
}