package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterCustomerFinTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCustomerFinTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer custId;
	private MasterStateTbl masterStateTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterCountryTbl masterCountryTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
	private String custCode;
	private String custLongDesc;
	private String custShortDesc;
	private String addressLine1;
	private String addressLine2;
	private String cityTown;
	private Integer cagId;
	private Integer zipPostal;
	private String contactPerson;
	private String mobile;
	private String phone;
	private String fax;
	private String email;
	private String chequeInFavor;
	private String impDutyNo;
	private String panNo;
	private String vatNo;

	// Constructors

	/** default constructor */
	public MasterCustomerFinTbl() {
	}

	/** minimal constructor */
	public MasterCustomerFinTbl(MasterGlAccountTbl masterGlAccountTbl,
			String custCode, String custShortDesc) {
		this.masterGlAccountTbl = masterGlAccountTbl;
		this.custCode = custCode;
		this.custShortDesc = custShortDesc;
	}

	/** full constructor */
	public MasterCustomerFinTbl(MasterStateTbl masterStateTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterCountryTbl masterCountryTbl,
			MasterGlAccountTbl masterGlAccountTbl, String custCode,
			String custLongDesc, String custShortDesc, String addressLine1,
			String addressLine2, String cityTown, Integer cagId,
			Integer zipPostal, String contactPerson, String mobile,
			String phone, String fax, String email, String chequeInFavor,
			String impDutyNo, String panNo, String vatNo) {
		this.masterStateTbl = masterStateTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterCountryTbl = masterCountryTbl;
		this.masterGlAccountTbl = masterGlAccountTbl;
		this.custCode = custCode;
		this.custLongDesc = custLongDesc;
		this.custShortDesc = custShortDesc;
		this.addressLine1 = addressLine1;
		this.addressLine2 = addressLine2;
		this.cityTown = cityTown;
		this.cagId = cagId;
		this.zipPostal = zipPostal;
		this.contactPerson = contactPerson;
		this.mobile = mobile;
		this.phone = phone;
		this.fax = fax;
		this.email = email;
		this.chequeInFavor = chequeInFavor;
		this.impDutyNo = impDutyNo;
		this.panNo = panNo;
		this.vatNo = vatNo;
	}

	// Property accessors

	public Integer getCustId() {
		return this.custId;
	}

	public void setCustId(Integer custId) {
		this.custId = custId;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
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

	public String getCustCode() {
		return this.custCode;
	}

	public void setCustCode(String custCode) {
		this.custCode = custCode;
	}

	public String getCustLongDesc() {
		return this.custLongDesc;
	}

	public void setCustLongDesc(String custLongDesc) {
		this.custLongDesc = custLongDesc;
	}

	public String getCustShortDesc() {
		return this.custShortDesc;
	}

	public void setCustShortDesc(String custShortDesc) {
		this.custShortDesc = custShortDesc;
	}

	public String getAddressLine1() {
		return this.addressLine1;
	}

	public void setAddressLine1(String addressLine1) {
		this.addressLine1 = addressLine1;
	}

	public String getAddressLine2() {
		return this.addressLine2;
	}

	public void setAddressLine2(String addressLine2) {
		this.addressLine2 = addressLine2;
	}

	public String getCityTown() {
		return this.cityTown;
	}

	public void setCityTown(String cityTown) {
		this.cityTown = cityTown;
	}

	public Integer getCagId() {
		return this.cagId;
	}

	public void setCagId(Integer cagId) {
		this.cagId = cagId;
	}

	public Integer getZipPostal() {
		return this.zipPostal;
	}

	public void setZipPostal(Integer zipPostal) {
		this.zipPostal = zipPostal;
	}

	public String getContactPerson() {
		return this.contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getMobile() {
		return this.mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getPhone() {
		return this.phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getFax() {
		return this.fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getChequeInFavor() {
		return this.chequeInFavor;
	}

	public void setChequeInFavor(String chequeInFavor) {
		this.chequeInFavor = chequeInFavor;
	}

	public String getImpDutyNo() {
		return this.impDutyNo;
	}

	public void setImpDutyNo(String impDutyNo) {
		this.impDutyNo = impDutyNo;
	}

	public String getPanNo() {
		return this.panNo;
	}

	public void setPanNo(String panNo) {
		this.panNo = panNo;
	}

	public String getVatNo() {
		return this.vatNo;
	}

	public void setVatNo(String vatNo) {
		this.vatNo = vatNo;
	}

}