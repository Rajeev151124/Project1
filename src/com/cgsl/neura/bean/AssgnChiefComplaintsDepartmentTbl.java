package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;



public class AssgnChiefComplaintsDepartmentTbl extends ActionForm {

	// Fields

	private Integer id;
	private MasterCheifComplaintsNewTbl  masterCheifComplaintsNewTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	
	// Property accessors
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public MasterCheifComplaintsNewTbl getMasterCheifComplaintsNewTbl() {
		return masterCheifComplaintsNewTbl;
	}
	public void setMasterCheifComplaintsNewTbl(
			MasterCheifComplaintsNewTbl masterCheifComplaintsNewTbl) {
		this.masterCheifComplaintsNewTbl = masterCheifComplaintsNewTbl;
	}
	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}
	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

}