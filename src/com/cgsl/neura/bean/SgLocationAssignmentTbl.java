package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * SgLocationAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class SgLocationAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer sgLocationAssignmentId;
	private MasterLocationTbl masterLocationTbl;
	private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl;

	// Constructors

	/** default constructor */
	public SgLocationAssignmentTbl() {
	}

	/** minimal constructor */
	public SgLocationAssignmentTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	/** full constructor */
	public SgLocationAssignmentTbl(MasterLocationTbl masterLocationTbl,
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl) {
		this.masterLocationTbl = masterLocationTbl;
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
	}

	// Property accessors

	public Integer getSgLocationAssignmentId() {
		return this.sgLocationAssignmentId;
	}

	public void setSgLocationAssignmentId(Integer sgLocationAssignmentId) {
		this.sgLocationAssignmentId = sgLocationAssignmentId;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterServiceMaterialGroupTbl getMasterServiceMaterialGroupTbl() {
		return this.masterServiceMaterialGroupTbl;
	}

	public void setMasterServiceMaterialGroupTbl(
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl) {
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
	}

}