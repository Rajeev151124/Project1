package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PharmacyStockIssueHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PharmacyStockIssueHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields
	
	private String stockIssueId;
	private EpisodeDetailsTbl episodeDetailsTbl;

//	private MasterCustomerGroupTbl masterCustomerGroupTbl;
	private MasterPaymentModeTbl masterPaymentModeTbl;
	private PatientClinicalRecordTbl patientClinicalRecordTbl;
	private PatientDetailsTbl patientDetailsTbl;
//	private MasterPayerPlanTbl masterPayerPlanTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterStoreTbl masterStoreTbl;
	private PaymentDetailsTbl paymentDetailsTbl;
	private String customerType;
	private String prescribedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private Double totAmount;
	private Double discAmt;
	private Double disc;
	private Double vat;
	private Double recAmt;

	// Property accessors

	public String getStockIssueId() {
		return this.stockIssueId;
	}

	public void setStockIssueId(String stockIssueId) {
		this.stockIssueId = stockIssueId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

//	public MasterCustomerGroupTbl getMasterCustomerGroupTbl() {
//		return this.masterCustomerGroupTbl;
//	}
//
//	public void setMasterCustomerGroupTbl(
//			MasterCustomerGroupTbl masterCustomerGroupTbl) {
//		this.masterCustomerGroupTbl = masterCustomerGroupTbl;
//	}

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

//	public MasterPayerPlanTbl getMasterPayerPlanTbl() {
//		return this.masterPayerPlanTbl;
//	}
//
//	public void setMasterPayerPlanTbl(MasterPayerPlanTbl masterPayerPlanTbl) {
//		this.masterPayerPlanTbl = masterPayerPlanTbl;
//	}
	
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}



	public String getCustomerType() {
		return this.customerType;
	}

	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}

	public String getPrescribedBy() {
		return this.prescribedBy;
	}

	public void setPrescribedBy(String prescribedBy) {
		this.prescribedBy = prescribedBy;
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

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return masterPaymentModeTbl;
	}

	public void setMasterPaymentModeTbl(MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
	}

	public Double getTotAmount() {
		return totAmount;
	}

	public void setTotAmount(Double totAmount) {
		this.totAmount = totAmount;
	}

	public Double getDiscAmt() {
		return discAmt;
	}

	public void setDiscAmt(Double discAmt) {
		this.discAmt = discAmt;
	}

	public Double getDisc() {
		return disc;
	}

	public void setDisc(Double disc) {
		this.disc = disc;
	}

	public Double getVat() {
		return vat;
	}

	public void setVat(Double vat) {
		this.vat = vat;
	}

	public Double getRecAmt() {
		return recAmt;
	}

	public void setRecAmt(Double recAmt) {
		this.recAmt = recAmt;
	}

	public PaymentDetailsTbl getPaymentDetailsTbl() {
		return paymentDetailsTbl;
	}

	public void setPaymentDetailsTbl(PaymentDetailsTbl paymentDetailsTbl) {
		this.paymentDetailsTbl = paymentDetailsTbl;
	}
}