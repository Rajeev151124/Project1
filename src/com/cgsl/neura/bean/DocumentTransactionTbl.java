package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * DocumentTransactionTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DocumentTransactionTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer documentTransactionId;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterDocumentTypeTbl masterDocumentTypeTbl;

	// Constructors

	/** default constructor */
	public DocumentTransactionTbl() {
	}

	/** full constructor */
	public DocumentTransactionTbl(
			MasterTransactionTypesTbl masterTransactionTypesTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl,
			MasterDocumentTypeTbl masterDocumentTypeTbl) {
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterDocumentTypeTbl = masterDocumentTypeTbl;
	}

	// Property accessors

	public Integer getDocumentTransactionId() {
		return this.documentTransactionId;
	}

	public void setDocumentTransactionId(Integer documentTransactionId) {
		this.documentTransactionId = documentTransactionId;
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

}