package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class AssetAcquisitionTbl  extends ActionForm implements java.io.Serializable{
	
	
	private static final long serialVersionUID = 1L;

	private Integer assetAcquisitionId;
	
	private String 	assetAcquisitionDesc;
	private Date   documentDate ;
	private Date  postingDate ;
	private Date  expiryDate ;
	private MasterAssetCompanyCodeTbl masterAssetCompanyCodeTbl; 
	private AssetManagementTbl assetManagementTbl;
	private Long amount;
	private MasterAssetPartyNameTbl masterAssetPartyNameTbl;
	
	
	
	public Integer getAssetAcquisitionId() {
		return assetAcquisitionId;
	}
	public void setAssetAcquisitionId(Integer assetAcquisitionId) {
		this.assetAcquisitionId = assetAcquisitionId;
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
	public String getAssetAcquisitionDesc() {
		return assetAcquisitionDesc;
	}
	public void setAssetAcquisitionDesc(String assetAcquisitionDesc) {
		this.assetAcquisitionDesc = assetAcquisitionDesc;
	}
	
	public MasterAssetCompanyCodeTbl getMasterAssetCompanyCodeTbl() {
		return masterAssetCompanyCodeTbl;
	}
	public void setMasterAssetCompanyCodeTbl(
			MasterAssetCompanyCodeTbl masterAssetCompanyCodeTbl) {
		this.masterAssetCompanyCodeTbl = masterAssetCompanyCodeTbl;
	}
	public AssetManagementTbl getAssetManagementTbl() {
		return assetManagementTbl;
	}
	public void setAssetManagementTbl(AssetManagementTbl assetManagementTbl) {
		this.assetManagementTbl = assetManagementTbl;
	}
	public Long getAmount() {
		return amount;
	}
	public void setAmount(Long amount) {
		this.amount = amount;
	}
	public MasterAssetPartyNameTbl getMasterAssetPartyNameTbl() {
		return masterAssetPartyNameTbl;
	}
	public void setMasterAssetPartyNameTbl(
			MasterAssetPartyNameTbl masterAssetPartyNameTbl) {
		this.masterAssetPartyNameTbl = masterAssetPartyNameTbl;
	}
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	
	
	

}
