package com.cgsl.neura.bean;

import java.util.Date;
import org.apache.struts.action.ActionForm;
/**
 * CustomerAdvanceLineItemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CustomerAdvanceLineItemsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer customerAdvanceLineItemsId;
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private MasterCostCenterTbl masterCostCenterTbl;
	private CustomerAdvanceHeaderTbl customerAdvanceHeaderTbl;
	private MasterAccountTypeTbl masterAccountTypeTbl;
	private MasterCustomerTbl masterCustomerTbl;
	//private MasterGlAccountTbl masterGlAccountTbl;
	private String postingKey;
	private Double amount;
	private String generatedBy;
	private Date generatedDate;
	private String specialGlAccountIndicator;

	// Constructors

	/** default constructor */
	public CustomerAdvanceLineItemsTbl() {
	}

	// Property accessors

	public Integer getCustomerAdvanceLineItemsId() {
		return this.customerAdvanceLineItemsId;
	}

	public void setCustomerAdvanceLineItemsId(Integer customerAdvanceLineItemsId) {
		this.customerAdvanceLineItemsId = customerAdvanceLineItemsId;
	}

	public MasterProfitCenterTbl getMasterProfitCenterTbl() {
		return this.masterProfitCenterTbl;
	}

	public void setMasterProfitCenterTbl(
			MasterProfitCenterTbl masterProfitCenterTbl) {
		this.masterProfitCenterTbl = masterProfitCenterTbl;
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

	public CustomerAdvanceHeaderTbl getCustomerAdvanceHeaderTbl() {
		return this.customerAdvanceHeaderTbl;
	}

	public void setCustomerAdvanceHeaderTbl(
			CustomerAdvanceHeaderTbl customerAdvanceHeaderTbl) {
		this.customerAdvanceHeaderTbl = customerAdvanceHeaderTbl;
	}

	public MasterAccountTypeTbl getMasterAccountTypeTbl() {
		return this.masterAccountTypeTbl;
	}

	public void setMasterAccountTypeTbl(
			MasterAccountTypeTbl masterAccountTypeTbl) {
		this.masterAccountTypeTbl = masterAccountTypeTbl;
	}

	/*public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}*/
	
	public String getPostingKey() {
		return this.postingKey;
	}

	public MasterCustomerTbl getMasterCustomerTbl() {
		return masterCustomerTbl;
	}

	public void setMasterCustomerTbl(MasterCustomerTbl masterCustomerTbl) {
		this.masterCustomerTbl = masterCustomerTbl;
	}

	public void setPostingKey(String postingKey) {
		this.postingKey = postingKey;
	}

	public Double getAmount() {
		return this.amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getSpecialGlAccountIndicator() {
		return this.specialGlAccountIndicator;
	}

	public void setSpecialGlAccountIndicator(String specialGlAccountIndicator) {
		this.specialGlAccountIndicator = specialGlAccountIndicator;
	}

}