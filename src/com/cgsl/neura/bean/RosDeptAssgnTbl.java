package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * RosDeptAssgnTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class RosDeptAssgnTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long rosDeptAssgnId;
	private MasterReviewSystemsTbl masterReviewSystemsTbl;
	private MasterDepartmentTbl masterDepartmentTbl;

	// Property accessors

	public Long getRosDeptAssgnId() {
		return this.rosDeptAssgnId;
	}

	public void setRosDeptAssgnId(Long rosDeptAssgnId) {
		this.rosDeptAssgnId = rosDeptAssgnId;
	}

	public MasterReviewSystemsTbl getMasterReviewSystemsTbl() {
		return this.masterReviewSystemsTbl;
	}

	public void setMasterReviewSystemsTbl(
			MasterReviewSystemsTbl masterReviewSystemsTbl) {
		this.masterReviewSystemsTbl = masterReviewSystemsTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

}