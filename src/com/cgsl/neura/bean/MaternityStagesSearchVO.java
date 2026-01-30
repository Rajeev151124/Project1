package com.cgsl.neura.bean;

import java.io.Serializable;

import org.apache.struts.action.ActionForm;

public class MaternityStagesSearchVO extends ActionForm implements Serializable{
	
	private String patientID="";
	private String dateFrom="";
	private String dateTo="";
	private String episodeID="";
	private String stage1ID="";
	private String stage2ID="";
	private String stage3ID="";

	public String getDateFrom() {
		return dateFrom;
	}
	public String getDateTo() {
		return dateTo;
	}
	public String getEpisodeID() {
		return episodeID;
	}
	public String getPatientID() {
		return patientID;
	}
	public String getStage1ID() {
		return stage1ID;
	}
	public String getStage2ID() {
		return stage2ID;
	}
	public String getStage3ID() {
		return stage3ID;
	}
	public void setDateFrom(String string) {
		dateFrom = string;
	}
	public void setDateTo(String string) {
		dateTo = string;
	}
	public void setEpisodeID(String string) {
		episodeID = string;
	}
	public void setPatientID(String string) {
		patientID = string;
	}
	public void setStage1ID(String string) {
		stage1ID = string;
	}

	public void setStage2ID(String string) {
		stage2ID = string;
	}

	public void setStage3ID(String string) {
		stage3ID = string;
	}

}
