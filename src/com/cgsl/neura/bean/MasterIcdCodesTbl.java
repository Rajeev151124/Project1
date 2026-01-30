package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterIcdCodesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterIcdCodesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer icdCodeId;
	private String icdCodeShortDesc;
	private String icdCodeLongDesc;
	private String chapter;
	private String tittle;
	private String codeGroup;
	private String codeGroupDesc;
	private String codeSubGroup;
	private String codeSubGroupDesc;
	private String codeSubGroupLevel;
	private String codeSubGroupLevelDesc;
	private String codeType;
	private String codeTypeDesc;

	// Constructors

	/** default constructor */
	public MasterIcdCodesTbl() {
	}

	/** full constructor */
	public MasterIcdCodesTbl(String icdCodeShortDesc, String icdCodeLongDesc,
			String chapter, String tittle, String codeGroup,
			String codeGroupDesc, String codeSubGroup, String codeSubGroupDesc,
			String codeSubGroupLevel, String codeSubGroupLevelDesc,
			String codeType, String codeTypeDesc) {
		this.icdCodeShortDesc = icdCodeShortDesc;
		this.icdCodeLongDesc = icdCodeLongDesc;
		this.chapter = chapter;
		this.tittle = tittle;
		this.codeGroup = codeGroup;
		this.codeGroupDesc = codeGroupDesc;
		this.codeSubGroup = codeSubGroup;
		this.codeSubGroupDesc = codeSubGroupDesc;
		this.codeSubGroupLevel = codeSubGroupLevel;
		this.codeSubGroupLevelDesc = codeSubGroupLevelDesc;
		this.codeType = codeType;
		this.codeTypeDesc = codeTypeDesc;
	}

	// Property accessors

	public Integer getIcdCodeId() {
		return this.icdCodeId;
	}

	public void setIcdCodeId(Integer icdCodeId) {
		this.icdCodeId = icdCodeId;
	}

	public String getIcdCodeShortDesc() {
		return this.icdCodeShortDesc;
	}

	public void setIcdCodeShortDesc(String icdCodeShortDesc) {
		this.icdCodeShortDesc = icdCodeShortDesc;
	}

	public String getIcdCodeLongDesc() {
		return this.icdCodeLongDesc;
	}

	public void setIcdCodeLongDesc(String icdCodeLongDesc) {
		this.icdCodeLongDesc = icdCodeLongDesc;
	}

	public String getChapter() {
		return this.chapter;
	}

	public void setChapter(String chapter) {
		this.chapter = chapter;
	}

	public String getTittle() {
		return this.tittle;
	}

	public void setTittle(String tittle) {
		this.tittle = tittle;
	}

	public String getCodeGroup() {
		return this.codeGroup;
	}

	public void setCodeGroup(String codeGroup) {
		this.codeGroup = codeGroup;
	}

	public String getCodeGroupDesc() {
		return this.codeGroupDesc;
	}

	public void setCodeGroupDesc(String codeGroupDesc) {
		this.codeGroupDesc = codeGroupDesc;
	}

	public String getCodeSubGroup() {
		return this.codeSubGroup;
	}

	public void setCodeSubGroup(String codeSubGroup) {
		this.codeSubGroup = codeSubGroup;
	}

	public String getCodeSubGroupDesc() {
		return this.codeSubGroupDesc;
	}

	public void setCodeSubGroupDesc(String codeSubGroupDesc) {
		this.codeSubGroupDesc = codeSubGroupDesc;
	}

	public String getCodeSubGroupLevel() {
		return this.codeSubGroupLevel;
	}

	public void setCodeSubGroupLevel(String codeSubGroupLevel) {
		this.codeSubGroupLevel = codeSubGroupLevel;
	}

	public String getCodeSubGroupLevelDesc() {
		return this.codeSubGroupLevelDesc;
	}

	public void setCodeSubGroupLevelDesc(String codeSubGroupLevelDesc) {
		this.codeSubGroupLevelDesc = codeSubGroupLevelDesc;
	}

	public String getCodeType() {
		return this.codeType;
	}

	public void setCodeType(String codeType) {
		this.codeType = codeType;
	}

	public String getCodeTypeDesc() {
		return this.codeTypeDesc;
	}

	public void setCodeTypeDesc(String codeTypeDesc) {
		this.codeTypeDesc = codeTypeDesc;
	}

}