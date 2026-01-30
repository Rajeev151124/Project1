package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterVaccineTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("rawtypes")
public class MasterImmunizationVaccineTbl extends ActionForm implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// Fields
	private Integer vaccineId;
	private String vaccineDesc;
	private String vaccineCode;
	private String generatedBy;
	private Date generatedDate;
	private String updatedBy;
	private Date updatedDate;
	
	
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

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdtaedDate() {
		return updtaedDate;
	}

	public void setUpdtaedDate(Date updtaedDate) {
		this.updtaedDate = updtaedDate;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	private Date updtaedDate;
	
	private Set patientImmunisationItemTbls = new HashSet(0);

	// Property accessors
	public Integer getVaccineId() {
		return this.vaccineId;
	}

	public void setVaccineId(Integer vaccineId) {
		this.vaccineId = vaccineId;
	}

	public String getVaccineDesc() {
		return this.vaccineDesc;
	}

	public void setVaccineDesc(String vaccineDesc) {
		this.vaccineDesc = vaccineDesc;
	}
	
	public String getVaccineCode() {
		return this.vaccineCode;
	}

	public void setVaccineCode(String vaccineCode) {
		this.vaccineCode = vaccineCode;
	}

	public Set getPatientImmunisationItemTbls() {
		return this.patientImmunisationItemTbls;
	}

	public void setPatientImmunisationItemTbls(Set patientImmunisationItemTbls) {
		this.patientImmunisationItemTbls = patientImmunisationItemTbls;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

}