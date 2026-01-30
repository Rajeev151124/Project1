package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * AssignParametersTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class AssignParametersTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer assignParametersId;
	private MasterTestParametersTbl masterTestParametersTbl;
	private MasterTestTbl masterTestTbl;
	private String generatedBy;

	// Constructors

	/** default constructor */
	public AssignParametersTbl() {
	}

	/** minimal constructor */
	public AssignParametersTbl(MasterTestParametersTbl masterTestParametersTbl) {
		this.masterTestParametersTbl = masterTestParametersTbl;
	}

	/** full constructor */
	public AssignParametersTbl(MasterTestParametersTbl masterTestParametersTbl,
			MasterTestTbl masterTestTbl) {
		this.masterTestParametersTbl = masterTestParametersTbl;
		this.masterTestTbl = masterTestTbl;
	}

	// Property accessors

	public Integer getAssignParametersId() {
		return this.assignParametersId;
	}

	public void setAssignParametersId(Integer assignParametersId) {
		this.assignParametersId = assignParametersId;
	}

	public MasterTestParametersTbl getMasterTestParametersTbl() {
		return this.masterTestParametersTbl;
	}

	public void setMasterTestParametersTbl(
			MasterTestParametersTbl masterTestParametersTbl) {
		this.masterTestParametersTbl = masterTestParametersTbl;
	}

	public MasterTestTbl getMasterTestTbl() {
		return this.masterTestTbl;
	}

	public void setMasterTestTbl(MasterTestTbl masterTestTbl) {
		this.masterTestTbl = masterTestTbl;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	
	

}