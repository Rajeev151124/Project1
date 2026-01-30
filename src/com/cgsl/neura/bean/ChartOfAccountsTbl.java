package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * ChartOfAccountsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ChartOfAccountsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer chartOfAccountsId;
	private MasterLanguageTbl masterLanguageTbl;
	private String chartOfAccountsCode;
	private String chartOfAccountsDesc;
	private Integer lengthOfGlAccount;
	private String controllingIntegration;
	private Byte chartOfAccountsBlocked;
	private Set transactionHeaderTbls = new HashSet(0);
	private Set masterControlAreaTbls = new HashSet(0);
	private Set masterAccountDeterminationTbls = new HashSet(0);
	private Set masterAccountGroupAssignmentTbls = new HashSet(0);
	private Set masterCoaSeAssignmentTbls = new HashSet(0);
	private String updatedBy;
	private Date updatedTime;
	private String generatedBy;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public ChartOfAccountsTbl() {
	}

	/** minimal constructor */
	public ChartOfAccountsTbl(String chartOfAccountsCode) {
		this.chartOfAccountsCode = chartOfAccountsCode;
	}

	/** full constructor */
	public ChartOfAccountsTbl(MasterLanguageTbl masterLanguageTbl,
			String chartOfAccountsCode, String chartOfAccountsDesc,
			Integer lengthOfGlAccount, String controllingIntegration,
			Byte chartOfAccountsBlocked, Set transactionHeaderTbls,
			Set masterControlAreaTbls, Set masterAccountDeterminationTbls,
			Set masterAccountGroupAssignmentTbls, Set masterCoaSeAssignmentTbls) {
		this.masterLanguageTbl = masterLanguageTbl;
		this.chartOfAccountsCode = chartOfAccountsCode;
		this.chartOfAccountsDesc = chartOfAccountsDesc;
		this.lengthOfGlAccount = lengthOfGlAccount;
		this.controllingIntegration = controllingIntegration;
		this.chartOfAccountsBlocked = chartOfAccountsBlocked;
		this.transactionHeaderTbls = transactionHeaderTbls;
		this.masterControlAreaTbls = masterControlAreaTbls;
		this.masterAccountDeterminationTbls = masterAccountDeterminationTbls;
		this.masterAccountGroupAssignmentTbls = masterAccountGroupAssignmentTbls;
		this.masterCoaSeAssignmentTbls = masterCoaSeAssignmentTbls;
	}

	// Property accessors

	public Integer getChartOfAccountsId() {
		return this.chartOfAccountsId;
	}

	public void setChartOfAccountsId(Integer chartOfAccountsId) {
		this.chartOfAccountsId = chartOfAccountsId;
	}

	public MasterLanguageTbl getMasterLanguageTbl() {
		return this.masterLanguageTbl;
	}

	public void setMasterLanguageTbl(MasterLanguageTbl masterLanguageTbl) {
		this.masterLanguageTbl = masterLanguageTbl;
	}

	public String getChartOfAccountsCode() {
		return this.chartOfAccountsCode;
	}

	public void setChartOfAccountsCode(String chartOfAccountsCode) {
		this.chartOfAccountsCode = chartOfAccountsCode;
	}

	public String getChartOfAccountsDesc() {
		return this.chartOfAccountsDesc;
	}

	public void setChartOfAccountsDesc(String chartOfAccountsDesc) {
		this.chartOfAccountsDesc = chartOfAccountsDesc;
	}

	public Integer getLengthOfGlAccount() {
		return this.lengthOfGlAccount;
	}

	public void setLengthOfGlAccount(Integer lengthOfGlAccount) {
		this.lengthOfGlAccount = lengthOfGlAccount;
	}

	public String getControllingIntegration() {
		return this.controllingIntegration;
	}

	public void setControllingIntegration(String controllingIntegration) {
		this.controllingIntegration = controllingIntegration;
	}

	public Byte getChartOfAccountsBlocked() {
		return this.chartOfAccountsBlocked;
	}

	public void setChartOfAccountsBlocked(Byte chartOfAccountsBlocked) {
		this.chartOfAccountsBlocked = chartOfAccountsBlocked;
	}

	public Set getTransactionHeaderTbls() {
		return this.transactionHeaderTbls;
	}

	public void setTransactionHeaderTbls(Set transactionHeaderTbls) {
		this.transactionHeaderTbls = transactionHeaderTbls;
	}

	public Set getMasterControlAreaTbls() {
		return this.masterControlAreaTbls;
	}

	public void setMasterControlAreaTbls(Set masterControlAreaTbls) {
		this.masterControlAreaTbls = masterControlAreaTbls;
	}

	public Set getMasterAccountDeterminationTbls() {
		return this.masterAccountDeterminationTbls;
	}

	public void setMasterAccountDeterminationTbls(
			Set masterAccountDeterminationTbls) {
		this.masterAccountDeterminationTbls = masterAccountDeterminationTbls;
	}

	public Set getMasterAccountGroupAssignmentTbls() {
		return this.masterAccountGroupAssignmentTbls;
	}

	public void setMasterAccountGroupAssignmentTbls(
			Set masterAccountGroupAssignmentTbls) {
		this.masterAccountGroupAssignmentTbls = masterAccountGroupAssignmentTbls;
	}

	public Set getMasterCoaSeAssignmentTbls() {
		return this.masterCoaSeAssignmentTbls;
	}

	public void setMasterCoaSeAssignmentTbls(Set masterCoaSeAssignmentTbls) {
		this.masterCoaSeAssignmentTbls = masterCoaSeAssignmentTbls;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedTime() {
		return updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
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

}