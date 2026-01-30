package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * ReportsUserAssgnTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ReportsUserAssgnTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long reportsUserAssgnId;
	private UserProfilesTbl userProfilesTbl;
	private MasterReportsTbl masterReportsTbl;

	// Property accessors

	public Long getReportsUserAssgnId() {
		return this.reportsUserAssgnId;
	}

	public void setReportsUserAssgnId(Long reportsUserAssgnId) {
		this.reportsUserAssgnId = reportsUserAssgnId;
	}

	public UserProfilesTbl getUserProfilesTbl() {
		return this.userProfilesTbl;
	}

	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}

	public MasterReportsTbl getMasterReportsTbl() {
		return this.masterReportsTbl;
	}

	public void setMasterReportsTbl(MasterReportsTbl masterReportsTbl) {
		this.masterReportsTbl = masterReportsTbl;
	}

}