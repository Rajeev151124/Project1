package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * AuditHeaderAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AuditHeaderAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer auditAssignmentId;
	private UserProfilesTbl userProfilesTbl;
	private String transactionType;
	private Integer documentId;
	private String documentDesc;
	private Integer columnId;
	private String columnName;
	private String assigmentDesc;
	private Date generatedDate;

	// Constructors

	/** default constructor */
	public AuditHeaderAssignmentTbl() {
	}

	/** minimal constructor */
	public AuditHeaderAssignmentTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	/** full constructor */
	public AuditHeaderAssignmentTbl(UserProfilesTbl userProfilesTbl,
			String transactionType, Integer documentId, String documentDesc,
			Integer columnId, String columnName, String assigmentDesc,
			Date generatedDate) {
		this.userProfilesTbl = userProfilesTbl;
		this.transactionType = transactionType;
		this.documentId = documentId;
		this.documentDesc = documentDesc;
		this.columnId = columnId;
		this.columnName = columnName;
		this.assigmentDesc = assigmentDesc;
		this.generatedDate = generatedDate;
	}

	// Property accessors

	public Integer getAuditAssignmentId() {
		return this.auditAssignmentId;
	}

	public void setAuditAssignmentId(Integer auditAssignmentId) {
		this.auditAssignmentId = auditAssignmentId;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return this.userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public String getTransactionType() {
		return this.transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public Integer getDocumentId() {
		return this.documentId;
	}

	public void setDocumentId(Integer documentId) {
		this.documentId = documentId;
	}

	public String getDocumentDesc() {
		return this.documentDesc;
	}

	public void setDocumentDesc(String documentDesc) {
		this.documentDesc = documentDesc;
	}

	public Integer getColumnId() {
		return this.columnId;
	}

	public void setColumnId(Integer columnId) {
		this.columnId = columnId;
	}

	public String getColumnName() {
		return this.columnName;
	}

	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}

	public String getAssigmentDesc() {
		return this.assigmentDesc;
	}

	public void setAssigmentDesc(String assigmentDesc) {
		this.assigmentDesc = assigmentDesc;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

}