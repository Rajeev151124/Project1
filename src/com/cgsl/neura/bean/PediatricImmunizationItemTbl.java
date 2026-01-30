package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientImmunisationItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PediatricImmunizationItemTbl extends ActionForm implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// Fields
	private Integer itemId;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterImmunizationVaccineTbl masterImmunizationVaccineTbl;
	private EmpDetailsTbl empDetailsTbl;
	private String age;
	private Date dueOn;
	private Date givenOn;
	private String batch;
	private Integer brand;
	private String dosage;
	private String notes;
	private Integer newRowFlag;
	private String brandDesc;
	private MasterLocationTbl masterLocationTbl;
	private String updatedBy;
	
	public String getBrandDesc() {
		return brandDesc;
	}
	public void setBrandDesc(String brandDesc) {
		this.brandDesc = brandDesc;
	}
	public Integer getNewRowFlag() {
		return newRowFlag;
	}
	public void setNewRowFlag(Integer newRowFlag) {
		this.newRowFlag = newRowFlag;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	public String getDosage() {
		return dosage;
	}
	public void setDosage(String dosage) {
		this.dosage = dosage;
	}
	public Integer getItemId() {
		return itemId;
	}
	public void setItemId(Integer itemId) {
		this.itemId = itemId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public MasterImmunizationVaccineTbl getMasterImmunizationVaccineTbl() {
		return masterImmunizationVaccineTbl;
	}
	public void setMasterImmunizationVaccineTbl(MasterImmunizationVaccineTbl masterImmunizationVaccineTbl) {
		this.masterImmunizationVaccineTbl = masterImmunizationVaccineTbl;
	}
	
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public Date getDueOn() {
		return dueOn;
	}
	public void setDueOn(Date dueOn) {
		this.dueOn = dueOn;
	}
	public Date getGivenOn() {
		return givenOn;
	}
	public void setGivenOn(Date givenOn) {
		this.givenOn = givenOn;
	}
	public String getBatch() {
		return batch;
	}
	public void setBatch(String batch) {
		this.batch = batch;
	}
	public Integer getBrand() {
		return brand;
	}
	public void setBrand(Integer brand) {
		this.brand = brand;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}
	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}


}