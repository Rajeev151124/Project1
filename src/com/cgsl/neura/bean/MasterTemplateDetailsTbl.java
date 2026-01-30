package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterTemplateDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterTemplateDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer templateDetailsId;
	private MasterTemplateTbl masterTemplateTbl;
	private String textType;
	private String textFieldValue;
	private Integer textSize;
	private String textOption;
	private String textFieldName;
	private Date generatedDate;
	private String generatedBy;
	private Date updatedDate;
	private String updatedBy;
	private String direction;
	private Integer rowCount;
	private Integer columnCount;

	// Property accessors

	public Integer getTemplateDetailsId() {
		return this.templateDetailsId;
	}

	public void setTemplateDetailsId(Integer templateDetailsId) {
		this.templateDetailsId = templateDetailsId;
	}

	public MasterTemplateTbl getMasterTemplateTbl() {
		return this.masterTemplateTbl;
	}

	public void setMasterTemplateTbl(MasterTemplateTbl masterTemplateTbl) {
		this.masterTemplateTbl = masterTemplateTbl;
	}

	public String getTextType() {
		return this.textType;
	}

	public void setTextType(String textType) {
		this.textType = textType;
	}

	public String getTextFieldValue() {
		return this.textFieldValue;
	}

	public void setTextFieldValue(String textFieldValue) {
		this.textFieldValue = textFieldValue;
	}

	public Integer getTextSize() {
		return this.textSize;
	}

	public void setTextSize(Integer textSize) {
		this.textSize = textSize;
	}

	public String getTextOption() {
		return this.textOption;
	}

	public void setTextOption(String textOption) {
		this.textOption = textOption;
	}

	public String getTextFieldName() {
		return this.textFieldName;
	}

	public void setTextFieldName(String textFieldName) {
		this.textFieldName = textFieldName;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getDirection() {
		return direction;
	}

	public void setDirection(String direction) {
		this.direction = direction;
	}

	public Integer getRowCount() {
		return rowCount;
	}

	public void setRowCount(Integer rowCount) {
		this.rowCount = rowCount;
	}

	public Integer getColumnCount() {
		return columnCount;
	}

	public void setColumnCount(Integer columnCount) {
		this.columnCount = columnCount;
	}

	
}