package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterCostCenterTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCostCenterTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer costCenterId;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private MasterControlAreaTbl masterControlAreaTbl;
	private String costCenterCode;
	private String costCenterShortDesc;
	private String costCenterLongDesc;
	private MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl;
	private Date validFrom;
	private Date validTo;
	private Set costCenterAssignmentTbls = new HashSet(0);
	private Set masterPriCostElementTbls = new HashSet(0);
	private Set masterSecCostElementTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCostCenterTbl() {
	}

	/** full constructor */
	public MasterCostCenterTbl(MasterCurrencyTbl masterCurrencyTbl,
			MasterProfitCenterTbl masterProfitCenterTbl,
			MasterControlAreaTbl masterControlAreaTbl, String costCenterCode,
			String costCenterShortDesc, String costCenterLongDesc,
			Date validFrom, Date validTo,
			Set costCenterAssignmentTbls, Set masterPriCostElementTbls,
			Set masterSecCostElementTbls) {
		this.masterCurrencyTbl = masterCurrencyTbl;
		this.masterProfitCenterTbl = masterProfitCenterTbl;
		this.masterControlAreaTbl = masterControlAreaTbl;
		this.costCenterCode = costCenterCode;
		this.costCenterShortDesc = costCenterShortDesc;
		this.costCenterLongDesc = costCenterLongDesc;
		this.validFrom = validFrom;
		this.validTo = validTo;
		this.costCenterAssignmentTbls = costCenterAssignmentTbls;
		this.masterPriCostElementTbls = masterPriCostElementTbls;
		this.masterSecCostElementTbls = masterSecCostElementTbls;
	}

	// Property accessors

	public Integer getCostCenterId() {
		return this.costCenterId;
	}

	public void setCostCenterId(Integer costCenterId) {
		this.costCenterId = costCenterId;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return this.masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

	public MasterProfitCenterTbl getMasterProfitCenterTbl() {
		return this.masterProfitCenterTbl;
	}

	public void setMasterProfitCenterTbl(
			MasterProfitCenterTbl masterProfitCenterTbl) {
		this.masterProfitCenterTbl = masterProfitCenterTbl;
	}

	public MasterControlAreaTbl getMasterControlAreaTbl() {
		return this.masterControlAreaTbl;
	}

	public void setMasterControlAreaTbl(
			MasterControlAreaTbl masterControlAreaTbl) {
		this.masterControlAreaTbl = masterControlAreaTbl;
	}

	public String getCostCenterCode() {
		return this.costCenterCode;
	}

	public void setCostCenterCode(String costCenterCode) {
		this.costCenterCode = costCenterCode;
	}

	public String getCostCenterShortDesc() {
		return this.costCenterShortDesc;
	}

	public void setCostCenterShortDesc(String costCenterShortDesc) {
		this.costCenterShortDesc = costCenterShortDesc;
	}

	public String getCostCenterLongDesc() {
		return this.costCenterLongDesc;
	}

	public void setCostCenterLongDesc(String costCenterLongDesc) {
		this.costCenterLongDesc = costCenterLongDesc;
	}

	public MasterCostCenterHierarchyTbl getMasterCostCenterHierarchyTbl() {
		return masterCostCenterHierarchyTbl;
	}

	public void setMasterCostCenterHierarchyTbl(
			MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl) {
		this.masterCostCenterHierarchyTbl = masterCostCenterHierarchyTbl;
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

	public Set getCostCenterAssignmentTbls() {
		return this.costCenterAssignmentTbls;
	}

	public void setCostCenterAssignmentTbls(Set costCenterAssignmentTbls) {
		this.costCenterAssignmentTbls = costCenterAssignmentTbls;
	}

	public Set getMasterPriCostElementTbls() {
		return this.masterPriCostElementTbls;
	}

	public void setMasterPriCostElementTbls(Set masterPriCostElementTbls) {
		this.masterPriCostElementTbls = masterPriCostElementTbls;
	}

	public Set getMasterSecCostElementTbls() {
		return this.masterSecCostElementTbls;
	}

	public void setMasterSecCostElementTbls(Set masterSecCostElementTbls) {
		this.masterSecCostElementTbls = masterSecCostElementTbls;
	}

}