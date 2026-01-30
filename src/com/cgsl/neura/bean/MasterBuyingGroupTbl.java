package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterBuyingGroupTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterBuyingGroupTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer buyingGroupId;
	private String buyingGroupCode;
	private String buyingGroupDesc;
	private Long telephoneNo;
	private Integer extension;
	private Long faxNo;
	private String emailId;
	private String updatedBy;
	private Date updatedDate;
	private Set masterMaterialGeneralTbls = new HashSet(0);
	private Set masterVendorTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterBuyingGroupTbl() {
	}

	/** full constructor */
	public MasterBuyingGroupTbl(String buyingGroupCode, String buyingGroupDesc,
			Long telephoneNo, Integer extension, Long faxNo, String emailId,
			Set masterMaterialGeneralTbls, Set masterVendorTbls, String updatedBy, Date updatedDate) {
		this.buyingGroupCode = buyingGroupCode;
		this.buyingGroupDesc = buyingGroupDesc;
		this.telephoneNo = telephoneNo;
		this.extension = extension;
		this.faxNo = faxNo;
		this.emailId = emailId;
		this.updatedBy = updatedBy;
		this.updatedDate = updatedDate;
		this.masterMaterialGeneralTbls = masterMaterialGeneralTbls;
		this.masterVendorTbls = masterVendorTbls;
	}

	// Property accessors

	public Integer getBuyingGroupId() {
		return this.buyingGroupId;
	}

	public void setBuyingGroupId(Integer buyingGroupId) {
		this.buyingGroupId = buyingGroupId;
	}

	public String getBuyingGroupCode() {
		return this.buyingGroupCode;
	}

	public void setBuyingGroupCode(String buyingGroupCode) {
		this.buyingGroupCode = buyingGroupCode;
	}

	public String getBuyingGroupDesc() {
		return this.buyingGroupDesc;
	}

	public void setBuyingGroupDesc(String buyingGroupDesc) {
		this.buyingGroupDesc = buyingGroupDesc;
	}

	public Long getTelephoneNo() {
		return this.telephoneNo;
	}

	public void setTelephoneNo(Long telephoneNo) {
		this.telephoneNo = telephoneNo;
	}

	public Integer getExtension() {
		return this.extension;
	}

	public void setExtension(Integer extension) {
		this.extension = extension;
	}

	public Long getFaxNo() {
		return this.faxNo;
	}

	public void setFaxNo(Long faxNo) {
		this.faxNo = faxNo;
	}

	public String getEmailId() {
		return this.emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	
	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public Set getMasterMaterialGeneralTbls() {
		return this.masterMaterialGeneralTbls;
	}

	public void setMasterMaterialGeneralTbls(Set masterMaterialGeneralTbls) {
		this.masterMaterialGeneralTbls = masterMaterialGeneralTbls;
	}

	public Set getMasterVendorTbls() {
		return this.masterVendorTbls;
	}

	public void setMasterVendorTbls(Set masterVendorTbls) {
		this.masterVendorTbls = masterVendorTbls;
	}

}