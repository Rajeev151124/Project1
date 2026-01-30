package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterDischargeSummaryTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterDischargeSummaryTbl extends ActionForm {

	// Fields

	private Integer disSummaryId;
	private String discDesc;
	private Date generatedDate;
	private String editorData;
	private String generatedBy;
	private String updatedBy;
	private Date updateDate;
	private Byte flag;

	// Constructors

	/** default constructor */
	public MasterDischargeSummaryTbl() {
	}

	

	// Property accessors



	public Integer getDisSummaryId() {
		return disSummaryId;
	}

	public void setDisSummaryId(Integer disSummaryId) {
		this.disSummaryId = disSummaryId;
	}

	

	public String getDiscDesc() {
		return discDesc;
	}



	public void setDiscDesc(String discDesc) {
		this.discDesc = discDesc;
	}



	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getEditorData() {
		return this.editorData;
	}

	public void setEditorData(String editorData) {
		this.editorData = editorData;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdateDate() {
		return this.updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}



	public Byte getFlag() {
		return flag;
	}



	public void setFlag(Byte flag) {
		this.flag = flag;
	}

}