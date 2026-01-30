package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;



public class IpReturnDrugTbl extends ActionForm {
	
	// Fields
	private Integer ipReturnId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private PharStockIssueHeaderTbl pharStockIssueHeaderTbl;
	private String generatedBy;
	private Date generatedTime;
	private Integer returnQty;
	private Integer lineItemNo;
	private String ipAddress;
	
	public Integer getIpReturnId() {
		return ipReturnId;
	}
	public void setIpReturnId(Integer ipReturnId) {
		this.ipReturnId = ipReturnId;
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
	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return episodeServiceRenderedTbl;
	}
	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}
	public PharStockIssueHeaderTbl getPharStockIssueHeaderTbl() {
		return pharStockIssueHeaderTbl;
	}
	public void setPharStockIssueHeaderTbl(
			PharStockIssueHeaderTbl pharStockIssueHeaderTbl) {
		this.pharStockIssueHeaderTbl = pharStockIssueHeaderTbl;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public Integer getReturnQty() {
		return returnQty;
	}
	public void setReturnQty(Integer returnQty) {
		this.returnQty = returnQty;
	}
	public Integer getLineItemNo() {
		return lineItemNo;
	}
	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}
	public String getIpAddress() {
		return ipAddress;
	}
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
	
}