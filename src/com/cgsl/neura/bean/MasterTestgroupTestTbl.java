package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterTestgroupTestTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterTestgroupTestTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer testgroupTestId;
	private MasterTestgroupTbl masterTestgroupTbl;
	private MasterTestTbl masterTestTbl;
	private MasterSubPanelTbl masterSubPanelTbl;
	private Integer rank;
	
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Date generatedTime;
	private Integer activeFlag;
	

	// Property accessors

	public Integer getTestgroupTestId() {
		return this.testgroupTestId;
	}

	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}

	public void setTestgroupTestId(Integer testgroupTestId) {
		this.testgroupTestId = testgroupTestId;
	}

	public MasterTestgroupTbl getMasterTestgroupTbl() {
		return this.masterTestgroupTbl;
	}

	public void setMasterTestgroupTbl(MasterTestgroupTbl masterTestgroupTbl) {
		this.masterTestgroupTbl = masterTestgroupTbl;
	}

	public MasterTestTbl getMasterTestTbl() {
		return this.masterTestTbl;
	}

	public void setMasterTestTbl(MasterTestTbl masterTestTbl) {
		this.masterTestTbl = masterTestTbl;
	}

	public MasterSubPanelTbl getMasterSubPanelTbl() {
		return masterSubPanelTbl;
	}

	public void setMasterSubPanelTbl(MasterSubPanelTbl masterSubPanelTbl) {
		this.masterSubPanelTbl = masterSubPanelTbl;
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

	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}

	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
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