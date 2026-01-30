package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * PermanentAddressTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PermanentAddressTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer permanentAddressId;
	private MasterCountryTbl masterCountryTbl;
	private MasterStateTbl masterStateTbl;
	private MasterDistrictTbl masterDistrictTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String perHsno;
	private String perStreet;
	private String perCity;
	private String perPincode;
	private String perPhone;

	// Constructors

	/** default constructor */
	public PermanentAddressTbl() {
	}

	/** minimal constructor */
	public PermanentAddressTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	/** full constructor */
	public PermanentAddressTbl(MasterCountryTbl masterCountryTbl,
			MasterStateTbl masterStateTbl, PatientDetailsTbl patientDetailsTbl,
			String perHsno, String perStreet, String perCity,
			String perPincode, String perPhone) {
		this.masterCountryTbl = masterCountryTbl;
		this.masterStateTbl = masterStateTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.perHsno = perHsno;
		this.perStreet = perStreet;
		this.perCity = perCity;
		this.perPincode = perPincode;
		this.perPhone = perPhone;
	}

	// Property accessors

	public Integer getPermanentAddressId() {
		return this.permanentAddressId;
	}

	public void setPermanentAddressId(Integer permanentAddressId) {
		this.permanentAddressId = permanentAddressId;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return this.masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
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

	public String getPerHsno() {
		return this.perHsno;
	}

	public void setPerHsno(String perHsno) {
		this.perHsno = perHsno;
	}

	public String getPerStreet() {
		return this.perStreet;
	}

	public void setPerStreet(String perStreet) {
		this.perStreet = perStreet;
	}

	public String getPerCity() {
		return this.perCity;
	}

	public void setPerCity(String perCity) {
		this.perCity = perCity;
	}

	public String getPerPincode() {
		return this.perPincode;
	}

	public void setPerPincode(String perPincode) {
		this.perPincode = perPincode;
	}

	public String getPerPhone() {
		return this.perPhone;
	}

	public void setPerPhone(String perPhone) {
		this.perPhone = perPhone;
	}

	public MasterDistrictTbl getMasterDistrictTbl() {
		return masterDistrictTbl;
	}

	public void setMasterDistrictTbl(MasterDistrictTbl masterDistrictTbl) {
		this.masterDistrictTbl = masterDistrictTbl;
	}

}