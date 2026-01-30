package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * DiscountServiceDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class RtDiscountServiceDetailsTbl extends ActionForm implements java.io.Serializable {

	private static final long serialVersionUID = -3257521906794447597L;
	private Long rtdiscountserviceid;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private DiscountHeaderTbl discountHeaderTbl;
	private Double discountAmount;
	private Double discountPercentage;
	private String discountOn;
	private Double DietBillAmount;  
	private Double BillAmount;
	private String age;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private String remarks;
	private String generatedBy;
	private Date generatedDate;
	
	
	
	public Long getRtdiscountserviceid() {
		return rtdiscountserviceid;
	}
	public void setRtdiscountserviceid(Long rtdiscountserviceid) {
		this.rtdiscountserviceid = rtdiscountserviceid;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}
	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
	public DiscountHeaderTbl getDiscountHeaderTbl() {
		return discountHeaderTbl;
	}
	public void setDiscountHeaderTbl(DiscountHeaderTbl discountHeaderTbl) {
		this.discountHeaderTbl = discountHeaderTbl;
	}
	public Double getDiscountAmount() {
		return discountAmount;
	}
	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}
	public Double getDiscountPercentage() {
		return discountPercentage;
	}
	public void setDiscountPercentage(Double discountPercentage) {
		this.discountPercentage = discountPercentage;
	}
	public String getDiscountOn() {
		return discountOn;
	}
	public void setDiscountOn(String discountOn) {
		this.discountOn = discountOn;
	}
	public Double getDietBillAmount() {
		return DietBillAmount;
	}
	public void setDietBillAmount(Double dietBillAmount) {
		DietBillAmount = dietBillAmount;
	}
	public Double getBillAmount() {
		return BillAmount;
	}
	public void setBillAmount(Double billAmount) {
		BillAmount = billAmount;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return episodeServiceRenderedTbl;
	}
	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
	
	
	
	
	
	
}