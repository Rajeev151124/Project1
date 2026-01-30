package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterMmfiIntegrationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class MasterMmfiIntegrationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer mmfiIntegrationId;
	private MasterGlAccountTbl masterGlAccountTblByDebitGlAccountId;
	private MasterAccountKeyTbl masterAccountKeyTbl;
	private MasterMovementTypeTbl masterMovementTypeTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterValuationClassTbl masterValuationClassTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterGlAccountTbl masterGlAccountTblByCreditGlAccountId;
	private MasterGroupTbl masterGroupTbl;
	private String debitPostingKey;
	private String creditPostingKey;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private String generatedBy;
	
	//Extra Parameters
		public String accountType="";
		public String getAccountType() {
			return accountType;
		}

		public void setAccountType(String accountType) {
			this.accountType = accountType;
		}
	// Constructors

	/** default constructor */
	public MasterMmfiIntegrationTbl() {
	}

	/** minimal constructor */
	public MasterMmfiIntegrationTbl(MasterAccountKeyTbl masterAccountKeyTbl,
			MasterMovementTypeTbl masterMovementTypeTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterValuationClassTbl masterValuationClassTbl,
			MasterLocationTbl masterLocationTbl, MasterGroupTbl masterGroupTbl) {
		this.masterAccountKeyTbl = masterAccountKeyTbl;
		this.masterMovementTypeTbl = masterMovementTypeTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterValuationClassTbl = masterValuationClassTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterGroupTbl = masterGroupTbl;
	}

	/** full constructor */
	public MasterMmfiIntegrationTbl(
			MasterGlAccountTbl masterGlAccountTblByDebitGlAccountId,
			MasterAccountKeyTbl masterAccountKeyTbl,
			MasterMovementTypeTbl masterMovementTypeTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterValuationClassTbl masterValuationClassTbl,
			MasterLocationTbl masterLocationTbl,
			MasterGlAccountTbl masterGlAccountTblByCreditGlAccountId,
			MasterGroupTbl masterGroupTbl, String debitPostingKey,
			String creditPostingKey, String transactionTypeId) {
		this.masterGlAccountTblByDebitGlAccountId = masterGlAccountTblByDebitGlAccountId;
		this.masterAccountKeyTbl = masterAccountKeyTbl;
		this.masterMovementTypeTbl = masterMovementTypeTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterValuationClassTbl = masterValuationClassTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterGlAccountTblByCreditGlAccountId = masterGlAccountTblByCreditGlAccountId;
		this.masterGroupTbl = masterGroupTbl;
		this.debitPostingKey = debitPostingKey;
		this.creditPostingKey = creditPostingKey;
		
	}

	// Property accessors

	public Integer getMmfiIntegrationId() {
		return this.mmfiIntegrationId;
	}

	public void setMmfiIntegrationId(Integer mmfiIntegrationId) {
		this.mmfiIntegrationId = mmfiIntegrationId;
	}

	public MasterGlAccountTbl getMasterGlAccountTblByDebitGlAccountId() {
		return this.masterGlAccountTblByDebitGlAccountId;
	}

	public void setMasterGlAccountTblByDebitGlAccountId(
			MasterGlAccountTbl masterGlAccountTblByDebitGlAccountId) {
		this.masterGlAccountTblByDebitGlAccountId = masterGlAccountTblByDebitGlAccountId;
	}

	public MasterAccountKeyTbl getMasterAccountKeyTbl() {
		return this.masterAccountKeyTbl;
	}

	public void setMasterAccountKeyTbl(MasterAccountKeyTbl masterAccountKeyTbl) {
		this.masterAccountKeyTbl = masterAccountKeyTbl;
	}

	public MasterMovementTypeTbl getMasterMovementTypeTbl() {
		return this.masterMovementTypeTbl;
	}

	public void setMasterMovementTypeTbl(
			MasterMovementTypeTbl masterMovementTypeTbl) {
		this.masterMovementTypeTbl = masterMovementTypeTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterValuationClassTbl getMasterValuationClassTbl() {
		return this.masterValuationClassTbl;
	}

	public void setMasterValuationClassTbl(
			MasterValuationClassTbl masterValuationClassTbl) {
		this.masterValuationClassTbl = masterValuationClassTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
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

	public MasterTransactionTypesTbl getMasterTransactionTypesTbl() {
		return masterTransactionTypesTbl;
	}

	public void setMasterTransactionTypesTbl(
			MasterTransactionTypesTbl masterTransactionTypesTbl) {
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
}