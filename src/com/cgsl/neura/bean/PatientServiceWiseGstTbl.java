package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterFloorTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientServiceWiseGstTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer patSerWiseGstId;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private double cgstPercentage;
	private double sgstPercentage;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDatetime;
	
	public Integer getPatSerWiseGstId() {
		return patSerWiseGstId;
	}
	public void setPatSerWiseGstId(Integer patSerWiseGstId) {
		this.patSerWiseGstId = patSerWiseGstId;
	}
	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return episodeServiceRenderedTbl;
	}
	public void setEpisodeServiceRenderedTbl(EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}
	public double getCgstPercentage() {
		return cgstPercentage;
	}
	public void setCgstPercentage(double cgstPercentage) {
		this.cgstPercentage = cgstPercentage;
	}
	public double getSgstPercentage() {
		return sgstPercentage;
	}
	public void setSgstPercentage(double sgstPercentage) {
		this.sgstPercentage = sgstPercentage;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public Date getUpdatedDatetime() {
		return updatedDatetime;
	}
	public void setUpdatedDatetime(Date updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}


}