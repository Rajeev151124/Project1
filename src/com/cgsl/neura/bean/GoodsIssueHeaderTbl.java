package com.cgsl.neura.bean;

import java.util.Date;
import java.util.Set;

/**
 * GoodsIssueHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class GoodsIssueHeaderTbl implements java.io.Serializable {

	// Fields

	private String materialDocumentId;
	private MasterMovementTypeTbl masterMovementTypeTbl;
	private String documentId;
	private String transactionId;
	private Date documentDate;
	private Date postingDate;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	

	// Constructors

	/** default constructor */
	public GoodsIssueHeaderTbl() {
	}

	/** full constructor */
	public GoodsIssueHeaderTbl(MasterMovementTypeTbl masterMovementTypeTbl,
			String documentId, String transactionId, Date documentDate,
			Date postingDate, Date generatedDate, String generatedBy,
			Date generatedTime, Set grGiTpReturnTbls, Set goodsIssueItemTbls,
			Set grGiTpCancellationTbls) {
		this.masterMovementTypeTbl = masterMovementTypeTbl;
		this.documentId = documentId;
		this.transactionId = transactionId;
		this.documentDate = documentDate;
		this.postingDate = postingDate;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
		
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

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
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

	

	

}