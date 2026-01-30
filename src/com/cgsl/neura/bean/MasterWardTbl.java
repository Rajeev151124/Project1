package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterWardTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterWardTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer wardId;
	private String wardCode;
	private String wardName;
	private Integer noOfBeds;
	private Set activityAreaWardAssignmentTbls = new HashSet(0);
	private Set wardDeptAssignmentTbls = new HashSet(0);
	private Set rosterHeaderTbls = new HashSet(0);
	private Set masterDeptDocWardTbls = new HashSet(0);
	private Set bedActivityAreaAssignmentTbls = new HashSet(0);
	private Set dietPlanTbls = new HashSet(0);
	// Constructors

	/** default constructor */
	public MasterWardTbl() {
	}

	/** minimal constructor */
	public MasterWardTbl(String wardCode) {
		this.wardCode = wardCode;
	}

	/** full constructor */
	

	// Property accessors

	public Integer getWardId() {
		return this.wardId;
	}

	public void setWardId(Integer wardId) {
		this.wardId = wardId;
	}

	public String getWardCode() {
		return this.wardCode;
	}

	public void setWardCode(String wardCode) {
		this.wardCode = wardCode;
	}

	public String getWardName() {
		return this.wardName;
	}

	public void setWardName(String wardName) {
		this.wardName = wardName;
	}

	public Integer getNoOfBeds() {
		return this.noOfBeds;
	}

	public void setNoOfBeds(Integer noOfBeds) {
		this.noOfBeds = noOfBeds;
	}

	public Set getActivityAreaWardAssignmentTbls() {
		return this.activityAreaWardAssignmentTbls;
	}

	public void setActivityAreaWardAssignmentTbls(
			Set activityAreaWardAssignmentTbls) {
		this.activityAreaWardAssignmentTbls = activityAreaWardAssignmentTbls;
	}

	public Set getWardDeptAssignmentTbls() {
		return this.wardDeptAssignmentTbls;
	}

	public void setWardDeptAssignmentTbls(Set wardDeptAssignmentTbls) {
		this.wardDeptAssignmentTbls = wardDeptAssignmentTbls;
	}

	public Set getRosterHeaderTbls() {
		return this.rosterHeaderTbls;
	}

	public void setRosterHeaderTbls(Set rosterHeaderTbls) {
		this.rosterHeaderTbls = rosterHeaderTbls;
	}

	public Set getMasterDeptDocWardTbls() {
		return this.masterDeptDocWardTbls;
	}

	public void setMasterDeptDocWardTbls(Set masterDeptDocWardTbls) {
		this.masterDeptDocWardTbls = masterDeptDocWardTbls;
	}

	public Set getBedActivityAreaAssignmentTbls() {
		return this.bedActivityAreaAssignmentTbls;
	}

	public void setBedActivityAreaAssignmentTbls(
			Set bedActivityAreaAssignmentTbls) {
		this.bedActivityAreaAssignmentTbls = bedActivityAreaAssignmentTbls;
	}

	public Set getDietPlanTbls() {
		return dietPlanTbls;
	}

	public void setDietPlanTbls(Set dietPlanTbls) {
		this.dietPlanTbls = dietPlanTbls;
	}

}