package com.cgsl.neura.bean;


import org.apache.struts.action.ActionForm;

/**
 * MasterGlAccountTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterGlAccountTbl extends ActionForm {

	// Fields

	private Long glAccountId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterAccountGroupTbl masterAccountGroupTbl;
	private String glAccountCode;
	private String glAccountShortDesc;
	private String glAccountLongDesc;
	private MasterTaxTbl masterTaxTbl;
	private MasterAccountTypeTbl masterAccountTypeTbl;
	private Byte relevantCashflow;
	private String accountType;
	 
	

		// Property accessors

	public Long getGlAccountId() {
		return this.glAccountId;
	}

	public void setGlAccountId(Long glAccountId) {
		this.glAccountId = glAccountId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterAccountGroupTbl getMasterAccountGroupTbl() {
		return this.masterAccountGroupTbl;
	}

	public void setMasterAccountGroupTbl(
			MasterAccountGroupTbl masterAccountGroupTbl) {
		this.masterAccountGroupTbl = masterAccountGroupTbl;
	}

	public String getGlAccountCode() {
		return this.glAccountCode;
	}

	public void setGlAccountCode(String glAccountCode) {
		this.glAccountCode = glAccountCode;
	}

	public String getGlAccountShortDesc() {
		return this.glAccountShortDesc;
	}

	public void setGlAccountShortDesc(String glAccountShortDesc) {
		this.glAccountShortDesc = glAccountShortDesc;
	}

	public String getGlAccountLongDesc() {
		return this.glAccountLongDesc;
	}

	public void setGlAccountLongDesc(String glAccountLongDesc) {
		this.glAccountLongDesc = glAccountLongDesc;
	}
	
	public MasterTaxTbl getMasterTaxTbl() {
		return masterTaxTbl;
	}

	public void setMasterTaxTbl(MasterTaxTbl masterTaxTbl) {
		this.masterTaxTbl = masterTaxTbl;
	}

	public Byte getRelevantCashflow() {
		return this.relevantCashflow;
	}

	public void setRelevantCashflow(Byte relevantCashflow) {
		this.relevantCashflow = relevantCashflow;
	}

	public String getAccountType() {
		return this.accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public MasterAccountTypeTbl getMasterAccountTypeTbl() {
		return masterAccountTypeTbl;
	}

	public void setMasterAccountTypeTbl(MasterAccountTypeTbl masterAccountTypeTbl) {
		this.masterAccountTypeTbl = masterAccountTypeTbl;
	}
}