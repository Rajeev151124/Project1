package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * TransferPostingHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class TransferPostingHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String materialDocumentId;
	private MasterMovementTypeTbl masterMovementTypeTbl;
	private String documentId;
	private String transactionId;
	private Date documentDate;
	private Date postingDate;
	private Date genetatedDate;
	private String generatedBy;
	private Date generatedTime;
	private Set transferPostingItemTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public TransferPostingHeaderTbl() {
	}

	/** full constructor */
	public TransferPostingHeaderTbl(
			MasterMovementTypeTbl masterMovementTypeTbl, String documentId,
			String transactionId, Date documentDate, Date postingDate,
			Date genetatedDate, String generatedBy, Date generatedTime,
			Set transferPostingItemTbls) {
		this.masterMovementTypeTbl = masterMovementTypeTbl;
		this.documentId = documentId;
		this.transactionId = transactionId;
		this.documentDate = documentDate;
		this.postingDate = postingDate;
		this.genetatedDate = genetatedDate;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
		this.transferPostingItemTbls = transferPostingItemTbls;
	}

	// Property accessors

	public String getMaterialDocumentId() {
		return this.materialDocumentId;
	}

	public void setMaterialDocumentId(String materialDocumentId) {
		this.materialDocumentId = materialDocumentId;
	}

	public MasterMovementTypeTbl getMasterMovementTypeTbl() {
		return this.masterMovementTypeTbl;
	}

	public void setMasterMovementTypeTbl(
			MasterMovementTypeTbl masterMovementTypeTbl) {
		this.masterMovementTypeTbl = masterMovementTypeTbl;
	}

	public String getDocumentId() {
		return this.documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public String getTransactionId() {
		return this.transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public Date getDocumentDate() {
		return this.documentDate;
	}

	public void setDocumentDate(Date documentDate) {
		this.documentDate = documentDate;
	}

	public Date getPostingDate() {
		return this.postingDate;
	}

	public void setPostingDate(Date postingDate) {
		this.postingDate = postingDate;
	}

	public Date getGenetatedDate() {
		return this.genetatedDate;
	}

	public void setGenetatedDate(Date genetatedDate) {
		this.genetatedDate = genetatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Set getTransferPostingItemTbls() {
		return this.transferPostingItemTbls;
	}

	public void setTransferPostingItemTbls(Set transferPostingItemTbls) {
		this.transferPostingItemTbls = transferPostingItemTbls;
	}

}