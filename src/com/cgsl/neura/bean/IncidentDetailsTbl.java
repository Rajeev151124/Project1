package com.cgsl.neura.bean;

import java.util.Date;


/**
 * MasterDepartmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IncidentDetailsTbl  implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// Fields

	private Integer incidentDetailsId;
	private String incidentReportedBy;
	private String personResponcible;
	private String descriptionOfIncident;
	private String precasionaryMeasuresTaken;
	private String precasionaryMeasuresTakenBy;
	private String generatedBy;
	private String updatedBy;
	private Date genDate;
	private Date upDate;
	private Date dateOfIncident;
	private Date incidentReportedDate;
	
	private MasterIncidentTypeTbl  masterIncidentTypeTbl;
	private IncidentTypeCatagoryTbl incidentTypeCatagoryTbl;
	public Integer getIncidentDetailsId() {
		return incidentDetailsId;
	}
	public void setIncidentDetailsId(Integer incidentDetailsId) {
		this.incidentDetailsId = incidentDetailsId;
	}
	public String getIncidentReportedBy() {
		return incidentReportedBy;
	}
	public void setIncidentReportedBy(String incidentReportedBy) {
		this.incidentReportedBy = incidentReportedBy;
	}
	public String getPersonResponcible() {
		return personResponcible;
	}
	public void setPersonResponcible(String personResponcible) {
		this.personResponcible = personResponcible;
	}
	public String getDescriptionOfIncident() {
		return descriptionOfIncident;
	}
	public void setDescriptionOfIncident(String descriptionOfIncident) {
		this.descriptionOfIncident = descriptionOfIncident;
	}
	public String getPrecasionaryMeasuresTaken() {
		return precasionaryMeasuresTaken;
	}
	public void setPrecasionaryMeasuresTaken(String precasionaryMeasuresTaken) {
		this.precasionaryMeasuresTaken = precasionaryMeasuresTaken;
	}
	public String getPrecasionaryMeasuresTakenBy() {
		return precasionaryMeasuresTakenBy;
	}
	public void setPrecasionaryMeasuresTakenBy(String precasionaryMeasuresTakenBy) {
		this.precasionaryMeasuresTakenBy = precasionaryMeasuresTakenBy;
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
	public Date getGenDate() {
		return genDate;
	}
	public void setGenDate(Date genDate) {
		this.genDate = genDate;
	}
	public Date getUpDate() {
		return upDate;
	}
	public void setUpDate(Date upDate) {
		this.upDate = upDate;
	}
	public Date getDateOfIncident() {
		return dateOfIncident;
	}
	public void setDateOfIncident(Date dateOfIncident) {
		this.dateOfIncident = dateOfIncident;
	}
	public Date getIncidentReportedDate() {
		return incidentReportedDate;
	}
	public void setIncidentReportedDate(Date incidentReportedDate) {
		this.incidentReportedDate = incidentReportedDate;
	}
	public MasterIncidentTypeTbl getMasterIncidentTypeTbl() {
		return masterIncidentTypeTbl;
	}
	public void setMasterIncidentTypeTbl(MasterIncidentTypeTbl masterIncidentTypeTbl) {
		this.masterIncidentTypeTbl = masterIncidentTypeTbl;
	}
	public IncidentTypeCatagoryTbl getIncidentTypeCatagoryTbl() {
		return incidentTypeCatagoryTbl;
	}
	public void setIncidentTypeCatagoryTbl(
			IncidentTypeCatagoryTbl incidentTypeCatagoryTbl) {
		this.incidentTypeCatagoryTbl = incidentTypeCatagoryTbl;
	}


}
