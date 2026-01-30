package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

public class AssetServiceSheetTbl implements Serializable{
	
	private static final long serialVersionUID = 1L;
	private	  Integer  assetServiceSheetid ;
	private	  MasterAssetCompanyCodeTbl  masterAssetCompanyCodeTbl;
	private   AssetManagementTbl assetManagementTbl;
	private String 	assetAcquisitionDesc;
	private   String	warrantyYear;
	private   String	warrantyMonth;
	private Date   serviceStartDate ;
	private Date  serviceEndDate ;
	private String serviceName;
	private String mailId;
	private String contactNumber;
	
	public Integer getAssetServiceSheetid() {
		return assetServiceSheetid;
	}
	public void setAssetServiceSheetid(Integer assetServiceSheetid) {
		this.assetServiceSheetid = assetServiceSheetid;
	}
	public MasterAssetCompanyCodeTbl getMasterAssetCompanyCodeTbl() {
		return masterAssetCompanyCodeTbl;
	}
	public void setMasterAssetCompanyCodeTbl(
			MasterAssetCompanyCodeTbl masterAssetCompanyCodeTbl) {
		this.masterAssetCompanyCodeTbl = masterAssetCompanyCodeTbl;
	}
	public String getAssetAcquisitionDesc() {
		return assetAcquisitionDesc;
	}
	public void setAssetAcquisitionDesc(String assetAcquisitionDesc) {
		this.assetAcquisitionDesc = assetAcquisitionDesc;
	}
	public String getWarrantyYear() {
		return warrantyYear;
	}
	public void setWarrantyYear(String warrantyYear) {
		this.warrantyYear = warrantyYear;
	}
	public String getWarrantyMonth() {
		return warrantyMonth;
	}
	public void setWarrantyMonth(String warrantyMonth) {
		this.warrantyMonth = warrantyMonth;
	}
	public Date getServiceStartDate() {
		return serviceStartDate;
	}
	public void setServiceStartDate(Date serviceStartDate) {
		this.serviceStartDate = serviceStartDate;
	}
	public Date getServiceEndDate() {
		return serviceEndDate;
	}
	public void setServiceEndDate(Date serviceEndDate) {
		this.serviceEndDate = serviceEndDate;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public String getMailId() {
		return mailId;
	}
	public void setMailId(String mailId) {
		this.mailId = mailId;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	public AssetManagementTbl getAssetManagementTbl() {
		return assetManagementTbl;
	}
	public void setAssetManagementTbl(AssetManagementTbl assetManagementTbl) {
		this.assetManagementTbl = assetManagementTbl;
	}
	
}
