package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class PatientCategoryChangeReportTbl extends ActionForm implements
		java.io.Serializable {

	private Integer patientCategoryChangeId;
	private String fromCategory;
	private String toCategory;
	private String patientName;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private PatientDetailsTbl patientDetailsTbl;
	private String aliasName;

	public Integer getPatientCategoryChangeId() {
		return patientCategoryChangeId;
	}

	public void setPatientCategoryChangeId(Integer patientCategoryChangeId) {
		this.patientCategoryChangeId = patientCategoryChangeId;
	}

	
	
	public String getFromCategory() {
		return fromCategory;
	}

	public void setFromCategory(String fromCategory) {
		this.fromCategory = fromCategory;
	}

	public String getToCategory() {
		return toCategory;
	}

	public void setToCategory(String toCategory) {
		this.toCategory = toCategory;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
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

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getAliasName() {
		return aliasName;
	}

	public void setAliasName(String aliasName) {
		this.aliasName = aliasName;
	}

}
