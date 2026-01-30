package com.cgsl.neura.bean;

import java.io.Serializable;
import java.sql.Date;

public class DietReportVo   implements Serializable,Cloneable {
	private String patientName;
	private String patientId;
	private String episodeId;
	private String  bedno;
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getEpisodeId() {
		return episodeId;
	}
	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	private String docName;
	private String diagnosis;
	private String foodAllergy;
	private String dietcode;
	private String breakfast;
	private String lunch;
	private String midmor;
	private String  generatedDate;
	
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getBedno() {
		return bedno;
	}
	public void setBedno(String bedno) {
		this.bedno = bedno;
	}
	public String getDocName() {
		return docName;
	}
	public void setDocName(String docName) {
		this.docName = docName;
	}
	public String getDiagnosis() {
		return diagnosis;
	}
	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}
	public String getFoodAllergy() {
		return foodAllergy;
	}
	public void setFoodAllergy(String foodAllergy) {
		this.foodAllergy = foodAllergy;
	}
	public String getDietcode() {
		return dietcode;
	}
	public void setDietcode(String dietcode) {
		this.dietcode = dietcode;
	}
	public String getBreakfast() {
		return breakfast;
	}
	public void setBreakfast(String breakfast) {
		this.breakfast = breakfast;
	}
	public String getLunch() {
		return lunch;
	}
	public void setLunch(String lunch) {
		this.lunch = lunch;
	}
	public String getMidmor() {
		return midmor;
	}
	public void setMidmor(String midmor) {
		this.midmor = midmor;
	}
	public String getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(String generatedDate) {
		this.generatedDate = generatedDate;
	}
	
	
}
