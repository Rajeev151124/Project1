package com.cgsl.neura.bean;

import java.util.Date;

/**
 * PaymentServiceDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PaymentServiceDetailsTbl implements java.io.Serializable {

	// Fields
	private Integer lineItemNo;
	private PatientPaymentHeaderTbl patientPaymentHeaderTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private Double payAmount;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Integer confirmQuantity;

	private Double disByService;//For reports
	// Constructors

	public Integer getLineItemNo() {
		return lineItemNo;
	}

	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}

	public PatientPaymentHeaderTbl getPatientPaymentHeaderTbl() {
		return patientPaymentHeaderTbl;
	}

	public void setPatientPaymentHeaderTbl(
			PatientPaymentHeaderTbl patientPaymentHeaderTbl) {
		this.patientPaymentHeaderTbl = patientPaymentHeaderTbl;
	}

	/** default constructor */
	public PaymentServiceDetailsTbl() {
	}

	/** minimal constructor */
	
	/** full constructor */
	public PaymentServiceDetailsTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, Double payAmount,
			String generatedBy, Date generatedDate, Date generatedTime,
			Integer confirmQuantity) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.payAmount = payAmount;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.confirmQuantity = confirmQuantity;
	}

	// Property accessors

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public Double getPayAmount() {
		return this.payAmount;
	}

	public void setPayAmount(Double payAmount) {
		this.payAmount = payAmount;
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

	public Integer getConfirmQuantity() {
		return this.confirmQuantity;
	}

	public void setConfirmQuantity(Integer confirmQuantity) {
		this.confirmQuantity = confirmQuantity;
	}

	public Double getDisByService() {
		return disByService;
	}

	public void setDisByService(Double disByService) {
		this.disByService = disByService;
	}

}