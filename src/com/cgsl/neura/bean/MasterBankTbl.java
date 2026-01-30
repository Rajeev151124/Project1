package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterBankTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterBankTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer bankId;
	private MasterStateTbl masterStateTbl;
	private MasterCountryTbl masterCountryTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
	private String bankName;
	private String bankKey;
	private Integer bankAccountNo;
	private String street;
	private String city;
	private Long faxNo;
	private Long phone;
	private String email;
	private Set masterVendorTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterBankTbl() {
	}

	/** full constructor */
	public MasterBankTbl(MasterStateTbl masterStateTbl,
			MasterCountryTbl masterCountryTbl,
			MasterGlAccountTbl masterGlAccountTbl, String bankName,
			String bankKey, Integer bankAccountNo, String street, String city,
			Long faxNo, Long phone, String email, Set masterVendorTbls) {
		this.masterStateTbl = masterStateTbl;
		this.masterCountryTbl = masterCountryTbl;
		this.masterGlAccountTbl = masterGlAccountTbl;
		this.bankName = bankName;
		this.bankKey = bankKey;
		this.bankAccountNo = bankAccountNo;
		this.street = street;
		this.city = city;
		this.faxNo = faxNo;
		this.phone = phone;
		this.email = email;
		this.masterVendorTbls = masterVendorTbls;
	}

	// Property accessors

	public Integer getBankId() {
		return this.bankId;
	}

	public void setBankId(Integer bankId) {
		this.bankId = bankId;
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

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	public String getBankName() {
		return this.bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getBankKey() {
		return this.bankKey;
	}

	public void setBankKey(String bankKey) {
		this.bankKey = bankKey;
	}

	public Integer getBankAccountNo() {
		return this.bankAccountNo;
	}

	public void setBankAccountNo(Integer bankAccountNo) {
		this.bankAccountNo = bankAccountNo;
	}

	public String getStreet() {
		return this.street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getCity() {
		return this.city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Long getFaxNo() {
		return this.faxNo;
	}

	public void setFaxNo(Long faxNo) {
		this.faxNo = faxNo;
	}

	public Long getPhone() {
		return this.phone;
	}

	public void setPhone(Long phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Set getMasterVendorTbls() {
		return this.masterVendorTbls;
	}

	public void setMasterVendorTbls(Set masterVendorTbls) {
		this.masterVendorTbls = masterVendorTbls;
	}

}