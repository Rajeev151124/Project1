package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterAccountGroupAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAccountGroupAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer accountGroupAssignmentId;
	private ChartOfAccountsTbl chartOfAccountsTbl;
	private MasterAccountGroupTbl masterAccountGroupTbl;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDatetime;

	// Constructors

	/** default constructor */
	public MasterAccountGroupAssignmentTbl() {
	}

	/** minimal constructor */
	public MasterAccountGroupAssignmentTbl(
			MasterAccountGroupTbl masterAccountGroupTbl) {
		this.masterAccountGroupTbl = masterAccountGroupTbl;
	}

	/** full constructor */
	public MasterAccountGroupAssignmentTbl(
			ChartOfAccountsTbl chartOfAccountsTbl,
			MasterAccountGroupTbl masterAccountGroupTbl) {
		this.chartOfAccountsTbl = chartOfAccountsTbl;
		this.masterAccountGroupTbl = masterAccountGroupTbl;
	}

	// Property accessors

	public Integer getAccountGroupAssignmentId() {
		return this.accountGroupAssignmentId;
	}

	public void setAccountGroupAssignmentId(Integer accountGroupAssignmentId) {
		this.accountGroupAssignmentId = accountGroupAssignmentId;
	}

	public ChartOfAccountsTbl getChartOfAccountsTbl() {
		return this.chartOfAccountsTbl;
	}

	public void setChartOfAccountsTbl(ChartOfAccountsTbl chartOfAccountsTbl) {
		this.chartOfAccountsTbl = chartOfAccountsTbl;
	}

	public MasterAccountGroupTbl getMasterAccountGroupTbl() {
		return this.masterAccountGroupTbl;
	}

	public void setMasterAccountGroupTbl(
			MasterAccountGroupTbl masterAccountGroupTbl) {
		this.masterAccountGroupTbl = masterAccountGroupTbl;
	}
	
	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getUpdatedDatetime() {
		return this.updatedDatetime;
	}

	public void setUpdatedDatetime(Date updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

}