package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterControlAreaTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterControlAreaTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer controlAreaId;
	private ChartOfAccountsTbl chartOfAccountsTbl;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl;
	private MasterFyVariantTbl masterFyVariantTbl;
	private String controlAreaCode;
	private String controlAreaDesc;
	private Set masterSecCostElementTbls = new HashSet(0);
	private Set masterProfitCenterTbls = new HashSet(0);
	private Set masterControlAssgnmtTbls = new HashSet(0);
	private Set masterPriCostElementTbls = new HashSet(0);
	private Set masterCostCenterTbls = new HashSet(0);
	private String updatedBy;
	private Date updatedDateTime;
	private String generatedBy;
	private Date generatedTime;
	private Date generatedDate;

	// Constructors

	/** default constructor */
	public MasterControlAreaTbl() {
	}

	/** minimal constructor */
	public MasterControlAreaTbl(MasterServiceEntityTbl masterServiceEntityTbl,
			String controlAreaDesc) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.controlAreaDesc = controlAreaDesc;
	}

	/** full constructor */
	public MasterControlAreaTbl(ChartOfAccountsTbl chartOfAccountsTbl,
			MasterCurrencyTbl masterCurrencyTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl,
			MasterFyVariantTbl masterFyVariantTbl, String controlAreaCode,
			String controlAreaDesc, Set masterSecCostElementTbls,
			Set masterProfitCenterTbls, Set masterControlAssgnmtTbls,
			Set masterPriCostElementTbls, Set masterCostCenterTbls) {
		this.chartOfAccountsTbl = chartOfAccountsTbl;
		this.masterCurrencyTbl = masterCurrencyTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterCostCenterHierarchyTbl = masterCostCenterHierarchyTbl;
		this.masterFyVariantTbl = masterFyVariantTbl;
		this.controlAreaCode = controlAreaCode;
		this.controlAreaDesc = controlAreaDesc;
		this.masterSecCostElementTbls = masterSecCostElementTbls;
		this.masterProfitCenterTbls = masterProfitCenterTbls;
		this.masterControlAssgnmtTbls = masterControlAssgnmtTbls;
		this.masterPriCostElementTbls = masterPriCostElementTbls;
		this.masterCostCenterTbls = masterCostCenterTbls;
	}

	// Property accessors

	public Integer getControlAreaId() {
		return this.controlAreaId;
	}

	public void setControlAreaId(Integer controlAreaId) {
		this.controlAreaId = controlAreaId;
	}

	public ChartOfAccountsTbl getChartOfAccountsTbl() {
		return this.chartOfAccountsTbl;
	}

	public void setChartOfAccountsTbl(ChartOfAccountsTbl chartOfAccountsTbl) {
		this.chartOfAccountsTbl = chartOfAccountsTbl;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return this.masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterCostCenterHierarchyTbl getMasterCostCenterHierarchyTbl() {
		return this.masterCostCenterHierarchyTbl;
	}

	public void setMasterCostCenterHierarchyTbl(
			MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl) {
		this.masterCostCenterHierarchyTbl = masterCostCenterHierarchyTbl;
	}

	public MasterFyVariantTbl getMasterFyVariantTbl() {
		return this.masterFyVariantTbl;
	}

	public void setMasterFyVariantTbl(MasterFyVariantTbl masterFyVariantTbl) {
		this.masterFyVariantTbl = masterFyVariantTbl;
	}

	public String getControlAreaCode() {
		return this.controlAreaCode;
	}

	public void setControlAreaCode(String controlAreaCode) {
		this.controlAreaCode = controlAreaCode;
	}

	public String getControlAreaDesc() {
		return this.controlAreaDesc;
	}

	public void setControlAreaDesc(String controlAreaDesc) {
		this.controlAreaDesc = controlAreaDesc;
	}

	public Set getMasterSecCostElementTbls() {
		return this.masterSecCostElementTbls;
	}

	public void setMasterSecCostElementTbls(Set masterSecCostElementTbls) {
		this.masterSecCostElementTbls = masterSecCostElementTbls;
	}

	public Set getMasterProfitCenterTbls() {
		return this.masterProfitCenterTbls;
	}

	public void setMasterProfitCenterTbls(Set masterProfitCenterTbls) {
		this.masterProfitCenterTbls = masterProfitCenterTbls;
	}

	public Set getMasterControlAssgnmtTbls() {
		return this.masterControlAssgnmtTbls;
	}

	public void setMasterControlAssgnmtTbls(Set masterControlAssgnmtTbls) {
		this.masterControlAssgnmtTbls = masterControlAssgnmtTbls;
	}

	public Set getMasterPriCostElementTbls() {
		return this.masterPriCostElementTbls;
	}

	public void setMasterPriCostElementTbls(Set masterPriCostElementTbls) {
		this.masterPriCostElementTbls = masterPriCostElementTbls;
	}

	public Set getMasterCostCenterTbls() {
		return this.masterCostCenterTbls;
	}

	public void setMasterCostCenterTbls(Set masterCostCenterTbls) {
		this.masterCostCenterTbls = masterCostCenterTbls;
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

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

}