package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class AssetSalesTbl  extends ActionForm{

	private Integer  assetSalesId ;
	private	MasterAssetCompanyCodeTbl masterAssetCompanyCodeTbl;
	private MasterAssetClassTbl	masterAssetClassTbl;
	private	String assetManagementDesc;
	private	Double amount;
	private	Double sellingPrice;
	private	Double profitAmount;
	private	Double lossAmount;
	private	String customerName;
	private String generatedBy;
	private Date generatedDateTime;
	private String updatedBy;
	private Date updatedDateTime;
	
	
	public Integer getAssetSalesId() {
		return assetSalesId;
	}
	public void setAssetSalesId(Integer assetSalesId) {
		this.assetSalesId = assetSalesId;
	}
	public MasterAssetCompanyCodeTbl getMasterAssetCompanyCodeTbl() {
		return masterAssetCompanyCodeTbl;
	}
	public void setMasterAssetCompanyCodeTbl(
			MasterAssetCompanyCodeTbl masterAssetCompanyCodeTbl) {
		this.masterAssetCompanyCodeTbl = masterAssetCompanyCodeTbl;
	}
	public MasterAssetClassTbl getMasterAssetClassTbl() {
		return masterAssetClassTbl;
	}
	public void setMasterAssetClassTbl(MasterAssetClassTbl masterAssetClassTbl) {
		this.masterAssetClassTbl = masterAssetClassTbl;
	}
	public String getAssetManagementDesc() {
		return assetManagementDesc;
	}
	public void setAssetManagementDesc(String assetManagementDesc) {
		this.assetManagementDesc = assetManagementDesc;
	}
	
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public Double getSellingPrice() {
		return sellingPrice;
	}
	public void setSellingPrice(Double sellingPrice) {
		this.sellingPrice = sellingPrice;
	}
	public Double getProfitAmount() {
		return profitAmount;
	}
	public void setProfitAmount(Double profitAmount) {
		this.profitAmount = profitAmount;
	}
	public Double getLossAmount() {
		return lossAmount;
	}
	public void setLossAmount(Double lossAmount) {
		this.lossAmount = lossAmount;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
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
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}
	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}
	
	
	
	
}
