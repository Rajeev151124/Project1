package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PharmacyStockIssueTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PharmacyStockIssueTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long id;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientClinicalRecordTbl patientClinicalRecordTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String customerType;
	private Double totalPrice;
	private Integer quantity;
	private Integer confirmQuantity;
	private String batchNo;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	// extra fields
	private String documentId;
	private int lineItemNo;
	private int totQuantity;
	private Date expiryDate;

	// Constructors

	/** default constructor */
	public PharmacyStockIssueTbl() {
	}

	/** full constructor */
	public PharmacyStockIssueTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			PatientClinicalRecordTbl patientClinicalRecordTbl,
			PatientDetailsTbl patientDetailsTbl, String customerType,
			Double totalPrice, Integer quantity, Integer confirmQuantity,
			String batchNo, String generatedBy,	Date generatedDate, 
			Date generatedTime) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientClinicalRecordTbl = patientClinicalRecordTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.customerType = customerType;
		this.totalPrice = totalPrice;
		this.quantity = quantity;
		this.confirmQuantity = confirmQuantity;
		this.batchNo = batchNo;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	
	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientClinicalRecordTbl getPatientClinicalRecordTbl() {
		return this.patientClinicalRecordTbl;
	}

	public void setPatientClinicalRecordTbl(
			PatientClinicalRecordTbl patientClinicalRecordTbl) {
		this.patientClinicalRecordTbl = patientClinicalRecordTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getCustomerType() {
		return this.customerType;
	}

	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}

	public Double getTotalPrice() {
		return this.totalPrice;
	}

	public void setTotalPrice(Double totalPrice) {
		this.totalPrice = totalPrice;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Integer getConfirmQuantity() {
		return this.confirmQuantity;
	}

	public void setConfirmQuantity(Integer confirmQuantity) {
		this.confirmQuantity = confirmQuantity;
	}

	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getDocumentId() {
		return documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public int getLineItemNo() {
		return lineItemNo;
	}

	public void setLineItemNo(int lineItemNo) {
		this.lineItemNo = lineItemNo;
	}

	public int getTotQuantity() {
		return totQuantity;
	}

	public void setTotQuantity(int totQuantity) {
		this.totQuantity = totQuantity;
	}

	public Date getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	
}