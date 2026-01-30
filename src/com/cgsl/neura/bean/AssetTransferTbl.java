package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class AssetTransferTbl extends ActionForm {
	
private Integer assetTransferId;
private MasterAssetCompanyCodeTbl masterAssetCompanyCodeTbl;
private MasterAssetClassTbl masterAssetClassTbl;
private String assetManagementDesc;
private MasterAssetLocationTbl senderLocationId;
private Double amount;
private MasterAssetLocationTbl receiveLocationId;
private String generatedBy;
private Date generatedDateTime;
private String updatedBy;
private Date updatedDateTime;
private   AssetManagementTbl  assetManagementTbl;
public Integer getAssetTransferId() {
	return assetTransferId;
}
public void setAssetTransferId(Integer assetTransferId) {
	this.assetTransferId = assetTransferId;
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
public MasterAssetLocationTbl getSenderLocationId() {
	return senderLocationId;
}
public void setSenderLocationId(MasterAssetLocationTbl senderLocationId) {
	this.senderLocationId = senderLocationId;
}
public Double getAmount() {
	return amount;
}
public void setAmount(Double amount) {
	this.amount = amount;
}
public MasterAssetLocationTbl getReceiveLocationId() {
	return receiveLocationId;
}
public void setReceiveLocationId(MasterAssetLocationTbl receiveLocationId) {
	this.receiveLocationId = receiveLocationId;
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
public AssetManagementTbl getAssetManagementTbl() {
	return assetManagementTbl;
}
public void setAssetManagementTbl(AssetManagementTbl assetManagementTbl) {
	this.assetManagementTbl = assetManagementTbl;
}

}
