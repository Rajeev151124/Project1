package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterSpecimenVolSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterSpecimenVolSpTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long specimenVolSpId;
	private String specimenVolSpDesc;
	private String specimanVolSpCode;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDatetime;
	//private Set masterTestTbls = new HashSet(0);
	
	public Long getSpecimenVolSpId() {
		return specimenVolSpId;
	}
	public void setSpecimenVolSpId(Long specimenVolSpId) {
		this.specimenVolSpId = specimenVolSpId;
	}
	public String getSpecimenVolSpDesc() {
		return specimenVolSpDesc;
	}
	public void setSpecimenVolSpDesc(String specimenVolSpDesc) {
		this.specimenVolSpDesc = specimenVolSpDesc;
	}
	public String getSpecimanVolSpCode() {
		return specimanVolSpCode;
	}
	public void setSpecimanVolSpCode(String specimanVolSpCode) {
		this.specimanVolSpCode = specimanVolSpCode;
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