package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MsCustomerSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsCustomerSpTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String customerSpCode;
	//private MsCountrySpTbl msCountrySpTbl;
	//private MsStateSpTbl msStateSpTbl;
	private MasterCountryTbl masterCountryTbl;
	private MasterStateTbl masterStateTbl;
	private MasterTitleTbl masterTitleTbl;
	private MsCustAcctGrpSpTbl msCustAcctGrpSpTbl;
	//private MsTitleSpTbl msTitleSpTbl;
	private String name1;
	private String name2;
	private String city;
	private String pincode;
	private String street;
	private String mobile;
	private String payerCode; 
	private Byte isCommonServicesFeeApplicable;

	
	// Property accessors

	public String getCustomerSpCode() {
		return this.customerSpCode;
	}

	public void setCustomerSpCode(String customerSpCode) {
		this.customerSpCode = customerSpCode;
	}

	public MsCustAcctGrpSpTbl getMsCustAcctGrpSpTbl() {
		return this.msCustAcctGrpSpTbl;
	}

	public void setMsCustAcctGrpSpTbl(MsCustAcctGrpSpTbl msCustAcctGrpSpTbl) {
		this.msCustAcctGrpSpTbl = msCustAcctGrpSpTbl;
	}

	public String getName1() {
		return this.name1;
	}

	public void setName1(String name1) {
		this.name1 = name1;
	}

	public String getName2() {
		return this.name2;
	}

	public void setName2(String name2) {
		this.name2 = name2;
	}

	public String getCity() {
		return this.city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getPincode() {
		return this.pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getStreet() {
		return this.street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getMobile() {
		return this.mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}

	public MasterStateTbl getMasterStateTbl() {
		return masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public MasterTitleTbl getMasterTitleTbl() {
		return masterTitleTbl;
	}

	public void setMasterTitleTbl(MasterTitleTbl masterTitleTbl) {
		this.masterTitleTbl = masterTitleTbl;
	}

	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

	public Byte getIsCommonServicesFeeApplicable() {
		return isCommonServicesFeeApplicable;
	}

	public void setIsCommonServicesFeeApplicable(Byte isCommonServicesFeeApplicable) {
		this.isCommonServicesFeeApplicable = isCommonServicesFeeApplicable;
	}
	

}