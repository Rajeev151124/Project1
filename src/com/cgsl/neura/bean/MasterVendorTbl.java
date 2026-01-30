package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterVendorTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterVendorTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String vendorId;
	private MasterPaymentTermsHeaderTbl masterPaymentTermsHeaderTbl;
	private MasterBuyingGroupTbl masterBuyingGroupTbl;
	private MasterCountryTbl masterCountryTblByBankCountryId;
	private MasterStateTbl masterStateTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
	private MasterVendorAccountGroupTbl masterVendorAccountGroupTbl;
	private MasterCountryTbl masterCountryTblByCountryId;
	private MasterPurchaseUnitTbl masterPurchaseUnitTbl;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterBankTbl masterBankTbl;
	private MasterReferenceTbl masterReferenceTbl;
	private MasterStoreTbl masterStoreTbl;
	private MasterVendorTypeTbl masterVendorTypeTbl;
	private String vendorDesc;
	private String hsno;
	private String street;
	private String city;
	private Integer pincode;
	private Long phone;
	private String fax;
	private String email;
	private String contactPerson;
	private Long mobileNo;
	private String bankKey;
	private Long bankAccountNo;
	private String accountWith;
	private Integer incoTermsId;
	private String ck;
	private String accountHolder;
	private String vendorFlag;
	private Set masterPayerPlanTbls = new HashSet(0);
	private String generatedBy;
	private String panNo;
	private String tinNo;
	private Date generatedDateTime;
	private String vendorStatus;
	private String updatedBy;
	private Date updatedTime;
	// Constructors

	public String getVendorStatus() {
		return vendorStatus;
	}

	public void setVendorStatus(String vendorStatus) {
		this.vendorStatus = vendorStatus;
	}

	/** default constructor */
	public MasterVendorTbl() {
	}

	/** full constructor */
	
	// Property accessors

	public String getVendorId() {
		return this.vendorId;
	}

	public void setVendorId(String vendorId) {
		this.vendorId = vendorId;
	}

	public MasterPaymentTermsHeaderTbl getMasterPaymentTermsHeaderTbl() {
		return this.masterPaymentTermsHeaderTbl;
	}

	public void setMasterPaymentTermsHeaderTbl(
			MasterPaymentTermsHeaderTbl masterPaymentTermsHeaderTbl) {
		this.masterPaymentTermsHeaderTbl = masterPaymentTermsHeaderTbl;
	}

	public MasterBuyingGroupTbl getMasterBuyingGroupTbl() {
		return this.masterBuyingGroupTbl;
	}

	public void setMasterBuyingGroupTbl(
			MasterBuyingGroupTbl masterBuyingGroupTbl) {
		this.masterBuyingGroupTbl = masterBuyingGroupTbl;
	}

	public MasterCountryTbl getMasterCountryTblByBankCountryId() {
		return this.masterCountryTblByBankCountryId;
	}

	public void setMasterCountryTblByBankCountryId(
			MasterCountryTbl masterCountryTblByBankCountryId) {
		this.masterCountryTblByBankCountryId = masterCountryTblByBankCountryId;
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

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}



	public MasterVendorAccountGroupTbl getMasterVendorAccountGroupTbl() {
		return masterVendorAccountGroupTbl;
	}

	public void setMasterVendorAccountGroupTbl(
			MasterVendorAccountGroupTbl masterVendorAccountGroupTbl) {
		this.masterVendorAccountGroupTbl = masterVendorAccountGroupTbl;
	}

	public MasterCountryTbl getMasterCountryTblByCountryId() {
		return this.masterCountryTblByCountryId;
	}

	public void setMasterCountryTblByCountryId(
			MasterCountryTbl masterCountryTblByCountryId) {
		this.masterCountryTblByCountryId = masterCountryTblByCountryId;
	}

	public MasterPurchaseUnitTbl getMasterPurchaseUnitTbl() {
		return this.masterPurchaseUnitTbl;
	}

	public void setMasterPurchaseUnitTbl(
			MasterPurchaseUnitTbl masterPurchaseUnitTbl) {
		this.masterPurchaseUnitTbl = masterPurchaseUnitTbl;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return this.masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

	public MasterBankTbl getMasterBankTbl() {
		return this.masterBankTbl;
	}

	public void setMasterBankTbl(MasterBankTbl masterBankTbl) {
		this.masterBankTbl = masterBankTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	public String getVendorDesc() {
		return this.vendorDesc;
	}

	public void setVendorDesc(String vendorDesc) {
		this.vendorDesc = vendorDesc;
	}

	public String getHsno() {
		return this.hsno;
	}

	public void setHsno(String hsno) {
		this.hsno = hsno;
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

	public Integer getPincode() {
		return this.pincode;
	}

	public void setPincode(Integer pincode) {
		this.pincode = pincode;
	}

	public Long getPhone() {
		return this.phone;
	}

	public void setPhone(Long phone) {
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

	public String getContactPerson() {
		return this.contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public Long getMobileNo() {
		return this.mobileNo;
	}

	public void setMobileNo(Long mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getBankKey() {
		return this.bankKey;
	}

	public void setBankKey(String bankKey) {
		this.bankKey = bankKey;
	}

	public Long getBankAccountNo() {
		return this.bankAccountNo;
	}

	public void setBankAccountNo(Long bankAccountNo) {
		this.bankAccountNo = bankAccountNo;
	}

	public String getAccountWith() {
		return this.accountWith;
	}

	public void setAccountWith(String accountWith) {
		this.accountWith = accountWith;
	}

	public Integer getIncoTermsId() {
		return this.incoTermsId;
	}

	public void setIncoTermsId(Integer incoTermsId) {
		this.incoTermsId = incoTermsId;
	}

	public String getCk() {
		return this.ck;
	}

	public void setCk(String ck) {
		this.ck = ck;
	}

	public String getAccountHolder() {
		return this.accountHolder;
	}

	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}

	public String getVendorFlag() {
		return this.vendorFlag;
	}

	public void setVendorFlag(String vendorFlag) {
		this.vendorFlag = vendorFlag;
	}

	public Set getMasterPayerPlanTbls() {
		return this.masterPayerPlanTbls;
	}

	public void setMasterPayerPlanTbls(Set masterPayerPlanTbls) {
		this.masterPayerPlanTbls = masterPayerPlanTbls;
	}

	public MasterReferenceTbl getMasterReferenceTbl() {
		return masterReferenceTbl;
	}

	public void setMasterReferenceTbl(MasterReferenceTbl masterReferenceTbl) {
		this.masterReferenceTbl = masterReferenceTbl;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDateTime() {
		return generatedDateTime;
	}

	public void setGeneratedDateTime(Date generatedDateTime) {
		this.generatedDateTime = generatedDateTime;
	}

	public String getPanNo() {
		return panNo;
	}

	public void setPanNo(String panNo) {
		this.panNo = panNo;
	}

	public String getTinNo() {
		return tinNo;
	}

	public void setTinNo(String tinNo) {
		this.tinNo = tinNo;
	}
	public MasterVendorTypeTbl getMasterVendorTypeTbl() {
		return masterVendorTypeTbl;
	}

	public void setMasterVendorTypeTbl(MasterVendorTypeTbl masterVendorTypeTbl) {
		this.masterVendorTypeTbl = masterVendorTypeTbl;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedTime() {
		return updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}
	
}