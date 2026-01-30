package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterDrugCategoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCampLocationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer campId;
	private String campCode;
	private String campDescription;
	private Date   generatedDate;
	private String generatedBy;
	private Date   updatedDate;
	private String updatedBy;
	

	public Integer getCampId() {
		return campId;
	}
	public void setCampId(Integer campId) {
		this.campId = campId;
	}
	public String getCampCode() {
		return campCode;
	}
	public void setCampCode(String campCode) {
		this.campCode = campCode;
	}
	public String getCampDescription() {
		return campDescription;
	}
	public void setCampDescription(String campDescription) {
		this.campDescription = campDescription;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	
}