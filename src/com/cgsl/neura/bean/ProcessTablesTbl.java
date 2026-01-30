package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * ProcessTablesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ProcessTablesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer processTablesId;
	private TableDetailsTbl tableDetailsTbl;
	private MasterProcessTbl masterProcessTbl;

	// Constructors

	/** default constructor */
	public ProcessTablesTbl() {
	}

	/** full constructor */
	public ProcessTablesTbl(TableDetailsTbl tableDetailsTbl,
			MasterProcessTbl masterProcessTbl) {
		this.tableDetailsTbl = tableDetailsTbl;
		this.masterProcessTbl = masterProcessTbl;
	}

	// Property accessors

	public Integer getProcessTablesId() {
		return this.processTablesId;
	}

	public void setProcessTablesId(Integer processTablesId) {
		this.processTablesId = processTablesId;
	}

	public TableDetailsTbl getTableDetailsTbl() {
		return this.tableDetailsTbl;
	}

	public void setTableDetailsTbl(TableDetailsTbl tableDetailsTbl) {
		this.tableDetailsTbl = tableDetailsTbl;
	}

	public MasterProcessTbl getMasterProcessTbl() {
		return this.masterProcessTbl;
	}

	public void setMasterProcessTbl(MasterProcessTbl masterProcessTbl) {
		this.masterProcessTbl = masterProcessTbl;
	}

}