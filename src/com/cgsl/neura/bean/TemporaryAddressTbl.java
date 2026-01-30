package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * TemporaryAddressTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class TemporaryAddressTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer temporaryAddressId;
	private MasterStateTbl masterStateTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterCountryTbl masterCountryTbl;
	private String tempHsno;
	private String tempStreet;
	private String tempCity;
	private String tempPincode;
	private String tempPhone;

	// Constructors

	/** default constructor */
	public TemporaryAddressTbl() {
	}

	/** minimal constructor */
	public TemporaryAddressTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	/** full constructor */
	public TemporaryAddressTbl(MasterStateTbl masterStateTbl,
			PatientDetailsTbl patientDetailsTbl,
			MasterCountryTbl masterCountryTbl, String tempHsno,
			String tempStreet, String tempCity, String tempPincode,
			String tempPhone) {
		this.masterStateTbl = masterStateTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.masterCountryTbl = masterCountryTbl;
		this.tempHsno = tempHsno;
		this.tempStreet = tempStreet;
		this.tempCity = tempCity;
		this.tempPincode = tempPincode;
		this.tempPhone = tempPhone;
	}

	// Property accessors

	public Integer getTemporaryAddressId() {
		return this.temporaryAddressId;
	}

	public void setTemporaryAddressId(Integer temporaryAddressId) {
		this.temporaryAddressId = temporaryAddressId;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return this.masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}

	public String getTempHsno() {
		return this.tempHsno;
	}

	public void setTempHsno(String tempHsno) {
		this.tempHsno = tempHsno;
	}

	public String getTempStreet() {
		return this.tempStreet;
	}

	public void setTempStreet(String tempStreet) {
		this.tempStreet = tempStreet;
	}

	public String getTempCity() {
		return this.tempCity;
	}

	public void setTempCity(String tempCity) {
		this.tempCity = tempCity;
	}

	public String getTempPincode() {
		return this.tempPincode;
	}

	public void setTempPincode(String tempPincode) {
		this.tempPincode = tempPincode;
	}

	public String getTempPhone() {
		return this.tempPhone;
	}

	public void setTempPhone(String tempPhone) {
		this.tempPhone = tempPhone;
	}

}