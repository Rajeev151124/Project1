package com.cgsl.neura.bean;

public class MasterChiefComplaintsLevel2Tbl {

	private Long id;
	private MasterChiefComplaintsLevel1Tbl masterChiefComplaintsLevel1Tbl;
	private String description;
	private String selectionType;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public MasterChiefComplaintsLevel1Tbl getMasterChiefComplaintsLevel1Tbl() {
		return masterChiefComplaintsLevel1Tbl;
	}
	public void setMasterChiefComplaintsLevel1Tbl(
			MasterChiefComplaintsLevel1Tbl masterChiefComplaintsLevel1Tbl) {
		this.masterChiefComplaintsLevel1Tbl = masterChiefComplaintsLevel1Tbl;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getSelectionType() {
		return selectionType;
	}
	public void setSelectionType(String selectionType) {
		this.selectionType = selectionType;
	}
	
	
	
}
