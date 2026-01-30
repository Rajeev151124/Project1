package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatientRightBreastTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organRightBreastId;	
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private Integer normal;	
	private Integer lump;	
	private Integer nippleDischarge;	
	private Integer pain;	
	private Integer cyclical;
	private String ncDuration;
	private String ncUom;
	private String ncRemarks;
	private Integer regionalNodes;

	private Date generatedTime;
	private String generatedBy;
	private String updatedBy;
	private Date updatedTime;
	
	public Integer getOrganRightBreastId() {
		return organRightBreastId;
	}
	public void setOrganRightBreastId(Integer organRightBreastId) {
		this.organRightBreastId = organRightBreastId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public PatientInitialAssesmentTbl getPatientInitialAssesmentTbl() {
		return patientInitialAssesmentTbl;
	}
	public void setPatientInitialAssesmentTbl(
			PatientInitialAssesmentTbl patientInitialAssesmentTbl) {
		this.patientInitialAssesmentTbl = patientInitialAssesmentTbl;
	}
	public Integer getNormal() {
		return normal;
	}
	public void setNormal(Integer normal) {
		this.normal = normal;
	}
	public Integer getLump() {
		return lump;
	}
	public void setLump(Integer lump) {
		this.lump = lump;
	}
	public Integer getNippleDischarge() {
		return nippleDischarge;
	}
	public void setNippleDischarge(Integer nippleDischarge) {
		this.nippleDischarge = nippleDischarge;
	}
	public Integer getPain() {
		return pain;
	}
	public void setPain(Integer pain) {
		this.pain = pain;
	}
	public Integer getCyclical() {
		return cyclical;
	}
	public void setCyclical(Integer cyclical) {
		this.cyclical = cyclical;
	}
	public String getNcDuration() {
		return ncDuration;
	}
	public void setNcDuration(String ncDuration) {
		this.ncDuration = ncDuration;
	}
	public String getNcUom() {
		return ncUom;
	}
	public void setNcUom(String ncUom) {
		this.ncUom = ncUom;
	}
	public String getNcRemarks() {
		return ncRemarks;
	}
	public void setNcRemarks(String ncRemarks) {
		this.ncRemarks = ncRemarks;
	}
	public Integer getRegionalNodes() {
		return regionalNodes;
	}
	public void setRegionalNodes(Integer regionalNodes) {
		this.regionalNodes = regionalNodes;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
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
	public Date getUpdatedTime() {
		return updatedTime;
	}
	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}
	
	
	
	
	
	
}
	
	
	
	
	
	
