package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class PatientAttributeTbl extends ActionForm {
	
	private Integer attributeId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String infective;
	private String centralLine;
	private String endotrachealTube;
	private String ventilator;
	private String foleysCatheter;
	private String bedSore;
	private String isolation;
	private String dialysis;
	private String bloodTransfusion;
	private String physicalRestraint;
	private String surgery;
	private String evd;
	private String drain;
	private String epiduralCatheter;
	private String lumbarDrain;
	private String others;
	private String chemicalRestraint;
	private String icuStay;
	private String tracheostomy;
	
	private String generatedBy;
	private Date generatedTime;
	
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl pat) {
		this.patientDetailsTbl = pat;
	}
	
	public Integer getAttributeId() {
		return attributeId;
	}
	public void setAttributeId(Integer attributeId) {
		this.attributeId = attributeId;
	}
	public String getInfective() {
		return infective;
	}
	public void setInfective(String infective) {
		this.infective = infective;
	}
	public String getCentralLine() {
		return centralLine;
	}
	public void setCentralLine(String centralLine) {
		this.centralLine = centralLine;
	}
	public String getEndotrachealTube() {
		return endotrachealTube;
	}
	public void setEndotrachealTube(String endotrachealTube) {
		this.endotrachealTube = endotrachealTube;
	}
	public String getVentilator() {
		return ventilator;
	}
	public void setVentilator(String ventilator) {
		this.ventilator = ventilator;
	}
	public String getFoleysCatheter() {
		return foleysCatheter;
	}
	public void setFoleysCatheter(String foleysCatheter) {
		this.foleysCatheter = foleysCatheter;
	}
	public String getBedSore() {
		return bedSore;
	}
	public void setBedSore(String bedSore) {
		this.bedSore = bedSore;
	}
	public String getIsolation() {
		return isolation;
	}
	public void setIsolation(String isolation) {
		this.isolation = isolation;
	}
	public String getDialysis() {
		return dialysis;
	}
	public void setDialysis(String dialysis) {
		this.dialysis = dialysis;
	}
	public String getBloodTransfusion() {
		return bloodTransfusion;
	}
	public void setBloodTransfusion(String bloodTransfusion) {
		this.bloodTransfusion = bloodTransfusion;
	}
	public String getPhysicalRestraint() {
		return physicalRestraint;
	}
	public void setPhysicalRestraint(String physicalRestraint) {
		this.physicalRestraint = physicalRestraint;
	}
	public String getSurgery() {
		return surgery;
	}
	public void setSurgery(String surgery) {
		this.surgery = surgery;
	}
	public String getEvd() {
		return evd;
	}
	public void setEvd(String evd) {
		this.evd = evd;
	}
	public String getDrain() {
		return drain;
	}
	public void setDrain(String drain) {
		this.drain = drain;
	}
	public String getEpiduralCatheter() {
		return epiduralCatheter;
	}
	public void setEpiduralCatheter(String epiduralCatheter) {
		this.epiduralCatheter = epiduralCatheter;
	}
	public String getLumbarDrain() {
		return lumbarDrain;
	}
	public void setLumbarDrain(String lumbarDrain) {
		this.lumbarDrain = lumbarDrain;
	}
	public String getOthers() {
		return others;
	}
	public void setOthers(String others) {
		this.others = others;
	}
	public String getChemicalRestraint() {
		return chemicalRestraint;
	}
	public void setChemicalRestraint(String chemicalRestraint) {
		this.chemicalRestraint = chemicalRestraint;
	}
	public String getIcuStay() {
		return icuStay;
	}
	public void setIcuStay(String icuStay) {
		this.icuStay = icuStay;
	}
	public String getTracheostomy() {
		return tracheostomy;
	}
	public void setTracheostomy(String tracheostomy) {
		this.tracheostomy = tracheostomy;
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
	
}
