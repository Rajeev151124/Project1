package com.cgsl.neura.bean;


import org.apache.struts.action.ActionForm;

/**
 * MasterCheifComplaintsNewTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCheifComplaintsNewTbl extends ActionForm {

	// Fields

	private Integer chiefComplaintId;
	private String chiefComplaintDesc;
	// Property accessors
	

	public Integer getChiefComplaintId() {
		return this.chiefComplaintId;
	}

	public void setChiefComplaintId(Integer chiefComplaintId) {
		this.chiefComplaintId = chiefComplaintId;
	}

	public String getChiefComplaintDesc() {
		return this.chiefComplaintDesc;
	}

	public void setChiefComplaintDesc(String chiefComplaintDesc) {
		this.chiefComplaintDesc = chiefComplaintDesc;
	}

}