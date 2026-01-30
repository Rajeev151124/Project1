package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * TableDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class TableDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer tableId;
	private String tableName;
	private Set processTablesTbls = new HashSet(0);
	private Set columnDescriptionsTbls = new HashSet(0);
	private Set auditDetailConfigTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public TableDetailsTbl() {
	}

	/** full constructor */
	public TableDetailsTbl(String tableName, Set processTablesTbls,
			Set columnDescriptionsTbls, Set auditDetailConfigTbls) {
		this.tableName = tableName;
		this.processTablesTbls = processTablesTbls;
		this.columnDescriptionsTbls = columnDescriptionsTbls;
		this.auditDetailConfigTbls = auditDetailConfigTbls;
	}

	// Property accessors

	public Integer getTableId() {
		return this.tableId;
	}

	public void setTableId(Integer tableId) {
		this.tableId = tableId;
	}

	public String getTableName() {
		return this.tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public Set getProcessTablesTbls() {
		return this.processTablesTbls;
	}

	public void setProcessTablesTbls(Set processTablesTbls) {
		this.processTablesTbls = processTablesTbls;
	}

	public Set getColumnDescriptionsTbls() {
		return this.columnDescriptionsTbls;
	}

	public void setColumnDescriptionsTbls(Set columnDescriptionsTbls) {
		this.columnDescriptionsTbls = columnDescriptionsTbls;
	}

	public Set getAuditDetailConfigTbls() {
		return this.auditDetailConfigTbls;
	}

	public void setAuditDetailConfigTbls(Set auditDetailConfigTbls) {
		this.auditDetailConfigTbls = auditDetailConfigTbls;
	}

}