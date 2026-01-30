package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class AssignAttributeToNotesTbl extends ActionForm{
	
	private Integer assignId;
	private MasterAttributeTbl masterAttributeTbl;
	private MasterTemplateTbl masterTemplateTbl;
	private String generatedBy;
	private Date generatedDate;
	
	public Integer getAssignId() {
		return assignId;
	}
	public void setAssignId(Integer assignId) {
		this.assignId = assignId;
	}
	public MasterAttributeTbl getMasterAttributeTbl() {
		return masterAttributeTbl;
	}
	public void setMasterAttributeTbl(MasterAttributeTbl masterAttributeTbl) {
		this.masterAttributeTbl = masterAttributeTbl;
	}
	public MasterTemplateTbl getMasterTemplateTbl() {
		return masterTemplateTbl;
	}
	public void setMasterTemplateTbl(MasterTemplateTbl masterTemplateTbl) {
		this.masterTemplateTbl = masterTemplateTbl;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

}
