package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterActivityAreaTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterActivityAreaTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer activityAreaId;
	private String activityAreaCode;
	private String activityAreaDesc;
	private String flag;
	private String updatedBy;
	private java.sql.Timestamp updatedTime;
	private String generatedBy;
	private java.sql.Timestamp generatedTime;
	private Set bedActivityAreaAssignmentTbls = new HashSet(0);
	private Set activityAreaWardAssignmentTbls = new HashSet(0);
	private Set rosterHeaderTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterActivityAreaTbl() {
	}

	/** full constructor */
	public MasterActivityAreaTbl(String activityAreaCode,
			String activityAreaDesc, String flag,
			Set bedActivityAreaAssignmentTbls,
			Set activityAreaWardAssignmentTbls, Set rosterHeaderTbls) {
		this.activityAreaCode = activityAreaCode;
		this.activityAreaDesc = activityAreaDesc;
		this.flag = flag;
		this.bedActivityAreaAssignmentTbls = bedActivityAreaAssignmentTbls;
		this.activityAreaWardAssignmentTbls = activityAreaWardAssignmentTbls;
		this.rosterHeaderTbls = rosterHeaderTbls;
	}

	// Property accessors

	public Integer getActivityAreaId() {
		return this.activityAreaId;
	}

	public void setActivityAreaId(Integer activityAreaId) {
		this.activityAreaId = activityAreaId;
	}

	public String getActivityAreaCode() {
		return this.activityAreaCode;
	}

	public void setActivityAreaCode(String activityAreaCode) {
		this.activityAreaCode = activityAreaCode;
	}

	public String getActivityAreaDesc() {
		return this.activityAreaDesc;
	}

	public void setActivityAreaDesc(String activityAreaDesc) {
		this.activityAreaDesc = activityAreaDesc;
	}

	public String getFlag() {
		return this.flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public Set getBedActivityAreaAssignmentTbls() {
		return this.bedActivityAreaAssignmentTbls;
	}

	public void setBedActivityAreaAssignmentTbls(
			Set bedActivityAreaAssignmentTbls) {
		this.bedActivityAreaAssignmentTbls = bedActivityAreaAssignmentTbls;
	}

	public Set getActivityAreaWardAssignmentTbls() {
		return this.activityAreaWardAssignmentTbls;
	}

	public void setActivityAreaWardAssignmentTbls(
			Set activityAreaWardAssignmentTbls) {
		this.activityAreaWardAssignmentTbls = activityAreaWardAssignmentTbls;
	}

	public Set getRosterHeaderTbls() {
		return this.rosterHeaderTbls;
	}

	public void setRosterHeaderTbls(Set rosterHeaderTbls) {
		this.rosterHeaderTbls = rosterHeaderTbls;
	}
	public String getUpdatedBy() {
	    return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
	    this.updatedBy = updatedBy;
	}

	public java.sql.Timestamp getUpdatedTime() {
	    return updatedTime;
	}

	public void setUpdatedTime(java.sql.Timestamp updatedTime) {
	    this.updatedTime = updatedTime;
	}

	public String getGeneratedBy() {
	    return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
	    this.generatedBy = generatedBy;
	}

	public java.sql.Timestamp getGeneratedTime() {
	    return generatedTime;
	}

	public void setGeneratedTime(java.sql.Timestamp generatedTime) {
	    this.generatedTime = generatedTime;
	}

}