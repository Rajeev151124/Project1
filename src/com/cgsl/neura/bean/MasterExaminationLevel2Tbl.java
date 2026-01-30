package com.cgsl.neura.bean;

public class MasterExaminationLevel2Tbl {

	private Long level2Id;
	private MasterExaminationLevel1Tbl masterExaminationLevel1Tbl;
	private String description;
	private String selectionType;
	private String label1Name;
	private String label2Name;
	
	
	public Long getLevel2Id() {
		return level2Id;
	}
	public void setLevel2Id(Long level2Id) {
		this.level2Id = level2Id;
	}
	public MasterExaminationLevel1Tbl getMasterExaminationLevel1Tbl() {
		return masterExaminationLevel1Tbl;
	}
	public void setMasterExaminationLevel1Tbl(
			MasterExaminationLevel1Tbl masterExaminationLevel1Tbl) {
		this.masterExaminationLevel1Tbl = masterExaminationLevel1Tbl;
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
	public String getLabel1Name() {
		return label1Name;
	}
	public void setLabel1Name(String label1Name) {
		this.label1Name = label1Name;
	}
	public String getLabel2Name() {
		return label2Name;
	}
	public void setLabel2Name(String label2Name) {
		this.label2Name = label2Name;
	}
	
	
	
}
