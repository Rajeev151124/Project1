package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * AuditDetailConfigTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AuditDetailConfigTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer changedDetailId;
	private UserProfilesTbl userProfilesTbl;
	private AuditHeaderConfigTbl auditHeaderConfigTbl;
	private ColumnDescriptionsTbl columnDescriptionsTbl;
	private TableDetailsTbl tableDetailsTbl;
	private String documentId;
	private String indicator;
	private String oldValue;
	private String newValue;
	private Date generatedDate;

	// Constructors

	/** default constructor */
	public AuditDetailConfigTbl() {
	}

	/** full constructor */
	public AuditDetailConfigTbl(UserProfilesTbl userProfilesTbl,
			AuditHeaderConfigTbl auditHeaderConfigTbl,
			ColumnDescriptionsTbl columnDescriptionsTbl,
			TableDetailsTbl tableDetailsTbl, String documentId,
			String indicator, String oldValue, String newValue,
			Date generatedDate) {
		this.userProfilesTbl = userProfilesTbl;
		this.auditHeaderConfigTbl = auditHeaderConfigTbl;
		this.columnDescriptionsTbl = columnDescriptionsTbl;
		this.tableDetailsTbl = tableDetailsTbl;
		this.documentId = documentId;
		this.indicator = indicator;
		this.oldValue = oldValue;
		this.newValue = newValue;
		this.generatedDate = generatedDate;
	}

	// Property accessors

	public Integer getChangedDetailId() {
		return this.changedDetailId;
	}

	public void setChangedDetailId(Integer changedDetailId) {
		this.changedDetailId = changedDetailId;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return this.userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public AuditHeaderConfigTbl getAuditHeaderConfigTbl() {
		return this.auditHeaderConfigTbl;
	}

	public void setAuditHeaderConfigTbl(
			AuditHeaderConfigTbl auditHeaderConfigTbl) {
		this.auditHeaderConfigTbl = auditHeaderConfigTbl;
	}

	public ColumnDescriptionsTbl getColumnDescriptionsTbl() {
		return this.columnDescriptionsTbl;
	}

	public void setColumnDescriptionsTbl(
			ColumnDescriptionsTbl columnDescriptionsTbl) {
		this.columnDescriptionsTbl = columnDescriptionsTbl;
	}

	public TableDetailsTbl getTableDetailsTbl() {
		return this.tableDetailsTbl;
	}

	public void setTableDetailsTbl(TableDetailsTbl tableDetailsTbl) {
		this.tableDetailsTbl = tableDetailsTbl;
	}

	public String getDocumentId() {
		return this.documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public String getIndicator() {
		return this.indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public String getOldValue() {
		return this.oldValue;
	}

	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	public String getNewValue() {
		return this.newValue;
	}

	public void setNewValue(String newValue) {
		this.newValue = newValue;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

}