package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class MasterChiefComplaintsLevel1Tbl extends ActionForm{

	
	private Long id ;
	private MasterCheifComplaintsNewTbl masterCheifComplaintNewTbl;
	private String description;
	
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public MasterCheifComplaintsNewTbl getMasterCheifComplaintNewTbl() {
		return masterCheifComplaintNewTbl;
	}
	public void setMasterCheifComplaintNewTbl(
			MasterCheifComplaintsNewTbl masterCheifComplaintNewTbl) {
		this.masterCheifComplaintNewTbl = masterCheifComplaintNewTbl;
	}
	
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	
}
