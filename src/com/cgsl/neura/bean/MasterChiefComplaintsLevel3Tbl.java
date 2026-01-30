package com.cgsl.neura.bean;

public class MasterChiefComplaintsLevel3Tbl {

	private int id;
	private MasterChiefComplaintsLevel2Tbl masteChiefComplaintsLevel2Tbl;
	private String description ;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	public MasterChiefComplaintsLevel2Tbl getMasteChiefComplaintsLevel2Tbl() {
		return masteChiefComplaintsLevel2Tbl;
	}
	public void setMasteChiefComplaintsLevel2Tbl(
			MasterChiefComplaintsLevel2Tbl masteChiefComplaintsLevel2Tbl) {
		this.masteChiefComplaintsLevel2Tbl = masteChiefComplaintsLevel2Tbl;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	
}
