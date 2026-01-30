package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class AssetManagementTbl extends ActionForm implements java.io.Serializable {
	
	
private	  Integer  assetManagementId ;
private	  String   assetManagementDesc ;
private	  MasterAssetLocationTbl  masterAssetLocationTbl ;
private	  MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl;
private   MasterAssetClassTbl	masterAssetClassTbl ;
private   String	description;
private	  MasterDepreciationTbl  masterdepreciationtbl;

public Integer getAssetManagementId() {
	return assetManagementId;
}
public void setAssetManagementId(Integer assetManagementId) {
	this.assetManagementId = assetManagementId;
}
public String getAssetManagementDesc() {
	return assetManagementDesc;
}
public void setAssetManagementDesc(String assetManagementDesc) {
	this.assetManagementDesc = assetManagementDesc;
}
public MasterAssetLocationTbl getMasterAssetLocationTbl() {
	return masterAssetLocationTbl;
}
public void setMasterAssetLocationTbl(
		MasterAssetLocationTbl masterAssetLocationTbl) {
	this.masterAssetLocationTbl = masterAssetLocationTbl;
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
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public MasterDepreciationTbl getMasterdepreciationtbl() {
	return masterdepreciationtbl;
}
public void setMasterdepreciationtbl(MasterDepreciationTbl masterdepreciationtbl) {
	this.masterdepreciationtbl = masterdepreciationtbl;
}

}
