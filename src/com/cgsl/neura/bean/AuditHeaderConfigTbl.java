package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * AuditHeaderConfigTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AuditHeaderConfigTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer changedHeaderId;
	private UserProfilesTbl userProfilesTbl;
	private String transactionId;
	private String documentId;
	private Date generatedDate;
	private Set auditDetailConfigTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public AuditHeaderConfigTbl() {
	}

	/** minimal constructor */
	public AuditHeaderConfigTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	/** full constructor */
	public AuditHeaderConfigTbl(UserProfilesTbl userProfilesTbl,
			String transactionId, String documentId, Date generatedDate,
			Set auditDetailConfigTbls) {
		this.userProfilesTbl = userProfilesTbl;
		this.transactionId = transactionId;
		this.documentId = documentId;
		this.generatedDate = generatedDate;
		this.auditDetailConfigTbls = auditDetailConfigTbls;
	}

	// Property accessors

	public Integer getChangedHeaderId() {
		return this.changedHeaderId;
	}

	public void setChangedHeaderId(Integer changedHeaderId) {
		this.changedHeaderId = changedHeaderId;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return this.userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public String getTransactionId() {
		return this.transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getDocumentId() {
		return this.documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Set getAuditDetailConfigTbls() {
		return this.auditDetailConfigTbls;
	}

	public void setAuditDetailConfigTbls(Set auditDetailConfigTbls) {
		this.auditDetailConfigTbls = auditDetailConfigTbls;
	}

}