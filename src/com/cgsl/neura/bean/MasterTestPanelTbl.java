package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterTestPanelTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterTestPanelTbl extends ActionForm implements java.io.Serializable {
	// Fields
	private Integer testPanelId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialServiceTest;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialServicePanel;
	// Property accessors
	private Integer rank;
	//Added by Sunayana Mehar for Neelima
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDatetime;
	private Date generatedTime;
	private Integer activeFlag;
	
	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}
	public Integer getTestPanelId() {
		return this.testPanelId;
	}

	public void setTestPanelId(Integer testPanelId) {
		this.testPanelId = testPanelId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMaterialServiceTest() {
		return this.msMatServiceHeaderSpTblByMaterialServiceTest;
	}

	public void setMsMatServiceHeaderSpTblByMaterialServiceTest(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialServiceTest) {
		this.msMatServiceHeaderSpTblByMaterialServiceTest = msMatServiceHeaderSpTblByMaterialServiceTest;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMaterialServicePanel() {
		return this.msMatServiceHeaderSpTblByMaterialServicePanel;
	}

	public void setMsMatServiceHeaderSpTblByMaterialServicePanel(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialServicePanel) {
		this.msMatServiceHeaderSpTblByMaterialServicePanel = msMatServiceHeaderSpTblByMaterialServicePanel;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getUpdatedDatetime() {
		return updatedDatetime;
	}

	public void setUpdatedDatetime(Date updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Integer getActiveFlag() {
		return activeFlag;
	}

	public void setActiveFlag(Integer activeFlag) {
		this.activeFlag = activeFlag;
	}

}