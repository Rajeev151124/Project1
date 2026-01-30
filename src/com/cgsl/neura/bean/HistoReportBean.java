package com.cgsl.neura.bean;

import java.io.Serializable;

public class HistoReportBean implements Serializable {

	private String patientName;
	private String patientID;
	private String episodeID;
	private String orderID;
	private String serivceName;
	private String sampleAckDateTime;
	private String barcodeDateTime;
	private String barcodeNo;
	//private ArrayList<Object[]> barcodeAndDate;
	private String frozen;
	private String processing; 
	private String embeddingCuttingStaging;
	private String submission;
	private String pathologist;
	private String reSubmission;
	private String rePathologist;//high 
	private String reportForTyping;
	
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getPatientID() {
		return patientID;
	}
	public void setPatientID(String patientID) {
		this.patientID = patientID;
	}
	public String getEpisodeID() {
		return episodeID;
	}
	public void setEpisodeID(String episodeID) {
		this.episodeID = episodeID;
	}
	public String getOrderID() {
		return orderID;
	}
	public void setOrderID(String orderID) {
		this.orderID = orderID;
	}
	public String getSerivceName() {
		return serivceName;
	}
	public void setSerivceName(String serivceName) {
		this.serivceName = serivceName;
	}
	public String getSampleAckDateTime() {
		return sampleAckDateTime;
	}
	public void setSampleAckDateTime(String sampleAckDateTime) {
		this.sampleAckDateTime = sampleAckDateTime;
	}
	public String getFrozen() {
		return frozen;
	}
	public void setFrozen(String frozen) {
		this.frozen = frozen;
	}
	public String getProcessing() {
		return processing;
	}
	public void setProcessing(String processing) {
		this.processing = processing;
	}
	public String getEmbeddingCuttingStaging() {
		return embeddingCuttingStaging;
	}
	public void setEmbeddingCuttingStaging(String embeddingCuttingStaging) {
		this.embeddingCuttingStaging = embeddingCuttingStaging;
	}
	public String getSubmission() {
		return submission;
	}
	public void setSubmission(String submission) {
		this.submission = submission;
	}
	public String getPathologist() {
		return pathologist;
	}
	public void setPathologist(String pathologist) {
		this.pathologist = pathologist;
	}
	public String getReSubmission() {
		return reSubmission;
	}
	public void setReSubmission(String reSubmission) {
		this.reSubmission = reSubmission;
	}
	public String getRePathologist() {
		return rePathologist;
	}
	public void setRePathologist(String rePathologist) {
		this.rePathologist = rePathologist;
	}
	public String getReportForTyping() {
		return reportForTyping;
	}
	public void setReportForTyping(String reportForTyping) {
		this.reportForTyping = reportForTyping;
	}
	public String getBarcodeDateTime() {
		return barcodeDateTime;
	}
	public void setBarcodeDateTime(String barcodeDateTime) {
		this.barcodeDateTime = barcodeDateTime;
	}
	public String getBarcodeNo() {
		return barcodeNo;
	}
	public void setBarcodeNo(String barcodeNo) {
		this.barcodeNo = barcodeNo;
	}
	
	
	
	
	
}
