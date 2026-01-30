package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;



public class AssgnExaminationDepartmentTbl extends ActionForm {

	// Fields

	private Integer id;
	private MasterExaminationTbl  masterExaminationTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	
	// Property accessors
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	
	public MasterExaminationTbl getMasterExaminationTbl() {
		return masterExaminationTbl;
	}
	public void setMasterExaminationTbl(MasterExaminationTbl masterExaminationTbl) {
		this.masterExaminationTbl = masterExaminationTbl;
	}
	
	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}
	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

}