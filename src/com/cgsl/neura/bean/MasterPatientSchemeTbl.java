package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterPatientSchemeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPatientSchemeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer patientSchemeId;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterSchemeTbl masterSchemeTbl;
	private Integer cardNo;
	private Date validityFrom;
	private Date validityTo;

	// Constructors

	/** default constructor */
	public MasterPatientSchemeTbl() {
	}

	/** minimal constructor */
	public MasterPatientSchemeTbl(Integer patientSchemeId) {
		this.patientSchemeId = patientSchemeId;
	}

	/** full constructor */
	public MasterPatientSchemeTbl(Integer patientSchemeId,PatientDetailsTbl patientDetailsTbl,
			MasterSchemeTbl masterSchemeTbl, Integer cardNo, Date validityFrom,
			Date validityTo) {
		this.patientSchemeId = patientSchemeId;
		this.patientDetailsTbl= patientDetailsTbl;
		this.masterSchemeTbl = masterSchemeTbl;
		this.cardNo = cardNo;
		this.validityFrom = validityFrom;
		this.validityTo = validityTo;
	}

	// Property accessors

	public Integer getPatientSchemeId() {
		return this.patientSchemeId;
	}

	public void setPatientSchemeId(Integer patientSchemeId) {
		this.patientSchemeId = patientSchemeId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	
	public MasterSchemeTbl getMasterSchemeTbl() {
		return this.masterSchemeTbl;
	}

	public void setMasterSchemeTbl(MasterSchemeTbl masterSchemeTbl) {
		this.masterSchemeTbl = masterSchemeTbl;
	}

	public Integer getCardNo() {
		return this.cardNo;
	}

	public void setCardNo(Integer cardNo) {
		this.cardNo = cardNo;
	}

	public Date getValidityFrom() {
		return this.validityFrom;
	}

	public void setValidityFrom(Date validityFrom) {
		this.validityFrom = validityFrom;
	}

	public Date getValidityTo() {
		return this.validityTo;
	}

	public void setValidityTo(Date validityTo) {
		this.validityTo = validityTo;
	}

}