package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * RoleAssignmentHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class RoleAssignmentHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer assignmentRoleId;
	private MasterRoleTbl masterRoleTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;
	private Set roleAssignmentItemsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public RoleAssignmentHeaderTbl() {
	}

	/** full constructor */
	public RoleAssignmentHeaderTbl(MasterRoleTbl masterRoleTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl, Set roleAssignmentItemsTbls) {
		this.masterRoleTbl = masterRoleTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.roleAssignmentItemsTbls = roleAssignmentItemsTbls;
	}

	// Property accessors

	public Integer getAssignmentRoleId() {
		return this.assignmentRoleId;
	}

	public void setAssignmentRoleId(Integer assignmentRoleId) {
		this.assignmentRoleId = assignmentRoleId;
	}

	public MasterRoleTbl getMasterRoleTbl() {
		return this.masterRoleTbl;
	}

	public void setMasterRoleTbl(MasterRoleTbl masterRoleTbl) {
		this.masterRoleTbl = masterRoleTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public Set getRoleAssignmentItemsTbls() {
		return this.roleAssignmentItemsTbls;
	}

	public void setRoleAssignmentItemsTbls(Set roleAssignmentItemsTbls) {
		this.roleAssignmentItemsTbls = roleAssignmentItemsTbls;
	}

}