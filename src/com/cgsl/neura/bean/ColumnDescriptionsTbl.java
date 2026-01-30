package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * ColumnDescriptionsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ColumnDescriptionsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer columnId;
	private TableDetailsTbl tableDetailsTbl;
	private String columnName;
	private String description;
	private Set auditDetailConfigTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public ColumnDescriptionsTbl() {
	}

	/** full constructor */
	public ColumnDescriptionsTbl(TableDetailsTbl tableDetailsTbl,
			String columnName, String description, Set auditDetailConfigTbls) {
		this.tableDetailsTbl = tableDetailsTbl;
		this.columnName = columnName;
		this.description = description;
		this.auditDetailConfigTbls = auditDetailConfigTbls;
	}

	// Property accessors

	public Integer getColumnId() {
		return this.columnId;
	}

	public void setColumnId(Integer columnId) {
		this.columnId = columnId;
	}

	public TableDetailsTbl getTableDetailsTbl() {
		return this.tableDetailsTbl;
	}

	public void setTableDetailsTbl(TableDetailsTbl tableDetailsTbl) {
		this.tableDetailsTbl = tableDetailsTbl;
	}

	public String getColumnName() {
		return this.columnName;
	}

	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Set getAuditDetailConfigTbls() {
		return this.auditDetailConfigTbls;
	}

	public void setAuditDetailConfigTbls(Set auditDetailConfigTbls) {
		this.auditDetailConfigTbls = auditDetailConfigTbls;
	}

}