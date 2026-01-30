package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterAccountDeterminationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAccountDeterminationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer masterAccountDeterminationId;
	private ChartOfAccountsTbl chartOfAccountsTbl;
	private MasterGlAccountTbl masterGlAccountTblByDebitGlAccountId;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterDocumentTypeTbl masterDocumentTypeTbl;
	private MasterPatientcategoryTbl masterPatientcategoryTbl;
	private MasterGlAccountTbl masterGlAccountTblByCreditGlAccountId;
	private MasterGroupTbl masterGroupTbl;
	private String debitPostingKey;
	private String creditPostingKey;
	private String generatedBy;
	// Constructors

	/** default constructor */
	public MasterAccountDeterminationTbl() {
	}

	/** minimal constructor */
	public MasterAccountDeterminationTbl(ChartOfAccountsTbl chartOfAccountsTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl, MasterGroupTbl masterGroupTbl) {
		this.chartOfAccountsTbl = chartOfAccountsTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterGroupTbl = masterGroupTbl;
	}

	/** full constructor */
	public MasterAccountDeterminationTbl(ChartOfAccountsTbl chartOfAccountsTbl,
			MasterGlAccountTbl masterGlAccountTblByDebitGlAccountId,
			MasterTransactionTypesTbl masterTransactionTypesTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl,
			MasterDocumentTypeTbl masterDocumentTypeTbl,
			MasterPatientcategoryTbl masterPatientcategoryTbl,
			MasterGlAccountTbl masterGlAccountTblByCreditGlAccountId,
			MasterGroupTbl masterGroupTbl, String debitPostingKey,
			String creditPostingKey) {
		this.chartOfAccountsTbl = chartOfAccountsTbl;
		this.masterGlAccountTblByDebitGlAccountId = masterGlAccountTblByDebitGlAccountId;
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterDocumentTypeTbl = masterDocumentTypeTbl;
		this.masterPatientcategoryTbl = masterPatientcategoryTbl;
		this.masterGlAccountTblByCreditGlAccountId = masterGlAccountTblByCreditGlAccountId;
		this.masterGroupTbl = masterGroupTbl;
		this.debitPostingKey = debitPostingKey;
		this.creditPostingKey = creditPostingKey;
	}

	// Property accessors

	public Integer getMasterAccountDeterminationId() {
		return this.masterAccountDeterminationId;
	}

	public void setMasterAccountDeterminationId(
			Integer masterAccountDeterminationId) {
		this.masterAccountDeterminationId = masterAccountDeterminationId;
	}

	public ChartOfAccountsTbl getChartOfAccountsTbl() {
		return this.chartOfAccountsTbl;
	}

	public void setChartOfAccountsTbl(ChartOfAccountsTbl chartOfAccountsTbl) {
		this.chartOfAccountsTbl = chartOfAccountsTbl;
	}

	public MasterGlAccountTbl getMasterGlAccountTblByDebitGlAccountId() {
		return this.masterGlAccountTblByDebitGlAccountId;
	}

	public void setMasterGlAccountTblByDebitGlAccountId(
			MasterGlAccountTbl masterGlAccountTblByDebitGlAccountId) {
		this.masterGlAccountTblByDebitGlAccountId = masterGlAccountTblByDebitGlAccountId;
	}

	public MasterTransactionTypesTbl getMasterTransactionTypesTbl() {
		return this.masterTransactionTypesTbl;
	}

	public void setMasterTransactionTypesTbl(
			MasterTransactionTypesTbl masterTransactionTypesTbl) {
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterDocumentTypeTbl getMasterDocumentTypeTbl() {
		return this.masterDocumentTypeTbl;
	}

	public void setMasterDocumentTypeTbl(
			MasterDocumentTypeTbl masterDocumentTypeTbl) {
		this.masterDocumentTypeTbl = masterDocumentTypeTbl;
	}

	public MasterPatientcategoryTbl getMasterPatientcategoryTbl() {
		return this.masterPatientcategoryTbl;
	}

	public void setMasterPatientcategoryTbl(
			MasterPatientcategoryTbl masterPatientcategoryTbl) {
		this.masterPatientcategoryTbl = masterPatientcategoryTbl;
	}

	public MasterGlAccountTbl getMasterGlAccountTblByCreditGlAccountId() {
		return this.masterGlAccountTblByCreditGlAccountId;
	}

	public void setMasterGlAccountTblByCreditGlAccountId(
			MasterGlAccountTbl masterGlAccountTblByCreditGlAccountId) {
		this.masterGlAccountTblByCreditGlAccountId = masterGlAccountTblByCreditGlAccountId;
	}

	public MasterGroupTbl getMasterGroupTbl() {
		return this.masterGroupTbl;
	}

	public void setMasterGroupTbl(MasterGroupTbl masterGroupTbl) {
		this.masterGroupTbl = masterGroupTbl;
	}

	public String getDebitPostingKey() {
		return this.debitPostingKey;
	}

	public void setDebitPostingKey(String debitPostingKey) {
		this.debitPostingKey = debitPostingKey;
	}

	public String getCreditPostingKey() {
		return this.creditPostingKey;
	}

	public void setCreditPostingKey(String creditPostingKey) {
		this.creditPostingKey = creditPostingKey;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

}