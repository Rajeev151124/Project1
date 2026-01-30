package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterStoreTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterStoreTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer storeId;
	private MasterStateTbl masterStateTbl;
	private MasterTitleTbl masterTitleTbl;
	private MasterCountryTbl masterCountryTbl;
	private MasterLanguageTbl masterLanguageTbl;
	private String storeCode;
	private String storeDesc;
	private String storePrefix;
	private String licenseNo;
	private String name;
	private String streetNo;
	private Long postalCode;
	private String city;
	private Long companyPostalCode;
	private Long telephone;
	private Long telExtension;
	private Long mobile;
	private Long fax;
	private String email;
	private Integer faxExtension;
	private Long poBox;
	private Byte centeralStore;
	private Byte isAssign;
	private String storeFlag;
	private Set storeAssignmentTbls = new HashSet(0);
	private Set masterMaterialStoreTbls = new HashSet(0);
	private Set masterMaterialServiceHeaderTbls = new HashSet(0);

	//new code
	
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Date generatedTime;
	
	// Constructors

	/** default constructor */
	public MasterStoreTbl() {
	}

	/** minimal constructor */
	public MasterStoreTbl(String storeCode) {
		this.storeCode = storeCode;
	}

	/** full constructor */
	public MasterStoreTbl(MasterStateTbl masterStateTbl,
			MasterTitleTbl masterTitleTbl, MasterCountryTbl masterCountryTbl,
			MasterLanguageTbl masterLanguageTbl, String storeCode,
			String storeDesc, String name, String streetNo, Long postalCode,
			String city, Long companyPostalCode, Long telephone,
			Long telExtension, Long mobile, Long fax, String email,
			Integer faxExtension, Long poBox, Byte centeralStore,
			Byte isAssign, String storeFlag, Set storeAssignmentTbls,
			Set masterMaterialStoreTbls, Set masterMaterialServiceHeaderTbls) {
		this.masterStateTbl = masterStateTbl;
		this.masterTitleTbl = masterTitleTbl;
		this.masterCountryTbl = masterCountryTbl;
		this.masterLanguageTbl = masterLanguageTbl;
		this.storeCode = storeCode;
		this.storeDesc = storeDesc;
		this.name = name;
		this.streetNo = streetNo;
		this.postalCode = postalCode;
		this.city = city;
		this.companyPostalCode = companyPostalCode;
		this.telephone = telephone;
		this.telExtension = telExtension;
		this.mobile = mobile;
		this.fax = fax;
		this.email = email;
		this.faxExtension = faxExtension;
		this.poBox = poBox;
		this.centeralStore = centeralStore;
		this.isAssign = isAssign;
		this.storeFlag = storeFlag;
		this.storeAssignmentTbls = storeAssignmentTbls;
		this.masterMaterialStoreTbls = masterMaterialStoreTbls;
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
	}

	// Property accessors

	public Integer getStoreId() {
		return this.storeId;
	}

	public void setStoreId(Integer storeId) {
		this.storeId = storeId;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public MasterTitleTbl getMasterTitleTbl() {
		return this.masterTitleTbl;
	}

	public void setMasterTitleTbl(MasterTitleTbl masterTitleTbl) {
		this.masterTitleTbl = masterTitleTbl;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return this.masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}

	public MasterLanguageTbl getMasterLanguageTbl() {
		return this.masterLanguageTbl;
	}

	public void setMasterLanguageTbl(MasterLanguageTbl masterLanguageTbl) {
		this.masterLanguageTbl = masterLanguageTbl;
	}

	public String getStoreCode() {
		return this.storeCode;
	}

	public void setStoreCode(String storeCode) {
		this.storeCode = storeCode;
	}

	public String getStoreDesc() {
		return this.storeDesc;
	}

	public void setStoreDesc(String storeDesc) {
		this.storeDesc = storeDesc;
	}

	public String getStorePrefix() {
		return storePrefix;
	}

	public void setStorePrefix(String storePrefix) {
		this.storePrefix = storePrefix;
	}

	public String getLicenseNo() {
		return licenseNo;
	}

	public void setLicenseNo(String licenseNo) {
		this.licenseNo = licenseNo;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getStreetNo() {
		return this.streetNo;
	}

	public void setStreetNo(String streetNo) {
		this.streetNo = streetNo;
	}

	public Long getPostalCode() {
		return this.postalCode;
	}

	public void setPostalCode(Long postalCode) {
		this.postalCode = postalCode;
	}

	public String getCity() {
		return this.city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Long getCompanyPostalCode() {
		return this.companyPostalCode;
	}

	public void setCompanyPostalCode(Long companyPostalCode) {
		this.companyPostalCode = companyPostalCode;
	}

	public Long getTelephone() {
		return this.telephone;
	}

	public void setTelephone(Long telephone) {
		this.telephone = telephone;
	}

	public Long getTelExtension() {
		return this.telExtension;
	}

	public void setTelExtension(Long telExtension) {
		this.telExtension = telExtension;
	}

	public Long getMobile() {
		return this.mobile;
	}

	public void setMobile(Long mobile) {
		this.mobile = mobile;
	}

	public Long getFax() {
		return this.fax;
	}

	public void setFax(Long fax) {
		this.fax = fax;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Integer getFaxExtension() {
		return this.faxExtension;
	}

	public void setFaxExtension(Integer faxExtension) {
		this.faxExtension = faxExtension;
	}

	public Long getPoBox() {
		return this.poBox;
	}

	public void setPoBox(Long poBox) {
		this.poBox = poBox;
	}

	public Byte getCenteralStore() {
		return this.centeralStore;
	}

	public void setCenteralStore(Byte centeralStore) {
		this.centeralStore = centeralStore;
	}

	public Byte getIsAssign() {
		return this.isAssign;
	}

	public void setIsAssign(Byte isAssign) {
		this.isAssign = isAssign;
	}

	public String getStoreFlag() {
		return this.storeFlag;
	}

	public void setStoreFlag(String storeFlag) {
		this.storeFlag = storeFlag;
	}

	public Set getStoreAssignmentTbls() {
		return this.storeAssignmentTbls;
	}

	public void setStoreAssignmentTbls(Set storeAssignmentTbls) {
		this.storeAssignmentTbls = storeAssignmentTbls;
	}

	public Set getMasterMaterialStoreTbls() {
		return this.masterMaterialStoreTbls;
	}

	public void setMasterMaterialStoreTbls(Set masterMaterialStoreTbls) {
		this.masterMaterialStoreTbls = masterMaterialStoreTbls;
	}

	public Set getMasterMaterialServiceHeaderTbls() {
		return this.masterMaterialServiceHeaderTbls;
	}

	public void setMasterMaterialServiceHeaderTbls(
			Set masterMaterialServiceHeaderTbls) {
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}

	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

}