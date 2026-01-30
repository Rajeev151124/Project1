package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class ClinicalGlobalImpressionTbl extends ActionForm implements Serializable{
 
	private Integer clinicalId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String severityIllness;
	private String globalImprove;	
	private String marked;
	private String moderate;
	private String minimal;
	private String unchangedWorse;
	private String total;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	public Integer getClinicalId() {
		return clinicalId;
	}
	public void setClinicalId(Integer clinicalId) {
		this.clinicalId = clinicalId;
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
	public String getSeverityIllness() {
		return severityIllness;
	}
	public void setSeverityIllness(String severityIllness) {
		this.severityIllness = severityIllness;
	}
	public String getGlobalImprove() {
		return globalImprove;
	}
	public void setGlobalImprove(String globalImprove) {
		this.globalImprove = globalImprove;
	}
	public String getMarked() {
		return marked;
	}
	public void setMarked(String marked) {
		this.marked = marked;
	}
	public String getModerate() {
		return moderate;
	}
	public void setModerate(String moderate) {
		this.moderate = moderate;
	}
	public String getMinimal() {
		return minimal;
	}
	public void setMinimal(String minimal) {
		this.minimal = minimal;
	}
	public String getUnchangedWorse() {
		return unchangedWorse;
	}
	public void setUnchangedWorse(String unchangedWorse) {
		this.unchangedWorse = unchangedWorse;
	}
	public String getTotal() {
		return total;
	}
	public void setTotal(String total) {
		this.total = total;
	}
	public String getSignOff() {
		return signOff;
	}
	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDateTime() {
		return generatedDateTime;
	}
	public void setGeneratedDateTime(Date generatedDateTime) {
		this.generatedDateTime = generatedDateTime;
	}
	
}
