package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterRoleTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterRoleTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer roleId;
	private String roleDesc;
	private Set roleAssignmentHeaderTbls = new HashSet(0);
	private Set empDetailsTbls = new HashSet(0);
	private Set userProfileRolesTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterRoleTbl() {
	}

	/** full constructor */
	public MasterRoleTbl(String roleDesc, Set roleAssignmentHeaderTbls,
			Set empDetailsTbls, Set userProfileRolesTbls) {
		this.roleDesc = roleDesc;
		this.roleAssignmentHeaderTbls = roleAssignmentHeaderTbls;
		this.empDetailsTbls = empDetailsTbls;
		this.userProfileRolesTbls = userProfileRolesTbls;
	}

	// Property accessors

	public Integer getRoleId() {
		return this.roleId;
	}

	public void setRoleId(Integer roleId) {
		this.roleId = roleId;
	}

	public String getRoleDesc() {
		return this.roleDesc;
	}

	public void setRoleDesc(String roleDesc) {
		this.roleDesc = roleDesc;
	}

	public Set getRoleAssignmentHeaderTbls() {
		return this.roleAssignmentHeaderTbls;
	}

	public void setRoleAssignmentHeaderTbls(Set roleAssignmentHeaderTbls) {
		this.roleAssignmentHeaderTbls = roleAssignmentHeaderTbls;
	}

	public Set getEmpDetailsTbls() {
		return this.empDetailsTbls;
	}

	public void setEmpDetailsTbls(Set empDetailsTbls) {
		this.empDetailsTbls = empDetailsTbls;
	}

	public Set getUserProfileRolesTbls() {
		return this.userProfileRolesTbls;
	}

	public void setUserProfileRolesTbls(Set userProfileRolesTbls) {
		this.userProfileRolesTbls = userProfileRolesTbls;
	}

}