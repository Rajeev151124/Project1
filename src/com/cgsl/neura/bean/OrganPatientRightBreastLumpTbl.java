package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatientRightBreastLumpTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organRightBreastLumpId;	
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;
	private String lumpSize;
	private String lumpQuadrant;
	private String lumpConsistency;
	private String lumpMobility;
	private String lumpSkin;
	private String lumpNippleAreolarComplex;
	private String lumpRemarks;
	private Integer typeOfPain;
	private String generatedBy;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
	
	
	
	
	public Integer getOrganRightBreastLumpId() {
		return organRightBreastLumpId;
	}
	public void setOrganRightBreastLumpId(Integer organRightBreastLumpId) {
		this.organRightBreastLumpId = organRightBreastLumpId;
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
	public String getLumpSize() {
		return lumpSize;
	}
	public void setLumpSize(String lumpSize) {
		this.lumpSize = lumpSize;
	}
	public String getLumpQuadrant() {
		return lumpQuadrant;
	}
	public void setLumpQuadrant(String lumpQuadrant) {
		this.lumpQuadrant = lumpQuadrant;
	}
	public String getLumpConsistency() {
		return lumpConsistency;
	}
	public void setLumpConsistency(String lumpConsistency) {
		this.lumpConsistency = lumpConsistency;
	}
	public String getLumpMobility() {
		return lumpMobility;
	}
	public void setLumpMobility(String lumpMobility) {
		this.lumpMobility = lumpMobility;
	}
	public String getLumpSkin() {
		return lumpSkin;
	}
	public void setLumpSkin(String lumpSkin) {
		this.lumpSkin = lumpSkin;
	}
	public String getLumpNippleAreolarComplex() {
		return lumpNippleAreolarComplex;
	}
	public void setLumpNippleAreolarComplex(String lumpNippleAreolarComplex) {
		this.lumpNippleAreolarComplex = lumpNippleAreolarComplex;
	}
	public String getLumpRemarks() {
		return lumpRemarks;
	}
	public void setLumpRemarks(String lumpRemarks) {
		this.lumpRemarks = lumpRemarks;
	}
	public Integer getTypeOfPain() {
		return typeOfPain;
	}
	public void setTypeOfPain(Integer typeOfPain) {
		this.typeOfPain = typeOfPain;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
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