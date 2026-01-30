package com.cgsl.neura.bean;

public class SubAssetManagementTbl {
	
	private	  Integer  subAssetManagementId ;
	private	  String   assetManagementDesc ;
	private	  String   subAssetManagementDesc ;
	private	  MasterAssetLocationTbl  masterAssetLocationTbl ;
	private	  MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl;
	private   MasterAssetClassTbl	masterAssetClassTbl ;
	private   AssetManagementTbl  assetManagementTbl;
	private   String	description;


	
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
	public String getSubAssetManagementDesc() {
		return subAssetManagementDesc;
	}
	public void setSubAssetManagementDesc(String subAssetManagementDesc) {
		this.subAssetManagementDesc = subAssetManagementDesc;
	}
	public Integer getSubAssetManagementId() {
		return subAssetManagementId;
	}
	public void setSubAssetManagementId(Integer subAssetManagementId) {
		this.subAssetManagementId = subAssetManagementId;
	}
	public AssetManagementTbl getAssetManagementTbl() {
		return assetManagementTbl;
	}
	public void setAssetManagementTbl(AssetManagementTbl assetManagementTbl) {
		this.assetManagementTbl = assetManagementTbl;
	}

	
	
	
}
