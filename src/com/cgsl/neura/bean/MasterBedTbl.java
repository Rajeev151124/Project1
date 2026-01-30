package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterBedTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterBedTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer bedId;
	private String bedCode;
	private String bedName;
	private String currentStatus;
	private String bedStatus;
	private NursingCategoryAssgnTbl nursingCategoryTbl;
	
	//Extra Fields
	PatientDetailsTbl pat;
	EpisodeDetailsTbl episode;
	

	//new code
	
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Date generatedTime;
	// Property accessors

	private Byte saveFlag;

	public Integer getBedId() {
		return this.bedId;
	}

	public void setBedId(Integer bedId) {
		this.bedId = bedId;
	}

	public String getBedCode() {
		return this.bedCode;
	}

	public void setBedCode(String bedCode) {
		this.bedCode = bedCode;
	}

	public String getBedName() {
		return this.bedName;
	}

	public void setBedName(String bedName) {
		this.bedName = bedName;
	}

	public String getCurrentStatus() {
		return this.currentStatus;
	}

	public void setCurrentStatus(String currentStatus) {
		this.currentStatus = currentStatus;
	}
	
	public NursingCategoryAssgnTbl getNursingCategoryTbl() {
		return nursingCategoryTbl;
	}

	public void setNursingCategoryTbl(NursingCategoryAssgnTbl nursingCategoryTbl) {
		this.nursingCategoryTbl = nursingCategoryTbl;
	}

	public PatientDetailsTbl getPat() {
		return pat;
	}

	public void setPat(PatientDetailsTbl pat) {
		this.pat = pat;
	}
	public EpisodeDetailsTbl getEpisode() {
		return episode;
	}

	public void setEpisode(EpisodeDetailsTbl episode) {
		this.episode = episode;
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

	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}

	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public Byte getSaveFlag() {
		return saveFlag;
	}

	public void setSaveFlag(Byte saveFlag) {
		this.saveFlag = saveFlag;
	}
	
	public String getBedStatus() {
		return bedStatus;
	}

	public void setBedStatus(String bedStatus) {
		this.bedStatus = bedStatus;
	}


}