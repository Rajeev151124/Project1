package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * KinAddressTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class KinAddressTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer kinAddressId;
	private MasterStateTbl masterStateTbl;
	private MasterCountryTbl masterCountryTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String nkinHsno;
	private String nkinStreet;
	private String nkinCity;
	private String nkinPincode;
	private String nkinPhone;

	// Constructors

	/** default constructor */
	public KinAddressTbl() {
	}

	/** minimal constructor */
	public KinAddressTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	/** full constructor */
	public KinAddressTbl(MasterStateTbl masterStateTbl,
			MasterCountryTbl masterCountryTbl,
			PatientDetailsTbl patientDetailsTbl, String nkinHsno,
			String nkinStreet, String nkinCity, String nkinPincode,
			String nkinPhone) {
		this.masterStateTbl = masterStateTbl;
		this.masterCountryTbl = masterCountryTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.nkinHsno = nkinHsno;
		this.nkinStreet = nkinStreet;
		this.nkinCity = nkinCity;
		this.nkinPincode = nkinPincode;
		this.nkinPhone = nkinPhone;
	}

	// Property accessors

	public Integer getKinAddressId() {
		return this.kinAddressId;
	}

	public void setKinAddressId(Integer kinAddressId) {
		this.kinAddressId = kinAddressId;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return this.masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getNkinHsno() {
		return this.nkinHsno;
	}

	public void setNkinHsno(String nkinHsno) {
		this.nkinHsno = nkinHsno;
	}

	public String getNkinStreet() {
		return this.nkinStreet;
	}

	public void setNkinStreet(String nkinStreet) {
		this.nkinStreet = nkinStreet;
	}

	public String getNkinCity() {
		return this.nkinCity;
	}

	public void setNkinCity(String nkinCity) {
		this.nkinCity = nkinCity;
	}

	public String getNkinPincode() {
		return this.nkinPincode;
	}

	public void setNkinPincode(String nkinPincode) {
		this.nkinPincode = nkinPincode;
	}

	public String getNkinPhone() {
		return this.nkinPhone;
	}

	public void setNkinPhone(String nkinPhone) {
		this.nkinPhone = nkinPhone;
	}

}