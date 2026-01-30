package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterControlAssgnmtTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterControlAssgnmtTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer controlAssgnmtId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterControlAreaTbl masterControlAreaTbl;

	// Constructors

	/** default constructor */
	public MasterControlAssgnmtTbl() {
	}

	/** full constructor */
	public MasterControlAssgnmtTbl(
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterControlAreaTbl masterControlAreaTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterControlAreaTbl = masterControlAreaTbl;
	}

	// Property accessors

	public Integer getControlAssgnmtId() {
		return this.controlAssgnmtId;
	}

	public void setControlAssgnmtId(Integer controlAssgnmtId) {
		this.controlAssgnmtId = controlAssgnmtId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterControlAreaTbl getMasterControlAreaTbl() {
		return this.masterControlAreaTbl;
	}

	public void setMasterControlAreaTbl(
			MasterControlAreaTbl masterControlAreaTbl) {
		this.masterControlAreaTbl = masterControlAreaTbl;
	}

}