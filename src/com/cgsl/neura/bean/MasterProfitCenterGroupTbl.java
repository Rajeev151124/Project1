package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterProfitCenterGroupTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterProfitCenterGroupTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer profitCenterGroupId;
	private String profitCenterGroupCode;
	private String profitCenterGroupDesc;
	private Set profitCenterGroupAssignmentTbls = new HashSet(0);
	private Set profitCenterAssignmentTbls = new HashSet(0);
	private Set masterProfitCenterTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterProfitCenterGroupTbl() {
	}

	/** full constructor */
	public MasterProfitCenterGroupTbl(String profitCenterGroupCode,
			String profitCenterGroupDesc, Set profitCenterGroupAssignmentTbls,
			Set profitCenterAssignmentTbls, Set masterProfitCenterTbls) {
		this.profitCenterGroupCode = profitCenterGroupCode;
		this.profitCenterGroupDesc = profitCenterGroupDesc;
		this.profitCenterGroupAssignmentTbls = profitCenterGroupAssignmentTbls;
		this.profitCenterAssignmentTbls = profitCenterAssignmentTbls;
		this.masterProfitCenterTbls = masterProfitCenterTbls;
	}

	// Property accessors

	public Integer getProfitCenterGroupId() {
		return this.profitCenterGroupId;
	}

	public void setProfitCenterGroupId(Integer profitCenterGroupId) {
		this.profitCenterGroupId = profitCenterGroupId;
	}

	public String getProfitCenterGroupCode() {
		return this.profitCenterGroupCode;
	}

	public void setProfitCenterGroupCode(String profitCenterGroupCode) {
		this.profitCenterGroupCode = profitCenterGroupCode;
	}

	public String getProfitCenterGroupDesc() {
		return this.profitCenterGroupDesc;
	}

	public void setProfitCenterGroupDesc(String profitCenterGroupDesc) {
		this.profitCenterGroupDesc = profitCenterGroupDesc;
	}

	public Set getProfitCenterGroupAssignmentTbls() {
		return this.profitCenterGroupAssignmentTbls;
	}

	public void setProfitCenterGroupAssignmentTbls(
			Set profitCenterGroupAssignmentTbls) {
		this.profitCenterGroupAssignmentTbls = profitCenterGroupAssignmentTbls;
	}

	public Set getProfitCenterAssignmentTbls() {
		return this.profitCenterAssignmentTbls;
	}

	public void setProfitCenterAssignmentTbls(Set profitCenterAssignmentTbls) {
		this.profitCenterAssignmentTbls = profitCenterAssignmentTbls;
	}

	public Set getMasterProfitCenterTbls() {
		return this.masterProfitCenterTbls;
	}

	public void setMasterProfitCenterTbls(Set masterProfitCenterTbls) {
		this.masterProfitCenterTbls = masterProfitCenterTbls;
	}

}