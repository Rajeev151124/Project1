package com.cgsl.neura.bean;


import org.apache.struts.action.ActionForm;

/**
 * MasterCheifComplaintsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCheifComplaintsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer chiefComplaintId;
	private String chiefComplaintDesc;
	private MasterCheifComplaintsSubhdrTbl masterCheifComplaintsSubhdrTbl;
	

	// Property accessors
	

	public Integer getChiefComplaintId() {
		return this.chiefComplaintId;
	}

	public MasterCheifComplaintsSubhdrTbl getMasterCheifComplaintsSubhdrTbl() {
		return masterCheifComplaintsSubhdrTbl;
	}

	public void setMasterCheifComplaintsSubhdrTbl(
			MasterCheifComplaintsSubhdrTbl masterCheifComplaintsSubhdrTbl) {
		this.masterCheifComplaintsSubhdrTbl = masterCheifComplaintsSubhdrTbl;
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