package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterProfitCenterTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterProfitCenterTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer profitCenterId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterProfitCenterGroupTbl masterProfitCenterGroupTbl;
	private MasterControlAreaTbl masterControlAreaTbl;
	private String profitCenterCode;
	private String profitCenterShortDesc;
	private String profitCenterLongDesc;
	private String personResponse;
	private Date validFrom;
	private Date validTo;
	private Set masterCostCenterTbls = new HashSet(0);
	private Set masterMaterialServiceHeaderTbls = new HashSet(0);
	//private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private Date generatedDate;
	private String generatedBy;
	private Date updatedDate;
	private String updatedBy;
	

	// Constructors

	/** default constructor */
	public MasterProfitCenterTbl() {
	}

	/** minimal constructor */
	public MasterProfitCenterTbl(
			MasterProfitCenterGroupTbl masterProfitCenterGroupTbl) {
		this.masterProfitCenterGroupTbl = masterProfitCenterGroupTbl;
	}

	/** full constructor */
	public MasterProfitCenterTbl(MasterServiceEntityTbl masterServiceEntityTbl,
			MasterProfitCenterGroupTbl masterProfitCenterGroupTbl,
			MasterControlAreaTbl masterControlAreaTbl, String profitCenterCode,
			String profitCenterShortDesc, String profitCenterLongDesc,
			String personResponse, Date validFrom, Date validTo,
			Set masterCostCenterTbls, Set masterMaterialServiceHeaderTbls,
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterProfitCenterGroupTbl = masterProfitCenterGroupTbl;
		this.masterControlAreaTbl = masterControlAreaTbl;
		this.profitCenterCode = profitCenterCode;
		this.profitCenterShortDesc = profitCenterShortDesc;
		this.profitCenterLongDesc = profitCenterLongDesc;
		this.personResponse = personResponse;
		this.validFrom = validFrom;
		this.validTo = validTo;
		this.masterCostCenterTbls = masterCostCenterTbls;
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
		
	}

	// Property accessors

	/*public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}*/

	public Integer getProfitCenterId() {
		return this.profitCenterId;
	}

	public void setProfitCenterId(Integer profitCenterId) {
		this.profitCenterId = profitCenterId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterProfitCenterGroupTbl getMasterProfitCenterGroupTbl() {
		return this.masterProfitCenterGroupTbl;
	}

	public void setMasterProfitCenterGroupTbl(
			MasterProfitCenterGroupTbl masterProfitCenterGroupTbl) {
		this.masterProfitCenterGroupTbl = masterProfitCenterGroupTbl;
	}

	public MasterControlAreaTbl getMasterControlAreaTbl() {
		return this.masterControlAreaTbl;
	}

	public void setMasterControlAreaTbl(
			MasterControlAreaTbl masterControlAreaTbl) {
		this.masterControlAreaTbl = masterControlAreaTbl;
	}

	public String getProfitCenterCode() {
		return this.profitCenterCode;
	}

	public void setProfitCenterCode(String profitCenterCode) {
		this.profitCenterCode = profitCenterCode;
	}

	public String getProfitCenterShortDesc() {
		return this.profitCenterShortDesc;
	}

	public void setProfitCenterShortDesc(String profitCenterShortDesc) {
		this.profitCenterShortDesc = profitCenterShortDesc;
	}

	public String getProfitCenterLongDesc() {
		return this.profitCenterLongDesc;
	}

	public void setProfitCenterLongDesc(String profitCenterLongDesc) {
		this.profitCenterLongDesc = profitCenterLongDesc;
	}

	public String getPersonResponse() {
		return this.personResponse;
	}

	public void setPersonResponse(String personResponse) {
		this.personResponse = personResponse;
	}

	public Date getValidFrom() {
		return this.validFrom;
	}

	public void setValidFrom(Date validFrom) {
		this.validFrom = validFrom;
	}

	public Date getValidTo() {
		return this.validTo;
	}

	public void setValidTo(Date validTo) {
		this.validTo = validTo;
	}

	public Set getMasterCostCenterTbls() {
		return this.masterCostCenterTbls;
	}

	public void setMasterCostCenterTbls(Set masterCostCenterTbls) {
		this.masterCostCenterTbls = masterCostCenterTbls;
	}

	public Set getMasterMaterialServiceHeaderTbls() {
		return this.masterMaterialServiceHeaderTbls;
	}

	public void setMasterMaterialServiceHeaderTbls(
			Set masterMaterialServiceHeaderTbls) {
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

}