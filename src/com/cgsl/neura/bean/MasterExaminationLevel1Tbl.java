package com.cgsl.neura.bean;

public class MasterExaminationLevel1Tbl {

	private Long level1Id;
	private MasterExaminationTbl masterExaminationTbl;
	private String description;
	private String selectionType;
	private Byte isStaticText;
	private String staticText;
	
	
	public Long getLevel1Id() {
		return level1Id;
	}
	public void setLevel1Id(Long level1Id) {
		this.level1Id = level1Id;
	}
	public MasterExaminationTbl getMasterExaminationTbl() {
		return masterExaminationTbl;
	}
	public void setMasterExaminationTbl(MasterExaminationTbl masterExaminationTbl) {
		this.masterExaminationTbl = masterExaminationTbl;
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
	public Byte getIsStaticText() {
		return isStaticText;
	}
	public void setIsStaticText(Byte isStaticText) {
		this.isStaticText = isStaticText;
	}
	public String getStaticText() {
		return staticText;
	}
	public void setStaticText(String staticText) {
		this.staticText = staticText;
	}
	
	
}
