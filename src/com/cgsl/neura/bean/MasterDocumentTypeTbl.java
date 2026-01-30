package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterDocumentTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDocumentTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer documentTypeId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterDocumentTypeTbl masterDocumentTypeTbl;
	private MasterLocationTbl masterLocationTbl;
	private String documentTypeCode;
	private String documentTypeDesc;
	private Byte isBlock;
	private Set masterDocumentTypeTbls = new HashSet(0);
	private Set documentTransactionTbls = new HashSet(0);
	private Set masterAccountDeterminationTbls = new HashSet(0);
	private Set transactionHeaderTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterDocumentTypeTbl() {
	}

	/** full constructor */
	public MasterDocumentTypeTbl(MasterServiceEntityTbl masterServiceEntityTbl,
			MasterDocumentTypeTbl masterDocumentTypeTbl,
			MasterLocationTbl masterLocationTbl, String documentTypeCode,
			String documentTypeDesc, Byte isBlock, Set masterDocumentTypeTbls,
			Set documentTransactionTbls, Set masterAccountDeterminationTbls,
			Set transactionHeaderTbls) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterDocumentTypeTbl = masterDocumentTypeTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.documentTypeCode = documentTypeCode;
		this.documentTypeDesc = documentTypeDesc;
		this.isBlock = isBlock;
		this.masterDocumentTypeTbls = masterDocumentTypeTbls;
		this.documentTransactionTbls = documentTransactionTbls;
		this.masterAccountDeterminationTbls = masterAccountDeterminationTbls;
		this.transactionHeaderTbls = transactionHeaderTbls;
	}

	// Property accessors

	public Integer getDocumentTypeId() {
		return this.documentTypeId;
	}

	public void setDocumentTypeId(Integer documentTypeId) {
		this.documentTypeId = documentTypeId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterDocumentTypeTbl getMasterDocumentTypeTbl() {
		return this.masterDocumentTypeTbl;
	}

	public void setMasterDocumentTypeTbl(
			MasterDocumentTypeTbl masterDocumentTypeTbl) {
		this.masterDocumentTypeTbl = masterDocumentTypeTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public String getDocumentTypeCode() {
		return this.documentTypeCode;
	}

	public void setDocumentTypeCode(String documentTypeCode) {
		this.documentTypeCode = documentTypeCode;
	}

	public String getDocumentTypeDesc() {
		return this.documentTypeDesc;
	}

	public void setDocumentTypeDesc(String documentTypeDesc) {
		this.documentTypeDesc = documentTypeDesc;
	}

	public Byte getIsBlock() {
		return this.isBlock;
	}

	public void setIsBlock(Byte isBlock) {
		this.isBlock = isBlock;
	}

	public Set getMasterDocumentTypeTbls() {
		return this.masterDocumentTypeTbls;
	}

	public void setMasterDocumentTypeTbls(Set masterDocumentTypeTbls) {
		this.masterDocumentTypeTbls = masterDocumentTypeTbls;
	}

	public Set getDocumentTransactionTbls() {
		return this.documentTransactionTbls;
	}

	public void setDocumentTransactionTbls(Set documentTransactionTbls) {
		this.documentTransactionTbls = documentTransactionTbls;
	}

	public Set getMasterAccountDeterminationTbls() {
		return this.masterAccountDeterminationTbls;
	}

	public void setMasterAccountDeterminationTbls(
			Set masterAccountDeterminationTbls) {
		this.masterAccountDeterminationTbls = masterAccountDeterminationTbls;
	}

	public Set getTransactionHeaderTbls() {
		return this.transactionHeaderTbls;
	}

	public void setTransactionHeaderTbls(Set transactionHeaderTbls) {
		this.transactionHeaderTbls = transactionHeaderTbls;
	}

}