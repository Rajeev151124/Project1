package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterCurrencyTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCurrencyTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer currencyId;
	private String currencyDesc;
	private String currencyCode;
	private MasterCountryTbl masterCountryTbl;
	private Set masterControlAreaTbls = new HashSet(0);
	private Set masterCostCenterTbls = new HashSet(0);
	private Set masterServiceEntityTbls = new HashSet(0);
	private Set masterGroupTbls = new HashSet(0);
	private Set salesOrganizationTbls = new HashSet(0);
	private Set transactionHeaderTbls = new HashSet(0);

	
	// Property accessors

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public Integer getCurrencyId() {
		return this.currencyId;
	}

	public void setCurrencyId(Integer currencyId) {
		this.currencyId = currencyId;
	}

	public String getCurrencyDesc() {
		return this.currencyDesc;
	}

	public void setCurrencyDesc(String currencyDesc) {
		this.currencyDesc = currencyDesc;
	}

	public Set getMasterControlAreaTbls() {
		return this.masterControlAreaTbls;
	}

	public void setMasterControlAreaTbls(Set masterControlAreaTbls) {
		this.masterControlAreaTbls = masterControlAreaTbls;
	}

	public Set getMasterCostCenterTbls() {
		return this.masterCostCenterTbls;
	}

	public void setMasterCostCenterTbls(Set masterCostCenterTbls) {
		this.masterCostCenterTbls = masterCostCenterTbls;
	}

	public Set getMasterServiceEntityTbls() {
		return this.masterServiceEntityTbls;
	}

	public void setMasterServiceEntityTbls(Set masterServiceEntityTbls) {
		this.masterServiceEntityTbls = masterServiceEntityTbls;
	}

	public Set getMasterGroupTbls() {
		return this.masterGroupTbls;
	}

	public void setMasterGroupTbls(Set masterGroupTbls) {
		this.masterGroupTbls = masterGroupTbls;
	}

	public Set getSalesOrganizationTbls() {
		return this.salesOrganizationTbls;
	}

	public void setSalesOrganizationTbls(Set salesOrganizationTbls) {
		this.salesOrganizationTbls = salesOrganizationTbls;
	}

	public Set getTransactionHeaderTbls() {
		return this.transactionHeaderTbls;
	}

	public void setTransactionHeaderTbls(Set transactionHeaderTbls) {
		this.transactionHeaderTbls = transactionHeaderTbls;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}

}