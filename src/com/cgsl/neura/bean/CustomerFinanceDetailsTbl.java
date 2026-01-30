package com.cgsl.neura.bean;


/**
 * CustomerFinanceDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class CustomerFinanceDetailsTbl implements java.io.Serializable {

	// Fields

	private Long customerId;
	private MasterTitleTbl masterTitleTbl;
	private MasterPatientcategoryTbl masterPatientcategoryTbl;
	private MasterStateTbl masterStateTbl;
	private MasterLanguageTbl masterLanguageTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterCountryTbl masterCountryTbl;
	private String firstName;
	private String middleName;
	private String lastName;
	private String corrHsno;
	private String corrCity;
	private String corrPincode;
	private String mobile;
	private Long custCatGlAccId;
	private int customerGroupId;
	private int glAccountId;

	// Constructors

	/** default constructor */
	public CustomerFinanceDetailsTbl() {
	}

	/** minimal constructor */
	public CustomerFinanceDetailsTbl(Long customerId) {
		this.customerId = customerId;
	}

	
	

	// Property accessors

	public Long getCustomerId() {
		return this.customerId;
	}
	/** full constructor */
	public CustomerFinanceDetailsTbl(Long customerId,
			MasterTitleTbl masterTitleTbl,
			MasterPatientcategoryTbl masterPatientcategoryTbl,
			MasterStateTbl masterStateTbl, MasterLanguageTbl masterLanguageTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterCountryTbl masterCountryTbl, String firstName,
			String middleName, String lastName, String corrHsno,
			String corrCity, String corrPincode, String mobile,
			Long custCatGlAccId, int customerGroupId, int glAccountId) {
		super();
		this.customerId = customerId;
		this.masterTitleTbl = masterTitleTbl;
		this.masterPatientcategoryTbl = masterPatientcategoryTbl;
		this.masterStateTbl = masterStateTbl;
		this.masterLanguageTbl = masterLanguageTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterCountryTbl = masterCountryTbl;
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.corrHsno = corrHsno;
		this.corrCity = corrCity;
		this.corrPincode = corrPincode;
		this.mobile = mobile;
		this.custCatGlAccId = custCatGlAccId;
		this.customerGroupId = customerGroupId;
		this.glAccountId = glAccountId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public MasterTitleTbl getMasterTitleTbl() {
		return this.masterTitleTbl;
	}

	public void setMasterTitleTbl(MasterTitleTbl masterTitleTbl) {
		this.masterTitleTbl = masterTitleTbl;
	}

	public MasterPatientcategoryTbl getMasterPatientcategoryTbl() {
		return this.masterPatientcategoryTbl;
	}

	public void setMasterPatientcategoryTbl(
			MasterPatientcategoryTbl masterPatientcategoryTbl) {
		this.masterPatientcategoryTbl = masterPatientcategoryTbl;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public MasterLanguageTbl getMasterLanguageTbl() {
		return this.masterLanguageTbl;
	}

	public void setMasterLanguageTbl(MasterLanguageTbl masterLanguageTbl) {
		this.masterLanguageTbl = masterLanguageTbl;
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

	public String getFirstName() {
		return this.firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return this.middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getCorrHsno() {
		return this.corrHsno;
	}

	public void setCorrHsno(String corrHsno) {
		this.corrHsno = corrHsno;
	}

	public String getCorrCity() {
		return this.corrCity;
	}

	public void setCorrCity(String corrCity) {
		this.corrCity = corrCity;
	}

	public String getCorrPincode() {
		return this.corrPincode;
	}

	public void setCorrPincode(String corrPincode) {
		this.corrPincode = corrPincode;
	}

	public String getMobile() {
		return this.mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public Long getCustCatGlAccId() {
		return this.custCatGlAccId;
	}

	public void setCustCatGlAccId(Long custCatGlAccId) {
		this.custCatGlAccId = custCatGlAccId;
	}

	public int getCustomerGroupId() {
		return this.customerGroupId;
	}

	public void setCustomerGroupId(int customerGroupId) {
		this.customerGroupId = customerGroupId;
	}

	public int getGlAccountId() {
		return this.glAccountId;
	}

	public void setGlAccountId(int glAccountId) {
		this.glAccountId = glAccountId;
	}

}