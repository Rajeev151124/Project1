package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterTransactionTypesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterTransactionTypesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer transactionTypeId;
	private String transactionTypeCode;
	private String transactionTypeDesc;
	private String description;
	private Set roleAssignmentItemsTbls = new HashSet(0);
	private Set masterAccountDeterminationTbls = new HashSet(0);
	private Set masterRoleAssignmentTbls = new HashSet(0);
	private Set transactionHeaderTbls = new HashSet(0);
	//private Set masterAccDetTransactionTypesTbls = new HashSet(0);
	private Set masterMmfiIntegrationTbls = new HashSet(0);
	private Set documentTransactionTbls = new HashSet(0);
	private Set mmfiTransactionPostingTbls = new HashSet(0);
	private Set incomingInvoiceHeaderTbls = new HashSet(0);
    
	//new code
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Date generatedTime;
	
	// Constructors

	/** default constructor */
	public MasterTransactionTypesTbl() {
	}

	/** full constructor */
	public MasterTransactionTypesTbl(String transactionTypeCode,
			String transactionTypeDesc, String description,
			Set roleAssignmentItemsTbls, Set masterAccountDeterminationTbls,
			Set masterRoleAssignmentTbls, Set transactionHeaderTbls,
			//Set masterAccDetTransactionTypesTbls,
			Set masterMmfiIntegrationTbls, Set documentTransactionTbls,
			Set mmfiTransactionPostingTbls, Set incomingInvoiceHeaderTbls) {
		this.transactionTypeCode = transactionTypeCode;
		this.transactionTypeDesc = transactionTypeDesc;
		this.description = description;
		this.roleAssignmentItemsTbls = roleAssignmentItemsTbls;
		this.masterAccountDeterminationTbls = masterAccountDeterminationTbls;
		this.masterRoleAssignmentTbls = masterRoleAssignmentTbls;
		this.transactionHeaderTbls = transactionHeaderTbls;
		//this.masterAccDetTransactionTypesTbls = masterAccDetTransactionTypesTbls;
		this.masterMmfiIntegrationTbls = masterMmfiIntegrationTbls;
		this.documentTransactionTbls = documentTransactionTbls;
		this.mmfiTransactionPostingTbls = mmfiTransactionPostingTbls;
		this.incomingInvoiceHeaderTbls = incomingInvoiceHeaderTbls;
	}

	// Property accessors

	public Integer getTransactionTypeId() {
		return this.transactionTypeId;
	}

	public void setTransactionTypeId(Integer transactionTypeId) {
		this.transactionTypeId = transactionTypeId;
	}

	public String getTransactionTypeCode() {
		return this.transactionTypeCode;
	}

	public void setTransactionTypeCode(String transactionTypeCode) {
		this.transactionTypeCode = transactionTypeCode;
	}

	public String getTransactionTypeDesc() {
		return this.transactionTypeDesc;
	}

	public void setTransactionTypeDesc(String transactionTypeDesc) {
		this.transactionTypeDesc = transactionTypeDesc;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Set getRoleAssignmentItemsTbls() {
		return this.roleAssignmentItemsTbls;
	}

	public void setRoleAssignmentItemsTbls(Set roleAssignmentItemsTbls) {
		this.roleAssignmentItemsTbls = roleAssignmentItemsTbls;
	}

	public Set getMasterAccountDeterminationTbls() {
		return this.masterAccountDeterminationTbls;
	}

	public void setMasterAccountDeterminationTbls(
			Set masterAccountDeterminationTbls) {
		this.masterAccountDeterminationTbls = masterAccountDeterminationTbls;
	}

	public Set getMasterRoleAssignmentTbls() {
		return this.masterRoleAssignmentTbls;
	}

	public void setMasterRoleAssignmentTbls(Set masterRoleAssignmentTbls) {
		this.masterRoleAssignmentTbls = masterRoleAssignmentTbls;
	}

	public Set getTransactionHeaderTbls() {
		return this.transactionHeaderTbls;
	}

	public void setTransactionHeaderTbls(Set transactionHeaderTbls) {
		this.transactionHeaderTbls = transactionHeaderTbls;
	}

	/*public Set getMasterAccDetTransactionTypesTbls() {
		return this.masterAccDetTransactionTypesTbls;
	}

	public void setMasterAccDetTransactionTypesTbls(
			Set masterAccDetTransactionTypesTbls) {
		this.masterAccDetTransactionTypesTbls = masterAccDetTransactionTypesTbls;
	}*/

	public Set getMasterMmfiIntegrationTbls() {
		return this.masterMmfiIntegrationTbls;
	}

	public void setMasterMmfiIntegrationTbls(Set masterMmfiIntegrationTbls) {
		this.masterMmfiIntegrationTbls = masterMmfiIntegrationTbls;
	}

	public Set getDocumentTransactionTbls() {
		return this.documentTransactionTbls;
	}

	public void setDocumentTransactionTbls(Set documentTransactionTbls) {
		this.documentTransactionTbls = documentTransactionTbls;
	}

	public Set getMmfiTransactionPostingTbls() {
		return this.mmfiTransactionPostingTbls;
	}

	public void setMmfiTransactionPostingTbls(Set mmfiTransactionPostingTbls) {
		this.mmfiTransactionPostingTbls = mmfiTransactionPostingTbls;
	}

	public Set getIncomingInvoiceHeaderTbls() {
		return this.incomingInvoiceHeaderTbls;
	}

	public void setIncomingInvoiceHeaderTbls(Set incomingInvoiceHeaderTbls) {
		this.incomingInvoiceHeaderTbls = incomingInvoiceHeaderTbls;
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