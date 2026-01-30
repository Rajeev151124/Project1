package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterTaxTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PharmacySaleGstTbl  {

	// Fields

	private Integer pharSaleGstId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	//gst
	private MasterGstTaxTbl cgstTaxId;
	private MasterGstTaxTbl sgstTaxId;
	private MasterGstTaxTbl igstTaxId;
	private Double cgstItemAmt;
	private Double sgstItemAmt;
	private Double igstItemAmt;
	private String captureFrom;
	private Double rateWithOutGst;
	public Integer getPharSaleGstId() {
		return pharSaleGstId;
	}
	public void setPharSaleGstId(Integer pharSaleGstId) {
		this.pharSaleGstId = pharSaleGstId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public MasterGstTaxTbl getCgstTaxId() {
		return cgstTaxId;
	}
	public void setCgstTaxId(MasterGstTaxTbl cgstTaxId) {
		this.cgstTaxId = cgstTaxId;
	}
	public MasterGstTaxTbl getSgstTaxId() {
		return sgstTaxId;
	}
	public void setSgstTaxId(MasterGstTaxTbl sgstTaxId) {
		this.sgstTaxId = sgstTaxId;
	}
	public MasterGstTaxTbl getIgstTaxId() {
		return igstTaxId;
	}
	public void setIgstTaxId(MasterGstTaxTbl igstTaxId) {
		this.igstTaxId = igstTaxId;
	}
	public Double getCgstItemAmt() {
		return cgstItemAmt;
	}
	public void setCgstItemAmt(Double cgstItemAmt) {
		this.cgstItemAmt = cgstItemAmt;
	}
	public Double getSgstItemAmt() {
		return sgstItemAmt;
	}
	public void setSgstItemAmt(Double sgstItemAmt) {
		this.sgstItemAmt = sgstItemAmt;
	}
	public Double getIgstItemAmt() {
		return igstItemAmt;
	}
	public void setIgstItemAmt(Double igstItemAmt) {
		this.igstItemAmt = igstItemAmt;
	}
	public String getCaptureFrom() {
		return captureFrom;
	}
	public void setCaptureFrom(String captureFrom) {
		this.captureFrom = captureFrom;
	}
	public Double getRateWithOutGst() {
		return rateWithOutGst;
	}
	public void setRateWithOutGst(Double rateWithOutGst) {
		this.rateWithOutGst = rateWithOutGst;
	}
	


}