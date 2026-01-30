package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Vector;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * LabResultMcTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class LabResultMc extends ActionForm implements java.io.Serializable {

	// Fields
	private String patientId;
	private String firstName;
	private String lastName;
	private String episodeId;
	private String serviceAlias;
	private Integer serviceRenderedId;
	private String generatedDate;
	private String status;
	private String orderId;
	private String barcodeId;
	private Long authorization;
	private Long deAuthorization;
	private String priority;
	
	
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getEpisodeId() {
		return episodeId;
	}
	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	public String getServiceAlias() {
		return serviceAlias;
	}
	public void setServiceAlias(String serviceAlias) {
		this.serviceAlias = serviceAlias;
	}
	public Integer getServiceRenderedId() {
		return serviceRenderedId;
	}
	public void setServiceRenderedId(Integer serviceRenderedId) {
		this.serviceRenderedId = serviceRenderedId;
	}
	public String getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(String generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getBarcodeId() {
		return barcodeId;
	}
	public void setBarcodeId(String barcodeId) {
		this.barcodeId = barcodeId;
	}
	public Long getAuthorization() {
		return authorization;
	}
	public void setAuthorization(Long authorization) {
		this.authorization = authorization;
	}
	public Long getDeAuthorization() {
		return deAuthorization;
	}
	public void setDeAuthorization(Long deAuthorization) {
		this.deAuthorization = deAuthorization;
	}
	public String getPriority() {
		return priority;
	}
	public void setPriority(String priority) {
		this.priority = priority;
	}
	
	
	
	
	
	
	
	

}