package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * RoleAssignmentItemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class RoleAssignmentItemsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long id;
	private RoleAssignmentHeaderTbl roleAssignmentHeaderTbl;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private Byte displayPremission;
	private Byte createPremission;
	private Byte updatePermission;
	private Byte masterPermission;
	private Byte businessMaskingPermission;

	// Constructors

	/** default constructor */
	public RoleAssignmentItemsTbl() {
	}

	// Property accessors

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public RoleAssignmentHeaderTbl getRoleAssignmentHeaderTbl() {
		return this.roleAssignmentHeaderTbl;
	}

	public void setRoleAssignmentHeaderTbl(
			RoleAssignmentHeaderTbl roleAssignmentHeaderTbl) {
		this.roleAssignmentHeaderTbl = roleAssignmentHeaderTbl;
	}

	public Byte getDisplayPremission() {
		return this.displayPremission;
	}

	public void setDisplayPremission(Byte displayPremission) {
		this.displayPremission = displayPremission;
	}

	public Byte getCreatePremission() {
		return this.createPremission;
	}

	public void setCreatePremission(Byte createPremission) {
		this.createPremission = createPremission;
	}

	public Byte getUpdatePermission() {
		return this.updatePermission;
	}

	public void setUpdatePermission(Byte updatePermission) {
		this.updatePermission = updatePermission;
	}
	public MasterTransactionTypesTbl getMasterTransactionTypesTbl() {
		return masterTransactionTypesTbl;
	}

	public void setMasterTransactionTypesTbl(
			MasterTransactionTypesTbl masterTransactionTypesTbl) {
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
	}

	public Byte getMasterPermission() {
		return masterPermission;
	}

	public void setMasterPermission(Byte masterPermission) {
		this.masterPermission = masterPermission;
	}

	public Byte getBusinessMaskingPermission() {
		return businessMaskingPermission;
	}

	public void setBusinessMaskingPermission(Byte businessMaskingPermission) {
		this.businessMaskingPermission = businessMaskingPermission;
	}

}