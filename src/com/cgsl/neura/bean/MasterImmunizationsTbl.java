package com.cgsl.neura.bean;

import java.util.Date;

/**
 * MasterImmunizationsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterImmunizationsTbl implements java.io.Serializable {

	// Fields

	private Integer immunizationsId;
	private String immunizationsDesc;
	private Date generatedDate;
	private String generatedBy;
	private Date updatedDate;
	private String updatedBy;

	// Constructors

	/** default constructor */
	public MasterImmunizationsTbl() {
	}

	/** minimal constructor */
	public MasterImmunizationsTbl(Integer immunizationsId) {
		this.immunizationsId = immunizationsId;
	}

	/** full constructor */
	public MasterImmunizationsTbl(Integer immunizationsId,
			String immunizationsDesc, Date generatedDate, String generatedBy,
			Date updatedDate, String updatedBy) {
		this.immunizationsId = immunizationsId;
		this.immunizationsDesc = immunizationsDesc;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.updatedDate = updatedDate;
		this.updatedBy = updatedBy;
	}

	// Property accessors

	public Integer getImmunizationsId() {
		return this.immunizationsId;
	}

	public void setImmunizationsId(Integer immunizationsId) {
		this.immunizationsId = immunizationsId;
	}

	public String getImmunizationsDesc() {
		return this.immunizationsDesc;
	}

	public void setImmunizationsDesc(String immunizationsDesc) {
		this.immunizationsDesc = immunizationsDesc;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

}