package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterCustomerTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCustomerTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String customerId;
	private ChartOfAccountsTbl chartOfAccountsTbl;
	private MasterStateTbl masterStateTblByCorStateId;
	private MasterCountryTbl masterCountryTblByCorCountryId;
	private MasterStateTbl masterStateTblByStateId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterCustomerAccountGroupTbl masterCustomerAccountGroupTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterCustomerGroupTbl masterCustomerGroupTbl;
	private MasterCountryTbl masterCountryTblByCountryId;
	private MasterGlAccountTbl masterGlAccountTbl;
	private MasterBankTbl masterBankTbl;
	private String customerDesc;
	private String contactPerson;
	private String customerHsno;
	private String street;
	private String city;
	private Long phone;
	private Long fax;
	private String email;
	private String payMode;
	private Integer pinCode;
	private String corHsno;
	private String corStreet;
	private String corCity;
	private Integer corPostalCode;
	private Long corTelephone;
	private Long corMobile;
	private Long corFax;
	private String corEmailId;
	private String standardCommunicationDetails;
	private Long telephone;
	private Set masterPayerPlanTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCustomerTbl() {
	}

	// Property accessors

	public String getCustomerId() {
		return this.customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public ChartOfAccountsTbl getChartOfAccountsTbl() {
		return this.chartOfAccountsTbl;
	}

	public void setChartOfAccountsTbl(ChartOfAccountsTbl chartOfAccountsTbl) {
		this.chartOfAccountsTbl = chartOfAccountsTbl;
	}

	public MasterStateTbl getMasterStateTblByCorStateId() {
		return this.masterStateTblByCorStateId;
	}

	public void setMasterStateTblByCorStateId(
			MasterStateTbl masterStateTblByCorStateId) {
		this.masterStateTblByCorStateId = masterStateTblByCorStateId;
	}

	public MasterCountryTbl getMasterCountryTblByCorCountryId() {
		return this.masterCountryTblByCorCountryId;
	}

	public void setMasterCountryTblByCorCountryId(
			MasterCountryTbl masterCountryTblByCorCountryId) {
		this.masterCountryTblByCorCountryId = masterCountryTblByCorCountryId;
	}

	public MasterStateTbl getMasterStateTblByStateId() {
		return this.masterStateTblByStateId;
	}

	public void setMasterStateTblByStateId(
			MasterStateTbl masterStateTblByStateId) {
		this.masterStateTblByStateId = masterStateTblByStateId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterCustomerAccountGroupTbl getMasterCustomerAccountGroupTbl() {
		return this.masterCustomerAccountGroupTbl;
	}

	public void setMasterCustomerAccountGroupTbl(
			MasterCustomerAccountGroupTbl masterCustomerAccountGroupTbl) {
		this.masterCustomerAccountGroupTbl = masterCustomerAccountGroupTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterCustomerGroupTbl getMasterCustomerGroupTbl() {
		return this.masterCustomerGroupTbl;
	}

	public void setMasterCustomerGroupTbl(
			MasterCustomerGroupTbl masterCustomerGroupTbl) {
		this.masterCustomerGroupTbl = masterCustomerGroupTbl;
	}

	public MasterCountryTbl getMasterCountryTblByCountryId() {
		return this.masterCountryTblByCountryId;
	}

	public void setMasterCountryTblByCountryId(
			MasterCountryTbl masterCountryTblByCountryId) {
		this.masterCountryTblByCountryId = masterCountryTblByCountryId;
	}

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	public MasterBankTbl getMasterBankTbl() {
		return this.masterBankTbl;
	}

	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
	}

	public String getCustomerDesc() {
		return this.customerDesc;
	}

	public void setCustomerDesc(String customerDesc) {
		this.customerDesc = customerDesc;
	}

	public String getContactPerson() {
		return this.contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getCustomerHsno() {
		return this.customerHsno;
	}

	public void setCustomerHsno(String customerHsno) {
		this.customerHsno = customerHsno;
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

	public Long getPhone() {
		return this.phone;
	}

	public void setPhone(Long phone) {
		this.phone = phone;
	}

	public Long getFax() {
		return this.fax;
	}

	public void setFax(Long fax) {
		this.fax = fax;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPayMode() {
		return this.payMode;
	}

	public void setPayMode(String payMode) {
		this.payMode = payMode;
	}

	public Integer getPinCode() {
		return this.pinCode;
	}

	public void setPinCode(Integer pinCode) {
		this.pinCode = pinCode;
	}

	public String getCorHsno() {
		return this.corHsno;
	}

	public void setCorHsno(String corHsno) {
		this.corHsno = corHsno;
	}

	public String getCorStreet() {
		return this.corStreet;
	}

	public void setCorStreet(String corStreet) {
		this.corStreet = corStreet;
	}

	public String getCorCity() {
		return this.corCity;
	}

	public void setCorCity(String corCity) {
		this.corCity = corCity;
	}

	public Integer getCorPostalCode() {
		return this.corPostalCode;
	}

	public void setCorPostalCode(Integer corPostalCode) {
		this.corPostalCode = corPostalCode;
	}

	public Long getCorTelephone() {
		return this.corTelephone;
	}

	public void setCorTelephone(Long corTelephone) {
		this.corTelephone = corTelephone;
	}

	public Long getCorMobile() {
		return this.corMobile;
	}

	public void setCorMobile(Long corMobile) {
		this.corMobile = corMobile;
	}

	public Long getCorFax() {
		return this.corFax;
	}

	public void setCorFax(Long corFax) {
		this.corFax = corFax;
	}

	public String getCorEmailId() {
		return this.corEmailId;
	}

	public void setCorEmailId(String corEmailId) {
		this.corEmailId = corEmailId;
	}

	public String getStandardCommunicationDetails() {
		return this.standardCommunicationDetails;
	}

	public void setStandardCommunicationDetails(
			String standardCommunicationDetails) {
		this.standardCommunicationDetails = standardCommunicationDetails;
	}

	public Long getTelephone() {
		return this.telephone;
	}

	public void setTelephone(Long telephone) {
		this.telephone = telephone;
	}

	public Set getMasterPayerPlanTbls() {
		return this.masterPayerPlanTbls;
	}

	public void setMasterPayerPlanTbls(Set masterPayerPlanTbls) {
		this.masterPayerPlanTbls = masterPayerPlanTbls;
	}

}