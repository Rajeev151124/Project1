package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class CoPayerBillTbl extends ActionForm  {
private int coPayId;
private PatientDetailsTbl patientDetailsTbl;
private EpisodeDetailsTbl episodeDetailsTbl;
private Double totAmt;
private String coPayLabel;
private Double coPayAmt;
private Double coPayPer;
private String mouLabel;
private Double mouAmt;
private Double mouPer;
private String splConLabel;
private Double splConAmt;
private Double SplConPer;
private Double organizationDueAmt;
private String diffAmtLabel;
private Double diffAmtPer;
private Double diffAmt;
private String generatedBy;
private Date generatedDt;
private Double pharmacyAmt ;
private String activeFlag;


public String getActiveFlag() {
	return activeFlag;
}
public void setActiveFlag(String activeFlag) {
	this.activeFlag = activeFlag;
}
public int getCoPayId() {
	return coPayId;
}
public void setCoPayId(int coPayId) {
	this.coPayId = coPayId;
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
public Double getTotAmt() {
	return totAmt;
}
public void setTotAmt(Double totAmt) {
	this.totAmt = totAmt;
}
public String getCoPayLabel() {
	return coPayLabel;
}
public void setCoPayLabel(String coPayLabel) {
	this.coPayLabel = coPayLabel;
}
public Double getCoPayAmt() {
	return coPayAmt;
}
public void setCoPayAmt(Double coPayAmt) {
	this.coPayAmt = coPayAmt;
}
public Double getCoPayPer() {
	return coPayPer;
}
public void setCoPayPer(Double coPayPer) {
	this.coPayPer = coPayPer;
}
public String getMouLabel() {
	return mouLabel;
}
public void setMouLabel(String mouLabel) {
	this.mouLabel = mouLabel;
}
public Double getMouAmt() {
	return mouAmt;
}
public void setMouAmt(Double mouAmt) {
	this.mouAmt = mouAmt;
}
public Double getMouPer() {
	return mouPer;
}
public void setMouPer(Double mouPer) {
	this.mouPer = mouPer;
}
public String getSplConLabel() {
	return splConLabel;
}
public void setSplConLabel(String splConLabel) {
	this.splConLabel = splConLabel;
}
public Double getSplConAmt() {
	return splConAmt;
}
public void setSplConAmt(Double splConAmt) {
	this.splConAmt = splConAmt;
}
public Double getSplConPer() {
	return SplConPer;
}
public void setSplConPer(Double splConPer) {
	SplConPer = splConPer;
}
public Double getOrganizationDueAmt() {
	return organizationDueAmt;
}
public void setOrganizationDueAmt(Double organizationDueAmt) {
	this.organizationDueAmt = organizationDueAmt;
}
public String getDiffAmtLabel() {
	return diffAmtLabel;
}
public void setDiffAmtLabel(String diffAmtLabel) {
	this.diffAmtLabel = diffAmtLabel;
}
public Double getDiffAmtPer() {
	return diffAmtPer;
}
public void setDiffAmtPer(Double diffAmtPer) {
	this.diffAmtPer = diffAmtPer;
}
public Double getDiffAmt() {
	return diffAmt;
}
public void setDiffAmt(Double diffAmt) {
	this.diffAmt = diffAmt;
}
public String getGeneratedBy() {
	return generatedBy;
}
public void setGeneratedBy(String generatedBy) {
	this.generatedBy = generatedBy;
}
public Date getGeneratedDt() {
	return generatedDt;
}
public void setGeneratedDt(Date generatedDt) {
	this.generatedDt = generatedDt;
}
public Double getPharmacyAmt() {
	return pharmacyAmt;
}
public void setPharmacyAmt(Double pharmacyAmt) {
	this.pharmacyAmt = pharmacyAmt;
}


}


