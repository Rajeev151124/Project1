package com.cgsl.neura.bean;

import java.util.Date;

public class SubAssetAcquisitionTbl {
	
     private Integer subAssetAcquisitionId;
     private MasterAssetCompanyCodeTbl masterAssetCompanyCodeTbl; 
     private MasterAssetPartyNameTbl masterAssetPartyNameTbl;
     private SubAssetManagementTbl subAssetManagementTbl;
     private AssetManagementTbl assetManagementTbl;
	 private String 	assetAcquisitionDesc;
	 private String 	subAssetAcquisitionDesc;
	 private Long amount;
	 private Date   documentDate ;
	 private Date  postingDate ;
	 private Date  expiryDate ;
	 
	 
	 
	public Integer getSubAssetAcquisitionId() {
		return subAssetAcquisitionId;
	}
	public void setSubAssetAcquisitionId(Integer subAssetAcquisitionId) {
		this.subAssetAcquisitionId = subAssetAcquisitionId;
	}
	public MasterAssetCompanyCodeTbl getMasterAssetCompanyCodeTbl() {
		return masterAssetCompanyCodeTbl;
	}
	public void setMasterAssetCompanyCodeTbl(
			MasterAssetCompanyCodeTbl masterAssetCompanyCodeTbl) {
		this.masterAssetCompanyCodeTbl = masterAssetCompanyCodeTbl;
	}
	public MasterAssetPartyNameTbl getMasterAssetPartyNameTbl() {
		return masterAssetPartyNameTbl;
	}
	public void setMasterAssetPartyNameTbl(
			MasterAssetPartyNameTbl masterAssetPartyNameTbl) {
		this.masterAssetPartyNameTbl = masterAssetPartyNameTbl;
	}
	public String getAssetAcquisitionDesc() {
		return assetAcquisitionDesc;
	}
	public void setAssetAcquisitionDesc(String assetAcquisitionDesc) {
		this.assetAcquisitionDesc = assetAcquisitionDesc;
	}
	public String getSubAssetAcquisitionDesc() {
		return subAssetAcquisitionDesc;
	}
	public void setSubAssetAcquisitionDesc(String subAssetAcquisitionDesc) {
		this.subAssetAcquisitionDesc = subAssetAcquisitionDesc;
	}
	public Long getAmount() {
		return amount;
	}
	public void setAmount(Long amount) {
		this.amount = amount;
	}
	public Date getDocumentDate() {
		return documentDate;
	}
	public void setDocumentDate(Date documentDate) {
		this.documentDate = documentDate;
	}
	public Date getPostingDate() {
		return postingDate;
	}
	public void setPostingDate(Date postingDate) {
		this.postingDate = postingDate;
	}
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	public SubAssetManagementTbl getSubAssetManagementTbl() {
		return subAssetManagementTbl;
	}
	public void setSubAssetManagementTbl(SubAssetManagementTbl subAssetManagementTbl) {
		this.subAssetManagementTbl = subAssetManagementTbl;
	}
	public AssetManagementTbl getAssetManagementTbl() {
		return assetManagementTbl;
	}
	public void setAssetManagementTbl(AssetManagementTbl assetManagementTbl) {
		this.assetManagementTbl = assetManagementTbl;
	}
	 
}
