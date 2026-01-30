package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * AtidhiRefundDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class AtidhiRefundDetailsTbl extends ActionForm {

	// Fields

	private Integer atidhiRefundId;
	private AtidhiPaymentDetailsTbl atidhiPaymentDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private AtidhiDetailsTbl atidhiDetailsTbl;
	private Double totalRefundAmount;
	private String generatedBy;
	private Date generatedDate;
	private Short isMultipleRefund;
	private Date generatedTime;
	private Set atidhiMultiModeRefundDetailsTbls = new HashSet(0);

	// Property accessors
	public Integer getAtidhiRefundId() {
		return atidhiRefundId;
	}

	public void setAtidhiRefundId(Integer atidhiRefundId) {
		this.atidhiRefundId = atidhiRefundId;
	}

	public AtidhiPaymentDetailsTbl getAtidhiPaymentDetailsTbl() {
		return this.atidhiPaymentDetailsTbl;
	}

	public void setAtidhiPaymentDetailsTbl(
			AtidhiPaymentDetailsTbl atidhiPaymentDetailsTbl) {
		this.atidhiPaymentDetailsTbl = atidhiPaymentDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public AtidhiDetailsTbl getAtidhiDetailsTbl() {
		return this.atidhiDetailsTbl;
	}

	public void setAtidhiDetailsTbl(AtidhiDetailsTbl atidhiDetailsTbl) {
		this.atidhiDetailsTbl = atidhiDetailsTbl;
	}

	public Double getTotalRefundAmount() {
		return this.totalRefundAmount;
	}

	public void setTotalRefundAmount(Double totalRefundAmount) {
		this.totalRefundAmount = totalRefundAmount;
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

	public Short getIsMultipleRefund() {
		return this.isMultipleRefund;
	}

	public void setIsMultipleRefund(Short isMultipleRefund) {
		this.isMultipleRefund = isMultipleRefund;
	}
	
	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Set getAtidhiMultiModeRefundDetailsTbls() {
		return this.atidhiMultiModeRefundDetailsTbls;
	}

	public void setAtidhiMultiModeRefundDetailsTbls(
			Set atidhiMultiModeRefundDetailsTbls) {
		this.atidhiMultiModeRefundDetailsTbls = atidhiMultiModeRefundDetailsTbls;
	}

}