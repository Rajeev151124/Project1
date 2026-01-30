package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * GeneralExamDeptAssgnTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class GeneralExamDeptAssgnTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long generalExamDeptAssgnId;
	private MasterGeneralExaminationTbl masterGeneralExaminationTbl;

	private MasterDepartmentTbl masterDepartmentTbl;
	// Property accessors

	public Long getGeneralExamDeptAssgnId() {
		return this.generalExamDeptAssgnId;
	}

	public void setGeneralExamDeptAssgnId(Long generalExamDeptAssgnId) {
		this.generalExamDeptAssgnId = generalExamDeptAssgnId;
	}

	public MasterGeneralExaminationTbl getMasterGeneralExaminationTbl() {
		return this.masterGeneralExaminationTbl;
	}

	public void setMasterGeneralExaminationTbl(
			MasterGeneralExaminationTbl masterGeneralExaminationTbl) {
		this.masterGeneralExaminationTbl = masterGeneralExaminationTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

}