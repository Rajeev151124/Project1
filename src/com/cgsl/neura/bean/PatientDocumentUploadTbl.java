package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PatientDocumentUploadTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientDocumentUploadTbl implements java.io.Serializable {

	// Fields

	private Integer patientDocumentUploadId;
	private MasterIdCardTbl masterIdCardTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String documentNumber;
	private byte[] image;
	private Date expiryDate;
	private Date issueDate;
	private Integer durationOfStay; 
	private Date generatedDate;
	private String generatedBy;
	private String imageType;

	// Constructors

	/** default constructor */
	public PatientDocumentUploadTbl() {
	}

	/** minimal constructor */
	public PatientDocumentUploadTbl(Integer patientDocumentUploadId) {
		this.patientDocumentUploadId = patientDocumentUploadId;
	}

	/** full constructor */
	public PatientDocumentUploadTbl(Integer patientDocumentUploadId,
			MasterIdCardTbl masterIdCardTbl,
			PatientDetailsTbl patientDetailsTbl, String documentNumber,
			Date expiryDate, Date issueDate,Integer durationOfStay, Date generatedDate,
			String generatedBy) {
		this.patientDocumentUploadId = patientDocumentUploadId;
		this.masterIdCardTbl = masterIdCardTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.documentNumber = documentNumber;
		this.expiryDate = expiryDate;
		this.issueDate = issueDate;
		this.durationOfStay=durationOfStay;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
	}

	// Property accessors

	public Integer getPatientDocumentUploadId() {
		return this.patientDocumentUploadId;
	}

	public void setPatientDocumentUploadId(Integer patientDocumentUploadId) {
		this.patientDocumentUploadId = patientDocumentUploadId;
	}

	public MasterIdCardTbl getMasterIdCardTbl() {
		return this.masterIdCardTbl;
	}

	public void setMasterIdCardTbl(MasterIdCardTbl masterIdCardTbl) {
		this.masterIdCardTbl = masterIdCardTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getDocumentNumber() {
		return this.documentNumber;
	}

	public void setDocumentNumber(String documentNumber) {
		this.documentNumber = documentNumber;
	}

	public Date getExpiryDate() {
		return this.expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public Date getIssueDate() {
		return this.issueDate;
	}

	public void setIssueDate(Date issueDate) {
		this.issueDate = issueDate;
	}
	
	

	public Integer getDurationOfStay() {
		return durationOfStay;
	}

	public void setDurationOfStay(Integer durationOfStay) {
		this.durationOfStay = durationOfStay;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public byte[] getImage() {
		return image;
	}

	public void setImage(byte[] image) {
		this.image = image;
	}

	public String getImageType() {
		return imageType;
	}

	public void setImageType(String imageType) {
		this.imageType = imageType;
	}

}